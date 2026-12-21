package com.openminis.app.speech.correction;

import android.content.Context;
import android.util.Log;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.MessageEntity;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: TypedVocabularyBuilder.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012$\u0010\b\u001a \u0012\u0004\u0012\u00020\n\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f0\u000b0\t\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\t\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0000¢\u0006\u0002\b\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R,\u0010\b\u001a \u0012\u0004\u0012\u00020\n\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f0\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/speech/correction/TypedVocabularyBuilder;", "", "context", "Landroid/content/Context;", "db", "Lcom/openminis/app/speech/correction/VoiceCorrectionDb;", "dao", "Lcom/openminis/app/data/db/ChatDao;", "posTag", "Lkotlin/Function1;", "", "", "Lkotlin/Pair;", "segment", "rank", "", "<init>", "(Landroid/content/Context;Lcom/openminis/app/speech/correction/VoiceCorrectionDb;Lcom/openminis/app/data/db/ChatDao;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "buildLock", "Lkotlinx/coroutines/sync/Mutex;", "buildIfNeeded", "", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "build", "extractText", "partsJson", "extractText$app_githubDebug", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TypedVocabularyBuilder {
    private static final String KEY_CURSOR = "vocab_last_built_at";
    private static final String KEY_LAST_BUILD_TIME = "vocab_last_build_time";
    private static final int MAX_MESSAGES_PER_BUILD = 500;
    private static final double MIN_INTERVAL_SECONDS = 3600.0d;
    private static final String TAG = "TypedVocabulary";
    private final Mutex buildLock;
    private final Context context;
    private final ChatDao dao;
    private final VoiceCorrectionDb db;
    private final Function1<String, List<Pair<String, String>>> posTag;
    private final Function1<String, Integer> rank;
    private final Function1<String, List<String>> segment;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.TypedVocabularyBuilder$build$1, reason: invalid class name */
    /* JADX INFO: compiled from: TypedVocabularyBuilder.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.TypedVocabularyBuilder", f = "TypedVocabularyBuilder.kt", i = {0}, l = {59}, m = "build", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TypedVocabularyBuilder.this.build(false, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TypedVocabularyBuilder(Context context, VoiceCorrectionDb db, ChatDao dao, Function1<? super String, ? extends List<Pair<String, String>>> posTag, Function1<? super String, ? extends List<String>> segment, Function1<? super String, Integer> rank) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(posTag, "posTag");
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(rank, "rank");
        this.context = context;
        this.db = db;
        this.dao = dao;
        this.posTag = posTag;
        this.segment = segment;
        this.rank = rank;
        this.buildLock = MutexKt.Mutex$default(false, 1, null);
    }

    public static /* synthetic */ Object buildIfNeeded$default(TypedVocabularyBuilder typedVocabularyBuilder, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return typedVocabularyBuilder.buildIfNeeded(z, continuation);
    }

    public final Object buildIfNeeded(boolean force, Continuation<? super Unit> continuation) throws Throwable {
        Double doubleOrNull;
        VoiceCorrectionDb database = this.db;
        if (database == null) {
            return Unit.INSTANCE;
        }
        if (!force) {
            String strMetaValue = database.metaValue(KEY_LAST_BUILD_TIME);
            double last = (strMetaValue == null || (doubleOrNull = StringsKt.toDoubleOrNull(strMetaValue)) == null) ? 0.0d : doubleOrNull.doubleValue();
            double nowSec = System.currentTimeMillis() / 1000.0d;
            if (nowSec - last < MIN_INTERVAL_SECONDS) {
                return Unit.INSTANCE;
            }
        }
        Object objBuild = build(force, continuation);
        return objBuild == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objBuild : Unit.INSTANCE;
    }

    public static /* synthetic */ Object build$default(TypedVocabularyBuilder typedVocabularyBuilder, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return typedVocabularyBuilder.build(z, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object build(boolean force, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        VoiceCorrectionDb database;
        TypedVocabularyBuilder typedVocabularyBuilder;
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
                if (VoiceCorrectionConsent.INSTANCE.isEnabled(this.context) && (database = this.db) != null && Mutex.DefaultImpls.tryLock$default(this.buildLock, null, 1, null)) {
                    try {
                        CoroutineDispatcher io2 = Dispatchers.getIO();
                        boolean force2 = force;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(force2, database, this, null);
                        anonymousClass1.L$0 = this;
                        anonymousClass1.label = 1;
                        if (BuildersKt.withContext(io2, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        typedVocabularyBuilder = this;
                        Mutex.DefaultImpls.unlock$default(typedVocabularyBuilder.buildLock, null, 1, null);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        typedVocabularyBuilder = this;
                        Mutex.DefaultImpls.unlock$default(typedVocabularyBuilder.buildLock, null, 1, null);
                        throw th;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                typedVocabularyBuilder = (TypedVocabularyBuilder) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    Mutex.DefaultImpls.unlock$default(typedVocabularyBuilder.buildLock, null, 1, null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    Mutex.DefaultImpls.unlock$default(typedVocabularyBuilder.buildLock, null, 1, null);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.speech.correction.TypedVocabularyBuilder$build$2, reason: invalid class name */
    /* JADX INFO: compiled from: TypedVocabularyBuilder.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.speech.correction.TypedVocabularyBuilder$build$2", f = "TypedVocabularyBuilder.kt", i = {0, 0}, l = {65}, m = "invokeSuspend", n = {"started", "cursorMs"}, s = {"J$0", "J$1"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VoiceCorrectionDb $database;
        final /* synthetic */ boolean $force;
        long J$0;
        long J$1;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ TypedVocabularyBuilder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, VoiceCorrectionDb voiceCorrectionDb, TypedVocabularyBuilder typedVocabularyBuilder, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$force = z;
            this.$database = voiceCorrectionDb;
            this.this$0 = typedVocabularyBuilder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$force, this.$database, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0088  */
        /* JADX WARN: Code duplicated, block: B:35:0x0091  */
        /* JADX WARN: Code duplicated, block: B:37:0x0094  */
        /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:49:0x0139  */
        /* JADX WARN: Code duplicated, block: B:50:0x013b  */
        /* JADX WARN: Code duplicated, block: B:56:0x017d  */
        /* JADX WARN: Code duplicated, block: B:63:0x0211  */
        /* JADX WARN: Code duplicated, block: B:72:0x019d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:73:0x0191 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:74:0x00cb A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x0143 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x0177 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x013e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x012a A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            long started;
            long cursorMs;
            long cursorMs2;
            Object $result2;
            String strMetaValue;
            Long longOrNull;
            Object objM13175constructorimpl;
            Throwable thM13178exceptionOrNullimpl;
            List<MessageEntity> messages;
            int candidates;
            int accepted;
            int rejected;
            String text;
            String day;
            Iterator<Triple<String, Integer, String>> it;
            String term;
            int iIntValue;
            String tag;
            VocabularyFilter.Decision d;
            String key;
            boolean z;
            Iterator<Triple<String, Integer, String>> it2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    $result = obj;
                    started = System.currentTimeMillis();
                    cursorMs = 0;
                    if (!this.$force && (strMetaValue = this.$database.metaValue(TypedVocabularyBuilder.KEY_CURSOR)) != null && (longOrNull = StringsKt.toLongOrNull(strMetaValue)) != null) {
                        cursorMs = longOrNull.longValue();
                    }
                    TypedVocabularyBuilder typedVocabularyBuilder = this.this$0;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        ChatDao chatDao = typedVocabularyBuilder.dao;
                        this.J$0 = started;
                        this.J$1 = cursorMs;
                        this.label = 1;
                        Object objLoadUserMessagesSince = chatDao.loadUserMessagesSince(cursorMs, 500, this);
                        if (objLoadUserMessagesSince == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        $result = objLoadUserMessagesSince;
                        try {
                            objM13175constructorimpl = Result.m13175constructorimpl((List) $result);
                            break;
                        } catch (Throwable th) {
                            th = th;
                            $result = $result2;
                            cursorMs2 = cursorMs;
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            cursorMs = cursorMs2;
                            $result2 = $result;
                        }
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (thM13178exceptionOrNullimpl == null) {
                            Log.e(TypedVocabularyBuilder.TAG, "failed to load messages", thM13178exceptionOrNullimpl);
                            return Unit.INSTANCE;
                        }
                        messages = (List) objM13175constructorimpl;
                        if (messages.isEmpty()) {
                            return Unit.INSTANCE;
                        }
                        candidates = 0;
                        accepted = 0;
                        rejected = 0;
                        for (MessageEntity m : messages) {
                            $result2 = $result2;
                            cursorMs = Math.max(cursorMs, m.getCreatedAt());
                            text = TypedVocabularyBuilder.INSTANCE.stripAttachmentMarkup$app_githubDebug(this.this$0.extractText$app_githubDebug(m.getPartsJson()));
                            if (!StringsKt.isBlank(text)) {
                                VoiceCorrectionDb.Companion companion3 = VoiceCorrectionDb.INSTANCE;
                                long newest = m.getCreatedAt();
                                day = companion3.dayKey(newest / 1000.0d);
                                it = VocabularyFilter.INSTANCE.candidates(text, this.this$0.posTag, this.this$0.segment).iterator();
                                while (it.hasNext()) {
                                    Triple<String, Integer, String> next = it.next();
                                    term = next.component1();
                                    iIntValue = next.component2().intValue();
                                    tag = next.component3();
                                    candidates++;
                                    d = VocabularyFilter.INSTANCE.evaluate(term, tag, this.this$0.rank);
                                    if (d instanceof VocabularyFilter.Decision.Accepted) {
                                        key = PinyinNormalizer.INSTANCE.normalize(term);
                                        if (key.length() == 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            rejected++;
                                        } else {
                                            this.$database.upsertVocabulary(term, key, "zh", tag, (Integer) this.this$0.rank.invoke(term), iIntValue, day);
                                            Boxing.boxInt(accepted);
                                            accepted++;
                                            it = it;
                                        }
                                    } else {
                                        it2 = it;
                                        if (d instanceof VocabularyFilter.Decision.Rejected) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        rejected++;
                                        ((VocabularyFilter.Decision.Rejected) d).getReason().length();
                                        it = it2;
                                    }
                                }
                                cursorMs = cursorMs;
                            }
                        }
                        this.$database.setMetaValue(TypedVocabularyBuilder.KEY_CURSOR, String.valueOf(cursorMs));
                        this.$database.setMetaValue(TypedVocabularyBuilder.KEY_LAST_BUILD_TIME, String.valueOf(System.currentTimeMillis() / 1000.0d));
                        Log.i(TypedVocabularyBuilder.TAG, "[Vocab] messages=" + messages.size() + " candidates=" + candidates + " accepted=" + accepted + " rejected=" + rejected + " durationMs=" + (System.currentTimeMillis() - started));
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        cursorMs2 = cursorMs;
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        cursorMs = cursorMs2;
                        $result2 = $result;
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (thM13178exceptionOrNullimpl == null) {
                            Log.e(TypedVocabularyBuilder.TAG, "failed to load messages", thM13178exceptionOrNullimpl);
                            return Unit.INSTANCE;
                        }
                        messages = (List) objM13175constructorimpl;
                        if (messages.isEmpty()) {
                            return Unit.INSTANCE;
                        }
                        candidates = 0;
                        accepted = 0;
                        rejected = 0;
                        while (r13.hasNext()) {
                            $result2 = $result2;
                            cursorMs = Math.max(cursorMs, m.getCreatedAt());
                            text = TypedVocabularyBuilder.INSTANCE.stripAttachmentMarkup$app_githubDebug(this.this$0.extractText$app_githubDebug(m.getPartsJson()));
                            if (!StringsKt.isBlank(text)) {
                                VoiceCorrectionDb.Companion companion5 = VoiceCorrectionDb.INSTANCE;
                                long newest2 = m.getCreatedAt();
                                day = companion5.dayKey(newest2 / 1000.0d);
                                it = VocabularyFilter.INSTANCE.candidates(text, this.this$0.posTag, this.this$0.segment).iterator();
                                while (it.hasNext()) {
                                    Triple<String, Integer, String> next2 = it.next();
                                    term = next2.component1();
                                    iIntValue = next2.component2().intValue();
                                    tag = next2.component3();
                                    candidates++;
                                    d = VocabularyFilter.INSTANCE.evaluate(term, tag, this.this$0.rank);
                                    if (d instanceof VocabularyFilter.Decision.Accepted) {
                                        key = PinyinNormalizer.INSTANCE.normalize(term);
                                        if (key.length() == 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            rejected++;
                                        } else {
                                            this.$database.upsertVocabulary(term, key, "zh", tag, (Integer) this.this$0.rank.invoke(term), iIntValue, day);
                                            Boxing.boxInt(accepted);
                                            accepted++;
                                            it = it;
                                        }
                                    } else {
                                        it2 = it;
                                        if (d instanceof VocabularyFilter.Decision.Rejected) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        rejected++;
                                        ((VocabularyFilter.Decision.Rejected) d).getReason().length();
                                        it = it2;
                                    }
                                }
                                cursorMs = cursorMs;
                            }
                        }
                        this.$database.setMetaValue(TypedVocabularyBuilder.KEY_CURSOR, String.valueOf(cursorMs));
                        this.$database.setMetaValue(TypedVocabularyBuilder.KEY_LAST_BUILD_TIME, String.valueOf(System.currentTimeMillis() / 1000.0d));
                        Log.i(TypedVocabularyBuilder.TAG, "[Vocab] messages=" + messages.size() + " candidates=" + candidates + " accepted=" + accepted + " rejected=" + rejected + " durationMs=" + (System.currentTimeMillis() - started));
                        return Unit.INSTANCE;
                    }
                case 1:
                    $result = obj;
                    cursorMs2 = this.J$1;
                    started = this.J$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        cursorMs = cursorMs2;
                        $result2 = $result;
                        objM13175constructorimpl = Result.m13175constructorimpl((List) $result);
                        break;
                    } catch (Throwable th3) {
                        th = th3;
                        Result.Companion companion6 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        cursorMs = cursorMs2;
                        $result2 = $result;
                        thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                        if (thM13178exceptionOrNullimpl == null) {
                            Log.e(TypedVocabularyBuilder.TAG, "failed to load messages", thM13178exceptionOrNullimpl);
                            return Unit.INSTANCE;
                        }
                        messages = (List) objM13175constructorimpl;
                        if (messages.isEmpty()) {
                            return Unit.INSTANCE;
                        }
                        candidates = 0;
                        accepted = 0;
                        rejected = 0;
                        while (r13.hasNext()) {
                            $result2 = $result2;
                            cursorMs = Math.max(cursorMs, m.getCreatedAt());
                            text = TypedVocabularyBuilder.INSTANCE.stripAttachmentMarkup$app_githubDebug(this.this$0.extractText$app_githubDebug(m.getPartsJson()));
                            if (!StringsKt.isBlank(text)) {
                                VoiceCorrectionDb.Companion companion7 = VoiceCorrectionDb.INSTANCE;
                                long newest3 = m.getCreatedAt();
                                day = companion7.dayKey(newest3 / 1000.0d);
                                it = VocabularyFilter.INSTANCE.candidates(text, this.this$0.posTag, this.this$0.segment).iterator();
                                while (it.hasNext()) {
                                    Triple<String, Integer, String> next3 = it.next();
                                    term = next3.component1();
                                    iIntValue = next3.component2().intValue();
                                    tag = next3.component3();
                                    candidates++;
                                    d = VocabularyFilter.INSTANCE.evaluate(term, tag, this.this$0.rank);
                                    if (d instanceof VocabularyFilter.Decision.Accepted) {
                                        key = PinyinNormalizer.INSTANCE.normalize(term);
                                        if (key.length() == 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            rejected++;
                                        } else {
                                            this.$database.upsertVocabulary(term, key, "zh", tag, (Integer) this.this$0.rank.invoke(term), iIntValue, day);
                                            Boxing.boxInt(accepted);
                                            accepted++;
                                            it = it;
                                        }
                                    } else {
                                        it2 = it;
                                        if (d instanceof VocabularyFilter.Decision.Rejected) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        rejected++;
                                        ((VocabularyFilter.Decision.Rejected) d).getReason().length();
                                        it = it2;
                                    }
                                }
                                cursorMs = cursorMs;
                            }
                        }
                        this.$database.setMetaValue(TypedVocabularyBuilder.KEY_CURSOR, String.valueOf(cursorMs));
                        this.$database.setMetaValue(TypedVocabularyBuilder.KEY_LAST_BUILD_TIME, String.valueOf(System.currentTimeMillis() / 1000.0d));
                        Log.i(TypedVocabularyBuilder.TAG, "[Vocab] messages=" + messages.size() + " candidates=" + candidates + " accepted=" + accepted + " rejected=" + rejected + " durationMs=" + (System.currentTimeMillis() - started));
                        return Unit.INSTANCE;
                    }
                    thM13178exceptionOrNullimpl = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                    if (thM13178exceptionOrNullimpl == null) {
                        Log.e(TypedVocabularyBuilder.TAG, "failed to load messages", thM13178exceptionOrNullimpl);
                        return Unit.INSTANCE;
                    }
                    messages = (List) objM13175constructorimpl;
                    if (messages.isEmpty()) {
                        return Unit.INSTANCE;
                    }
                    candidates = 0;
                    accepted = 0;
                    rejected = 0;
                    while (r13.hasNext()) {
                        $result2 = $result2;
                        cursorMs = Math.max(cursorMs, m.getCreatedAt());
                        text = TypedVocabularyBuilder.INSTANCE.stripAttachmentMarkup$app_githubDebug(this.this$0.extractText$app_githubDebug(m.getPartsJson()));
                        if (!StringsKt.isBlank(text)) {
                            VoiceCorrectionDb.Companion companion8 = VoiceCorrectionDb.INSTANCE;
                            long newest4 = m.getCreatedAt();
                            day = companion8.dayKey(newest4 / 1000.0d);
                            it = VocabularyFilter.INSTANCE.candidates(text, this.this$0.posTag, this.this$0.segment).iterator();
                            while (it.hasNext()) {
                                Triple<String, Integer, String> next4 = it.next();
                                term = next4.component1();
                                iIntValue = next4.component2().intValue();
                                tag = next4.component3();
                                candidates++;
                                d = VocabularyFilter.INSTANCE.evaluate(term, tag, this.this$0.rank);
                                if (d instanceof VocabularyFilter.Decision.Accepted) {
                                    key = PinyinNormalizer.INSTANCE.normalize(term);
                                    if (key.length() == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        rejected++;
                                    } else {
                                        this.$database.upsertVocabulary(term, key, "zh", tag, (Integer) this.this$0.rank.invoke(term), iIntValue, day);
                                        Boxing.boxInt(accepted);
                                        accepted++;
                                        it = it;
                                    }
                                } else {
                                    it2 = it;
                                    if (d instanceof VocabularyFilter.Decision.Rejected) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    rejected++;
                                    ((VocabularyFilter.Decision.Rejected) d).getReason().length();
                                    it = it2;
                                }
                            }
                            cursorMs = cursorMs;
                        }
                    }
                    this.$database.setMetaValue(TypedVocabularyBuilder.KEY_CURSOR, String.valueOf(cursorMs));
                    this.$database.setMetaValue(TypedVocabularyBuilder.KEY_LAST_BUILD_TIME, String.valueOf(System.currentTimeMillis() / 1000.0d));
                    Log.i(TypedVocabularyBuilder.TAG, "[Vocab] messages=" + messages.size() + " candidates=" + candidates + " accepted=" + accepted + " rejected=" + rejected + " durationMs=" + (System.currentTimeMillis() - started));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final String extractText$app_githubDebug(String partsJson) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(partsJson, "partsJson");
        try {
            Result.Companion companion = Result.INSTANCE;
            TypedVocabularyBuilder typedVocabularyBuilder = this;
            JSONArray arr = new JSONArray(partsJson);
            StringBuilder sb = new StringBuilder();
            int length = arr.length();
            for (int i = 0; i < length; i++) {
                JSONObject obj = arr.optJSONObject(i);
                if (obj != null && Intrinsics.areEqual(obj.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY), "text")) {
                    String t = obj.optString("text");
                    Intrinsics.checkNotNull(t);
                    if (t.length() > 0) {
                        if (sb.length() > 0) {
                            sb.append('\n');
                        }
                        sb.append(t);
                    }
                }
            }
            objM13175constructorimpl = Result.m13175constructorimpl(sb.toString());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
            objM13175constructorimpl = "";
        }
        return (String) objM13175constructorimpl;
    }

    /* JADX INFO: compiled from: TypedVocabularyBuilder.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/speech/correction/TypedVocabularyBuilder$Companion;", "", "<init>", "()V", "TAG", "", "KEY_CURSOR", "KEY_LAST_BUILD_TIME", "MIN_INTERVAL_SECONDS", "", "MAX_MESSAGES_PER_BUILD", "", "stripAttachmentMarkup", "text", "stripAttachmentMarkup$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String stripAttachmentMarkup$app_githubDebug(String text) {
            int end;
            Intrinsics.checkNotNullParameter(text, "text");
            int start = StringsKt.indexOf$default((CharSequence) text, "<user-attached-files>", 0, false, 6, (Object) null);
            if (start >= 0 && (end = StringsKt.indexOf$default((CharSequence) text, "</user-attached-files>", start, false, 4, (Object) null)) >= 0) {
                String strSubstring = text.substring(0, start);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = text.substring("</user-attached-files>".length() + end);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                return StringsKt.trim((CharSequence) (strSubstring + strSubstring2)).toString();
            }
            return StringsKt.trim((CharSequence) text).toString();
        }
    }
}
