package com.openminis.app.ui.chat;

import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.openminis.app.backup.BackupHistory;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: compiled from: StopScope.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\u00020\u0001:\u0003!\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0013\u001a\u00020\u0006J^\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00160\u0015\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00160\u00192\u001c\u0010\u001a\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00160\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bH\u0086@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010 R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/openminis/app/ui/chat/ForegroundToolInterrupts;", "", "<init>", "()V", "running", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/openminis/app/ui/chat/ForegroundToolInterrupts$Entry;", BackupHistory.INTERRUPTED_MARKER, "", "runningNames", "", "isEmpty", "", "isRunning", "id", "nameOf", "isInterrupted", "idsNamed", HintConstants.AUTOFILL_HINT_NAME, "run", "Lcom/openminis/app/ui/chat/ForegroundToolInterrupts$Outcome;", ExifInterface.GPS_DIRECTION_TRUE, "cancellable", "onInterrupted", "Lkotlin/Function0;", ChatSearchUnits.BODY, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "interrupt", "ids", "", "Entry", "Outcome", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ForegroundToolInterrupts {
    public static final String INTERRUPTED_RESULT = "[Stopped by the user] This tool call was interrupted before it finished; any output above is partial. Do not run it again on your own - wait for the user's next message.";
    private final Set<String> interrupted;
    private final ConcurrentHashMap<String, Entry> running = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public ForegroundToolInterrupts() {
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        Intrinsics.checkNotNullExpressionValue(keySetViewNewKeySet, "newKeySet(...)");
        this.interrupted = keySetViewNewKeySet;
    }

    /* JADX INFO: compiled from: StopScope.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/chat/ForegroundToolInterrupts$Entry;", "", HintConstants.AUTOFILL_HINT_NAME, "", "job", "Lkotlinx/coroutines/Job;", "cancellable", "", "<init>", "(Ljava/lang/String;Lkotlinx/coroutines/Job;Z)V", "getName", "()Ljava/lang/String;", "getJob", "()Lkotlinx/coroutines/Job;", "getCancellable", "()Z", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Entry {
        private final boolean cancellable;
        private final Job job;
        private final String name;

        public Entry(String name, Job job, boolean cancellable) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(job, "job");
            this.name = name;
            this.job = job;
            this.cancellable = cancellable;
        }

        public final boolean getCancellable() {
            return this.cancellable;
        }

        public final Job getJob() {
            return this.job;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: StopScope.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/ui/chat/ForegroundToolInterrupts$Outcome;", ExifInterface.GPS_DIRECTION_TRUE, "", "value", BackupHistory.INTERRUPTED_MARKER, "", "<init>", "(Ljava/lang/Object;Z)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getInterrupted", "()Z", "component1", "component2", "copy", "(Ljava/lang/Object;Z)Lcom/openminis/app/ui/chat/ForegroundToolInterrupts$Outcome;", "equals", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Outcome<T> {
        public static final int $stable = 0;
        private final boolean interrupted;
        private final T value;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Outcome copy$default(Outcome outcome, Object obj, boolean z, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = outcome.value;
            }
            if ((i & 2) != 0) {
                z = outcome.interrupted;
            }
            return outcome.copy(obj, z);
        }

        public final T component1() {
            return this.value;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getInterrupted() {
            return this.interrupted;
        }

        public final Outcome<T> copy(T value, boolean interrupted) {
            return new Outcome<>(value, interrupted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Outcome)) {
                return false;
            }
            Outcome outcome = (Outcome) other;
            return Intrinsics.areEqual(this.value, outcome.value) && this.interrupted == outcome.interrupted;
        }

        public int hashCode() {
            return ((this.value == null ? 0 : this.value.hashCode()) * 31) + Boolean.hashCode(this.interrupted);
        }

        public String toString() {
            return "Outcome(value=" + this.value + ", interrupted=" + this.interrupted + ")";
        }

        public Outcome(T t, boolean interrupted) {
            this.value = t;
            this.interrupted = interrupted;
        }

        public final boolean getInterrupted() {
            return this.interrupted;
        }

        public final T getValue() {
            return this.value;
        }
    }

    public final List<String> runningNames() {
        Iterable iterableValues = this.running.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$map$iv = iterableValues;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Entry it = (Entry) item$iv$iv;
            destination$iv$iv.add(it.getName());
        }
        return (List) destination$iv$iv;
    }

    public final boolean isEmpty() {
        return this.running.isEmpty();
    }

    public final boolean isRunning(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.running.containsKey(id);
    }

    public final String nameOf(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Entry entry = this.running.get(id);
        if (entry != null) {
            return entry.getName();
        }
        return null;
    }

    public final boolean isInterrupted(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.interrupted.contains(id);
    }

    public final List<String> idsNamed(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Iterable iterableEntrySet = this.running.entrySet();
        Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
        Iterable $this$filter$iv = iterableEntrySet;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Map.Entry it = (Map.Entry) element$iv$iv;
            if (Intrinsics.areEqual(((Entry) it.getValue()).getName(), name)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$map$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Map.Entry it2 = (Map.Entry) item$iv$iv;
            destination$iv$iv2.add((String) it2.getKey());
        }
        return (List) destination$iv$iv2;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ForegroundToolInterrupts$run$2, reason: invalid class name */
    /* JADX INFO: compiled from: StopScope.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/chat/ForegroundToolInterrupts$Outcome;", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ForegroundToolInterrupts$run$2", f = "StopScope.kt", i = {}, l = {ConfigOffloadHandler.EXIT_TIMEOUT}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Outcome<T>>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $body;
        final /* synthetic */ boolean $cancellable;
        final /* synthetic */ String $id;
        final /* synthetic */ String $name;
        final /* synthetic */ Function0<T> $onInterrupted;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, String str2, boolean z, Function0<? extends T> function0, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$name = str2;
            this.$cancellable = z;
            this.$onInterrupted = function0;
            this.$body = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = ForegroundToolInterrupts.this.new AnonymousClass2(this.$id, this.$name, this.$cancellable, this.$onInterrupted, this.$body, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Outcome<T>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Outcome outcome;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            CoroutineScope $this$coroutineScope = (CoroutineScope) this.L$0;
                            Deferred call = BuildersKt__Builders_commonKt.async$default($this$coroutineScope, null, null, new ForegroundToolInterrupts$run$2$call$1(this.$body, null), 3, null);
                            ForegroundToolInterrupts.this.running.put(this.$id, new Entry(this.$name, call, this.$cancellable));
                            this.label = 1;
                            Object objAwait = call.await(this);
                            if (objAwait == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objAwait;
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        outcome = new Outcome($result, ForegroundToolInterrupts.this.interrupted.contains(this.$id));
                        ForegroundToolInterrupts.this.running.remove(this.$id);
                        ForegroundToolInterrupts.this.interrupted.remove(this.$id);
                    } catch (CancellationException e) {
                        e = e;
                        $result = $result;
                        if (!ForegroundToolInterrupts.this.interrupted.contains(this.$id) || !JobKt.isActive(get$context())) {
                            throw e;
                        }
                        outcome = new Outcome(this.$onInterrupted.invoke(), true);
                        ForegroundToolInterrupts.this.running.remove(this.$id);
                        ForegroundToolInterrupts.this.interrupted.remove(this.$id);
                    } catch (Throwable th) {
                        e = th;
                        ForegroundToolInterrupts.this.running.remove(this.$id);
                        ForegroundToolInterrupts.this.interrupted.remove(this.$id);
                        throw e;
                    }
                } catch (Throwable th2) {
                    e = th2;
                }
            } catch (CancellationException e2) {
                e = e2;
            }
            return outcome;
        }
    }

    public final <T> Object run(String id, String name, boolean cancellable, Function0<? extends T> function0, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super Outcome<T>> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(id, name, cancellable, function0, function1, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List interrupt$default(ForegroundToolInterrupts foregroundToolInterrupts, Collection collection, int i, Object obj) {
        if ((i & 1) != 0) {
            collection = null;
        }
        return foregroundToolInterrupts.interrupt(collection);
    }

    public final List<String> interrupt(Collection<String> ids) {
        List<String> list;
        if (ids != null) {
            Collection<String> $this$filter$iv = ids;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                if (this.running.containsKey(it)) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            list = (List) destination$iv$iv;
        } else {
            Set<String> setKeySet = this.running.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            list = CollectionsKt.toList(setKeySet);
        }
        List<String> list2 = list;
        for (String id : list2) {
            this.interrupted.add(id);
            Entry entry = this.running.get(id);
            if (entry == null) {
                ForegroundToolInterrupts $this$interrupt_u24lambda_u244 = this;
                $this$interrupt_u24lambda_u244.interrupted.remove(id);
            } else if (entry.getCancellable()) {
                entry.getJob().cancel(new CancellationException("stopped by the user (tool only)"));
            }
        }
        return list2;
    }

    /* JADX INFO: compiled from: StopScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/chat/ForegroundToolInterrupts$Companion;", "", "<init>", "()V", "INTERRUPTED_RESULT", "", "withInterruptNote", "output", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String withInterruptNote(String output) {
            Intrinsics.checkNotNullParameter(output, "output");
            return StringsKt.isBlank(output) ? ForegroundToolInterrupts.INTERRUPTED_RESULT : output + "\n\n[Stopped by the user] This tool call was interrupted before it finished; any output above is partial. Do not run it again on your own - wait for the user's next message.";
        }
    }
}
