package com.openminis.app.speech.correction;

import android.util.Log;
import androidx.window.core.layout.WindowSizeClass;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.sandbox.HandlerStub;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 42\u00020\u0001:\u000234BO\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00030\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J4\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u001eJ$\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00032\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010!J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u0003H\u0002J<\u0010$\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00030%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\u001a\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010'J2\u0010(\u001a\u00020)2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u00032\u0006\u0010\u001a\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010*J\u000e\u0010+\u001a\u00020)H\u0086@¢\u0006\u0002\u0010,J!\u0010-\u001a\b\u0012\u0004\u0012\u00020 0\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u0003H\u0000¢\u0006\u0002\b.J\u0006\u0010/\u001a\u00020)JH\u00100\u001a \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u0003\u0012\u0004\u0012\u00020\u000b012\u0006\u0010\u0019\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u00102R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00150\u0014j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0015`\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/openminis/app/speech/correction/VoiceCorrectionEngine;", "", "sources", "", "Lcom/openminis/app/speech/correction/CorrectionSignalSource;", "strategy", "Lcom/openminis/app/speech/correction/CorrectionStrategy;", "db", "Lcom/openminis/app/speech/correction/VoiceCorrectionDb;", "segment", "Lkotlin/Function1;", "", "consent", "Lkotlin/Function0;", "", "<init>", "(Ljava/util/List;Lcom/openminis/app/speech/correction/CorrectionStrategy;Lcom/openminis/app/speech/correction/VoiceCorrectionDb;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "cacheLock", "Lkotlinx/coroutines/sync/Mutex;", "cache", "Ljava/util/LinkedHashMap;", "Lcom/openminis/app/speech/correction/VoiceCorrectionEngine$CacheEntry;", "Lkotlin/collections/LinkedHashMap;", "correct", "Lcom/openminis/app/speech/correction/CorrectionSuggestion;", "transcript", "locale", "context", "Lcom/openminis/app/speech/correction/ConversationContext;", "persistEvent", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/speech/correction/ConversationContext;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrieveCandidates", "Lcom/openminis/app/speech/correction/CorrectionCandidate;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fuse", "candidates", "partitionByCache", "Lkotlin/Pair;", "keys", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "storeInCache", "", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearCache", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fuseForTest", "fuseForTest$app_githubDebug", "warmUp", "dryRun", "Lkotlin/Triple;", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/speech/correction/ConversationContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "CacheEntry", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceCorrectionEngine {
    private static final String TAG = "VoiceCorrectionEngine";
    private final LinkedHashMap<String, CacheEntry> cache;
    private final Mutex cacheLock;
    private final Function0<Boolean> consent;
    private final VoiceCorrectionDb db;
    private final Function1<String, List<String>> segment;
    private final List<CorrectionSignalSource> sources;
    private final CorrectionStrategy strategy;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrectionEngine$clearCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrectionEngine", f = "VoiceCorrectionEngine.kt", i = {0, 0}, l = {282}, m = "clearCache", n = {"this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCorrectionEngine.this.clearCache(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrectionEngine$correct$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrectionEngine", f = "VoiceCorrectionEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {HandlerStub.EXIT_UNAVAILABLE, 77}, m = "correct", n = {"this", "transcript", "locale", "context", "text", "persistEvent", "started", "this", "transcript", "text", "persistEvent", "started"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "J$0", "L$0", "L$1", "L$2", "Z$0", "J$0"})
    static final class C17421 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C17421(Continuation<? super C17421> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCorrectionEngine.this.correct(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrectionEngine$dryRun$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrectionEngine", f = "VoiceCorrectionEngine.kt", i = {0, 0, 0, 0}, l = {265}, m = "dryRun", n = {"transcript", "locale", "context", "tokens"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C17431 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C17431(Continuation<? super C17431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCorrectionEngine.this.dryRun(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrectionEngine$partitionByCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrectionEngine", f = "VoiceCorrectionEngine.kt", i = {0, 0, 0, 0}, l = {282}, m = "partitionByCache", n = {"this", "keys", "locale", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C17441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C17441(Continuation<? super C17441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCorrectionEngine.this.partitionByCache(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrectionEngine$retrieveCandidates$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrectionEngine", f = "VoiceCorrectionEngine.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {151, 152, 163}, m = "retrieveCandidates", n = {"this", "locale", "keys", "started", "this", "locale", "keys", "cached", "missing", "started", "this", "keys", "cached", "fetched", "started"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"})
    static final class C17451 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C17451(Continuation<? super C17451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCorrectionEngine.this.retrieveCandidates(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.VoiceCorrectionEngine$storeInCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.VoiceCorrectionEngine", f = "VoiceCorrectionEngine.kt", i = {0, 0, 0, 0, 0}, l = {282}, m = "storeInCache", n = {"this", "keys", "candidates", "locale", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class C17461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C17461(Continuation<? super C17461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VoiceCorrectionEngine.this.storeInCache(null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceCorrectionEngine(List<? extends CorrectionSignalSource> sources, CorrectionStrategy strategy, VoiceCorrectionDb db, Function1<? super String, ? extends List<String>> segment, Function0<Boolean> consent) {
        Intrinsics.checkNotNullParameter(sources, "sources");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(consent, "consent");
        this.sources = sources;
        this.strategy = strategy;
        this.db = db;
        this.segment = segment;
        this.consent = consent;
        this.cacheLock = MutexKt.Mutex$default(false, 1, null);
        this.cache = new LinkedHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VoiceCorrectionEngine.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/speech/correction/VoiceCorrectionEngine$CacheEntry;", "", "candidates", "", "Lcom/openminis/app/speech/correction/CorrectionCandidate;", MainScreenWatch.KEY_AT, "", "<init>", "(Ljava/util/List;J)V", "getCandidates", "()Ljava/util/List;", "getAt", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class CacheEntry {
        private final long at;
        private final List<CorrectionCandidate> candidates;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CacheEntry copy$default(CacheEntry cacheEntry, List list, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                list = cacheEntry.candidates;
            }
            if ((i & 2) != 0) {
                j = cacheEntry.at;
            }
            return cacheEntry.copy(list, j);
        }

        public final List<CorrectionCandidate> component1() {
            return this.candidates;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        public final CacheEntry copy(List<CorrectionCandidate> candidates, long at) {
            Intrinsics.checkNotNullParameter(candidates, "candidates");
            return new CacheEntry(candidates, at);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheEntry)) {
                return false;
            }
            CacheEntry cacheEntry = (CacheEntry) other;
            return Intrinsics.areEqual(this.candidates, cacheEntry.candidates) && this.at == cacheEntry.at;
        }

        public int hashCode() {
            return (this.candidates.hashCode() * 31) + Long.hashCode(this.at);
        }

        public String toString() {
            return "CacheEntry(candidates=" + this.candidates + ", at=" + this.at + ")";
        }

        public CacheEntry(List<CorrectionCandidate> candidates, long at) {
            Intrinsics.checkNotNullParameter(candidates, "candidates");
            this.candidates = candidates;
            this.at = at;
        }

        public final long getAt() {
            return this.at;
        }

        public final List<CorrectionCandidate> getCandidates() {
            return this.candidates;
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x011c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x011d  */
    /* JADX WARN: Code duplicated, block: B:37:0x012d  */
    /* JADX WARN: Code duplicated, block: B:39:0x014f  */
    /* JADX WARN: Code duplicated, block: B:41:0x015b  */
    /* JADX WARN: Code duplicated, block: B:43:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:45:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:54:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:55:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:63:0x0237  */
    /* JADX WARN: Code duplicated, block: B:64:0x023b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0252  */
    /* JADX WARN: Code duplicated, block: B:75:0x0260  */
    /* JADX WARN: Code duplicated, block: B:76:0x0264  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x0272  */
    public final Object correct(String transcript, String str, ConversationContext context, boolean persistEvent, Continuation<? super CorrectionSuggestion> continuation) {
        C17421 c17421;
        String locale;
        Object objRetrieveCandidates;
        VoiceCorrectionEngine voiceCorrectionEngine;
        boolean persistEvent2;
        ConversationContext context2;
        String text;
        long started;
        String text2;
        String transcript2;
        Object objWithContext;
        boolean persistEvent3;
        String text3;
        String text4;
        CorrectionError.AllModelsFailed allModelsFailed;
        Throwable last;
        CorrectionError.AllModelsFailed allModelsFailed2;
        int size;
        List<CorrectionFallback.Attempt> attempts;
        List<CorrectionFallback.Attempt> attempts2;
        CorrectionFallback.Attempt attempt;
        CorrectionOutcome outcome;
        String corrected;
        double ratio;
        String summary;
        VoiceCorrectionDb voiceCorrectionDb;
        String str2;
        boolean z;
        String str3;
        if (continuation instanceof C17421) {
            c17421 = (C17421) continuation;
            if ((c17421.label & Integer.MIN_VALUE) != 0) {
                c17421.label -= Integer.MIN_VALUE;
            } else {
                c17421 = new C17421(continuation);
            }
        } else {
            c17421 = new C17421(continuation);
        }
        C17421 c17422 = c17421;
        Object $result = c17422.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17422.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                locale = str;
                long started2 = System.currentTimeMillis();
                String text5 = StringsKt.trim((CharSequence) transcript).toString();
                if (text5.length() == 0) {
                    return new CorrectionSuggestion(transcript, transcript, false, VoiceRole.NONE, 0, "empty_input", null, null, null, 448, null);
                }
                c17422.L$0 = this;
                c17422.L$1 = transcript;
                c17422.L$2 = locale;
                c17422.L$3 = context;
                c17422.L$4 = text5;
                c17422.Z$0 = persistEvent;
                c17422.J$0 = started2;
                c17422.label = 1;
                objRetrieveCandidates = retrieveCandidates(text5, locale, c17422);
                if (objRetrieveCandidates == coroutine_suspended) {
                    return coroutine_suspended;
                }
                voiceCorrectionEngine = this;
                persistEvent2 = persistEvent;
                context2 = context;
                text = transcript;
                started = started2;
                text2 = text5;
                List candidates = (List) objRetrieveCandidates;
                try {
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    VoiceCorrectionEngine$correct$outcome$1 voiceCorrectionEngine$correct$outcome$1 = new VoiceCorrectionEngine$correct$outcome$1(voiceCorrectionEngine, text2, candidates, context2, locale, null);
                    c17422.L$0 = voiceCorrectionEngine;
                    c17422.L$1 = text;
                    c17422.L$2 = text2;
                    c17422.L$3 = null;
                    c17422.L$4 = null;
                    c17422.Z$0 = persistEvent2;
                    c17422.J$0 = started;
                    c17422.label = 2;
                    objWithContext = BuildersKt.withContext(io2, voiceCorrectionEngine$correct$outcome$1, c17422);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    persistEvent3 = persistEvent2;
                    text3 = text2;
                    text4 = text;
                    outcome = (CorrectionOutcome) objWithContext;
                    corrected = outcome.getCorrectedText();
                    if (Intrinsics.areEqual(corrected, text3)) {
                        return new CorrectionSuggestion(text4, text4, false, outcome.getModelGroupUsed(), outcome.getDurationMs(), null, null, null, null, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                    }
                    ratio = VoiceCorrectionDiff.INSTANCE.charChangeRatio(text3, corrected);
                    if (ratio > 0.5d) {
                        String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Boxing.boxDouble(ratio)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                        Log.i(TAG, "[Correct] rejected diff_too_large ratio=" + str4);
                        return new CorrectionSuggestion(text4, text4, false, outcome.getModelGroupUsed(), outcome.getDurationMs(), "diff_too_large", null, null, null, 448, null);
                    }
                    List<VoiceCorrectionDiff.Pair> list = VoiceCorrectionDiff.INSTANCE.tokenPairs(text3, corrected, voiceCorrectionEngine.segment);
                    summary = CollectionsKt.joinToString$default(list, "，", null, null, 0, null, new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrectionEngine$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCorrectionEngine.correct$lambda$0((VoiceCorrectionDiff.Pair) obj);
                        }
                    }, 30, null);
                    if (persistEvent3 && voiceCorrectionEngine.consent.invoke().booleanValue() && (voiceCorrectionDb = voiceCorrectionEngine.db) != null) {
                        str2 = summary;
                        if (str2.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        voiceCorrectionDb.recordCorrectionEvent(text3, corrected, "suggested", str3);
                    }
                    return new CorrectionSuggestion(text4, corrected, true, outcome.getModelGroupUsed(), (int) (System.currentTimeMillis() - started), null, summary, list, null, 288, null);
                } catch (Throwable th) {
                    t = th;
                    transcript2 = text;
                    if (t instanceof CorrectionError.AllModelsFailed) {
                        allModelsFailed = (CorrectionError.AllModelsFailed) t;
                    } else {
                        allModelsFailed = null;
                    }
                    if (allModelsFailed != null || (attempts2 = allModelsFailed.getAttempts()) == null || (attempt = (CorrectionFallback.Attempt) CollectionsKt.lastOrNull((List) attempts2)) == null || (last = attempt.getError()) == null) {
                        last = t;
                    }
                    String simpleName = last.getClass().getSimpleName();
                    if (t instanceof CorrectionError.AllModelsFailed) {
                        allModelsFailed2 = (CorrectionError.AllModelsFailed) t;
                    } else {
                        allModelsFailed2 = null;
                    }
                    if (allModelsFailed2 != null || (attempts = allModelsFailed2.getAttempts()) == null) {
                        size = 0;
                    } else {
                        size = attempts.size();
                    }
                    Log.w(TAG, "[VoiceCorrection][Correct] FAILED reason=llm_error:" + simpleName + " attempts=" + size + " fallback=original_text durationMs=" + (System.currentTimeMillis() - started), t);
                    return new CorrectionSuggestion(transcript2, transcript2, false, VoiceRole.NONE, (int) (System.currentTimeMillis() - started), "llm_error:" + last.getClass().getSimpleName(), null, null, last.getMessage(), 192, null);
                }
            case 1:
                started = c17422.J$0;
                persistEvent2 = c17422.Z$0;
                text2 = (String) c17422.L$4;
                ConversationContext context3 = (ConversationContext) c17422.L$3;
                locale = (String) c17422.L$2;
                text = (String) c17422.L$1;
                VoiceCorrectionEngine voiceCorrectionEngine2 = (VoiceCorrectionEngine) c17422.L$0;
                ResultKt.throwOnFailure($result);
                objRetrieveCandidates = $result;
                voiceCorrectionEngine = voiceCorrectionEngine2;
                context2 = context3;
                List candidates2 = (List) objRetrieveCandidates;
                CoroutineDispatcher io3 = Dispatchers.getIO();
                VoiceCorrectionEngine$correct$outcome$1 voiceCorrectionEngine$correct$outcome$2 = new VoiceCorrectionEngine$correct$outcome$1(voiceCorrectionEngine, text2, candidates2, context2, locale, null);
                c17422.L$0 = voiceCorrectionEngine;
                c17422.L$1 = text;
                c17422.L$2 = text2;
                c17422.L$3 = null;
                c17422.L$4 = null;
                c17422.Z$0 = persistEvent2;
                c17422.J$0 = started;
                c17422.label = 2;
                objWithContext = BuildersKt.withContext(io3, voiceCorrectionEngine$correct$outcome$2, c17422);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                persistEvent3 = persistEvent2;
                text3 = text2;
                text4 = text;
                outcome = (CorrectionOutcome) objWithContext;
                corrected = outcome.getCorrectedText();
                if (Intrinsics.areEqual(corrected, text3)) {
                    return new CorrectionSuggestion(text4, text4, false, outcome.getModelGroupUsed(), outcome.getDurationMs(), null, null, null, null, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                }
                ratio = VoiceCorrectionDiff.INSTANCE.charChangeRatio(text3, corrected);
                if (ratio > 0.5d) {
                    String str5 = String.format("%.2f", Arrays.copyOf(new Object[]{Boxing.boxDouble(ratio)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    Log.i(TAG, "[Correct] rejected diff_too_large ratio=" + str5);
                    return new CorrectionSuggestion(text4, text4, false, outcome.getModelGroupUsed(), outcome.getDurationMs(), "diff_too_large", null, null, null, 448, null);
                }
                List<VoiceCorrectionDiff.Pair> list2 = VoiceCorrectionDiff.INSTANCE.tokenPairs(text3, corrected, voiceCorrectionEngine.segment);
                summary = CollectionsKt.joinToString$default(list2, "，", null, null, 0, null, new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrectionEngine$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VoiceCorrectionEngine.correct$lambda$0((VoiceCorrectionDiff.Pair) obj);
                    }
                }, 30, null);
                if (persistEvent3) {
                    str2 = summary;
                    if (str2.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    voiceCorrectionDb.recordCorrectionEvent(text3, corrected, "suggested", str3);
                }
                return new CorrectionSuggestion(text4, corrected, true, outcome.getModelGroupUsed(), (int) (System.currentTimeMillis() - started), null, summary, list2, null, 288, null);
            case 2:
                started = c17422.J$0;
                persistEvent3 = c17422.Z$0;
                text3 = (String) c17422.L$2;
                text4 = (String) c17422.L$1;
                voiceCorrectionEngine = (VoiceCorrectionEngine) c17422.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    outcome = (CorrectionOutcome) objWithContext;
                    corrected = outcome.getCorrectedText();
                    if (Intrinsics.areEqual(corrected, text3)) {
                        return new CorrectionSuggestion(text4, text4, false, outcome.getModelGroupUsed(), outcome.getDurationMs(), null, null, null, null, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND, null);
                    }
                    ratio = VoiceCorrectionDiff.INSTANCE.charChangeRatio(text3, corrected);
                    if (ratio > 0.5d) {
                        String str6 = String.format("%.2f", Arrays.copyOf(new Object[]{Boxing.boxDouble(ratio)}, 1));
                        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                        Log.i(TAG, "[Correct] rejected diff_too_large ratio=" + str6);
                        return new CorrectionSuggestion(text4, text4, false, outcome.getModelGroupUsed(), outcome.getDurationMs(), "diff_too_large", null, null, null, 448, null);
                    }
                    List<VoiceCorrectionDiff.Pair> list3 = VoiceCorrectionDiff.INSTANCE.tokenPairs(text3, corrected, voiceCorrectionEngine.segment);
                    summary = CollectionsKt.joinToString$default(list3, "，", null, null, 0, null, new Function1() { // from class: com.openminis.app.speech.correction.VoiceCorrectionEngine$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceCorrectionEngine.correct$lambda$0((VoiceCorrectionDiff.Pair) obj);
                        }
                    }, 30, null);
                    if (persistEvent3) {
                        str2 = summary;
                        if (str2.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        voiceCorrectionDb.recordCorrectionEvent(text3, corrected, "suggested", str3);
                    }
                    return new CorrectionSuggestion(text4, corrected, true, outcome.getModelGroupUsed(), (int) (System.currentTimeMillis() - started), null, summary, list3, null, 288, null);
                } catch (Throwable th2) {
                    t = th2;
                    transcript2 = text4;
                    if (t instanceof CorrectionError.AllModelsFailed) {
                        allModelsFailed = (CorrectionError.AllModelsFailed) t;
                    } else {
                        allModelsFailed = null;
                    }
                    if (allModelsFailed != null) {
                        last = t;
                    } else {
                        last = t;
                    }
                    String simpleName2 = last.getClass().getSimpleName();
                    if (t instanceof CorrectionError.AllModelsFailed) {
                        allModelsFailed2 = (CorrectionError.AllModelsFailed) t;
                    } else {
                        allModelsFailed2 = null;
                    }
                    if (allModelsFailed2 != null) {
                        size = 0;
                    } else {
                        size = 0;
                    }
                    Log.w(TAG, "[VoiceCorrection][Correct] FAILED reason=llm_error:" + simpleName2 + " attempts=" + size + " fallback=original_text durationMs=" + (System.currentTimeMillis() - started), t);
                    return new CorrectionSuggestion(transcript2, transcript2, false, VoiceRole.NONE, (int) (System.currentTimeMillis() - started), "llm_error:" + last.getClass().getSimpleName(), null, null, last.getMessage(), 192, null);
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence correct$lambda$0(VoiceCorrectionDiff.Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFrom() + "→" + it.getTo();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x019e  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:74:0x0209  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object retrieveCandidates(String transcript, String locale, Continuation<? super List<CorrectionCandidate>> continuation) {
        C17451 c17451;
        Object objM13175constructorimpl;
        Collection destination$iv$iv;
        Iterator it;
        Object objPartitionByCache;
        List<String> list;
        VoiceCorrectionEngine voiceCorrectionEngine;
        String locale2;
        long started;
        List fetched;
        List<String> list2;
        Object objCoroutineScope;
        List missing;
        List<String> list3;
        List<CorrectionCandidate> listEmptyList;
        long started2;
        List<String> list4;
        VoiceCorrectionEngine voiceCorrectionEngine2;
        List fetched2;
        List<CorrectionCandidate> list5;
        long elapsed;
        if (continuation instanceof C17451) {
            c17451 = (C17451) continuation;
            if ((c17451.label & Integer.MIN_VALUE) != 0) {
                c17451.label -= Integer.MIN_VALUE;
            } else {
                c17451 = new C17451(continuation);
            }
        } else {
            c17451 = new C17451(continuation);
        }
        C17451 c17452 = c17451;
        Object $result = c17452.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17452.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                PhoneticNormalizer normalizer = PhoneticNormalizerRegistry.INSTANCE.normalizer(locale);
                if (normalizer == null) {
                    return CollectionsKt.emptyList();
                }
                long started3 = System.currentTimeMillis();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    VoiceCorrectionEngine $this$retrieveCandidates_u24lambda_u242 = this;
                    objM13175constructorimpl = Result.m13175constructorimpl($this$retrieveCandidates_u24lambda_u242.segment.invoke(transcript));
                    while (true) {
                        if (!it.hasNext()) {
                            Iterable $this$map$iv = (List) destination$iv$iv;
                            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                String it2 = (String) item$iv$iv;
                                destination$iv$iv2.add(normalizer.normalize(it2));
                            }
                            Iterable $this$filterTo$iv$iv = (List) destination$iv$iv2;
                            Collection destination$iv$iv3 = new ArrayList();
                            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                String it3 = (String) element$iv$iv;
                                if (it3.length() > 0) {
                                    destination$iv$iv3.add(element$iv$iv);
                                }
                            }
                            List<String> listDistinct = CollectionsKt.distinct((List) destination$iv$iv3);
                            if (listDistinct.isEmpty()) {
                                return CollectionsKt.emptyList();
                            }
                            c17452.L$0 = this;
                            c17452.L$1 = locale;
                            c17452.L$2 = listDistinct;
                            c17452.J$0 = started3;
                            c17452.label = 1;
                            objPartitionByCache = partitionByCache(listDistinct, locale, c17452);
                            if (objPartitionByCache == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            list = listDistinct;
                            voiceCorrectionEngine = this;
                            locale2 = locale;
                            started = started3;
                            Pair pair = (Pair) objPartitionByCache;
                            fetched = (List) pair.component1();
                            list2 = (List) pair.component2();
                            if (list2.isEmpty()) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                VoiceCorrectionEngine$retrieveCandidates$fetched$1 voiceCorrectionEngine$retrieveCandidates$fetched$1 = new VoiceCorrectionEngine$retrieveCandidates$fetched$1(voiceCorrectionEngine, list2, locale2, null);
                                c17452.L$0 = voiceCorrectionEngine;
                                c17452.L$1 = locale2;
                                c17452.L$2 = list;
                                c17452.L$3 = fetched;
                                c17452.L$4 = list2;
                                c17452.J$0 = started;
                                c17452.label = 2;
                                objCoroutineScope = CoroutineScopeKt.coroutineScope(voiceCorrectionEngine$retrieveCandidates$fetched$1, c17452);
                                if (objCoroutineScope == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                missing = fetched;
                                list3 = list2;
                                listEmptyList = (List) objCoroutineScope;
                                List list6 = missing;
                                list2 = list3;
                                fetched = list6;
                            }
                            if (!list2.isEmpty()) {
                                c17452.L$0 = voiceCorrectionEngine;
                                c17452.L$1 = list;
                                c17452.L$2 = fetched;
                                c17452.L$3 = listEmptyList;
                                c17452.L$4 = null;
                                c17452.J$0 = started;
                                c17452.label = 3;
                                if (voiceCorrectionEngine.storeInCache(list2, listEmptyList, locale2, c17452) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                started2 = started;
                                list4 = list;
                                voiceCorrectionEngine2 = voiceCorrectionEngine;
                                List<CorrectionCandidate> list7 = listEmptyList;
                                fetched2 = fetched;
                                list5 = list7;
                                list = list4;
                                voiceCorrectionEngine = voiceCorrectionEngine2;
                                started = started2;
                                List list8 = fetched2;
                                listEmptyList = list5;
                                fetched = list8;
                            }
                            elapsed = System.currentTimeMillis() - started;
                            if (elapsed > 80) {
                                Log.i(TAG, "[Retrieve] OVER BUDGET " + elapsed + "ms keys=" + list.size());
                            }
                            return voiceCorrectionEngine.fuse(CollectionsKt.plus((Collection) fetched, (Iterable) listEmptyList));
                        }
                        Object element$iv$iv2 = it.next();
                        String it4 = (String) element$iv$iv2;
                        if (it4.length() >= 2) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                    }
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                    objM13175constructorimpl = CollectionsKt.emptyList();
                }
                Iterable $this$filterTo$iv$iv2 = (Iterable) objM13175constructorimpl;
                destination$iv$iv = new ArrayList();
                it = $this$filterTo$iv$iv2.iterator();
                break;
            case 1:
                started = c17452.J$0;
                List<String> list9 = (List) c17452.L$2;
                String locale3 = (String) c17452.L$1;
                VoiceCorrectionEngine voiceCorrectionEngine3 = (VoiceCorrectionEngine) c17452.L$0;
                ResultKt.throwOnFailure($result);
                objPartitionByCache = $result;
                voiceCorrectionEngine = voiceCorrectionEngine3;
                locale2 = locale3;
                list = list9;
                Pair pair2 = (Pair) objPartitionByCache;
                fetched = (List) pair2.component1();
                list2 = (List) pair2.component2();
                if (list2.isEmpty()) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    VoiceCorrectionEngine$retrieveCandidates$fetched$1 voiceCorrectionEngine$retrieveCandidates$fetched$2 = new VoiceCorrectionEngine$retrieveCandidates$fetched$1(voiceCorrectionEngine, list2, locale2, null);
                    c17452.L$0 = voiceCorrectionEngine;
                    c17452.L$1 = locale2;
                    c17452.L$2 = list;
                    c17452.L$3 = fetched;
                    c17452.L$4 = list2;
                    c17452.J$0 = started;
                    c17452.label = 2;
                    objCoroutineScope = CoroutineScopeKt.coroutineScope(voiceCorrectionEngine$retrieveCandidates$fetched$2, c17452);
                    if (objCoroutineScope == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    missing = fetched;
                    list3 = list2;
                    listEmptyList = (List) objCoroutineScope;
                    List list10 = missing;
                    list2 = list3;
                    fetched = list10;
                }
                if (!list2.isEmpty()) {
                    c17452.L$0 = voiceCorrectionEngine;
                    c17452.L$1 = list;
                    c17452.L$2 = fetched;
                    c17452.L$3 = listEmptyList;
                    c17452.L$4 = null;
                    c17452.J$0 = started;
                    c17452.label = 3;
                    if (voiceCorrectionEngine.storeInCache(list2, listEmptyList, locale2, c17452) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    started2 = started;
                    list4 = list;
                    voiceCorrectionEngine2 = voiceCorrectionEngine;
                    List<CorrectionCandidate> list11 = listEmptyList;
                    fetched2 = fetched;
                    list5 = list11;
                    list = list4;
                    voiceCorrectionEngine = voiceCorrectionEngine2;
                    started = started2;
                    List list12 = fetched2;
                    listEmptyList = list5;
                    fetched = list12;
                }
                elapsed = System.currentTimeMillis() - started;
                if (elapsed > 80) {
                    Log.i(TAG, "[Retrieve] OVER BUDGET " + elapsed + "ms keys=" + list.size());
                }
                return voiceCorrectionEngine.fuse(CollectionsKt.plus((Collection) fetched, (Iterable) listEmptyList));
            case 2:
                started = c17452.J$0;
                list3 = (List) c17452.L$4;
                missing = (List) c17452.L$3;
                list = (List) c17452.L$2;
                locale2 = (String) c17452.L$1;
                voiceCorrectionEngine = (VoiceCorrectionEngine) c17452.L$0;
                ResultKt.throwOnFailure($result);
                objCoroutineScope = $result;
                listEmptyList = (List) objCoroutineScope;
                List list13 = missing;
                list2 = list3;
                fetched = list13;
                if (!list2.isEmpty()) {
                    c17452.L$0 = voiceCorrectionEngine;
                    c17452.L$1 = list;
                    c17452.L$2 = fetched;
                    c17452.L$3 = listEmptyList;
                    c17452.L$4 = null;
                    c17452.J$0 = started;
                    c17452.label = 3;
                    if (voiceCorrectionEngine.storeInCache(list2, listEmptyList, locale2, c17452) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    started2 = started;
                    list4 = list;
                    voiceCorrectionEngine2 = voiceCorrectionEngine;
                    List<CorrectionCandidate> list14 = listEmptyList;
                    fetched2 = fetched;
                    list5 = list14;
                    list = list4;
                    voiceCorrectionEngine = voiceCorrectionEngine2;
                    started = started2;
                    List list15 = fetched2;
                    listEmptyList = list5;
                    fetched = list15;
                }
                elapsed = System.currentTimeMillis() - started;
                if (elapsed > 80) {
                    Log.i(TAG, "[Retrieve] OVER BUDGET " + elapsed + "ms keys=" + list.size());
                }
                return voiceCorrectionEngine.fuse(CollectionsKt.plus((Collection) fetched, (Iterable) listEmptyList));
            case 3:
                started2 = c17452.J$0;
                list5 = (List) c17452.L$3;
                fetched2 = (List) c17452.L$2;
                list4 = (List) c17452.L$1;
                voiceCorrectionEngine2 = (VoiceCorrectionEngine) c17452.L$0;
                ResultKt.throwOnFailure($result);
                list = list4;
                voiceCorrectionEngine = voiceCorrectionEngine2;
                started = started2;
                List list16 = fetched2;
                listEmptyList = list5;
                fetched = list16;
                elapsed = System.currentTimeMillis() - started;
                if (elapsed > 80) {
                    Log.i(TAG, "[Retrieve] OVER BUDGET " + elapsed + "ms keys=" + list.size());
                }
                return voiceCorrectionEngine.fuse(CollectionsKt.plus((Collection) fetched, (Iterable) listEmptyList));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final List<CorrectionCandidate> fuse(List<CorrectionCandidate> candidates) {
        Iterable $this$associate$iv = this.sources;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        final Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            CorrectionSignalSource it = (CorrectionSignalSource) element$iv$iv;
            Pair pair = TuplesKt.to(it.getSourceIdentifier(), Double.valueOf(it.getDefaultWeight()));
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        HashMap best = new HashMap();
        for (CorrectionCandidate c : candidates) {
            String k = c.getPhoneticKey() + "|" + c.getTerm();
            CorrectionCandidate existing = (CorrectionCandidate) best.get(k);
            if (existing == null || fuse$score(destination$iv$iv, existing) < fuse$score(destination$iv$iv, c)) {
                best.put(k, c);
            }
        }
        Iterable iterableValues = best.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$sortedByDescending$iv = iterableValues;
        return CollectionsKt.take(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.speech.correction.VoiceCorrectionEngine$fuse$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                CorrectionCandidate it2 = (CorrectionCandidate) t2;
                Map map = destination$iv$iv;
                Intrinsics.checkNotNull(it2);
                Double dValueOf = Double.valueOf(VoiceCorrectionEngine.fuse$score(map, it2));
                CorrectionCandidate it3 = (CorrectionCandidate) t;
                Map map2 = destination$iv$iv;
                Intrinsics.checkNotNull(it3);
                return ComparisonsKt.compareValues(dValueOf, Double.valueOf(VoiceCorrectionEngine.fuse$score(map2, it3)));
            }
        }), 20);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double fuse$score(Map<String, Double> map, CorrectionCandidate c) {
        Double d = map.get(c.getSourceIdentifier());
        return (d != null ? d.doubleValue() : 0.5d) * c.getConfidence();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object partitionByCache(List<String> list, String str, Continuation<? super Pair<? extends List<CorrectionCandidate>, ? extends List<String>>> continuation) {
        C17441 c17441;
        VoiceCorrectionEngine voiceCorrectionEngine;
        String locale;
        List<String> list2;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        if (continuation instanceof C17441) {
            c17441 = (C17441) continuation;
            if ((c17441.label & Integer.MIN_VALUE) != 0) {
                c17441.label -= Integer.MIN_VALUE;
            } else {
                c17441 = new C17441(continuation);
            }
        } else {
            c17441 = new C17441(continuation);
        }
        C17441 c17442 = c17441;
        Object $result = c17442.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17442.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                voiceCorrectionEngine = this;
                locale = str;
                list2 = list;
                $this$withLock_u24default$iv = voiceCorrectionEngine.cacheLock;
                owner$iv = null;
                c17442.L$0 = voiceCorrectionEngine;
                c17442.L$1 = list2;
                c17442.L$2 = locale;
                c17442.L$3 = $this$withLock_u24default$iv;
                c17442.label = 1;
                if ($this$withLock_u24default$iv.lock(null, c17442) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c17442.L$3;
                locale = (String) c17442.L$2;
                list2 = (List) c17442.L$1;
                voiceCorrectionEngine = (VoiceCorrectionEngine) c17442.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i = 0;
        try {
            long now = System.currentTimeMillis();
            List hits = new ArrayList();
            List missing = new ArrayList();
            for (String key : list2) {
                int i2 = i;
                CacheEntry entry = voiceCorrectionEngine.cache.get(locale + "|" + key);
                if (entry != null && now - entry.getAt() < 300000) {
                    hits.addAll(entry.getCandidates());
                } else {
                    missing.add(key);
                }
                i = i2;
            }
            Pair pair = TuplesKt.to(hits, missing);
            $this$withLock_u24default$iv.unlock(owner$iv);
            return pair;
        } catch (Throwable th) {
            $this$withLock_u24default$iv.unlock(owner$iv);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object storeInCache(List<String> list, List<CorrectionCandidate> list2, String str, Continuation<? super Unit> continuation) {
        C17461 c17461;
        VoiceCorrectionEngine voiceCorrectionEngine;
        List candidates;
        List<String> list3;
        String locale;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
        if (continuation instanceof C17461) {
            c17461 = (C17461) continuation;
            if ((c17461.label & Integer.MIN_VALUE) != 0) {
                c17461.label -= Integer.MIN_VALUE;
            } else {
                c17461 = new C17461(continuation);
            }
        } else {
            c17461 = new C17461(continuation);
        }
        C17461 c17462 = c17461;
        Object $result = c17462.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17462.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                voiceCorrectionEngine = this;
                candidates = list2;
                list3 = list;
                locale = str;
                $this$withLock_u24default$iv = voiceCorrectionEngine.cacheLock;
                owner$iv = null;
                c17462.L$0 = voiceCorrectionEngine;
                c17462.L$1 = list3;
                c17462.L$2 = candidates;
                c17462.L$3 = locale;
                c17462.L$4 = $this$withLock_u24default$iv;
                c17462.label = 1;
                if ($this$withLock_u24default$iv.lock(null, c17462) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c17462.L$4;
                locale = (String) c17462.L$3;
                candidates = (List) c17462.L$2;
                list3 = (List) c17462.L$1;
                voiceCorrectionEngine = (VoiceCorrectionEngine) c17462.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i = 0;
        try {
            List $this$groupByTo$iv$iv = candidates;
            Map destination$iv$iv = new LinkedHashMap();
            for (Object element$iv$iv : $this$groupByTo$iv$iv) {
                CorrectionCandidate it = (CorrectionCandidate) element$iv$iv;
                String phoneticKey = it.getPhoneticKey();
                int i2 = i;
                Object value$iv$iv$iv = destination$iv$iv.get(phoneticKey);
                if (value$iv$iv$iv == null) {
                    ArrayList arrayList = new ArrayList();
                    destination$iv$iv.put(phoneticKey, arrayList);
                    value$iv$iv$iv = arrayList;
                }
                List list$iv$iv = (List) value$iv$iv$iv;
                list$iv$iv.add(element$iv$iv);
                i = i2;
            }
            long now = System.currentTimeMillis();
            for (String key : list3) {
                LinkedHashMap<String, CacheEntry> linkedHashMap = voiceCorrectionEngine.cache;
                String str2 = locale + "|" + key;
                List listEmptyList = (List) destination$iv$iv.get(key);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                linkedHashMap.put(str2, new CacheEntry(listEmptyList, now));
            }
            if (voiceCorrectionEngine.cache.size() > 200) {
                int excess = voiceCorrectionEngine.cache.size() - 200;
                Iterable iterableEntrySet = voiceCorrectionEngine.cache.entrySet();
                Intrinsics.checkNotNullExpressionValue(iterableEntrySet, "<get-entries>(...)");
                Iterable $this$sortedBy$iv = iterableEntrySet;
                Iterable $this$forEach$iv = CollectionsKt.take(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.speech.correction.VoiceCorrectionEngine$storeInCache$lambda$13$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        Map.Entry it2 = (Map.Entry) t;
                        Map.Entry it3 = (Map.Entry) t2;
                        return ComparisonsKt.compareValues(Long.valueOf(((VoiceCorrectionEngine.CacheEntry) it2.getValue()).getAt()), Long.valueOf(((VoiceCorrectionEngine.CacheEntry) it3.getValue()).getAt()));
                    }
                }), excess);
                for (Object element$iv : $this$forEach$iv) {
                    Map.Entry it2 = (Map.Entry) element$iv;
                    voiceCorrectionEngine.cache.remove(it2.getKey());
                }
            }
            Unit unit = Unit.INSTANCE;
            $this$withLock_u24default$iv.unlock(owner$iv);
            return unit;
        } catch (Throwable th) {
            $this$withLock_u24default$iv.unlock(owner$iv);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object clearCache(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        VoiceCorrectionEngine voiceCorrectionEngine;
        Mutex $this$withLock_u24default$iv;
        Object owner$iv;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                voiceCorrectionEngine = this;
                $this$withLock_u24default$iv = voiceCorrectionEngine.cacheLock;
                owner$iv = null;
                anonymousClass1.L$0 = voiceCorrectionEngine;
                anonymousClass1.L$1 = $this$withLock_u24default$iv;
                anonymousClass1.label = 1;
                if ($this$withLock_u24default$iv.lock(null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) anonymousClass1.L$1;
                voiceCorrectionEngine = (VoiceCorrectionEngine) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            voiceCorrectionEngine.cache.clear();
            return Unit.INSTANCE;
        } finally {
            $this$withLock_u24default$iv.unlock(owner$iv);
        }
    }

    public final List<CorrectionCandidate> fuseForTest$app_githubDebug(List<CorrectionCandidate> candidates) {
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        return fuse(candidates);
    }

    public final void warmUp() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            VoiceCorrectionEngine $this$warmUp_u24lambda_u2415 = this;
            $this$warmUp_u24lambda_u2415.segment.invoke("预热分词词典");
            objM13175constructorimpl = Result.m13175constructorimpl(PinyinNormalizer.INSTANCE.normalize("预热"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.w(TAG, "warmUp failed", it);
        }
    }

    public static /* synthetic */ Object dryRun$default(VoiceCorrectionEngine voiceCorrectionEngine, String str, String str2, ConversationContext conversationContext, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "zh";
        }
        if ((i & 4) != 0) {
            conversationContext = ConversationContext.INSTANCE.getEMPTY();
        }
        return voiceCorrectionEngine.dryRun(str, str2, conversationContext, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object dryRun(String transcript, String locale, ConversationContext context, Continuation<? super Triple<? extends List<String>, ? extends List<CorrectionCandidate>, String>> continuation) {
        C17431 c17431;
        Object objM13175constructorimpl;
        Object objRetrieveCandidates;
        String transcript2;
        List tokens;
        String locale2;
        ConversationContext context2;
        if (continuation instanceof C17431) {
            c17431 = (C17431) continuation;
            if ((c17431.label & Integer.MIN_VALUE) != 0) {
                c17431.label -= Integer.MIN_VALUE;
            } else {
                c17431 = new C17431(continuation);
            }
        } else {
            c17431 = new C17431(continuation);
        }
        Object $result = c17431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c17431.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    VoiceCorrectionEngine $this$dryRun_u24lambda_u2417 = this;
                    objM13175constructorimpl = Result.m13175constructorimpl($this$dryRun_u24lambda_u2417.segment.invoke(transcript));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                    objM13175constructorimpl = CollectionsKt.emptyList();
                }
                List tokens2 = (List) objM13175constructorimpl;
                c17431.L$0 = transcript;
                c17431.L$1 = locale;
                c17431.L$2 = context;
                c17431.L$3 = tokens2;
                c17431.label = 1;
                objRetrieveCandidates = retrieveCandidates(transcript, locale, c17431);
                if (objRetrieveCandidates == coroutine_suspended) {
                    return coroutine_suspended;
                }
                transcript2 = transcript;
                tokens = tokens2;
                locale2 = locale;
                context2 = context;
                break;
                break;
            case 1:
                tokens = (List) c17431.L$3;
                context2 = (ConversationContext) c17431.L$2;
                locale2 = (String) c17431.L$1;
                transcript2 = (String) c17431.L$0;
                ResultKt.throwOnFailure($result);
                objRetrieveCandidates = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List<CorrectionCandidate> list = (List) objRetrieveCandidates;
        String prompt = LlmCorrectionStrategy.INSTANCE.buildPrompt(transcript2, list, context2, CorrectionLanguageProfile.INSTANCE.resolve(locale2, transcript2));
        return new Triple(tokens, list, prompt);
    }
}
