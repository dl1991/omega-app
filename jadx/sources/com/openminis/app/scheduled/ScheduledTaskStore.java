package com.openminis.app.scheduled;

import android.content.Context;
import android.content.SharedPreferences;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.logging.AppLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScheduledTaskStore.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ&\u0010\u0014\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0016J\u0006\u0010\u0017\u001a\u00020\u0011J\u0016\u0010\u0018\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0012\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u001bJ\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001dJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\""}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskStore;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "all", "", "Lcom/openminis/app/scheduled/ScheduledTask;", "get", "taskId", "", "upsert", "", MainScreenWatch.KEY_TASK, "delete", "update", "transform", "Lkotlin/Function1;", "clear", "write", "tasks", "observe", "Lkotlinx/coroutines/flow/Flow;", "showHomeBadge", "", "setShowHomeBadge", "show", "observeShowHomeBadge", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledTaskStore {
    private static final String KEY_SHOW_HOME_BADGE = "show_home_badge";
    private static final String KEY_TASKS = "tasks_json";
    private static final String PREFS_NAME = "minis_scheduled_tasks_prefs";
    private static final String TAG = "ScheduledTaskStore";
    private final Context context;
    private final SharedPreferences prefs;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Object LOCK = new Object();

    public ScheduledTaskStore(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.prefs = this.context.getSharedPreferences(PREFS_NAME, 0);
    }

    public final List<ScheduledTask> all() {
        Object objM13175constructorimpl;
        String raw = this.prefs.getString(KEY_TASKS, null);
        if (raw == null) {
            return CollectionsKt.emptyList();
        }
        try {
            JSONArray arr = new JSONArray(raw);
            List $this$all_u24lambda_u243 = CollectionsKt.createListBuilder();
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject o = arr.optJSONObject(i);
                if (o != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ScheduledTask.INSTANCE.fromJson(o));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13182isSuccessimpl(objM13175constructorimpl)) {
                        $this$all_u24lambda_u243.add((ScheduledTask) objM13175constructorimpl);
                    }
                    Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (it != null) {
                        AppLogger.INSTANCE.warning(TAG, "skip malformed row: " + it.getMessage());
                    }
                }
            }
            return CollectionsKt.build($this$all_u24lambda_u243);
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "load failed: " + t.getMessage());
            return CollectionsKt.emptyList();
        }
    }

    public final ScheduledTask get(String taskId) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Iterable $this$firstOrNull$iv = all();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ScheduledTask it2 = (ScheduledTask) element$iv;
            if (Intrinsics.areEqual(it2.getId(), taskId)) {
                return (ScheduledTask) element$iv;
            }
        }
        element$iv = null;
        return (ScheduledTask) element$iv;
    }

    public final void upsert(ScheduledTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        synchronized (LOCK) {
            Iterable $this$filter$iv = all();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ScheduledTask it = (ScheduledTask) element$iv$iv;
                if (!Intrinsics.areEqual(it.getId(), task.getId())) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List current = (List) destination$iv$iv;
            write(CollectionsKt.plus((Collection<? extends ScheduledTask>) current, task));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void delete(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        synchronized (LOCK) {
            Iterable $this$filter$iv = all();
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                ScheduledTask it = (ScheduledTask) element$iv$iv;
                if (!Intrinsics.areEqual(it.getId(), taskId)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            write((List) destination$iv$iv);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final ScheduledTask update(String taskId, Function1<? super ScheduledTask, ScheduledTask> transform) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(transform, "transform");
        synchronized (LOCK) {
            int i = 0;
            try {
                Iterable iterableAll = all();
                Iterable $this$firstOrNull$iv = iterableAll;
                Iterator it = $this$firstOrNull$iv.iterator();
                do {
                    if (!it.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it.next();
                } while (!Intrinsics.areEqual(((ScheduledTask) element$iv).getId(), taskId));
                ScheduledTask cur = (ScheduledTask) element$iv;
                if (cur == null) {
                    return null;
                }
                ScheduledTask next = transform.invoke(cur);
                if (next == null) {
                    return null;
                }
                Iterable $this$map$iv = iterableAll;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    ScheduledTask it2 = (ScheduledTask) item$iv$iv;
                    int i2 = i;
                    if (Intrinsics.areEqual(it2.getId(), taskId)) {
                        it2 = next;
                    }
                    destination$iv$iv.add(it2);
                    i = i2;
                }
                try {
                    write((List) destination$iv$iv);
                    return next;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            throw th;
        }
    }

    public final void clear() {
        this.prefs.edit().remove(KEY_TASKS).apply();
    }

    private final void write(List<ScheduledTask> tasks) {
        JSONArray arr = new JSONArray();
        for (ScheduledTask t : tasks) {
            arr.put(t.toJson());
        }
        this.prefs.edit().putString(KEY_TASKS, arr.toString()).apply();
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledTaskStore$observe$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskStore.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Lcom/openminis/app/scheduled/ScheduledTask;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledTaskStore$observe$1", f = "ScheduledTaskStore.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends ScheduledTask>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = ScheduledTaskStore.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super List<? extends ScheduledTask>> producerScope, Continuation<? super Unit> continuation) {
            return invoke2((ProducerScope<? super List<ScheduledTask>>) producerScope, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(ProducerScope<? super List<ScheduledTask>> producerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final ProducerScope $this$callbackFlow = (ProducerScope) this.L$0;
                    $this$callbackFlow.mo14678trySendJP2dKIU(ScheduledTaskStore.this.all());
                    final ScheduledTaskStore scheduledTaskStore = ScheduledTaskStore.this;
                    final SharedPreferences.OnSharedPreferenceChangeListener listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.openminis.app.scheduled.ScheduledTaskStore$observe$1$$ExternalSyntheticLambda0
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                            ScheduledTaskStore.AnonymousClass1.invokeSuspend$lambda$0($this$callbackFlow, scheduledTaskStore, sharedPreferences, str);
                        }
                    };
                    ScheduledTaskStore.this.prefs.registerOnSharedPreferenceChangeListener(listener);
                    final ScheduledTaskStore scheduledTaskStore2 = ScheduledTaskStore.this;
                    this.label = 1;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.openminis.app.scheduled.ScheduledTaskStore$observe$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduledTaskStore.AnonymousClass1.invokeSuspend$lambda$1(scheduledTaskStore2, listener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final void invokeSuspend$lambda$0(ProducerScope $$this$callbackFlow, ScheduledTaskStore this$0, SharedPreferences sharedPreferences, String key) {
            if (key != null) {
                switch (key.hashCode()) {
                    case 1866543865:
                        if (!key.equals(ScheduledTaskStore.KEY_TASKS)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
            }
            $$this$callbackFlow.mo14678trySendJP2dKIU(this$0.all());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ScheduledTaskStore this$0, SharedPreferences.OnSharedPreferenceChangeListener $listener) {
            this$0.prefs.unregisterOnSharedPreferenceChangeListener($listener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<List<ScheduledTask>> observe() {
        return FlowKt.callbackFlow(new AnonymousClass1(null));
    }

    public final boolean showHomeBadge() {
        return this.prefs.getBoolean(KEY_SHOW_HOME_BADGE, true);
    }

    public final void setShowHomeBadge(boolean show) {
        this.prefs.edit().putBoolean(KEY_SHOW_HOME_BADGE, show).apply();
    }

    /* JADX INFO: renamed from: com.openminis.app.scheduled.ScheduledTaskStore$observeShowHomeBadge$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTaskStore.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.scheduled.ScheduledTaskStore$observeShowHomeBadge$1", f = "ScheduledTaskStore.kt", i = {}, l = {113}, m = "invokeSuspend", n = {}, s = {})
    static final class C17171 extends SuspendLambda implements Function2<ProducerScope<? super Boolean>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C17171(Continuation<? super C17171> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17171 c17171 = ScheduledTaskStore.this.new C17171(continuation);
            c17171.L$0 = obj;
            return c17171;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super Boolean> producerScope, Continuation<? super Unit> continuation) {
            return ((C17171) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final ProducerScope $this$callbackFlow = (ProducerScope) this.L$0;
                    $this$callbackFlow.mo14678trySendJP2dKIU(Boxing.boxBoolean(ScheduledTaskStore.this.showHomeBadge()));
                    final ScheduledTaskStore scheduledTaskStore = ScheduledTaskStore.this;
                    final SharedPreferences.OnSharedPreferenceChangeListener listener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.openminis.app.scheduled.ScheduledTaskStore$observeShowHomeBadge$1$$ExternalSyntheticLambda0
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                            ScheduledTaskStore.C17171.invokeSuspend$lambda$0($this$callbackFlow, scheduledTaskStore, sharedPreferences, str);
                        }
                    };
                    ScheduledTaskStore.this.prefs.registerOnSharedPreferenceChangeListener(listener);
                    final ScheduledTaskStore scheduledTaskStore2 = ScheduledTaskStore.this;
                    this.label = 1;
                    if (ProduceKt.awaitClose($this$callbackFlow, new Function0() { // from class: com.openminis.app.scheduled.ScheduledTaskStore$observeShowHomeBadge$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduledTaskStore.C17171.invokeSuspend$lambda$1(scheduledTaskStore2, listener);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static final void invokeSuspend$lambda$0(ProducerScope $$this$callbackFlow, ScheduledTaskStore this$0, SharedPreferences sharedPreferences, String key) {
            if (key != null) {
                switch (key.hashCode()) {
                    case -1479329083:
                        if (!key.equals(ScheduledTaskStore.KEY_SHOW_HOME_BADGE)) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
            }
            $$this$callbackFlow.mo14678trySendJP2dKIU(Boolean.valueOf(this$0.showHomeBadge()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ScheduledTaskStore this$0, SharedPreferences.OnSharedPreferenceChangeListener $listener) {
            this$0.prefs.unregisterOnSharedPreferenceChangeListener($listener);
            return Unit.INSTANCE;
        }
    }

    public final Flow<Boolean> observeShowHomeBadge() {
        return FlowKt.callbackFlow(new C17171(null));
    }

    /* JADX INFO: compiled from: ScheduledTaskStore.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTaskStore$Companion;", "", "<init>", "()V", "TAG", "", "homeBadgeCount", "", "enabledTaskCount", "showBadge", "", "(IZ)Ljava/lang/Integer;", "LOCK", "PREFS_NAME", "KEY_TASKS", "KEY_SHOW_HOME_BADGE", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Integer homeBadgeCount(int enabledTaskCount, boolean showBadge) {
            Integer numValueOf = Integer.valueOf(enabledTaskCount);
            int it = numValueOf.intValue();
            if (showBadge && it > 0) {
                return numValueOf;
            }
            return null;
        }
    }
}
