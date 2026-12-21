package com.mibot.core.child;

import com.mibot.core.agent.AgentLoop;
import com.mibot.core.agent.TaskState;
import com.mibot.core.guard.GuardRules;
import com.mibot.core.run.RunId;
import com.mibot.core.run.RunInbox;
import com.mibot.core.run.RunOrigin;
import com.mibot.core.run.RunSpec;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: ChildRuns.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fBI\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0003\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u0010\u001a*\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00120\u0011j\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/mibot/core/child/ChildAgentRunner;", "Lcom/mibot/core/child/ChildRunHost;", "create", "Lkotlin/Function1;", "Lcom/mibot/core/run/RunSpec;", "Lcom/mibot/core/agent/AgentLoop;", "store", "Lcom/mibot/core/child/ChildRunStore;", "ownerAlive", "Lcom/mibot/core/run/RunId;", "", "clock", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function1;Lcom/mibot/core/child/ChildRunStore;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "active", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "spawn", "Lcom/mibot/core/child/ChildResult;", "spec", "format", "", "(Lcom/mibot/core/run/RunSpec;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelAll", "", "parent", "cancelAll-LN6NqYw", "(Ljava/lang/String;)V", "Companion", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAgentRunner implements ChildRunHost {
    private static final String INTERRUPTED = "interrupted";
    public static final int MAX_RESULT_CHARS = 4000;
    private final HashMap<RunId, Set<AgentLoop>> active;
    private final Function0<Long> clock;
    private final Function1<RunSpec, AgentLoop> create;
    private final Function1<RunId, Boolean> ownerAlive;
    private final ChildRunStore store;

    /* JADX INFO: renamed from: com.mibot.core.child.ChildAgentRunner$spawn$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChildRuns.kt */
    @Metadata(k = GuardRules.MAX_CYCLE, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.child.ChildAgentRunner", f = "ChildRuns.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {52, 71}, m = "spawn", n = {"this", "spec", "format", "parent", "agent", "this", "parent", "agent", "e"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
    static final class C00001 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00001(Continuation<? super C00001> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChildAgentRunner.this.spawn(null, null, (Continuation) this);
        }
    }

    public ChildAgentRunner(Function1<? super RunSpec, AgentLoop> function1, ChildRunStore store, Function1<? super RunId, Boolean> function2, Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function1, "create");
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(function2, "ownerAlive");
        Intrinsics.checkNotNullParameter(function0, "clock");
        this.create = function1;
        this.store = store;
        this.ownerAlive = function2;
        this.clock = function0;
        this.active = new HashMap<>();
    }

    public /* synthetic */ ChildAgentRunner(Function1 function1, ChildRunStore childRunStore, AnonymousClass1 anonymousClass1, AnonymousClass2 anonymousClass2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, childRunStore, (i & 4) != 0 ? new Function1<RunId, Boolean>() { // from class: com.mibot.core.child.ChildAgentRunner.1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m1invokeLN6NqYw(((RunId) p1).unbox-impl());
            }

            /* JADX INFO: renamed from: invoke-LN6NqYw, reason: not valid java name */
            public final Boolean m1invokeLN6NqYw(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return true;
            }
        } : anonymousClass1, (i & 8) != 0 ? AnonymousClass2.INSTANCE : anonymousClass2);
    }

    /* JADX INFO: renamed from: com.mibot.core.child.ChildAgentRunner$2, reason: invalid class name */
    /* JADX INFO: compiled from: ChildRuns.kt */
    @Metadata(k = GuardRules.MAX_CYCLE, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Long m2invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0238 A[Catch: all -> 0x026f, TryCatch #9 {, blocks: (B:96:0x0226, B:98:0x022a, B:100:0x0230, B:102:0x0238, B:103:0x0240, B:105:0x0244, B:107:0x024a, B:109:0x0252, B:114:0x025e, B:116:0x0262, B:118:0x0268, B:119:0x026b), top: B:235:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0244 A[Catch: all -> 0x026f, TryCatch #9 {, blocks: (B:96:0x0226, B:98:0x022a, B:100:0x0230, B:102:0x0238, B:103:0x0240, B:105:0x0244, B:107:0x024a, B:109:0x0252, B:114:0x025e, B:116:0x0262, B:118:0x0268, B:119:0x026b), top: B:235:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0249  */
    /* JADX WARN: Code duplicated, block: B:112:0x025b  */
    /* JADX WARN: Code duplicated, block: B:114:0x025e A[Catch: all -> 0x026f, TryCatch #9 {, blocks: (B:96:0x0226, B:98:0x022a, B:100:0x0230, B:102:0x0238, B:103:0x0240, B:105:0x0244, B:107:0x024a, B:109:0x0252, B:114:0x025e, B:116:0x0262, B:118:0x0268, B:119:0x026b), top: B:235:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0262 A[Catch: all -> 0x026f, TryCatch #9 {, blocks: (B:96:0x0226, B:98:0x022a, B:100:0x0230, B:102:0x0238, B:103:0x0240, B:105:0x0244, B:107:0x024a, B:109:0x0252, B:114:0x025e, B:116:0x0262, B:118:0x0268, B:119:0x026b), top: B:235:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0267  */
    /* JADX WARN: Code duplicated, block: B:125:0x0272  */
    /* JADX WARN: Code duplicated, block: B:129:0x0280  */
    /* JADX WARN: Code duplicated, block: B:132:0x0285 A[Catch: all -> 0x02ca, TryCatch #5 {, blocks: (B:130:0x0281, B:132:0x0285, B:134:0x028b, B:136:0x0293, B:137:0x029b, B:139:0x029f, B:141:0x02a5, B:143:0x02ad, B:148:0x02b9, B:150:0x02bd, B:152:0x02c3, B:153:0x02c6), top: B:231:0x0281 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x028a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0293 A[Catch: all -> 0x02ca, TryCatch #5 {, blocks: (B:130:0x0281, B:132:0x0285, B:134:0x028b, B:136:0x0293, B:137:0x029b, B:139:0x029f, B:141:0x02a5, B:143:0x02ad, B:148:0x02b9, B:150:0x02bd, B:152:0x02c3, B:153:0x02c6), top: B:231:0x0281 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x029f A[Catch: all -> 0x02ca, TryCatch #5 {, blocks: (B:130:0x0281, B:132:0x0285, B:134:0x028b, B:136:0x0293, B:137:0x029b, B:139:0x029f, B:141:0x02a5, B:143:0x02ad, B:148:0x02b9, B:150:0x02bd, B:152:0x02c3, B:153:0x02c6), top: B:231:0x0281 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:148:0x02b9 A[Catch: all -> 0x02ca, TryCatch #5 {, blocks: (B:130:0x0281, B:132:0x0285, B:134:0x028b, B:136:0x0293, B:137:0x029b, B:139:0x029f, B:141:0x02a5, B:143:0x02ad, B:148:0x02b9, B:150:0x02bd, B:152:0x02c3, B:153:0x02c6), top: B:231:0x0281 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x02bd A[Catch: all -> 0x02ca, TryCatch #5 {, blocks: (B:130:0x0281, B:132:0x0285, B:134:0x028b, B:136:0x0293, B:137:0x029b, B:139:0x029f, B:141:0x02a5, B:143:0x02ad, B:148:0x02b9, B:150:0x02bd, B:152:0x02c3, B:153:0x02c6), top: B:231:0x0281 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:177:0x030c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:178:0x030d  */
    /* JADX WARN: Code duplicated, block: B:190:0x031a  */
    /* JADX WARN: Code duplicated, block: B:193:0x031f A[Catch: all -> 0x0366, TryCatch #1 {, blocks: (B:191:0x031b, B:193:0x031f, B:195:0x0325, B:197:0x032d, B:198:0x0335, B:200:0x0339, B:202:0x033f, B:204:0x0347, B:209:0x0355, B:211:0x0359, B:213:0x035f, B:214:0x0362), top: B:225:0x031b }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0324  */
    /* JADX WARN: Code duplicated, block: B:197:0x032d A[Catch: all -> 0x0366, TryCatch #1 {, blocks: (B:191:0x031b, B:193:0x031f, B:195:0x0325, B:197:0x032d, B:198:0x0335, B:200:0x0339, B:202:0x033f, B:204:0x0347, B:209:0x0355, B:211:0x0359, B:213:0x035f, B:214:0x0362), top: B:225:0x031b }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0339 A[Catch: all -> 0x0366, TryCatch #1 {, blocks: (B:191:0x031b, B:193:0x031f, B:195:0x0325, B:197:0x032d, B:198:0x0335, B:200:0x0339, B:202:0x033f, B:204:0x0347, B:209:0x0355, B:211:0x0359, B:213:0x035f, B:214:0x0362), top: B:225:0x031b }] */
    /* JADX WARN: Code duplicated, block: B:201:0x033e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0347 A[Catch: all -> 0x0366, TryCatch #1 {, blocks: (B:191:0x031b, B:193:0x031f, B:195:0x0325, B:197:0x032d, B:198:0x0335, B:200:0x0339, B:202:0x033f, B:204:0x0347, B:209:0x0355, B:211:0x0359, B:213:0x035f, B:214:0x0362), top: B:225:0x031b }] */
    /* JADX WARN: Code duplicated, block: B:207:0x0351  */
    /* JADX WARN: Code duplicated, block: B:209:0x0355 A[Catch: all -> 0x0366, TryCatch #1 {, blocks: (B:191:0x031b, B:193:0x031f, B:195:0x0325, B:197:0x032d, B:198:0x0335, B:200:0x0339, B:202:0x033f, B:204:0x0347, B:209:0x0355, B:211:0x0359, B:213:0x035f, B:214:0x0362), top: B:225:0x031b }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0359 A[Catch: all -> 0x0366, TryCatch #1 {, blocks: (B:191:0x031b, B:193:0x031f, B:195:0x0325, B:197:0x032d, B:198:0x0335, B:200:0x0339, B:202:0x033f, B:204:0x0347, B:209:0x0355, B:211:0x0359, B:213:0x035f, B:214:0x0362), top: B:225:0x031b }] */
    /* JADX WARN: Code duplicated, block: B:212:0x035e  */
    /* JADX WARN: Code duplicated, block: B:233:0x017d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0135 A[Catch: all -> 0x013d, CancellationException -> 0x0145, TRY_ENTER, TRY_LEAVE, TryCatch #15 {CancellationException -> 0x0145, all -> 0x013d, blocks: (B:51:0x0135, B:68:0x016f, B:77:0x0199, B:79:0x019f, B:85:0x01e2, B:76:0x018f, B:59:0x0151, B:73:0x017d), top: B:250:0x0133, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x014d A[Catch: all -> 0x02d9, CancellationException -> 0x02e0, TRY_ENTER, TRY_LEAVE, TryCatch #19 {CancellationException -> 0x02e0, all -> 0x02d9, blocks: (B:49:0x012e, B:66:0x0166, B:71:0x0174, B:83:0x01b8, B:88:0x01e8, B:90:0x01f4, B:70:0x0172, B:57:0x014d, B:61:0x0159), top: B:243:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0151 A[Catch: all -> 0x013d, CancellationException -> 0x0145, TRY_ENTER, TRY_LEAVE, TryCatch #15 {CancellationException -> 0x0145, all -> 0x013d, blocks: (B:51:0x0135, B:68:0x016f, B:77:0x0199, B:79:0x019f, B:85:0x01e2, B:76:0x018f, B:59:0x0151, B:73:0x017d), top: B:250:0x0133, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0159 A[Catch: all -> 0x02d9, CancellationException -> 0x02e0, TRY_ENTER, TRY_LEAVE, TryCatch #19 {CancellationException -> 0x02e0, all -> 0x02d9, blocks: (B:49:0x012e, B:66:0x0166, B:71:0x0174, B:83:0x01b8, B:88:0x01e8, B:90:0x01f4, B:70:0x0172, B:57:0x014d, B:61:0x0159), top: B:243:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0161  */
    /* JADX WARN: Code duplicated, block: B:65:0x0164  */
    /* JADX WARN: Code duplicated, block: B:68:0x016f A[Catch: all -> 0x013d, CancellationException -> 0x0145, TRY_ENTER, TRY_LEAVE, TryCatch #15 {CancellationException -> 0x0145, all -> 0x013d, blocks: (B:51:0x0135, B:68:0x016f, B:77:0x0199, B:79:0x019f, B:85:0x01e2, B:76:0x018f, B:59:0x0151, B:73:0x017d), top: B:250:0x0133, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0172 A[Catch: all -> 0x02d9, CancellationException -> 0x02e0, TRY_ENTER, TryCatch #19 {CancellationException -> 0x02e0, all -> 0x02d9, blocks: (B:49:0x012e, B:66:0x0166, B:71:0x0174, B:83:0x01b8, B:88:0x01e8, B:90:0x01f4, B:70:0x0172, B:57:0x014d, B:61:0x0159), top: B:243:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:79:0x019f A[Catch: all -> 0x013d, CancellationException -> 0x0145, TRY_LEAVE, TryCatch #15 {CancellationException -> 0x0145, all -> 0x013d, blocks: (B:51:0x0135, B:68:0x016f, B:77:0x0199, B:79:0x019f, B:85:0x01e2, B:76:0x018f, B:59:0x0151, B:73:0x017d), top: B:250:0x0133, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e2 A[Catch: all -> 0x013d, CancellationException -> 0x0145, TRY_ENTER, TRY_LEAVE, TryCatch #15 {CancellationException -> 0x0145, all -> 0x013d, blocks: (B:51:0x0135, B:68:0x016f, B:77:0x0199, B:79:0x019f, B:85:0x01e2, B:76:0x018f, B:59:0x0151, B:73:0x017d), top: B:250:0x0133, inners: #8 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f4 A[Catch: all -> 0x02d9, CancellationException -> 0x02e0, TRY_LEAVE, TryCatch #19 {CancellationException -> 0x02e0, all -> 0x02d9, blocks: (B:49:0x012e, B:66:0x0166, B:71:0x0174, B:83:0x01b8, B:88:0x01e8, B:90:0x01f4, B:70:0x0172, B:57:0x014d, B:61:0x0159), top: B:243:0x012e }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0225  */
    /* JADX WARN: Code duplicated, block: B:98:0x022a A[Catch: all -> 0x026f, TryCatch #9 {, blocks: (B:96:0x0226, B:98:0x022a, B:100:0x0230, B:102:0x0238, B:103:0x0240, B:105:0x0244, B:107:0x024a, B:109:0x0252, B:114:0x025e, B:116:0x0262, B:118:0x0268, B:119:0x026b), top: B:235:0x0226 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x022f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.mibot.core.child.ChildAgentRunner, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.mibot.core.child.ChildAgentRunner, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v16, types: [com.mibot.core.child.ChildAgentRunner] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.String] */
    @Override // com.mibot.core.child.ChildRunHost
    public Object spawn(RunSpec runSpec, String str, Continuation<? super ChildResult> continuation) throws Throwable {
        C00001 c00001;
        ChildAgentRunner childAgentRunner;
        String str2;
        RunSpec runSpec2;
        String str3;
        AgentLoop agentLoop;
        AgentLoop agentLoop2;
        RunId runId;
        Object objRun;
        String str4;
        ChildAgentRunner childAgentRunner2;
        RunSpec runSpec3;
        CoroutineContext coroutineContext;
        AnonymousClass3 anonymousClass3;
        TaskState.Succeeded succeeded;
        String reason;
        ChildPhase childPhase;
        ChildPhase childPhase2;
        Object obj;
        String str5;
        String strTake;
        Function1<RunId, Boolean> function1;
        RunId runId2;
        ChildAgentRunner childAgentRunner3;
        RunId runId3;
        Set<AgentLoop> set;
        RunId runId4;
        Set<AgentLoop> set2;
        boolean z;
        RunId runId5;
        ChildAgentRunner childAgentRunner4;
        RunId runId6;
        Set<AgentLoop> set3;
        RunId runId7;
        Set<AgentLoop> set4;
        boolean z2;
        RunId runId8;
        RunId runId9;
        Set<AgentLoop> set5;
        RunId runId10;
        Set<AgentLoop> set6;
        boolean z3;
        RunId runId11;
        if (continuation instanceof C00001) {
            c00001 = (C00001) continuation;
            if ((c00001.label & Integer.MIN_VALUE) != 0) {
                c00001.label -= Integer.MIN_VALUE;
            } else {
                c00001 = new C00001(continuation);
            }
        } else {
            c00001 = new C00001(continuation);
        }
        C00001 c00002 = c00001;
        Object obj2 = c00002.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00002.label) {
            case 0:
                ResultKt.throwOnFailure(obj2);
                childAgentRunner = this;
                str2 = str;
                runSpec2 = runSpec;
                if (!(runSpec2.getParent-qnZ8zcw() != null && runSpec2.getProvenance().getOrigin() == RunOrigin.Child)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                str3 = runSpec2.getParent-qnZ8zcw();
                AgentLoop agentLoop3 = (AgentLoop) childAgentRunner.create.invoke(runSpec2);
                synchronized (childAgentRunner.active) {
                    HashMap<RunId, Set<AgentLoop>> map = childAgentRunner.active;
                    RunId runId12 = str3 != null ? RunId.box-impl(str3) : null;
                    Set<AgentLoop> set7 = map.get(runId12);
                    if (set7 == null) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                        map.put(runId12, linkedHashSet);
                        set7 = linkedHashSet;
                    }
                    set7.add(agentLoop3);
                    Unit unit = Unit.INSTANCE;
                }
                agentLoop = agentLoop3;
                childAgentRunner.store.save(new ChildRecord(runSpec2.getId-EeC5-jE(), str3, ChildPhase.Running, (String) null, ((Number) childAgentRunner.clock.invoke()).longValue(), 8, (DefaultConstructorMarker) null));
                try {
                    RunInbox runInbox = new RunInbox();
                    c00002.L$0 = childAgentRunner;
                    c00002.L$1 = runSpec2;
                    c00002.L$2 = str2;
                    c00002.L$3 = str3;
                    c00002.L$4 = agentLoop;
                    c00002.label = 1;
                    objRun = agentLoop.run(runSpec2, runInbox, c00002);
                    if (objRun == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str4 = str3;
                    childAgentRunner2 = childAgentRunner;
                    runSpec3 = runSpec2;
                    try {
                        succeeded = (TaskState) objRun;
                        try {
                            if (succeeded instanceof TaskState.Succeeded) {
                                reason = succeeded.getAnswer();
                            } else if (succeeded instanceof TaskState.Failed) {
                                reason = ((TaskState.Failed) succeeded).getReason();
                            } else if (Intrinsics.areEqual(succeeded, TaskState.Cancelled.INSTANCE)) {
                                reason = INTERRUPTED;
                            } else {
                                reason = "no result";
                            }
                            if (Intrinsics.areEqual(succeeded, TaskState.Cancelled.INSTANCE)) {
                                childPhase = ChildPhase.Interrupted;
                            } else {
                                childPhase = ChildPhase.Completed;
                            }
                            childPhase2 = childPhase;
                            if (Intrinsics.areEqual(str2, "json")) {
                                try {
                                    Result.Companion companion = Result.Companion;
                                    obj = Result.constructor-impl(Json.Default.parseToJsonElement(reason));
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.Companion;
                                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                                if (Result.isFailure-impl(obj)) {
                                    reason = reason + "\n(the child run's JSON did not pass validation; the original text is kept)";
                                }
                            }
                            str5 = reason;
                            strTake = StringsKt.take(str5, MAX_RESULT_CHARS);
                            childAgentRunner = str4;
                            childAgentRunner2.store.save(new ChildRecord(runSpec3.getId-EeC5-jE(), childAgentRunner, childPhase2, strTake, ((Number) childAgentRunner2.clock.invoke()).longValue()));
                            function1 = childAgentRunner2.ownerAlive;
                            if (str4 != null) {
                                runId2 = RunId.box-impl(str4);
                            } else {
                                runId2 = null;
                            }
                            try {
                                if (!((Boolean) function1.invoke(runId2)).booleanValue()) {
                                    childAgentRunner3 = childAgentRunner2;
                                    ChildResult childResult = new ChildResult(runSpec3.getId-EeC5-jE(), childPhase2, str5, null);
                                    synchronized (childAgentRunner3.active) {
                                        HashMap<RunId, Set<AgentLoop>> map2 = childAgentRunner3.active;
                                        if (str4 != null) {
                                            runId3 = RunId.box-impl(str4);
                                        } else {
                                            runId3 = null;
                                        }
                                        set = map2.get(runId3);
                                        if (set != null) {
                                            Boxing.boxBoolean(set.remove(agentLoop));
                                        }
                                        HashMap<RunId, Set<AgentLoop>> map3 = childAgentRunner3.active;
                                        if (str4 != null) {
                                            runId4 = RunId.box-impl(str4);
                                        } else {
                                            runId4 = null;
                                        }
                                        set2 = map3.get(runId4);
                                        if (set2 == null && set2.isEmpty()) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (z) {
                                            HashMap<RunId, Set<AgentLoop>> map4 = childAgentRunner3.active;
                                            if (str4 != null) {
                                                runId5 = RunId.box-impl(str4);
                                            } else {
                                                runId5 = null;
                                            }
                                            map4.remove(runId5);
                                        }
                                        Unit unit2 = Unit.INSTANCE;
                                    }
                                    return childResult;
                                }
                                childAgentRunner4 = childAgentRunner2;
                                childAgentRunner2.store.save(new ChildRecord(runSpec3.getId-EeC5-jE(), str4, ChildPhase.Unknown, strTake, ((Number) childAgentRunner2.clock.invoke()).longValue()));
                                ChildResult childResult2 = new ChildResult(runSpec3.getId-EeC5-jE(), ChildPhase.Unknown, str5, null);
                                synchronized (childAgentRunner4.active) {
                                    HashMap<RunId, Set<AgentLoop>> map5 = childAgentRunner4.active;
                                    if (str4 != null) {
                                        runId6 = RunId.box-impl(str4);
                                    } else {
                                        runId6 = null;
                                    }
                                    set3 = map5.get(runId6);
                                    if (set3 != null) {
                                        Boxing.boxBoolean(set3.remove(agentLoop));
                                    }
                                    HashMap<RunId, Set<AgentLoop>> map6 = childAgentRunner4.active;
                                    if (str4 != null) {
                                        runId7 = RunId.box-impl(str4);
                                    } else {
                                        runId7 = null;
                                    }
                                    set4 = map6.get(runId7);
                                    if (set4 == null && set4.isEmpty()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        HashMap<RunId, Set<AgentLoop>> map7 = childAgentRunner4.active;
                                        if (str4 != null) {
                                            runId8 = RunId.box-impl(str4);
                                        } else {
                                            runId8 = null;
                                        }
                                        map7.remove(runId8);
                                    }
                                    Unit unit3 = Unit.INSTANCE;
                                }
                                return childResult2;
                            } catch (CancellationException e) {
                                e = e;
                                str3 = str4;
                                runSpec2 = runSpec3;
                            } catch (Throwable th2) {
                                th = th2;
                                agentLoop2 = agentLoop;
                                str3 = str4;
                                runId = null;
                                synchronized (childAgentRunner.active) {
                                    HashMap<RunId, Set<AgentLoop>> map8 = childAgentRunner.active;
                                    if (str3 != null) {
                                        runId9 = RunId.box-impl(str3);
                                    } else {
                                        runId9 = runId;
                                    }
                                    set5 = map8.get(runId9);
                                    if (set5 != null) {
                                        Boxing.boxBoolean(set5.remove(agentLoop2));
                                    }
                                    HashMap<RunId, Set<AgentLoop>> map9 = childAgentRunner.active;
                                    if (str3 != null) {
                                        runId10 = RunId.box-impl(str3);
                                    } else {
                                        runId10 = runId;
                                    }
                                    set6 = map9.get(runId10);
                                    if (set6 == null) {
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        HashMap<RunId, Set<AgentLoop>> map10 = childAgentRunner.active;
                                        if (str3 != null) {
                                            runId11 = RunId.box-impl(str3);
                                        } else {
                                            runId11 = runId;
                                        }
                                        map10.remove(runId11);
                                    }
                                    Unit unit4 = Unit.INSTANCE;
                                    throw th;
                                }
                            }
                        } catch (CancellationException e2) {
                            e = e2;
                            childAgentRunner = childAgentRunner2;
                            str3 = str4;
                            runSpec2 = runSpec3;
                        } catch (Throwable th3) {
                            th = th3;
                            agentLoop2 = agentLoop;
                            childAgentRunner = childAgentRunner2;
                            str3 = str4;
                            runId = null;
                            synchronized (childAgentRunner.active) {
                                HashMap<RunId, Set<AgentLoop>> map11 = childAgentRunner.active;
                                if (str3 != null) {
                                    runId9 = RunId.box-impl(str3);
                                } else {
                                    runId9 = runId;
                                }
                                set5 = map11.get(runId9);
                                if (set5 != null) {
                                    Boxing.boxBoolean(set5.remove(agentLoop2));
                                }
                                HashMap<RunId, Set<AgentLoop>> map12 = childAgentRunner.active;
                                if (str3 != null) {
                                    runId10 = RunId.box-impl(str3);
                                } else {
                                    runId10 = runId;
                                }
                                set6 = map12.get(runId10);
                                if (set6 == null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    HashMap<RunId, Set<AgentLoop>> map13 = childAgentRunner.active;
                                    if (str3 != null) {
                                        runId11 = RunId.box-impl(str3);
                                    } else {
                                        runId11 = runId;
                                    }
                                    map13.remove(runId11);
                                }
                                Unit unit5 = Unit.INSTANCE;
                                throw th;
                            }
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        childAgentRunner = childAgentRunner2;
                        str3 = str4;
                        runSpec2 = runSpec3;
                    } catch (Throwable th4) {
                        th = th4;
                        childAgentRunner = childAgentRunner2;
                        agentLoop2 = agentLoop;
                        str3 = str4;
                        runId = null;
                    }
                    try {
                        coroutineContext = NonCancellable.INSTANCE;
                        runId = null;
                        try {
                            anonymousClass3 = new AnonymousClass3(runSpec2, str3, null);
                            c00002.L$0 = childAgentRunner;
                            c00002.L$1 = str3;
                            c00002.L$2 = agentLoop;
                            c00002.L$3 = e;
                            runId = null;
                            c00002.L$4 = null;
                            c00002.label = 2;
                            if (BuildersKt.withContext(coroutineContext, anonymousClass3, c00002) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            agentLoop2 = agentLoop;
                            childAgentRunner = childAgentRunner;
                            try {
                                throw e;
                            } catch (Throwable th5) {
                                th = th5;
                                synchronized (childAgentRunner.active) {
                                    HashMap<RunId, Set<AgentLoop>> map14 = childAgentRunner.active;
                                    if (str3 != null) {
                                        runId9 = RunId.box-impl(str3);
                                    } else {
                                        runId9 = runId;
                                    }
                                    set5 = map14.get(runId9);
                                    if (set5 != null) {
                                        Boxing.boxBoolean(set5.remove(agentLoop2));
                                    }
                                    HashMap<RunId, Set<AgentLoop>> map15 = childAgentRunner.active;
                                    if (str3 != null) {
                                        runId10 = RunId.box-impl(str3);
                                    } else {
                                        runId10 = runId;
                                    }
                                    set6 = map15.get(runId10);
                                    if (set6 == null) {
                                        z3 = false;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        HashMap<RunId, Set<AgentLoop>> map16 = childAgentRunner.active;
                                        if (str3 != null) {
                                            runId11 = RunId.box-impl(str3);
                                        } else {
                                            runId11 = runId;
                                        }
                                        map16.remove(runId11);
                                    }
                                    Unit unit6 = Unit.INSTANCE;
                                    throw th;
                                }
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            agentLoop2 = agentLoop;
                            synchronized (childAgentRunner.active) {
                                HashMap<RunId, Set<AgentLoop>> map17 = childAgentRunner.active;
                                if (str3 != null) {
                                    runId9 = RunId.box-impl(str3);
                                } else {
                                    runId9 = runId;
                                }
                                set5 = map17.get(runId9);
                                if (set5 != null) {
                                    Boxing.boxBoolean(set5.remove(agentLoop2));
                                }
                                HashMap<RunId, Set<AgentLoop>> map18 = childAgentRunner.active;
                                if (str3 != null) {
                                    runId10 = RunId.box-impl(str3);
                                } else {
                                    runId10 = runId;
                                }
                                set6 = map18.get(runId10);
                                if (set6 == null) {
                                    z3 = false;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    HashMap<RunId, Set<AgentLoop>> map19 = childAgentRunner.active;
                                    if (str3 != null) {
                                        runId11 = RunId.box-impl(str3);
                                    } else {
                                        runId11 = runId;
                                    }
                                    map19.remove(runId11);
                                }
                                Unit unit7 = Unit.INSTANCE;
                                throw th;
                            }
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        runId = null;
                    }
                } catch (CancellationException e4) {
                    e = e4;
                } catch (Throwable th8) {
                    th = th8;
                    agentLoop2 = agentLoop;
                    runId = null;
                    synchronized (childAgentRunner.active) {
                        HashMap<RunId, Set<AgentLoop>> map110 = childAgentRunner.active;
                        if (str3 != null) {
                            runId9 = RunId.box-impl(str3);
                        } else {
                            runId9 = runId;
                        }
                        set5 = map110.get(runId9);
                        if (set5 != null) {
                            Boxing.boxBoolean(set5.remove(agentLoop2));
                        }
                        HashMap<RunId, Set<AgentLoop>> map111 = childAgentRunner.active;
                        if (str3 != null) {
                            runId10 = RunId.box-impl(str3);
                        } else {
                            runId10 = runId;
                        }
                        set6 = map111.get(runId10);
                        if (set6 == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            HashMap<RunId, Set<AgentLoop>> map112 = childAgentRunner.active;
                            if (str3 != null) {
                                runId11 = RunId.box-impl(str3);
                            } else {
                                runId11 = runId;
                            }
                            map112.remove(runId11);
                        }
                        Unit unit8 = Unit.INSTANCE;
                        throw th;
                    }
                }
                break;
                break;
            case 1:
                AgentLoop agentLoop4 = (AgentLoop) c00002.L$4;
                String str6 = (String) c00002.L$3;
                str2 = (String) c00002.L$2;
                runSpec2 = (RunSpec) c00002.L$1;
                ChildAgentRunner childAgentRunner5 = (ChildAgentRunner) c00002.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                    objRun = obj2;
                    agentLoop = agentLoop4;
                    str4 = str6;
                    runSpec3 = runSpec2;
                    childAgentRunner2 = childAgentRunner5;
                    succeeded = (TaskState) objRun;
                    if (succeeded instanceof TaskState.Succeeded) {
                        reason = succeeded.getAnswer();
                    } else if (succeeded instanceof TaskState.Failed) {
                        reason = ((TaskState.Failed) succeeded).getReason();
                    } else if (Intrinsics.areEqual(succeeded, TaskState.Cancelled.INSTANCE)) {
                        reason = INTERRUPTED;
                    } else {
                        reason = "no result";
                    }
                    if (Intrinsics.areEqual(succeeded, TaskState.Cancelled.INSTANCE)) {
                        childPhase = ChildPhase.Interrupted;
                    } else {
                        childPhase = ChildPhase.Completed;
                    }
                    childPhase2 = childPhase;
                    if (Intrinsics.areEqual(str2, "json")) {
                        Result.Companion companion3 = Result.Companion;
                        obj = Result.constructor-impl(Json.Default.parseToJsonElement(reason));
                        if (Result.isFailure-impl(obj)) {
                            reason = reason + "\n(the child run's JSON did not pass validation; the original text is kept)";
                        }
                    }
                    str5 = reason;
                    strTake = StringsKt.take(str5, MAX_RESULT_CHARS);
                    childAgentRunner = str4;
                    childAgentRunner2.store.save(new ChildRecord(runSpec3.getId-EeC5-jE(), childAgentRunner, childPhase2, strTake, ((Number) childAgentRunner2.clock.invoke()).longValue()));
                    function1 = childAgentRunner2.ownerAlive;
                    if (str4 != null) {
                        runId2 = RunId.box-impl(str4);
                        break;
                    } else {
                        runId2 = null;
                    }
                    if (!((Boolean) function1.invoke(runId2)).booleanValue()) {
                        childAgentRunner3 = childAgentRunner2;
                        ChildResult childResult3 = new ChildResult(runSpec3.getId-EeC5-jE(), childPhase2, str5, null);
                        synchronized (childAgentRunner3.active) {
                            HashMap<RunId, Set<AgentLoop>> map20 = childAgentRunner3.active;
                            if (str4 != null) {
                                runId3 = RunId.box-impl(str4);
                            } else {
                                runId3 = null;
                            }
                            set = map20.get(runId3);
                            if (set != null) {
                                Boxing.boxBoolean(set.remove(agentLoop));
                            }
                            HashMap<RunId, Set<AgentLoop>> map21 = childAgentRunner3.active;
                            if (str4 != null) {
                                runId4 = RunId.box-impl(str4);
                            } else {
                                runId4 = null;
                            }
                            set2 = map21.get(runId4);
                            if (set2 == null) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (z) {
                                HashMap<RunId, Set<AgentLoop>> map22 = childAgentRunner3.active;
                                if (str4 != null) {
                                    runId5 = RunId.box-impl(str4);
                                } else {
                                    runId5 = null;
                                }
                                map22.remove(runId5);
                            }
                            Unit unit9 = Unit.INSTANCE;
                            return childResult3;
                        }
                    }
                    childAgentRunner4 = childAgentRunner2;
                    childAgentRunner2.store.save(new ChildRecord(runSpec3.getId-EeC5-jE(), str4, ChildPhase.Unknown, strTake, ((Number) childAgentRunner2.clock.invoke()).longValue()));
                    ChildResult childResult4 = new ChildResult(runSpec3.getId-EeC5-jE(), ChildPhase.Unknown, str5, null);
                    synchronized (childAgentRunner4.active) {
                        HashMap<RunId, Set<AgentLoop>> map23 = childAgentRunner4.active;
                        if (str4 != null) {
                            runId6 = RunId.box-impl(str4);
                        } else {
                            runId6 = null;
                        }
                        set3 = map23.get(runId6);
                        if (set3 != null) {
                            Boxing.boxBoolean(set3.remove(agentLoop));
                        }
                        HashMap<RunId, Set<AgentLoop>> map24 = childAgentRunner4.active;
                        if (str4 != null) {
                            runId7 = RunId.box-impl(str4);
                        } else {
                            runId7 = null;
                        }
                        set4 = map24.get(runId7);
                        if (set4 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            HashMap<RunId, Set<AgentLoop>> map25 = childAgentRunner4.active;
                            if (str4 != null) {
                                runId8 = RunId.box-impl(str4);
                            } else {
                                runId8 = null;
                            }
                            map25.remove(runId8);
                        }
                        Unit unit10 = Unit.INSTANCE;
                        return childResult4;
                    }
                } catch (CancellationException e5) {
                    e = e5;
                    agentLoop = agentLoop4;
                    str3 = str6;
                    childAgentRunner = childAgentRunner5;
                } catch (Throwable th9) {
                    th = th9;
                    agentLoop2 = agentLoop4;
                    str3 = str6;
                    childAgentRunner = childAgentRunner5;
                    runId = null;
                    synchronized (childAgentRunner.active) {
                        HashMap<RunId, Set<AgentLoop>> map113 = childAgentRunner.active;
                        if (str3 != null) {
                            runId9 = RunId.box-impl(str3);
                        } else {
                            runId9 = runId;
                        }
                        set5 = map113.get(runId9);
                        if (set5 != null) {
                            Boxing.boxBoolean(set5.remove(agentLoop2));
                        }
                        HashMap<RunId, Set<AgentLoop>> map114 = childAgentRunner.active;
                        if (str3 != null) {
                            runId10 = RunId.box-impl(str3);
                        } else {
                            runId10 = runId;
                        }
                        set6 = map114.get(runId10);
                        if (set6 == null) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            HashMap<RunId, Set<AgentLoop>> map115 = childAgentRunner.active;
                            if (str3 != null) {
                                runId11 = RunId.box-impl(str3);
                            } else {
                                runId11 = runId;
                            }
                            map115.remove(runId11);
                        }
                        Unit unit11 = Unit.INSTANCE;
                        throw th;
                    }
                }
                coroutineContext = NonCancellable.INSTANCE;
                runId = null;
                anonymousClass3 = new AnonymousClass3(runSpec2, str3, null);
                c00002.L$0 = childAgentRunner;
                c00002.L$1 = str3;
                c00002.L$2 = agentLoop;
                c00002.L$3 = e;
                runId = null;
                c00002.L$4 = null;
                c00002.label = 2;
                if (BuildersKt.withContext(coroutineContext, anonymousClass3, c00002) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agentLoop2 = agentLoop;
                childAgentRunner = childAgentRunner;
                throw e;
            case 2:
                e = (CancellationException) c00002.L$3;
                agentLoop2 = (AgentLoop) c00002.L$2;
                str3 = (String) c00002.L$1;
                childAgentRunner = (ChildAgentRunner) c00002.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                    runId = null;
                    childAgentRunner = childAgentRunner;
                    throw e;
                } catch (Throwable th10) {
                    th = th10;
                    runId = null;
                    synchronized (childAgentRunner.active) {
                        HashMap<RunId, Set<AgentLoop>> map116 = childAgentRunner.active;
                        if (str3 != null) {
                            runId9 = RunId.box-impl(str3);
                        } else {
                            runId9 = runId;
                        }
                        set5 = map116.get(runId9);
                        if (set5 != null) {
                            Boxing.boxBoolean(set5.remove(agentLoop2));
                        }
                        HashMap<RunId, Set<AgentLoop>> map117 = childAgentRunner.active;
                        if (str3 != null) {
                            runId10 = RunId.box-impl(str3);
                        } else {
                            runId10 = runId;
                        }
                        set6 = map117.get(runId10);
                        if (set6 == null && set6.isEmpty()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            HashMap<RunId, Set<AgentLoop>> map118 = childAgentRunner.active;
                            if (str3 != null) {
                                runId11 = RunId.box-impl(str3);
                            } else {
                                runId11 = runId;
                            }
                            map118.remove(runId11);
                        }
                        Unit unit12 = Unit.INSTANCE;
                    }
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.child.ChildAgentRunner$spawn$3, reason: invalid class name */
    /* JADX INFO: compiled from: ChildRuns.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = GuardRules.MAX_CYCLE, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.child.ChildAgentRunner$spawn$3", f = "ChildRuns.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $parent;
        final /* synthetic */ RunSpec $spec;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(RunSpec runSpec, String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$spec = runSpec;
            this.$parent = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChildAgentRunner.this.new AnonymousClass3(this.$spec, this.$parent, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ChildAgentRunner.this.store.save(new ChildRecord(this.$spec.getId-EeC5-jE(), this.$parent, ChildPhase.Interrupted, ChildAgentRunner.INTERRUPTED, ((Number) ChildAgentRunner.this.clock.invoke()).longValue()));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: cancelAll-LN6NqYw, reason: not valid java name */
    public final void m0cancelAllLN6NqYw(String parent) {
        Iterable list;
        Intrinsics.checkNotNullParameter(parent, "parent");
        synchronized (this.active) {
            Set<AgentLoop> set = this.active.get(RunId.box-impl(parent));
            list = set != null ? CollectionsKt.toList(set) : null;
        }
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        Iterable $this$forEach$iv = list;
        for (Object element$iv : $this$forEach$iv) {
            AgentLoop p0 = (AgentLoop) element$iv;
            p0.cancel();
        }
    }
}
