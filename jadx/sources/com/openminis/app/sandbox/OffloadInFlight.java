package com.openminis.app.sandbox;

import com.mibot.cap.phone.shell.ShellService;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.diagnostics.ThreadNames;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OffloadInFlight.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\fJ\u0006\u0010\u0018\u001a\u00020\u0015J\u0006\u0010\u0019\u001a\u00020\fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/sandbox/OffloadInFlight;", "", "clock", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "admitted", "Ljava/util/concurrent/atomic/AtomicInteger;", "running", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/Pair;", "", "count", "", "getCount", "()I", "tryAdmit", "", "max", "release", "", "begin", DshToolRegistry.COMMAND_TOOL, "end", ShellService.KEY_COPY_SUMMARY, "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffloadInFlight {
    private final AtomicInteger admitted;
    private final Function0<Long> clock;
    private final ConcurrentHashMap<Long, Pair<String, Long>> running;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String WORKER_THREAD_NAME = ThreadNames.INSTANCE.of("offload-wk");

    /* JADX WARN: Multi-variable type inference failed */
    public OffloadInFlight() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: com.openminis.app.sandbox.OffloadInFlight$1, reason: invalid class name */
    /* JADX INFO: compiled from: OffloadInFlight.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    public OffloadInFlight(Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.clock = clock;
        this.admitted = new AtomicInteger(0);
        this.running = new ConcurrentHashMap<>();
    }

    public /* synthetic */ OffloadInFlight(AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? AnonymousClass1.INSTANCE : anonymousClass1);
    }

    public final int getCount() {
        return this.admitted.get();
    }

    public final boolean tryAdmit(int max) {
        int n;
        do {
            n = this.admitted.get();
            if (n >= max) {
                return false;
            }
        } while (!this.admitted.compareAndSet(n, n + 1));
        return true;
    }

    public final void release() {
        this.admitted.decrementAndGet();
    }

    public final void begin(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        this.running.put(Long.valueOf(Thread.currentThread().getId()), TuplesKt.to(command, this.clock.invoke()));
    }

    public final void end() {
        this.running.remove(Long.valueOf(Thread.currentThread().getId()));
    }

    public final String summary() {
        Object answer$iv$iv$iv;
        final long now = this.clock.invoke().longValue();
        Iterable iterableValues = this.running.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$groupBy$iv = iterableValues;
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$groupBy$iv) {
            Pair it = (Pair) element$iv$iv;
            String str = (String) it.getFirst();
            Object value$iv$iv$iv = destination$iv$iv.get(str);
            if (value$iv$iv$iv == null) {
                answer$iv$iv$iv = new ArrayList();
                destination$iv$iv.put(str, answer$iv$iv$iv);
            } else {
                answer$iv$iv$iv = value$iv$iv$iv;
            }
            List list$iv$iv = (List) answer$iv$iv$iv;
            Pair it2 = (Pair) element$iv$iv;
            list$iv$iv.add(Long.valueOf(((Number) it2.getSecond()).longValue()));
        }
        if (destination$iv$iv.isEmpty()) {
            return VoiceRole.NONE;
        }
        Set setEntrySet = destination$iv$iv.entrySet();
        final Comparator comparator = new Comparator() { // from class: com.openminis.app.sandbox.OffloadInFlight$summary$$inlined$compareByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Map.Entry it3 = (Map.Entry) t2;
                Integer numValueOf = Integer.valueOf(((List) it3.getValue()).size());
                Map.Entry it4 = (Map.Entry) t;
                return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(((List) it4.getValue()).size()));
            }
        };
        return CollectionsKt.joinToString$default(CollectionsKt.sortedWith(setEntrySet, new Comparator() { // from class: com.openminis.app.sandbox.OffloadInFlight$summary$$inlined$thenBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int previousCompare = comparator.compare(t, t2);
                if (previousCompare != 0) {
                    return previousCompare;
                }
                Map.Entry it3 = (Map.Entry) t;
                Comparable comparable = (Comparable) it3.getKey();
                Map.Entry it4 = (Map.Entry) t2;
                return ComparisonsKt.compareValues(comparable, (Comparable) it4.getKey());
            }
        }), ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.sandbox.OffloadInFlight$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OffloadInFlight.summary$lambda$4(now, (Map.Entry) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence summary$lambda$4(long $now, Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        String cmd = (String) entry.getKey();
        List starts = (List) entry.getValue();
        return cmd + ":" + starts.size() + "(oldest " + (($now - ((Number) CollectionsKt.minOrThrow((Iterable<Double>) starts)).longValue()) / ((long) 1000)) + "s)";
    }

    /* JADX INFO: compiled from: OffloadInFlight.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/openminis/app/sandbox/OffloadInFlight$Companion;", "", "<init>", "()V", "WORKER_THREAD_NAME", "", "getWORKER_THREAD_NAME", "()Ljava/lang/String;", "workerThreadName", DshToolRegistry.COMMAND_TOOL, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getWORKER_THREAD_NAME() {
            return OffloadInFlight.WORKER_THREAD_NAME;
        }

        public final String workerThreadName(String command) {
            Intrinsics.checkNotNullParameter(command, "command");
            return StringsKt.take(ThreadNames.INSTANCE.of("o-" + StringsKt.replace$default(StringsKt.removePrefix(StringsKt.removePrefix(command, (CharSequence) "android-"), (CharSequence) "minis-"), '.', '_', false, 4, (Object) null)), 15);
        }
    }
}
