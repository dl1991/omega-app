package com.mibot.core.agent;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.action.ActionExecutor;
import com.mibot.core.model.Author;
import com.mibot.core.model.Message;
import com.mibot.core.model.Part;
import com.mibot.core.model.Role;
import com.mibot.core.observation.Observation;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.record.RunEvent;
import com.mibot.core.record.RunSink;
import com.mibot.core.replay.ReplayOutcome;
import com.mibot.core.replay.Replayer;
import com.mibot.core.replay.Route;
import com.mibot.core.replay.RouteChoice;
import com.mibot.core.replay.RouteMatcher;
import com.mibot.core.replay.RouteStep;
import com.mibot.core.replay.RouteStore;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.Verb;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RouteReplay.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 42\u00020\u0001:\u00014Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\u0018\u001a\u00020\tJ>\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020\u001a2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0086@¢\u0006\u0002\u0010)J\u001e\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0086@¢\u0006\u0002\u0010/J*\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\u001a2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0007H\u0082@¢\u0006\u0002\u00103R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u00065"}, d2 = {"Lcom/mibot/core/agent/RouteReplay;", "", "routes", "Lcom/mibot/core/replay/RouteMatcher;", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "gate", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "show", "Lcom/mibot/core/agent/TaskState$Running;", "emit", "Lcom/mibot/core/record/RunEvent;", "clock", "Lkotlin/Function0;", "", "<init>", "(Lcom/mibot/core/replay/RouteMatcher;Lcom/mibot/core/tool/ToolDispatcher;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function1;", "replayed", "Lkotlin/Pair;", "Lcom/mibot/core/replay/Route;", "Lcom/mibot/core/replay/ReplayOutcome;", "reset", "dumpTool", "", "getDumpTool", "()Ljava/lang/String;", "run", "Lcom/mibot/core/observation/Place;", MainScreenWatch.KEY_TASK, "history", "", "Lcom/mibot/core/model/Message;", "executor", "Lcom/mibot/core/action/ActionExecutor;", "ctx", "Lcom/mibot/core/agent/ContextBuilder;", "track", "Lcom/mibot/core/agent/StepTrack;", "(Ljava/lang/String;Ljava/util/List;Lcom/mibot/core/action/ActionExecutor;Lcom/mibot/core/agent/ContextBuilder;Lcom/mibot/core/agent/StepTrack;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "noteResult", "end", "Lcom/mibot/core/agent/TaskState;", "outcome", "Lcom/mibot/core/agent/RunOutcome;", "(Lcom/mibot/core/agent/TaskState;Lcom/mibot/core/agent/RunOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "id", "change", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RouteReplay {
    public static final String REPLAY_NOTE = "按以往的做法操作";
    public static final int ROUTE_MISSES_TO_DISABLE = 2;
    private final Function0<Long> clock;
    private final Function1<RunEvent, Unit> emit;
    private final Function1<Continuation<? super Unit>, Object> gate;
    private Pair<Route, ? extends ReplayOutcome> replayed;
    private final RouteMatcher routes;
    private final Function1<TaskState.Running, Unit> show;
    private final ToolDispatcher tools;

    /* JADX INFO: renamed from: com.mibot.core.agent.RouteReplay$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: RouteReplay.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.RouteReplay", f = "RouteReplay.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4}, l = {55, 79, 81, 105, 118}, m = "run", n = {"this", "history", "executor", "ctx", "track", "this", "history", "ctx", "track", "choice", "this", "history", "ctx", "track", "choice", "out", "this", "history", "ctx", "track", "head", "this", "history", "track", "looked"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteReplay.this.run(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.RouteReplay$update$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RouteReplay.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.RouteReplay", f = "RouteReplay.kt", i = {}, l = {138}, m = "update", n = {}, s = {})
    static final class C11431 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C11431(Continuation<? super C11431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RouteReplay.this.update(null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RouteReplay(RouteMatcher routes, ToolDispatcher tools, Function1<? super Continuation<? super Unit>, ? extends Object> gate, Function1<? super TaskState.Running, Unit> show, Function1<? super RunEvent, Unit> emit, Function0<Long> clock) {
        Intrinsics.checkNotNullParameter(routes, "routes");
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(show, "show");
        Intrinsics.checkNotNullParameter(emit, "emit");
        Intrinsics.checkNotNullParameter(clock, "clock");
        this.routes = routes;
        this.tools = tools;
        this.gate = gate;
        this.show = show;
        this.emit = emit;
        this.clock = clock;
    }

    public final void reset() {
        this.replayed = null;
    }

    private final String getDumpTool() {
        String strNameOf = this.tools.getIndex().nameOf(Verb.ListElements, this.tools.getSurface());
        Intrinsics.checkNotNull(strNameOf);
        return strNameOf;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:101:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:121:0x052d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0532  */
    /* JADX WARN: Code duplicated, block: B:125:0x053c  */
    /* JADX WARN: Code duplicated, block: B:127:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:128:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:130:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:134:0x05c8 A[LOOP:0: B:132:0x05c2->B:134:0x05c8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x0611 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x0612  */
    /* JADX WARN: Code duplicated, block: B:141:0x0617  */
    /* JADX WARN: Code duplicated, block: B:143:0x0660  */
    /* JADX WARN: Code duplicated, block: B:146:0x0692  */
    /* JADX WARN: Code duplicated, block: B:147:0x0697  */
    /* JADX WARN: Code duplicated, block: B:152:0x069d  */
    /* JADX WARN: Code duplicated, block: B:178:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x012a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x012b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0194 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0195  */
    /* JADX WARN: Code duplicated, block: B:44:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0205  */
    /* JADX WARN: Code duplicated, block: B:55:0x026e  */
    /* JADX WARN: Code duplicated, block: B:56:0x029d  */
    /* JADX WARN: Code duplicated, block: B:58:0x02af  */
    /* JADX WARN: Code duplicated, block: B:60:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:63:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:67:0x0337  */
    /* JADX WARN: Code duplicated, block: B:70:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:71:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:73:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:75:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:79:0x040b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x040d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0410  */
    /* JADX WARN: Code duplicated, block: B:96:0x04a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x04a8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [T, com.mibot.core.agent.TaskState$Running] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object run(String task, List<Message> list, ActionExecutor actionExecutor, ContextBuilder contextBuilder, StepTrack stepTrack, Continuation<? super Place> continuation) {
        AnonymousClass1 anonymousClass1;
        RouteChoice routeChoice;
        RouteChoice choice;
        Object objRun;
        RouteChoice choice2;
        ContextBuilder ctx;
        final RouteReplay routeReplay;
        List<Message> list2;
        StepTrack track;
        final ReplayOutcome out;
        String id;
        Function1<? super Route, Route> function1;
        RouteReplay routeReplay2;
        List<Message> list3;
        ContextBuilder ctx2;
        ReplayOutcome out2;
        List<RouteStep> steps;
        Collection destination$iv$iv;
        int $i$f$mapIndexedTo;
        int index$iv$iv;
        String doneLines;
        Object obj;
        StepTrack track2;
        String str;
        boolean z;
        String str2;
        String it;
        String it2;
        String next;
        String str3;
        boolean z2;
        String head;
        RouteReplay routeReplay3;
        Object obj2;
        AnonymousClass1 anonymousClass2;
        StepTrack track3;
        RouteReplay routeReplay4;
        List<Message> list4;
        ContextBuilder ctx3;
        List<Message> list5;
        ContextBuilder ctx4;
        StepTrack track4;
        Object objExecuteRead;
        Object obj3;
        String head2;
        List<Message> list6;
        RouteReplay routeReplay5;
        ToolExecution toolExecution;
        ToolExecution looked;
        JsonObject content;
        JsonObject read;
        ToolExecution looked2;
        ToolExecution looked3;
        Object obj4;
        StepTrack track5;
        Iterable iterableEmptyList;
        Collection destination$iv$iv2;
        Object objImageNow;
        StepTrack track6;
        Pair pair;
        ContextBuilder ctx5;
        ActionExecutor executor;
        Object objWithContext;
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
        AnonymousClass1 anonymousClass3 = anonymousClass1;
        Object $result = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (anonymousClass3.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        routeReplay = this;
                        list2 = list;
                        ctx5 = contextBuilder;
                        executor = actionExecutor;
                        track = stepTrack;
                        try {
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            RouteReplay$run$choice$1 routeReplay$run$choice$1 = new RouteReplay$run$choice$1(routeReplay, task, null);
                            anonymousClass3.L$0 = routeReplay;
                            anonymousClass3.L$1 = list2;
                            anonymousClass3.L$2 = executor;
                            anonymousClass3.L$3 = ctx5;
                            anonymousClass3.L$4 = track;
                            anonymousClass3.label = 1;
                            objWithContext = BuildersKt.withContext(io2, routeReplay$run$choice$1, anonymousClass3);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            routeChoice = (RouteChoice) objWithContext;
                            if (routeChoice == null) {
                                return null;
                            }
                            choice = routeChoice;
                            int total = choice.getRoute().getSteps().size();
                            final Ref.ObjectRef running = new Ref.ObjectRef();
                            running.element = new TaskState.Running(0, REPLAY_NOTE, null, new RunProgress.Replay(1, total), null, null, null, 116, null);
                            routeReplay.show.invoke(running.element);
                            Replayer replayer = new Replayer(routeReplay.tools, executor, routeReplay.gate, new RunSink() { // from class: com.mibot.core.agent.RouteReplay$run$replayer$1
                                /* JADX WARN: Type inference failed for: r1v6, types: [T, com.mibot.core.agent.TaskState$Running] */
                                @Override // com.mibot.core.record.RunSink
                                public void event(RunEvent e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    this.this$0.emit.invoke(e);
                                    if ((e instanceof RunEvent.Replay) && ((RunEvent.Replay) e).getMatched() && ((RunEvent.Replay) e).getStep() < ((RunEvent.Replay) e).getTotal()) {
                                        running.element = TaskState.Running.copy$default(running.element, 0, null, null, new RunProgress.Replay(((RunEvent.Replay) e).getStep() + 1, ((RunEvent.Replay) e).getTotal()), null, null, null, 119, null);
                                        this.this$0.show.invoke(running.element);
                                    }
                                }

                                @Override // com.mibot.core.record.RunSink
                                public void media(int mediaId, byte[] png) {
                                    Intrinsics.checkNotNullParameter(png, "png");
                                }
                            }, routeReplay.clock);
                            anonymousClass3.L$0 = routeReplay;
                            anonymousClass3.L$1 = list2;
                            anonymousClass3.L$2 = ctx5;
                            anonymousClass3.L$3 = track;
                            anonymousClass3.L$4 = choice;
                            anonymousClass3.label = 2;
                            objRun = replayer.run(choice, anonymousClass3);
                            if (objRun == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            ContextBuilder contextBuilder2 = ctx5;
                            choice2 = choice;
                            ctx = contextBuilder2;
                            out = (ReplayOutcome) objRun;
                            routeReplay.replayed = TuplesKt.to(choice2.getRoute(), out);
                            id = choice2.getRoute().getId();
                            function1 = new Function1() { // from class: com.mibot.core.agent.RouteReplay$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    return RouteReplay.run$lambda$0(out, routeReplay, (Route) obj5);
                                }
                            };
                            anonymousClass3.L$0 = routeReplay;
                            anonymousClass3.L$1 = list2;
                            anonymousClass3.L$2 = ctx;
                            anonymousClass3.L$3 = track;
                            anonymousClass3.L$4 = choice2;
                            anonymousClass3.L$5 = out;
                            anonymousClass3.label = 3;
                            if (routeReplay.update(id, function1, anonymousClass3) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            routeReplay2 = routeReplay;
                            list3 = list2;
                            ctx2 = ctx;
                            out2 = out;
                            steps = choice2.getRoute().getSteps();
                            Iterable $this$mapIndexed$iv = CollectionsKt.take(steps, out2.getDone());
                            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
                            $i$f$mapIndexedTo = 0;
                            index$iv$iv = 0;
                            for (Object item$iv$iv : $this$mapIndexed$iv) {
                                int index$iv$iv2 = index$iv$iv + 1;
                                if (index$iv$iv < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                RouteStep st = (RouteStep) item$iv$iv;
                                destination$iv$iv.add((index$iv$iv + 1) + ". " + Replayer.INSTANCE.describe(st, choice2.getSlots()));
                                $i$f$mapIndexedTo = $i$f$mapIndexedTo;
                                index$iv$iv = index$iv$iv2;
                                $result = $result;
                            }
                            doneLines = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
                            if (out2 instanceof ReplayOutcome.Completed) {
                                str2 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", doneLines));
                                obj = coroutine_suspended;
                                track2 = track;
                                ctx2 = ctx2;
                                list3 = list3;
                                routeReplay2 = routeReplay2;
                            } else {
                                obj = coroutine_suspended;
                                track2 = track;
                                if (out2 instanceof ReplayOutcome.Diverged) {
                                    it = ((ReplayOutcome.Diverged) out2).getError();
                                    if (it != null) {
                                        it2 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", it));
                                    } else {
                                        it2 = null;
                                    }
                                    if (it2 == null) {
                                        it2 = "";
                                    }
                                    if (((ReplayOutcome.Diverged) out2).getExecuted()) {
                                        next = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone() + 1)), TuplesKt.to("expected", ((ReplayOutcome.Diverged) out2).getExpected()), TuplesKt.to("seen", ((ReplayOutcome.Diverged) out2).getSeen()), TuplesKt.to("error", it2));
                                    } else {
                                        next = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone() + 1)), TuplesKt.to("expected", ((ReplayOutcome.Diverged) out2).getExpected()), TuplesKt.to("seen", ((ReplayOutcome.Diverged) out2).getSeen()), TuplesKt.to("error", it2));
                                    }
                                    Feedback feedback = Feedback.INSTANCE;
                                    Pair<String, ? extends Object>[] pairArr = new Pair[4];
                                    pairArr[0] = TuplesKt.to("done", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone()));
                                    pairArr[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                    str3 = doneLines;
                                    if (str3.length() == 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        str3 = Feedback.INSTANCE.get("replay.no_steps");
                                    }
                                    pairArr[2] = TuplesKt.to("steps", str3);
                                    pairArr[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, next);
                                    str2 = feedback.format("replay.progress", pairArr);
                                } else {
                                    ctx2 = ctx2;
                                    list3 = list3;
                                    routeReplay2 = routeReplay2;
                                    if (out2 instanceof ReplayOutcome.StoppedForConfirmation) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Feedback feedback2 = Feedback.INSTANCE;
                                    Pair<String, ? extends Object>[] pairArr2 = new Pair[4];
                                    pairArr2[0] = TuplesKt.to("done", Boxing.boxInt(((ReplayOutcome.StoppedForConfirmation) out2).getDone()));
                                    pairArr2[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                    str = doneLines;
                                    if (str.length() == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        str = Feedback.INSTANCE.get("replay.no_steps");
                                    }
                                    pairArr2[2] = TuplesKt.to("steps", str);
                                    pairArr2[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.StoppedForConfirmation) out2).getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(((ReplayOutcome.StoppedForConfirmation) out2).getDone()), choice2.getSlots()))));
                                    str2 = feedback2.format("replay.progress", pairArr2);
                                }
                            }
                            head = str2;
                            routeReplay3 = routeReplay2;
                            try {
                                ToolDispatcher toolDispatcher = routeReplay3.tools;
                                Part.ToolCall toolCall = new Part.ToolCall("replay_handback", routeReplay3.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                                Integer numBoxInt = Boxing.boxInt(0);
                                anonymousClass2 = anonymousClass3;
                                try {
                                    try {
                                        anonymousClass2.L$0 = routeReplay3;
                                        list5 = list3;
                                        try {
                                            anonymousClass2.L$1 = list5;
                                            ctx4 = ctx2;
                                            try {
                                                anonymousClass2.L$2 = ctx4;
                                                track4 = track2;
                                                try {
                                                    anonymousClass2.L$3 = track4;
                                                    anonymousClass2.L$4 = head;
                                                    anonymousClass2.L$5 = null;
                                                    anonymousClass2.label = 4;
                                                    objExecuteRead = toolDispatcher.executeRead(toolCall, numBoxInt, anonymousClass2);
                                                    obj2 = obj;
                                                    if (objExecuteRead == obj2) {
                                                        return obj2;
                                                    }
                                                    obj3 = objExecuteRead;
                                                    track3 = track4;
                                                    routeReplay4 = routeReplay3;
                                                    list4 = list5;
                                                    ctx3 = ctx4;
                                                    try {
                                                        if (!Intrinsics.areEqual(((ToolExecution) obj3).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                                            obj3 = null;
                                                        }
                                                        toolExecution = (ToolExecution) obj3;
                                                        head2 = head;
                                                        list6 = list4;
                                                        routeReplay5 = routeReplay4;
                                                    } catch (Exception e) {
                                                        head2 = head;
                                                        list6 = list4;
                                                        routeReplay5 = routeReplay4;
                                                        toolExecution = null;
                                                    }
                                                    looked = toolExecution;
                                                    if (looked != null) {
                                                        content = looked.getContent();
                                                    } else {
                                                        content = null;
                                                    }
                                                    read = content;
                                                    if (read != null) {
                                                        obj4 = obj2;
                                                        track5 = track3;
                                                        AnonymousClass1 anonymousClass4 = anonymousClass2;
                                                        list6.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", routeReplay5.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika));
                                                        List<Message> list7 = list6;
                                                        Role role = Role.Tool;
                                                        String string = read.toString();
                                                        if (looked != null) {
                                                            iterableEmptyList = looked.getObservations();
                                                        } else {
                                                            iterableEmptyList = null;
                                                        }
                                                        if (iterableEmptyList == null) {
                                                            iterableEmptyList = CollectionsKt.emptyList();
                                                        }
                                                        Iterable $this$map$iv = iterableEmptyList;
                                                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                                        for (Object item$iv$iv2 : $this$map$iv) {
                                                            destination$iv$iv2.add(ObservationKt.getTag((Observation) item$iv$iv2));
                                                        }
                                                        list7.add(new Message(role, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string, false, (List) destination$iv$iv2)), Author.Mika));
                                                        ToolDispatcher toolDispatcher2 = routeReplay5.tools;
                                                        anonymousClass4.L$0 = routeReplay5;
                                                        anonymousClass4.L$1 = list6;
                                                        anonymousClass4.L$2 = track5;
                                                        looked2 = looked;
                                                        anonymousClass4.L$3 = looked2;
                                                        looked3 = null;
                                                        anonymousClass4.L$4 = null;
                                                        anonymousClass4.L$5 = null;
                                                        anonymousClass4.label = 5;
                                                        objImageNow = toolDispatcher2.imageNow(anonymousClass4);
                                                        if (objImageNow == obj4) {
                                                            return obj4;
                                                        }
                                                        track6 = track5;
                                                        pair = (Pair) objImageNow;
                                                        if (pair != null) {
                                                            byte[] png = (byte[]) pair.component1();
                                                            int shotId = ((Number) pair.component2()).intValue();
                                                            list6.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay5.tools.modelImage(png, Boxing.boxInt(shotId))}), Author.Mika));
                                                            Unit unit = Unit.INSTANCE;
                                                        }
                                                        track3 = track6;
                                                    } else {
                                                        looked2 = looked;
                                                        looked3 = null;
                                                        list6.add(ctx3.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                                        Unit unit2 = Unit.INSTANCE;
                                                    }
                                                    track3.markRecovery();
                                                    return looked2 != null ? looked2.getPlace() : looked3;
                                                } catch (Exception e2) {
                                                    obj2 = obj;
                                                    track3 = track4;
                                                    routeReplay4 = routeReplay3;
                                                    list4 = list5;
                                                    ctx3 = ctx4;
                                                    head2 = head;
                                                    list6 = list4;
                                                    routeReplay5 = routeReplay4;
                                                    toolExecution = null;
                                                    looked = toolExecution;
                                                    if (looked != null) {
                                                        content = looked.getContent();
                                                    } else {
                                                        content = null;
                                                    }
                                                    read = content;
                                                    if (read != null) {
                                                        obj4 = obj2;
                                                        track5 = track3;
                                                        AnonymousClass1 anonymousClass5 = anonymousClass2;
                                                        list6.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", routeReplay5.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika));
                                                        List<Message> list8 = list6;
                                                        Role role2 = Role.Tool;
                                                        String string2 = read.toString();
                                                        if (looked != null) {
                                                            iterableEmptyList = looked.getObservations();
                                                        } else {
                                                            iterableEmptyList = null;
                                                        }
                                                        if (iterableEmptyList == null) {
                                                            iterableEmptyList = CollectionsKt.emptyList();
                                                        }
                                                        Iterable $this$map$iv2 = iterableEmptyList;
                                                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                                                        while (r9.hasNext()) {
                                                            destination$iv$iv2.add(ObservationKt.getTag((Observation) item$iv$iv2));
                                                        }
                                                        list8.add(new Message(role2, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string2, false, (List) destination$iv$iv2)), Author.Mika));
                                                        ToolDispatcher toolDispatcher3 = routeReplay5.tools;
                                                        anonymousClass5.L$0 = routeReplay5;
                                                        anonymousClass5.L$1 = list6;
                                                        anonymousClass5.L$2 = track5;
                                                        looked2 = looked;
                                                        anonymousClass5.L$3 = looked2;
                                                        looked3 = null;
                                                        anonymousClass5.L$4 = null;
                                                        anonymousClass5.L$5 = null;
                                                        anonymousClass5.label = 5;
                                                        objImageNow = toolDispatcher3.imageNow(anonymousClass5);
                                                        if (objImageNow == obj4) {
                                                            return obj4;
                                                        }
                                                        track6 = track5;
                                                        pair = (Pair) objImageNow;
                                                        if (pair != null) {
                                                            byte[] png2 = (byte[]) pair.component1();
                                                            int shotId2 = ((Number) pair.component2()).intValue();
                                                            list6.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay5.tools.modelImage(png2, Boxing.boxInt(shotId2))}), Author.Mika));
                                                            Unit unit3 = Unit.INSTANCE;
                                                        }
                                                        track3 = track6;
                                                    } else {
                                                        looked2 = looked;
                                                        looked3 = null;
                                                        list6.add(ctx3.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                                        Unit unit4 = Unit.INSTANCE;
                                                    }
                                                    track3.markRecovery();
                                                    if (looked2 != null) {
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                obj2 = obj;
                                                track3 = track2;
                                                routeReplay4 = routeReplay3;
                                                list4 = list5;
                                                ctx3 = ctx4;
                                            }
                                        } catch (Exception e4) {
                                            obj2 = obj;
                                            track3 = track2;
                                            routeReplay4 = routeReplay3;
                                            list4 = list5;
                                            ctx3 = ctx2;
                                        }
                                    } catch (CancellationException e5) {
                                        throw e5;
                                    }
                                } catch (Exception e6) {
                                    obj2 = obj;
                                    track3 = track2;
                                    routeReplay4 = routeReplay3;
                                    list4 = list3;
                                    ctx3 = ctx2;
                                }
                            } catch (CancellationException e7) {
                                throw e7;
                            } catch (Exception e8) {
                                obj2 = obj;
                                anonymousClass2 = anonymousClass3;
                                track3 = track2;
                                routeReplay4 = routeReplay3;
                                list4 = list3;
                                ctx3 = ctx2;
                            }
                        } catch (CancellationException e9) {
                            throw e9;
                        }
                        break;
                    case 1:
                        track = (StepTrack) anonymousClass3.L$4;
                        ctx5 = (ContextBuilder) anonymousClass3.L$3;
                        executor = (ActionExecutor) anonymousClass3.L$2;
                        list2 = (List) anonymousClass3.L$1;
                        routeReplay = (RouteReplay) anonymousClass3.L$0;
                        ResultKt.throwOnFailure($result);
                        objWithContext = $result;
                        routeChoice = (RouteChoice) objWithContext;
                        if (routeChoice == null) {
                            return null;
                        }
                        choice = routeChoice;
                        int total2 = choice.getRoute().getSteps().size();
                        final Ref.ObjectRef<TaskState.Running> running2 = new Ref.ObjectRef();
                        running2.element = new TaskState.Running(0, REPLAY_NOTE, null, new RunProgress.Replay(1, total2), null, null, null, 116, null);
                        routeReplay.show.invoke(running2.element);
                        Replayer replayer2 = new Replayer(routeReplay.tools, executor, routeReplay.gate, new RunSink() { // from class: com.mibot.core.agent.RouteReplay$run$replayer$1
                            /* JADX WARN: Type inference failed for: r1v6, types: [T, com.mibot.core.agent.TaskState$Running] */
                            @Override // com.mibot.core.record.RunSink
                            public void event(RunEvent e10) {
                                Intrinsics.checkNotNullParameter(e10, "e");
                                this.this$0.emit.invoke(e10);
                                if ((e10 instanceof RunEvent.Replay) && ((RunEvent.Replay) e10).getMatched() && ((RunEvent.Replay) e10).getStep() < ((RunEvent.Replay) e10).getTotal()) {
                                    running2.element = TaskState.Running.copy$default(running2.element, 0, null, null, new RunProgress.Replay(((RunEvent.Replay) e10).getStep() + 1, ((RunEvent.Replay) e10).getTotal()), null, null, null, 119, null);
                                    this.this$0.show.invoke(running2.element);
                                }
                            }

                            @Override // com.mibot.core.record.RunSink
                            public void media(int mediaId, byte[] png3) {
                                Intrinsics.checkNotNullParameter(png3, "png");
                            }
                        }, routeReplay.clock);
                        anonymousClass3.L$0 = routeReplay;
                        anonymousClass3.L$1 = list2;
                        anonymousClass3.L$2 = ctx5;
                        anonymousClass3.L$3 = track;
                        anonymousClass3.L$4 = choice;
                        anonymousClass3.label = 2;
                        objRun = replayer2.run(choice, anonymousClass3);
                        if (objRun == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ContextBuilder contextBuilder3 = ctx5;
                        choice2 = choice;
                        ctx = contextBuilder3;
                        out = (ReplayOutcome) objRun;
                        routeReplay.replayed = TuplesKt.to(choice2.getRoute(), out);
                        id = choice2.getRoute().getId();
                        function1 = new Function1() { // from class: com.mibot.core.agent.RouteReplay$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return RouteReplay.run$lambda$0(out, routeReplay, (Route) obj5);
                            }
                        };
                        anonymousClass3.L$0 = routeReplay;
                        anonymousClass3.L$1 = list2;
                        anonymousClass3.L$2 = ctx;
                        anonymousClass3.L$3 = track;
                        anonymousClass3.L$4 = choice2;
                        anonymousClass3.L$5 = out;
                        anonymousClass3.label = 3;
                        if (routeReplay.update(id, function1, anonymousClass3) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        routeReplay2 = routeReplay;
                        list3 = list2;
                        ctx2 = ctx;
                        out2 = out;
                        steps = choice2.getRoute().getSteps();
                        Iterable $this$mapIndexed$iv2 = CollectionsKt.take(steps, out2.getDone());
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv2, 10));
                        $i$f$mapIndexedTo = 0;
                        index$iv$iv = 0;
                        while (r19.hasNext()) {
                            int index$iv$iv3 = index$iv$iv + 1;
                            if (index$iv$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            RouteStep st2 = (RouteStep) item$iv$iv;
                            destination$iv$iv.add((index$iv$iv + 1) + ". " + Replayer.INSTANCE.describe(st2, choice2.getSlots()));
                            $i$f$mapIndexedTo = $i$f$mapIndexedTo;
                            index$iv$iv = index$iv$iv3;
                            $result = $result;
                        }
                        doneLines = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (out2 instanceof ReplayOutcome.Completed) {
                            str2 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", doneLines));
                            obj = coroutine_suspended;
                            track2 = track;
                            ctx2 = ctx2;
                            list3 = list3;
                            routeReplay2 = routeReplay2;
                        } else {
                            obj = coroutine_suspended;
                            track2 = track;
                            if (out2 instanceof ReplayOutcome.Diverged) {
                                it = ((ReplayOutcome.Diverged) out2).getError();
                                if (it != null) {
                                    it2 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", it));
                                } else {
                                    it2 = null;
                                }
                                if (it2 == null) {
                                    it2 = "";
                                }
                                if (((ReplayOutcome.Diverged) out2).getExecuted()) {
                                    next = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone() + 1)), TuplesKt.to("expected", ((ReplayOutcome.Diverged) out2).getExpected()), TuplesKt.to("seen", ((ReplayOutcome.Diverged) out2).getSeen()), TuplesKt.to("error", it2));
                                } else {
                                    next = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone() + 1)), TuplesKt.to("expected", ((ReplayOutcome.Diverged) out2).getExpected()), TuplesKt.to("seen", ((ReplayOutcome.Diverged) out2).getSeen()), TuplesKt.to("error", it2));
                                }
                                Feedback feedback3 = Feedback.INSTANCE;
                                Pair<String, ? extends Object>[] pairArr3 = new Pair[4];
                                pairArr3[0] = TuplesKt.to("done", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone()));
                                pairArr3[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                str3 = doneLines;
                                if (str3.length() == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    str3 = Feedback.INSTANCE.get("replay.no_steps");
                                }
                                pairArr3[2] = TuplesKt.to("steps", str3);
                                pairArr3[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, next);
                                str2 = feedback3.format("replay.progress", pairArr3);
                            } else {
                                ctx2 = ctx2;
                                list3 = list3;
                                routeReplay2 = routeReplay2;
                                if (out2 instanceof ReplayOutcome.StoppedForConfirmation) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Feedback feedback4 = Feedback.INSTANCE;
                                Pair<String, ? extends Object>[] pairArr4 = new Pair[4];
                                pairArr4[0] = TuplesKt.to("done", Boxing.boxInt(((ReplayOutcome.StoppedForConfirmation) out2).getDone()));
                                pairArr4[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                str = doneLines;
                                if (str.length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    str = Feedback.INSTANCE.get("replay.no_steps");
                                }
                                pairArr4[2] = TuplesKt.to("steps", str);
                                pairArr4[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.StoppedForConfirmation) out2).getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(((ReplayOutcome.StoppedForConfirmation) out2).getDone()), choice2.getSlots()))));
                                str2 = feedback4.format("replay.progress", pairArr4);
                            }
                        }
                        head = str2;
                        routeReplay3 = routeReplay2;
                        ToolDispatcher toolDispatcher4 = routeReplay3.tools;
                        Part.ToolCall toolCall2 = new Part.ToolCall("replay_handback", routeReplay3.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                        Integer numBoxInt2 = Boxing.boxInt(0);
                        anonymousClass2 = anonymousClass3;
                        anonymousClass2.L$0 = routeReplay3;
                        list5 = list3;
                        anonymousClass2.L$1 = list5;
                        ctx4 = ctx2;
                        anonymousClass2.L$2 = ctx4;
                        track4 = track2;
                        anonymousClass2.L$3 = track4;
                        anonymousClass2.L$4 = head;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.label = 4;
                        objExecuteRead = toolDispatcher4.executeRead(toolCall2, numBoxInt2, anonymousClass2);
                        obj2 = obj;
                        if (objExecuteRead == obj2) {
                            return obj2;
                        }
                        obj3 = objExecuteRead;
                        track3 = track4;
                        routeReplay4 = routeReplay3;
                        list4 = list5;
                        ctx3 = ctx4;
                        if (!Intrinsics.areEqual(((ToolExecution) obj3).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            obj3 = null;
                        }
                        toolExecution = (ToolExecution) obj3;
                        head2 = head;
                        list6 = list4;
                        routeReplay5 = routeReplay4;
                        looked = toolExecution;
                        if (looked != null) {
                            content = looked.getContent();
                        } else {
                            content = null;
                        }
                        read = content;
                        if (read != null) {
                            obj4 = obj2;
                            track5 = track3;
                            AnonymousClass1 anonymousClass6 = anonymousClass2;
                            list6.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", routeReplay5.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika));
                            List<Message> list9 = list6;
                            Role role3 = Role.Tool;
                            String string3 = read.toString();
                            if (looked != null) {
                                iterableEmptyList = looked.getObservations();
                            } else {
                                iterableEmptyList = null;
                            }
                            if (iterableEmptyList == null) {
                                iterableEmptyList = CollectionsKt.emptyList();
                            }
                            Iterable $this$map$iv3 = iterableEmptyList;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                            while (r9.hasNext()) {
                                destination$iv$iv2.add(ObservationKt.getTag((Observation) item$iv$iv2));
                            }
                            list9.add(new Message(role3, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string3, false, (List) destination$iv$iv2)), Author.Mika));
                            ToolDispatcher toolDispatcher5 = routeReplay5.tools;
                            anonymousClass6.L$0 = routeReplay5;
                            anonymousClass6.L$1 = list6;
                            anonymousClass6.L$2 = track5;
                            looked2 = looked;
                            anonymousClass6.L$3 = looked2;
                            looked3 = null;
                            anonymousClass6.L$4 = null;
                            anonymousClass6.L$5 = null;
                            anonymousClass6.label = 5;
                            objImageNow = toolDispatcher5.imageNow(anonymousClass6);
                            if (objImageNow == obj4) {
                                return obj4;
                            }
                            track6 = track5;
                            pair = (Pair) objImageNow;
                            if (pair != null) {
                                byte[] png3 = (byte[]) pair.component1();
                                int shotId3 = ((Number) pair.component2()).intValue();
                                list6.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay5.tools.modelImage(png3, Boxing.boxInt(shotId3))}), Author.Mika));
                                Unit unit5 = Unit.INSTANCE;
                            }
                            track3 = track6;
                        } else {
                            looked2 = looked;
                            looked3 = null;
                            list6.add(ctx3.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                            Unit unit6 = Unit.INSTANCE;
                        }
                        track3.markRecovery();
                        if (looked2 != null) {
                        }
                    case 2:
                        RouteChoice choice3 = (RouteChoice) anonymousClass3.L$4;
                        track = (StepTrack) anonymousClass3.L$3;
                        ContextBuilder ctx6 = (ContextBuilder) anonymousClass3.L$2;
                        list2 = (List) anonymousClass3.L$1;
                        routeReplay = (RouteReplay) anonymousClass3.L$0;
                        ResultKt.throwOnFailure($result);
                        objRun = $result;
                        choice2 = choice3;
                        ctx = ctx6;
                        out = (ReplayOutcome) objRun;
                        routeReplay.replayed = TuplesKt.to(choice2.getRoute(), out);
                        id = choice2.getRoute().getId();
                        function1 = new Function1() { // from class: com.mibot.core.agent.RouteReplay$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj5) {
                                return RouteReplay.run$lambda$0(out, routeReplay, (Route) obj5);
                            }
                        };
                        anonymousClass3.L$0 = routeReplay;
                        anonymousClass3.L$1 = list2;
                        anonymousClass3.L$2 = ctx;
                        anonymousClass3.L$3 = track;
                        anonymousClass3.L$4 = choice2;
                        anonymousClass3.L$5 = out;
                        anonymousClass3.label = 3;
                        if (routeReplay.update(id, function1, anonymousClass3) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        routeReplay2 = routeReplay;
                        list3 = list2;
                        ctx2 = ctx;
                        out2 = out;
                        steps = choice2.getRoute().getSteps();
                        Iterable $this$mapIndexed$iv3 = CollectionsKt.take(steps, out2.getDone());
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv3, 10));
                        $i$f$mapIndexedTo = 0;
                        index$iv$iv = 0;
                        while (r19.hasNext()) {
                            int index$iv$iv4 = index$iv$iv + 1;
                            if (index$iv$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            RouteStep st3 = (RouteStep) item$iv$iv;
                            destination$iv$iv.add((index$iv$iv + 1) + ". " + Replayer.INSTANCE.describe(st3, choice2.getSlots()));
                            $i$f$mapIndexedTo = $i$f$mapIndexedTo;
                            index$iv$iv = index$iv$iv4;
                            $result = $result;
                        }
                        doneLines = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (out2 instanceof ReplayOutcome.Completed) {
                            str2 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", doneLines));
                            obj = coroutine_suspended;
                            track2 = track;
                            ctx2 = ctx2;
                            list3 = list3;
                            routeReplay2 = routeReplay2;
                        } else {
                            obj = coroutine_suspended;
                            track2 = track;
                            if (out2 instanceof ReplayOutcome.Diverged) {
                                it = ((ReplayOutcome.Diverged) out2).getError();
                                if (it != null) {
                                    it2 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", it));
                                } else {
                                    it2 = null;
                                }
                                if (it2 == null) {
                                    it2 = "";
                                }
                                if (((ReplayOutcome.Diverged) out2).getExecuted()) {
                                    next = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone() + 1)), TuplesKt.to("expected", ((ReplayOutcome.Diverged) out2).getExpected()), TuplesKt.to("seen", ((ReplayOutcome.Diverged) out2).getSeen()), TuplesKt.to("error", it2));
                                } else {
                                    next = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone() + 1)), TuplesKt.to("expected", ((ReplayOutcome.Diverged) out2).getExpected()), TuplesKt.to("seen", ((ReplayOutcome.Diverged) out2).getSeen()), TuplesKt.to("error", it2));
                                }
                                Feedback feedback5 = Feedback.INSTANCE;
                                Pair<String, ? extends Object>[] pairArr5 = new Pair[4];
                                pairArr5[0] = TuplesKt.to("done", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone()));
                                pairArr5[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                str3 = doneLines;
                                if (str3.length() == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    str3 = Feedback.INSTANCE.get("replay.no_steps");
                                }
                                pairArr5[2] = TuplesKt.to("steps", str3);
                                pairArr5[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, next);
                                str2 = feedback5.format("replay.progress", pairArr5);
                            } else {
                                ctx2 = ctx2;
                                list3 = list3;
                                routeReplay2 = routeReplay2;
                                if (out2 instanceof ReplayOutcome.StoppedForConfirmation) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Feedback feedback6 = Feedback.INSTANCE;
                                Pair<String, ? extends Object>[] pairArr6 = new Pair[4];
                                pairArr6[0] = TuplesKt.to("done", Boxing.boxInt(((ReplayOutcome.StoppedForConfirmation) out2).getDone()));
                                pairArr6[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                str = doneLines;
                                if (str.length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    str = Feedback.INSTANCE.get("replay.no_steps");
                                }
                                pairArr6[2] = TuplesKt.to("steps", str);
                                pairArr6[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.StoppedForConfirmation) out2).getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(((ReplayOutcome.StoppedForConfirmation) out2).getDone()), choice2.getSlots()))));
                                str2 = feedback6.format("replay.progress", pairArr6);
                            }
                        }
                        head = str2;
                        routeReplay3 = routeReplay2;
                        ToolDispatcher toolDispatcher6 = routeReplay3.tools;
                        Part.ToolCall toolCall3 = new Part.ToolCall("replay_handback", routeReplay3.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                        Integer numBoxInt3 = Boxing.boxInt(0);
                        anonymousClass2 = anonymousClass3;
                        anonymousClass2.L$0 = routeReplay3;
                        list5 = list3;
                        anonymousClass2.L$1 = list5;
                        ctx4 = ctx2;
                        anonymousClass2.L$2 = ctx4;
                        track4 = track2;
                        anonymousClass2.L$3 = track4;
                        anonymousClass2.L$4 = head;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.label = 4;
                        objExecuteRead = toolDispatcher6.executeRead(toolCall3, numBoxInt3, anonymousClass2);
                        obj2 = obj;
                        if (objExecuteRead == obj2) {
                            return obj2;
                        }
                        obj3 = objExecuteRead;
                        track3 = track4;
                        routeReplay4 = routeReplay3;
                        list4 = list5;
                        ctx3 = ctx4;
                        if (!Intrinsics.areEqual(((ToolExecution) obj3).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            obj3 = null;
                        }
                        toolExecution = (ToolExecution) obj3;
                        head2 = head;
                        list6 = list4;
                        routeReplay5 = routeReplay4;
                        looked = toolExecution;
                        if (looked != null) {
                            content = looked.getContent();
                        } else {
                            content = null;
                        }
                        read = content;
                        if (read != null) {
                            obj4 = obj2;
                            track5 = track3;
                            AnonymousClass1 anonymousClass7 = anonymousClass2;
                            list6.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", routeReplay5.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika));
                            List<Message> list10 = list6;
                            Role role4 = Role.Tool;
                            String string4 = read.toString();
                            if (looked != null) {
                                iterableEmptyList = looked.getObservations();
                            } else {
                                iterableEmptyList = null;
                            }
                            if (iterableEmptyList == null) {
                                iterableEmptyList = CollectionsKt.emptyList();
                            }
                            Iterable $this$map$iv4 = iterableEmptyList;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                            while (r9.hasNext()) {
                                destination$iv$iv2.add(ObservationKt.getTag((Observation) item$iv$iv2));
                            }
                            list10.add(new Message(role4, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string4, false, (List) destination$iv$iv2)), Author.Mika));
                            ToolDispatcher toolDispatcher7 = routeReplay5.tools;
                            anonymousClass7.L$0 = routeReplay5;
                            anonymousClass7.L$1 = list6;
                            anonymousClass7.L$2 = track5;
                            looked2 = looked;
                            anonymousClass7.L$3 = looked2;
                            looked3 = null;
                            anonymousClass7.L$4 = null;
                            anonymousClass7.L$5 = null;
                            anonymousClass7.label = 5;
                            objImageNow = toolDispatcher7.imageNow(anonymousClass7);
                            if (objImageNow == obj4) {
                                return obj4;
                            }
                            track6 = track5;
                            pair = (Pair) objImageNow;
                            if (pair != null) {
                                byte[] png4 = (byte[]) pair.component1();
                                int shotId4 = ((Number) pair.component2()).intValue();
                                list6.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay5.tools.modelImage(png4, Boxing.boxInt(shotId4))}), Author.Mika));
                                Unit unit7 = Unit.INSTANCE;
                            }
                            track3 = track6;
                        } else {
                            looked2 = looked;
                            looked3 = null;
                            list6.add(ctx3.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                            Unit unit8 = Unit.INSTANCE;
                        }
                        track3.markRecovery();
                        if (looked2 != null) {
                        }
                    case 3:
                        out2 = (ReplayOutcome) anonymousClass3.L$5;
                        choice2 = (RouteChoice) anonymousClass3.L$4;
                        StepTrack track7 = (StepTrack) anonymousClass3.L$3;
                        ContextBuilder ctx7 = (ContextBuilder) anonymousClass3.L$2;
                        List<Message> list11 = (List) anonymousClass3.L$1;
                        RouteReplay routeReplay6 = (RouteReplay) anonymousClass3.L$0;
                        ResultKt.throwOnFailure($result);
                        routeReplay2 = routeReplay6;
                        track = track7;
                        ctx2 = ctx7;
                        list3 = list11;
                        steps = choice2.getRoute().getSteps();
                        Iterable $this$mapIndexed$iv4 = CollectionsKt.take(steps, out2.getDone());
                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv4, 10));
                        $i$f$mapIndexedTo = 0;
                        index$iv$iv = 0;
                        while (r19.hasNext()) {
                            int index$iv$iv5 = index$iv$iv + 1;
                            if (index$iv$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            RouteStep st4 = (RouteStep) item$iv$iv;
                            destination$iv$iv.add((index$iv$iv + 1) + ". " + Replayer.INSTANCE.describe(st4, choice2.getSlots()));
                            $i$f$mapIndexedTo = $i$f$mapIndexedTo;
                            index$iv$iv = index$iv$iv5;
                            $result = $result;
                        }
                        doneLines = CollectionsKt.joinToString$default((List) destination$iv$iv, StringUtils.LF, null, null, 0, null, null, 62, null);
                        if (out2 instanceof ReplayOutcome.Completed) {
                            str2 = Feedback.INSTANCE.format("replay.completed", TuplesKt.to("total", Boxing.boxInt(steps.size())), TuplesKt.to("steps", doneLines));
                            obj = coroutine_suspended;
                            track2 = track;
                            ctx2 = ctx2;
                            list3 = list3;
                            routeReplay2 = routeReplay2;
                        } else {
                            obj = coroutine_suspended;
                            track2 = track;
                            if (out2 instanceof ReplayOutcome.Diverged) {
                                it = ((ReplayOutcome.Diverged) out2).getError();
                                if (it != null) {
                                    it2 = Feedback.INSTANCE.format("replay.error_code", TuplesKt.to("code", it));
                                } else {
                                    it2 = null;
                                }
                                if (it2 == null) {
                                    it2 = "";
                                }
                                if (((ReplayOutcome.Diverged) out2).getExecuted()) {
                                    next = Feedback.INSTANCE.format("replay.diverged_executed", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone() + 1)), TuplesKt.to("expected", ((ReplayOutcome.Diverged) out2).getExpected()), TuplesKt.to("seen", ((ReplayOutcome.Diverged) out2).getSeen()), TuplesKt.to("error", it2));
                                } else {
                                    next = Feedback.INSTANCE.format("replay.diverged_skipped", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone() + 1)), TuplesKt.to("expected", ((ReplayOutcome.Diverged) out2).getExpected()), TuplesKt.to("seen", ((ReplayOutcome.Diverged) out2).getSeen()), TuplesKt.to("error", it2));
                                }
                                Feedback feedback7 = Feedback.INSTANCE;
                                Pair<String, ? extends Object>[] pairArr7 = new Pair[4];
                                pairArr7[0] = TuplesKt.to("done", Boxing.boxInt(((ReplayOutcome.Diverged) out2).getDone()));
                                pairArr7[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                str3 = doneLines;
                                if (str3.length() == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    str3 = Feedback.INSTANCE.get("replay.no_steps");
                                }
                                pairArr7[2] = TuplesKt.to("steps", str3);
                                pairArr7[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, next);
                                str2 = feedback7.format("replay.progress", pairArr7);
                            } else {
                                ctx2 = ctx2;
                                list3 = list3;
                                routeReplay2 = routeReplay2;
                                if (out2 instanceof ReplayOutcome.StoppedForConfirmation) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                Feedback feedback8 = Feedback.INSTANCE;
                                Pair<String, ? extends Object>[] pairArr8 = new Pair[4];
                                pairArr8[0] = TuplesKt.to("done", Boxing.boxInt(((ReplayOutcome.StoppedForConfirmation) out2).getDone()));
                                pairArr8[1] = TuplesKt.to("total", Boxing.boxInt(steps.size()));
                                str = doneLines;
                                if (str.length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    str = Feedback.INSTANCE.get("replay.no_steps");
                                }
                                pairArr8[2] = TuplesKt.to("steps", str);
                                pairArr8[3] = TuplesKt.to(HelperHandoff.KEY_NEXT, Feedback.INSTANCE.format("replay.stopped", TuplesKt.to("step", Boxing.boxInt(((ReplayOutcome.StoppedForConfirmation) out2).getDone() + 1)), TuplesKt.to("action", Replayer.INSTANCE.describe(steps.get(((ReplayOutcome.StoppedForConfirmation) out2).getDone()), choice2.getSlots()))));
                                str2 = feedback8.format("replay.progress", pairArr8);
                            }
                        }
                        head = str2;
                        routeReplay3 = routeReplay2;
                        ToolDispatcher toolDispatcher8 = routeReplay3.tools;
                        Part.ToolCall toolCall4 = new Part.ToolCall("replay_handback", routeReplay3.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null);
                        Integer numBoxInt4 = Boxing.boxInt(0);
                        anonymousClass2 = anonymousClass3;
                        anonymousClass2.L$0 = routeReplay3;
                        list5 = list3;
                        anonymousClass2.L$1 = list5;
                        ctx4 = ctx2;
                        anonymousClass2.L$2 = ctx4;
                        track4 = track2;
                        anonymousClass2.L$3 = track4;
                        anonymousClass2.L$4 = head;
                        anonymousClass2.L$5 = null;
                        anonymousClass2.label = 4;
                        objExecuteRead = toolDispatcher8.executeRead(toolCall4, numBoxInt4, anonymousClass2);
                        obj2 = obj;
                        if (objExecuteRead == obj2) {
                            return obj2;
                        }
                        obj3 = objExecuteRead;
                        track3 = track4;
                        routeReplay4 = routeReplay3;
                        list4 = list5;
                        ctx3 = ctx4;
                        if (!Intrinsics.areEqual(((ToolExecution) obj3).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                            obj3 = null;
                        }
                        toolExecution = (ToolExecution) obj3;
                        head2 = head;
                        list6 = list4;
                        routeReplay5 = routeReplay4;
                        looked = toolExecution;
                        if (looked != null) {
                            content = looked.getContent();
                        } else {
                            content = null;
                        }
                        read = content;
                        if (read != null) {
                            obj4 = obj2;
                            track5 = track3;
                            AnonymousClass1 anonymousClass8 = anonymousClass2;
                            list6.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", routeReplay5.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika));
                            List<Message> list12 = list6;
                            Role role5 = Role.Tool;
                            String string5 = read.toString();
                            if (looked != null) {
                                iterableEmptyList = looked.getObservations();
                            } else {
                                iterableEmptyList = null;
                            }
                            if (iterableEmptyList == null) {
                                iterableEmptyList = CollectionsKt.emptyList();
                            }
                            Iterable $this$map$iv5 = iterableEmptyList;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                            while (r9.hasNext()) {
                                destination$iv$iv2.add(ObservationKt.getTag((Observation) item$iv$iv2));
                            }
                            list12.add(new Message(role5, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string5, false, (List) destination$iv$iv2)), Author.Mika));
                            ToolDispatcher toolDispatcher9 = routeReplay5.tools;
                            anonymousClass8.L$0 = routeReplay5;
                            anonymousClass8.L$1 = list6;
                            anonymousClass8.L$2 = track5;
                            looked2 = looked;
                            anonymousClass8.L$3 = looked2;
                            looked3 = null;
                            anonymousClass8.L$4 = null;
                            anonymousClass8.L$5 = null;
                            anonymousClass8.label = 5;
                            objImageNow = toolDispatcher9.imageNow(anonymousClass8);
                            if (objImageNow == obj4) {
                                return obj4;
                            }
                            track6 = track5;
                            pair = (Pair) objImageNow;
                            if (pair != null) {
                                byte[] png5 = (byte[]) pair.component1();
                                int shotId5 = ((Number) pair.component2()).intValue();
                                list6.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay5.tools.modelImage(png5, Boxing.boxInt(shotId5))}), Author.Mika));
                                Unit unit9 = Unit.INSTANCE;
                            }
                            track3 = track6;
                        } else {
                            looked2 = looked;
                            looked3 = null;
                            list6.add(ctx3.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                            Unit unit10 = Unit.INSTANCE;
                        }
                        track3.markRecovery();
                        if (looked2 != null) {
                        }
                    case 4:
                        head = (String) anonymousClass3.L$4;
                        track3 = (StepTrack) anonymousClass3.L$3;
                        ctx3 = (ContextBuilder) anonymousClass3.L$2;
                        list4 = (List) anonymousClass3.L$1;
                        routeReplay4 = (RouteReplay) anonymousClass3.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            anonymousClass2 = anonymousClass3;
                            obj2 = coroutine_suspended;
                            obj3 = $result;
                            if (!Intrinsics.areEqual(((ToolExecution) obj3).getContent().get((Object) "ok"), JsonElementKt.JsonPrimitive(Boxing.boxBoolean(true)))) {
                                obj3 = null;
                            }
                            toolExecution = (ToolExecution) obj3;
                            head2 = head;
                            list6 = list4;
                            routeReplay5 = routeReplay4;
                        } catch (CancellationException e10) {
                            throw e10;
                        } catch (Exception e11) {
                            anonymousClass2 = anonymousClass3;
                            obj2 = coroutine_suspended;
                            head2 = head;
                            list6 = list4;
                            routeReplay5 = routeReplay4;
                            toolExecution = null;
                            looked = toolExecution;
                            if (looked != null) {
                                content = looked.getContent();
                            } else {
                                content = null;
                            }
                            read = content;
                            if (read != null) {
                                obj4 = obj2;
                                track5 = track3;
                                AnonymousClass1 anonymousClass9 = anonymousClass2;
                                list6.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", routeReplay5.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika));
                                List<Message> list13 = list6;
                                Role role6 = Role.Tool;
                                String string6 = read.toString();
                                if (looked != null) {
                                    iterableEmptyList = looked.getObservations();
                                } else {
                                    iterableEmptyList = null;
                                }
                                if (iterableEmptyList == null) {
                                    iterableEmptyList = CollectionsKt.emptyList();
                                }
                                Iterable $this$map$iv6 = iterableEmptyList;
                                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv6, 10));
                                while (r9.hasNext()) {
                                    destination$iv$iv2.add(ObservationKt.getTag((Observation) item$iv$iv2));
                                }
                                list13.add(new Message(role6, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string6, false, (List) destination$iv$iv2)), Author.Mika));
                                ToolDispatcher toolDispatcher10 = routeReplay5.tools;
                                anonymousClass9.L$0 = routeReplay5;
                                anonymousClass9.L$1 = list6;
                                anonymousClass9.L$2 = track5;
                                looked2 = looked;
                                anonymousClass9.L$3 = looked2;
                                looked3 = null;
                                anonymousClass9.L$4 = null;
                                anonymousClass9.L$5 = null;
                                anonymousClass9.label = 5;
                                objImageNow = toolDispatcher10.imageNow(anonymousClass9);
                                if (objImageNow == obj4) {
                                    return obj4;
                                }
                                track6 = track5;
                                pair = (Pair) objImageNow;
                                if (pair != null) {
                                    byte[] png6 = (byte[]) pair.component1();
                                    int shotId6 = ((Number) pair.component2()).intValue();
                                    list6.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay5.tools.modelImage(png6, Boxing.boxInt(shotId6))}), Author.Mika));
                                    Unit unit11 = Unit.INSTANCE;
                                }
                                track3 = track6;
                            } else {
                                looked2 = looked;
                                looked3 = null;
                                list6.add(ctx3.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                                Unit unit12 = Unit.INSTANCE;
                            }
                            track3.markRecovery();
                            if (looked2 != null) {
                            }
                        }
                        looked = toolExecution;
                        if (looked != null) {
                            content = looked.getContent();
                        } else {
                            content = null;
                        }
                        read = content;
                        if (read != null) {
                            obj4 = obj2;
                            track5 = track3;
                            AnonymousClass1 anonymousClass10 = anonymousClass2;
                            list6.add(new Message(Role.Assistant, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_SCREEN_HEADER()))), new Part.ToolCall("replay_handback", routeReplay5.getDumpTool(), "{}", (String) null, 8, (DefaultConstructorMarker) null)}), Author.Mika));
                            List<Message> list14 = list6;
                            Role role7 = Role.Tool;
                            String string7 = read.toString();
                            if (looked != null) {
                                iterableEmptyList = looked.getObservations();
                            } else {
                                iterableEmptyList = null;
                            }
                            if (iterableEmptyList == null) {
                                iterableEmptyList = CollectionsKt.emptyList();
                            }
                            Iterable $this$map$iv7 = iterableEmptyList;
                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv7, 10));
                            while (r9.hasNext()) {
                                destination$iv$iv2.add(ObservationKt.getTag((Observation) item$iv$iv2));
                            }
                            list14.add(new Message(role7, CollectionsKt.listOf(new Part.ToolResult("replay_handback", string7, false, (List) destination$iv$iv2)), Author.Mika));
                            ToolDispatcher toolDispatcher11 = routeReplay5.tools;
                            anonymousClass10.L$0 = routeReplay5;
                            anonymousClass10.L$1 = list6;
                            anonymousClass10.L$2 = track5;
                            looked2 = looked;
                            anonymousClass10.L$3 = looked2;
                            looked3 = null;
                            anonymousClass10.L$4 = null;
                            anonymousClass10.L$5 = null;
                            anonymousClass10.label = 5;
                            objImageNow = toolDispatcher11.imageNow(anonymousClass10);
                            if (objImageNow == obj4) {
                                return obj4;
                            }
                            track6 = track5;
                            pair = (Pair) objImageNow;
                            if (pair != null) {
                                byte[] png7 = (byte[]) pair.component1();
                                int shotId7 = ((Number) pair.component2()).intValue();
                                list6.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay5.tools.modelImage(png7, Boxing.boxInt(shotId7))}), Author.Mika));
                                Unit unit13 = Unit.INSTANCE;
                            }
                            track3 = track6;
                        } else {
                            looked2 = looked;
                            looked3 = null;
                            list6.add(ctx3.notice(RouteReplayKt.getREPLAY_SOURCE(), Feedback.INSTANCE.format("replay.handback", TuplesKt.to("head", head2), TuplesKt.to(AppsAfterTask.KEY_NOTE, RouteReplayKt.getREPLAY_NO_SCREEN()))));
                            Unit unit14 = Unit.INSTANCE;
                        }
                        track3.markRecovery();
                        if (looked2 != null) {
                        }
                    case 5:
                        ToolExecution looked4 = (ToolExecution) anonymousClass3.L$3;
                        track6 = (StepTrack) anonymousClass3.L$2;
                        list6 = (List) anonymousClass3.L$1;
                        routeReplay5 = (RouteReplay) anonymousClass3.L$0;
                        ResultKt.throwOnFailure($result);
                        looked2 = looked4;
                        objImageNow = $result;
                        looked3 = null;
                        pair = (Pair) objImageNow;
                        if (pair != null) {
                            byte[] png8 = (byte[]) pair.component1();
                            int shotId8 = ((Number) pair.component2()).intValue();
                            list6.add(new Message(Role.User, CollectionsKt.listOf((Object[]) new Part[]{new Part.Text(Feedback.INSTANCE.get("action_frame_note")), routeReplay5.tools.modelImage(png8, Boxing.boxInt(shotId8))}), Author.Mika));
                            Unit unit15 = Unit.INSTANCE;
                        }
                        track3 = track6;
                        track3.markRecovery();
                        if (looked2 != null) {
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e12) {
                throw e12;
            }
        } catch (Exception e13) {
            routeChoice = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Route run$lambda$0(ReplayOutcome $out, RouteReplay this$0, Route r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (!($out instanceof ReplayOutcome.Diverged)) {
            return r.copy((1983 & 1) != 0 ? r.id : null, (1983 & 2) != 0 ? r.template : null, (1983 & 4) != 0 ? r.slots : 0, (1983 & 8) != 0 ? r.packages : null, (1983 & 16) != 0 ? r.appVersions : null, (1983 & 32) != 0 ? r.steps : null, (1983 & 64) != 0 ? r.successes : 0, (1983 & 128) != 0 ? r.consecutiveMisses : 0, (1983 & 256) != 0 ? r.missStep : null, (1983 & 512) != 0 ? r.disabled : false, (1983 & 1024) != 0 ? r.lastUsedMs : this$0.clock.invoke().longValue());
        }
        Integer missStep = r.getMissStep();
        int misses = (missStep != null && missStep.intValue() == ((ReplayOutcome.Diverged) $out).getDone()) ? r.getConsecutiveMisses() + 1 : 1;
        return r.copy((1983 & 1) != 0 ? r.id : null, (1983 & 2) != 0 ? r.template : null, (1983 & 4) != 0 ? r.slots : 0, (1983 & 8) != 0 ? r.packages : null, (1983 & 16) != 0 ? r.appVersions : null, (1983 & 32) != 0 ? r.steps : null, (1983 & 64) != 0 ? r.successes : 0, (1983 & 128) != 0 ? r.consecutiveMisses : misses, (1983 & 256) != 0 ? r.missStep : Integer.valueOf(((ReplayOutcome.Diverged) $out).getDone()), (1983 & 512) != 0 ? r.disabled : r.getDisabled() || misses >= 2, (1983 & 1024) != 0 ? r.lastUsedMs : this$0.clock.invoke().longValue());
    }

    public final Object noteResult(TaskState end, RunOutcome outcome, Continuation<? super Unit> continuation) {
        Pair<Route, ? extends ReplayOutcome> pair = this.replayed;
        if (pair == null) {
            return Unit.INSTANCE;
        }
        Route route = pair.component1();
        ReplayOutcome out = pair.component2();
        if (!(out instanceof ReplayOutcome.Completed) || !LearnGate.INSTANCE.done(end, outcome)) {
            return Unit.INSTANCE;
        }
        Object objUpdate = update(route.getId(), new Function1() { // from class: com.mibot.core.agent.RouteReplay$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RouteReplay.noteResult$lambda$8((Route) obj);
            }
        }, continuation);
        return objUpdate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdate : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Route noteResult$lambda$8(Route it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy((1983 & 1) != 0 ? it.id : null, (1983 & 2) != 0 ? it.template : null, (1983 & 4) != 0 ? it.slots : 0, (1983 & 8) != 0 ? it.packages : null, (1983 & 16) != 0 ? it.appVersions : null, (1983 & 32) != 0 ? it.steps : null, (1983 & 64) != 0 ? it.successes : it.getSuccesses() + 1, (1983 & 128) != 0 ? it.consecutiveMisses : 0, (1983 & 256) != 0 ? it.missStep : null, (1983 & 512) != 0 ? it.disabled : false, (1983 & 1024) != 0 ? it.lastUsedMs : 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object update(String id, Function1<? super Route, Route> function1, Continuation<? super Unit> continuation) {
        C11431 c11431;
        if (continuation instanceof C11431) {
            c11431 = (C11431) continuation;
            if ((c11431.label & Integer.MIN_VALUE) != 0) {
                c11431.label -= Integer.MIN_VALUE;
            } else {
                c11431 = new C11431(continuation);
            }
        } else {
            c11431 = new C11431(continuation);
        }
        Object $result = c11431.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c11431.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    RouteStore store = this.routes.getStore();
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(store, id, function1, null);
                    c11431.label = 1;
                    if (BuildersKt.withContext(io2, anonymousClass2, c11431) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.RouteReplay$update$2, reason: invalid class name */
    /* JADX INFO: compiled from: RouteReplay.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.RouteReplay$update$2", f = "RouteReplay.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Route, Route> $change;
        final /* synthetic */ String $id;
        final /* synthetic */ RouteStore $store;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(RouteStore routeStore, String str, Function1<? super Route, Route> function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$store = routeStore;
            this.$id = str;
            this.$change = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$store, this.$id, this.$change, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.$store.update(this.$id, this.$change);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
