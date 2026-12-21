package com.mibot.core.agent;

import com.mibot.core.action.ConfirmChoice;
import com.mibot.core.action.Refusals;
import com.mibot.core.gate.ConfirmationGate;
import com.mibot.core.gate.ConfirmationRequest;
import com.mibot.core.gate.DeclareResult;
import com.mibot.core.general.RequestConfirmation;
import com.mibot.core.memory.UserUtterances;
import com.mibot.core.observation.Place;
import com.mibot.core.prompt.Feedback;
import com.mibot.core.record.Redactor;
import com.mibot.core.record.RunEvent;
import com.mibot.core.run.Attendance;
import com.mibot.core.run.Delivery;
import com.mibot.core.run.DeliveryState;
import com.mibot.core.run.Interaction;
import com.mibot.core.run.LocalInteraction;
import com.mibot.core.run.RunOrigin;
import com.mibot.core.run.RunProvenance;
import com.mibot.core.tool.HandBack;
import com.mibot.core.tool.HandBackOutcome;
import com.mibot.core.tool.Outcome;
import com.mibot.core.tool.ToolDispatcher;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.userscreen.UserScreenMessage;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: UserExchange.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes14.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u0000 [2\u00020\u0001:\u0001[Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000f0\r\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\n¢\u0006\u0004\b\u0013\u0010\u0014J \u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u00192\b\b\u0002\u00102\u001a\u00020\u001bJ\u0018\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0017H\u0002J\u0016\u00107\u001a\u0002082\u0006\u00103\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u00109J\u0010\u0010:\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u001dH\u0002J\u0012\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0017H\u0002J\u001a\u0010>\u001a\u00020<2\u0006\u0010?\u001a\u00020#2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0017J\u001a\u0010A\u001a\u00020<2\u0006\u00106\u001a\u00020\u00172\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0017J\u000e\u0010B\u001a\u00020<2\u0006\u0010@\u001a\u00020\u0017J\u001a\u0010C\u001a\u00020<2\u0006\u0010D\u001a\u00020&2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0017J\u0006\u0010E\u001a\u00020\u000fJ(\u0010F\u001a\u0004\u0018\u00010\u00172\u0006\u0010G\u001a\u00020\u00172\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010IH\u0086@¢\u0006\u0002\u0010JJ\u001e\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010PJ \u0010Q\u001a\u0004\u0018\u00010L2\u0006\u0010M\u001a\u00020R2\u0006\u0010O\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010SJ&\u0010T\u001a\u00020L2\u0006\u0010M\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010O\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010XJ\u0010\u0010Y\u001a\u00020\u00172\u0006\u0010Z\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010%\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R8\u0010'\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170)\u0012\u0006\u0012\u0004\u0018\u00010\u00010(X\u0086\u000e¢\u0006\u0010\n\u0002\u0010.\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006\\"}, d2 = {"Lcom/mibot/core/agent/UserExchange;", "", "tools", "Lcom/mibot/core/tool/ToolDispatcher;", "confirmations", "Lcom/mibot/core/gate/ConfirmationGate;", "confirmTimeoutMs", "", "inputTimeoutMs", "utterances", "Lkotlin/Function0;", "Lcom/mibot/core/memory/UserUtterances;", "setState", "Lkotlin/Function1;", "Lcom/mibot/core/agent/TaskState;", "", "emit", "Lcom/mibot/core/record/RunEvent;", "now", "<init>", "(Lcom/mibot/core/tool/ToolDispatcher;Lcom/mibot/core/gate/ConfirmationGate;Ljava/lang/Long;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Ljava/lang/Long;", "threadId", "", "provenance", "Lcom/mibot/core/run/RunProvenance;", "interaction", "Lcom/mibot/core/run/Interaction;", "value", "Lcom/mibot/core/run/Delivery$Ask;", "activeAsk", "getActiveAsk", "()Lcom/mibot/core/run/Delivery$Ask;", "takeoverReply", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/mibot/core/tool/HandBack;", "inputReply", "confirmationReply", "Lcom/mibot/core/action/ConfirmChoice;", "answerText", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "getAnswerText", "()Lkotlin/jvm/functions/Function2;", "setAnswerText", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "begin", "thread", "run", "channel", "ask", "kind", "Lcom/mibot/core/run/Delivery$Ask$Kind;", "text", "announce", "Lcom/mibot/core/run/DeliveryState;", "(Lcom/mibot/core/run/Delivery$Ask;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolve", "matches", "", "id", "resumeAfterTakeover", "result", "askId", "answerInput", "cancelInput", "answerConfirmation", "choice", "clear", "awaitAnswer", "prompt", "options", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "input", "Lcom/mibot/core/tool/ToolExecution;", "o", "Lcom/mibot/core/tool/Outcome$Input;", "running", "(Lcom/mibot/core/tool/Outcome$Input;Lcom/mibot/core/agent/TaskState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "takeover", "Lcom/mibot/core/tool/Outcome$Takeover;", "(Lcom/mibot/core/tool/Outcome$Takeover;Lcom/mibot/core/agent/TaskState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirm", "Lcom/mibot/core/tool/Outcome$Confirm;", "step", "", "(Lcom/mibot/core/tool/Outcome$Confirm;ILcom/mibot/core/agent/TaskState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detail", "s", "Companion", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserExchange {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private volatile Delivery.Ask activeAsk;
    private Function2<? super String, ? super Continuation<? super String>, ? extends Object> answerText;
    private final Long confirmTimeoutMs;
    private volatile CompletableDeferred<ConfirmChoice> confirmationReply;
    private final ConfirmationGate confirmations;
    private final Function1<RunEvent, Unit> emit;
    private volatile CompletableDeferred<String> inputReply;
    private final long inputTimeoutMs;
    private Interaction interaction;
    private final Function0<Long> now;
    private RunProvenance provenance;
    private final Function1<TaskState, Unit> setState;
    private volatile CompletableDeferred<HandBack> takeoverReply;
    private String threadId;
    private final ToolDispatcher tools;
    private final Function0<UserUtterances> utterances;

    /* JADX INFO: renamed from: com.mibot.core.agent.UserExchange$awaitAnswer$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.UserExchange", f = "UserExchange.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {115, 116, 120}, m = "awaitAnswer", n = {"this", "prompt", "pending", "ask", "this", "prompt", "ask"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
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

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserExchange.this.awaitAnswer(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.UserExchange$confirm$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.UserExchange", f = "UserExchange.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {219, 220, 220}, m = "confirm", n = {"this", "running", "g", "r", "pending", "ask", "timeout", "step", "this", "running", "g", "r", "ask", "step", "this", "running", "g", "r", "ask", "step"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
    static final class C00231 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C00231(Continuation<? super C00231> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserExchange.this.confirm(null, 0, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.UserExchange$input$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.UserExchange", f = "UserExchange.kt", i = {0, 0, 0}, l = {124}, m = "input", n = {"this", "o", "running"}, s = {"L$0", "L$1", "L$2"})
    static final class C00241 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00241(Continuation<? super C00241> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserExchange.this.input(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.UserExchange$takeover$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.UserExchange", f = "UserExchange.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {144, 145}, m = "takeover", n = {"this", "o", "running", "pending", "ask", "since", "this", "o", "running", "ask", "since"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0"})
    static final class C00251 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00251(Continuation<? super C00251> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserExchange.this.takeover(null, null, (Continuation) this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UserExchange(ToolDispatcher tools, ConfirmationGate confirmations, Long confirmTimeoutMs, long inputTimeoutMs, Function0<UserUtterances> function0, Function1<? super TaskState, Unit> function1, Function1<? super RunEvent, Unit> function2, Function0<Long> function3) {
        Intrinsics.checkNotNullParameter(tools, "tools");
        Intrinsics.checkNotNullParameter(function0, "utterances");
        Intrinsics.checkNotNullParameter(function1, "setState");
        Intrinsics.checkNotNullParameter(function2, "emit");
        Intrinsics.checkNotNullParameter(function3, "now");
        this.tools = tools;
        this.confirmations = confirmations;
        this.confirmTimeoutMs = confirmTimeoutMs;
        this.inputTimeoutMs = inputTimeoutMs;
        this.utterances = function0;
        this.setState = function1;
        this.emit = function2;
        this.now = function3;
        this.threadId = "local";
        this.provenance = new RunProvenance((RunOrigin) null, (Attendance) null, 3, (DefaultConstructorMarker) null);
        this.interaction = LocalInteraction.INSTANCE;
        this.answerText = new UserExchange$answerText$1(null);
    }

    public final Delivery.Ask getActiveAsk() {
        return this.activeAsk;
    }

    public final Function2<String, Continuation<? super String>, Object> getAnswerText() {
        return this.answerText;
    }

    public final void setAnswerText(Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.answerText = function2;
    }

    public static /* synthetic */ void begin$default(UserExchange userExchange, String str, RunProvenance runProvenance, Interaction interaction, int i, Object obj) {
        if ((i & 4) != 0) {
            interaction = (Interaction) LocalInteraction.INSTANCE;
        }
        userExchange.begin(str, runProvenance, interaction);
    }

    public final void begin(String thread, RunProvenance run, Interaction channel) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(run, "run");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.threadId = thread;
        this.provenance = run;
        this.interaction = channel;
        this.activeAsk = null;
    }

    private final Delivery.Ask ask(Delivery.Ask.Kind kind, String text) {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String str = this.threadId;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return new Delivery.Ask(string, str, string2, kind, text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object announce(Delivery.Ask ask, Continuation<? super DeliveryState> continuation) {
        this.activeAsk = ask;
        return this.interaction.publish(ask, continuation);
    }

    private final void resolve(Delivery.Ask ask) {
        Delivery.Ask ask2 = this.activeAsk;
        if (Intrinsics.areEqual(ask2 != null ? ask2.getAskId() : null, ask.getAskId())) {
            this.activeAsk = null;
        }
        this.interaction.resolved(ask.getAskId());
    }

    private final boolean matches(String id) {
        if (id != null) {
            Delivery.Ask ask = this.activeAsk;
            if (!Intrinsics.areEqual(ask != null ? ask.getAskId() : null, id)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean resumeAfterTakeover$default(UserExchange userExchange, HandBack handBack, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return userExchange.resumeAfterTakeover(handBack, str);
    }

    public final boolean resumeAfterTakeover(HandBack result, String askId) {
        CompletableDeferred<HandBack> completableDeferred;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!matches(askId) || (completableDeferred = this.takeoverReply) == null) {
            return false;
        }
        return completableDeferred.complete(result);
    }

    public static /* synthetic */ boolean answerInput$default(UserExchange userExchange, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return userExchange.answerInput(str, str2);
    }

    public final boolean answerInput(String text, String askId) {
        CompletableDeferred<String> completableDeferred;
        Intrinsics.checkNotNullParameter(text, "text");
        if (!matches(askId) || (completableDeferred = this.inputReply) == null) {
            return false;
        }
        return completableDeferred.complete(text);
    }

    public final boolean cancelInput(String askId) {
        Job job;
        Intrinsics.checkNotNullParameter(askId, "askId");
        Delivery.Ask ask = this.activeAsk;
        if (!Intrinsics.areEqual(ask != null ? ask.getAskId() : null, askId) || ask.getKind() != Delivery.Ask.Kind.Input || (job = this.inputReply) == null) {
            return false;
        }
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        return true;
    }

    public static /* synthetic */ boolean answerConfirmation$default(UserExchange userExchange, ConfirmChoice confirmChoice, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return userExchange.answerConfirmation(confirmChoice, str);
    }

    public final boolean answerConfirmation(ConfirmChoice choice, String askId) {
        CompletableDeferred<ConfirmChoice> completableDeferred;
        Intrinsics.checkNotNullParameter(choice, "choice");
        if (!matches(askId) || (completableDeferred = this.confirmationReply) == null) {
            return false;
        }
        return completableDeferred.complete(choice);
    }

    public final void clear() {
        this.takeoverReply = null;
        this.inputReply = null;
        this.confirmationReply = null;
        this.activeAsk = null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d2 A[Catch: all -> 0x015d, TRY_LEAVE, TryCatch #2 {all -> 0x015d, blocks: (B:31:0x00cc, B:34:0x00d2), top: B:64:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0126  */
    /* JADX WARN: Code duplicated, block: B:47:0x0140  */
    /* JADX WARN: Code duplicated, block: B:49:0x0155 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0156  */
    /* JADX WARN: Code duplicated, block: B:52:0x015b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object awaitAnswer(String prompt, List<String> list, Continuation<? super String> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        UserExchange userExchange;
        Delivery.Ask ask;
        Object objAnnounce;
        UserExchange userExchange2;
        String prompt2;
        CompletableDeferred<String> completableDeferred;
        Delivery.Ask ask2;
        Object objWithTimeoutOrNull;
        String prompt3;
        String it;
        String it2;
        UserUtterances userUtterances;
        Object objInvoke;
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
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                userExchange = this;
                if (userExchange.provenance.getAttendance() == Attendance.Unattended) {
                    return null;
                }
                CompletableDeferred<String> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                userExchange.inputReply = completableDeferredCompletableDeferred$default;
                ask = userExchange.ask(Delivery.Ask.Kind.Input, prompt);
                userExchange.activeAsk = ask;
                userExchange.setState.invoke(new TaskState.WaitingInput(prompt, list));
                userExchange.emit.invoke(new RunEvent.State(((Number) userExchange.now.invoke()).longValue(), "waiting_input", userExchange.detail(prompt)));
                try {
                    anonymousClass2.L$0 = userExchange;
                    anonymousClass2.L$1 = prompt;
                    anonymousClass2.L$2 = completableDeferredCompletableDeferred$default;
                    anonymousClass2.L$3 = ask;
                    anonymousClass2.label = 1;
                    objAnnounce = userExchange.announce(ask, anonymousClass2);
                    if (objAnnounce == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    userExchange2 = userExchange;
                    prompt2 = prompt;
                    completableDeferred = completableDeferredCompletableDeferred$default;
                    try {
                        if (objAnnounce == DeliveryState.Failed) {
                            it = null;
                        } else {
                            long j = userExchange2.inputTimeoutMs;
                            AnonymousClass2 anonymousClass3 = new AnonymousClass2(completableDeferred, null);
                            anonymousClass2.L$0 = userExchange2;
                            anonymousClass2.L$1 = prompt2;
                            anonymousClass2.L$2 = ask;
                            anonymousClass2.L$3 = null;
                            anonymousClass2.label = 2;
                            objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j, anonymousClass3, anonymousClass2);
                            if (objWithTimeoutOrNull == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            prompt3 = prompt2;
                            userExchange = userExchange2;
                            it = (String) objWithTimeoutOrNull;
                            userExchange2 = userExchange;
                            prompt2 = prompt3;
                        }
                        userExchange2.inputReply = null;
                        userExchange2.resolve(ask);
                        it2 = it;
                        if (it2 == null) {
                            userExchange2.emit.invoke(new RunEvent.State(((Number) userExchange2.now.invoke()).longValue(), "no_answer", userExchange2.detail(prompt2)));
                        } else {
                            userUtterances = (UserUtterances) userExchange2.utterances.invoke();
                            if (userUtterances != null) {
                                userUtterances.add(UserWords.INSTANCE.said(UserScreenMessage.INSTANCE.parse(it2).getWords(), userExchange2.tools));
                            }
                        }
                        if (it == null) {
                            return null;
                        }
                        Function2<? super String, ? super Continuation<? super String>, ? extends Object> function2 = userExchange2.answerText;
                        anonymousClass2.L$0 = null;
                        anonymousClass2.L$1 = null;
                        anonymousClass2.L$2 = null;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.label = 3;
                        objInvoke = function2.invoke(it, anonymousClass2);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return (String) objInvoke;
                    } catch (Throwable th) {
                        th = th;
                        userExchange = userExchange2;
                        ask2 = ask;
                        userExchange.inputReply = null;
                        userExchange.resolve(ask2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ask2 = ask;
                    userExchange.inputReply = null;
                    userExchange.resolve(ask2);
                    throw th;
                }
            case 1:
                ask2 = (Delivery.Ask) anonymousClass2.L$3;
                completableDeferred = (CompletableDeferred) anonymousClass2.L$2;
                prompt2 = (String) anonymousClass2.L$1;
                userExchange2 = (UserExchange) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    ask = ask2;
                    objAnnounce = $result;
                    if (objAnnounce == DeliveryState.Failed) {
                        it = null;
                    } else {
                        long j2 = userExchange2.inputTimeoutMs;
                        AnonymousClass2 anonymousClass4 = new AnonymousClass2(completableDeferred, null);
                        anonymousClass2.L$0 = userExchange2;
                        anonymousClass2.L$1 = prompt2;
                        anonymousClass2.L$2 = ask;
                        anonymousClass2.L$3 = null;
                        anonymousClass2.label = 2;
                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(j2, anonymousClass4, anonymousClass2);
                        if (objWithTimeoutOrNull == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        prompt3 = prompt2;
                        userExchange = userExchange2;
                        it = (String) objWithTimeoutOrNull;
                        userExchange2 = userExchange;
                        prompt2 = prompt3;
                    }
                    userExchange2.inputReply = null;
                    userExchange2.resolve(ask);
                    it2 = it;
                    if (it2 == null) {
                        userExchange2.emit.invoke(new RunEvent.State(((Number) userExchange2.now.invoke()).longValue(), "no_answer", userExchange2.detail(prompt2)));
                    } else {
                        userUtterances = (UserUtterances) userExchange2.utterances.invoke();
                        if (userUtterances != null) {
                            userUtterances.add(UserWords.INSTANCE.said(UserScreenMessage.INSTANCE.parse(it2).getWords(), userExchange2.tools));
                        }
                    }
                    if (it == null) {
                        return null;
                    }
                    Function2<? super String, ? super Continuation<? super String>, ? extends Object> function3 = userExchange2.answerText;
                    anonymousClass2.L$0 = null;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.label = 3;
                    objInvoke = function3.invoke(it, anonymousClass2);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (String) objInvoke;
                } catch (Throwable th3) {
                    th = th3;
                    userExchange = userExchange2;
                    userExchange.inputReply = null;
                    userExchange.resolve(ask2);
                    throw th;
                }
            case 2:
                ask2 = (Delivery.Ask) anonymousClass2.L$2;
                prompt3 = (String) anonymousClass2.L$1;
                userExchange = (UserExchange) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    ask = ask2;
                    objWithTimeoutOrNull = $result;
                    it = (String) objWithTimeoutOrNull;
                    userExchange2 = userExchange;
                    prompt2 = prompt3;
                    userExchange2.inputReply = null;
                    userExchange2.resolve(ask);
                    it2 = it;
                    if (it2 == null) {
                        userExchange2.emit.invoke(new RunEvent.State(((Number) userExchange2.now.invoke()).longValue(), "no_answer", userExchange2.detail(prompt2)));
                    } else {
                        userUtterances = (UserUtterances) userExchange2.utterances.invoke();
                        if (userUtterances != null) {
                            userUtterances.add(UserWords.INSTANCE.said(UserScreenMessage.INSTANCE.parse(it2).getWords(), userExchange2.tools));
                        }
                    }
                    if (it == null) {
                        return null;
                    }
                    Function2<? super String, ? super Continuation<? super String>, ? extends Object> function4 = userExchange2.answerText;
                    anonymousClass2.L$0 = null;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.label = 3;
                    objInvoke = function4.invoke(it, anonymousClass2);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (String) objInvoke;
                } catch (Throwable th4) {
                    th = th4;
                    userExchange.inputReply = null;
                    userExchange.resolve(ask2);
                    throw th;
                }
            case 3:
                ResultKt.throwOnFailure($result);
                objInvoke = $result;
                return (String) objInvoke;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.agent.UserExchange$awaitAnswer$2, reason: invalid class name */
    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.agent.UserExchange$awaitAnswer$2", f = "UserExchange.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ CompletableDeferred<String> $pending;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CompletableDeferred<String> completableDeferred, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$pending = completableDeferred;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$pending, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objAwait = this.$pending.await((Continuation) this);
                    return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object input(Outcome.Input o, TaskState running, Continuation<? super ToolExecution> continuation) throws Throwable {
        C00241 c00241;
        UserExchange userExchange;
        Object objAwaitAnswer;
        TaskState running2;
        Outcome.Input o2;
        if (continuation instanceof C00241) {
            c00241 = (C00241) continuation;
            if ((c00241.label & Integer.MIN_VALUE) != 0) {
                c00241.label -= Integer.MIN_VALUE;
            } else {
                c00241 = new C00241(continuation);
            }
        } else {
            c00241 = new C00241(continuation);
        }
        Object $result = c00241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00241.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                userExchange = this;
                String prompt = o.getPrompt();
                List<String> options = o.getOptions();
                c00241.L$0 = userExchange;
                c00241.L$1 = o;
                c00241.L$2 = running;
                c00241.label = 1;
                objAwaitAnswer = userExchange.awaitAnswer(prompt, options, c00241);
                if (objAwaitAnswer == coroutine_suspended) {
                    return coroutine_suspended;
                }
                running2 = running;
                o2 = o;
                break;
                break;
            case 1:
                running2 = (TaskState) c00241.L$2;
                o2 = (Outcome.Input) c00241.L$1;
                userExchange = (UserExchange) c00241.L$0;
                ResultKt.throwOnFailure($result);
                objAwaitAnswer = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String answer = (String) objAwaitAnswer;
        if (answer != null) {
            userExchange.tools.noteUserAnswer(o2.getPrompt(), answer);
        }
        userExchange.setState.invoke(running2);
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        if (answer != null) {
            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(builder$iv, "answer", answer);
        } else {
            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
            JsonElementBuildersKt.put(builder$iv, "error", "no_answer");
            JsonElementBuildersKt.put(builder$iv, "message", INSTANCE.getINPUT_TIMEOUT_MESSAGE());
            JsonElementBuildersKt.put(builder$iv, "recoverable", Boxing.boxBoolean(true));
            JsonElementBuildersKt.put(builder$iv, "counts_as_failure", Boxing.boxBoolean(false));
        }
        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x011e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0125 A[Catch: all -> 0x02dc, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x02dc, blocks: (B:32:0x011a, B:36:0x0125, B:28:0x00ff), top: B:104:0x00ff }] */
    /* JADX WARN: Code duplicated, block: B:38:0x013b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x013c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x014a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0151  */
    /* JADX WARN: Code duplicated, block: B:51:0x016f  */
    /* JADX WARN: Code duplicated, block: B:54:0x017a  */
    /* JADX WARN: Code duplicated, block: B:57:0x019e  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:67:0x0200  */
    /* JADX WARN: Code duplicated, block: B:68:0x0205  */
    /* JADX WARN: Code duplicated, block: B:71:0x0223  */
    /* JADX WARN: Code duplicated, block: B:74:0x023b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0250  */
    /* JADX WARN: Code duplicated, block: B:78:0x0266  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x026d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0278  */
    /* JADX WARN: Code duplicated, block: B:85:0x027d  */
    /* JADX WARN: Code duplicated, block: B:86:0x027f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0282  */
    /* JADX WARN: Code duplicated, block: B:89:0x028a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0299  */
    /* JADX WARN: Code duplicated, block: B:92:0x029c  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01ca, please report this as an issue */
    public final Object takeover(Outcome.Takeover o, TaskState taskState, Continuation<? super ToolExecution> continuation) throws Throwable {
        C00251 c00251;
        UserExchange userExchange;
        TaskState running;
        CompletableDeferred<HandBack> completableDeferredCompletableDeferred$default;
        Delivery.Ask ask;
        long since;
        Outcome.Takeover o2;
        Object obj;
        Delivery.Ask ask2;
        Object objAwait;
        TaskState running2;
        Outcome.Takeover o3;
        HandBack back;
        String it;
        String strName;
        Long durationMs;
        long jLongValue;
        JsonObjectBuilder builder$iv;
        String str;
        Long durationMs2;
        long jLongValue2;
        Integer inputCount;
        String it2;
        boolean z;
        String it3;
        String it4;
        UserUtterances userUtterances;
        if (continuation instanceof C00251) {
            c00251 = (C00251) continuation;
            if ((c00251.label & Integer.MIN_VALUE) != 0) {
                c00251.label -= Integer.MIN_VALUE;
            } else {
                c00251 = new C00251(continuation);
            }
        } else {
            c00251 = new C00251(continuation);
        }
        C00251 c00252 = c00251;
        Object $result = c00252.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00252.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                userExchange = this;
                running = taskState;
                if (userExchange.provenance.getAttendance() != Attendance.Unattended && userExchange.provenance.getOrigin() != RunOrigin.Child) {
                    completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                    userExchange.takeoverReply = completableDeferredCompletableDeferred$default;
                    ask = userExchange.ask(Delivery.Ask.Kind.Takeover, o.getMessage());
                    userExchange.activeAsk = ask;
                    userExchange.setState.invoke(new TaskState.WaitingTakeover(o.getReason(), o.getMessage(), o.getItem(), o.getAmount(), o.getAddress()));
                    userExchange.emit.invoke(new RunEvent.State(((Number) userExchange.now.invoke()).longValue(), "waiting_takeover", userExchange.detail(o.getMessage())));
                    since = ((Number) userExchange.now.invoke()).longValue();
                    try {
                        c00252.L$0 = userExchange;
                        c00252.L$1 = o;
                        c00252.L$2 = running;
                        c00252.L$3 = completableDeferredCompletableDeferred$default;
                        c00252.L$4 = ask;
                        c00252.J$0 = since;
                        c00252.label = 1;
                        Object objAnnounce = userExchange.announce(ask, c00252);
                        if (objAnnounce == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        o2 = o;
                        obj = objAnnounce;
                        if (obj == DeliveryState.Failed) {
                            userExchange.takeoverReply = null;
                            userExchange.resolve(ask);
                            return null;
                        }
                        c00252.L$0 = userExchange;
                        c00252.L$1 = o2;
                        c00252.L$2 = running;
                        c00252.L$3 = ask;
                        c00252.L$4 = null;
                        c00252.J$0 = since;
                        c00252.label = 2;
                        objAwait = completableDeferredCompletableDeferred$default.await(c00252);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        running2 = running;
                        ask2 = ask;
                        o3 = o2;
                        back = (HandBack) objAwait;
                        userExchange.takeoverReply = null;
                        userExchange.resolve(ask2);
                        if (back == null) {
                            return null;
                        }
                        it = back.getNote();
                        if (it != null && (userUtterances = (UserUtterances) userExchange.utterances.invoke()) != null) {
                            userUtterances.add(it);
                        }
                        userExchange.tools.noteTakeover(o3.getReason(), back);
                        if (back.getUserFinished() || back.getOutcome() != HandBackOutcome.complete) {
                            strName = back.getOutcome().name();
                        } else {
                            strName = "user_finished";
                        }
                        String str2 = strName;
                        Function1<RunEvent, Unit> function1 = userExchange.emit;
                        long jLongValue3 = ((Number) userExchange.now.invoke()).longValue();
                        String reason = o3.getReason();
                        durationMs = back.getDurationMs();
                        if (durationMs != null) {
                            jLongValue = durationMs.longValue();
                        } else {
                            jLongValue = ((Number) userExchange.now.invoke()).longValue() - since;
                        }
                        function1.invoke(new RunEvent.Takeover(jLongValue3, reason, str2, Boxing.boxLong(jLongValue), back.getInputCount()));
                        if (back.getOutcome() == HandBackOutcome.aborted) {
                            return null;
                        }
                        userExchange.setState.invoke(running2);
                        builder$iv = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(builder$iv, "outcome", back.getOutcome().name());
                        if (back.getOutcome() == HandBackOutcome.complete) {
                            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(true));
                            durationMs2 = back.getDurationMs();
                            if (durationMs2 != null) {
                                jLongValue2 = durationMs2.longValue();
                            } else {
                                jLongValue2 = ((Number) userExchange.now.invoke()).longValue() - since;
                            }
                            JsonElementBuildersKt.put(builder$iv, "durationMs", Boxing.boxLong(jLongValue2));
                            inputCount = back.getInputCount();
                            if (inputCount != null) {
                                JsonElementBuildersKt.put(builder$iv, "inputCount", Boxing.boxInt(inputCount.intValue()));
                            }
                            it2 = back.getStoppedAt();
                            if (it2 != null) {
                                JsonElementBuildersKt.put(builder$iv, "stoppedAt", it2);
                            }
                            JsonElementBuildersKt.put(builder$iv, "note", INSTANCE.getHANDBACK_NOTE());
                            if (back.getUserFinished()) {
                                z = true;
                                JsonElementBuildersKt.put(builder$iv, "userFinished", Boxing.boxBoolean(true));
                                JsonElementBuildersKt.put(builder$iv, "instruction", INSTANCE.getUSER_FINISHED_PROMPT());
                            } else {
                                z = true;
                            }
                            it3 = back.getNote();
                            if (it3 != null) {
                                if (StringsKt.isBlank(it3) ? false : z) {
                                    it4 = it3;
                                } else {
                                    it4 = null;
                                }
                                if (it4 != null) {
                                    JsonElementBuildersKt.put(builder$iv, "userNote", it4);
                                }
                            }
                        } else {
                            JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                            if (back.getOutcome() == HandBackOutcome.skipped) {
                                str = "takeover_skipped";
                            } else {
                                str = "takeover_timeout";
                            }
                            JsonElementBuildersKt.put(builder$iv, "reason", str);
                            JsonElementBuildersKt.put(builder$iv, "counts_as_failure", Boxing.boxBoolean(false));
                            JsonElementBuildersKt.put(builder$iv, "note", INSTANCE.getNO_HANDBACK_NOTE());
                        }
                        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    } catch (Throwable th) {
                        th = th;
                        ask2 = ask;
                        userExchange.takeoverReply = null;
                        userExchange.resolve(ask2);
                        throw th;
                    }
                }
                return null;
            case 1:
                long since2 = c00252.J$0;
                ask2 = (Delivery.Ask) c00252.L$4;
                completableDeferredCompletableDeferred$default = (CompletableDeferred) c00252.L$3;
                TaskState running3 = (TaskState) c00252.L$2;
                o2 = (Outcome.Takeover) c00252.L$1;
                UserExchange userExchange2 = (UserExchange) c00252.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    since = since2;
                    obj = $result;
                    ask = ask2;
                    running = running3;
                    userExchange = userExchange2;
                    if (obj == DeliveryState.Failed) {
                        userExchange.takeoverReply = null;
                        userExchange.resolve(ask);
                        return null;
                    }
                    c00252.L$0 = userExchange;
                    c00252.L$1 = o2;
                    c00252.L$2 = running;
                    c00252.L$3 = ask;
                    c00252.L$4 = null;
                    c00252.J$0 = since;
                    c00252.label = 2;
                    objAwait = completableDeferredCompletableDeferred$default.await(c00252);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    running2 = running;
                    ask2 = ask;
                    o3 = o2;
                    back = (HandBack) objAwait;
                    userExchange.takeoverReply = null;
                    userExchange.resolve(ask2);
                    if (back == null) {
                        return null;
                    }
                    it = back.getNote();
                    if (it != null) {
                        userUtterances.add(it);
                    }
                    userExchange.tools.noteTakeover(o3.getReason(), back);
                    if (back.getUserFinished()) {
                        strName = back.getOutcome().name();
                    } else {
                        strName = back.getOutcome().name();
                    }
                    String str3 = strName;
                    Function1<RunEvent, Unit> function2 = userExchange.emit;
                    long jLongValue4 = ((Number) userExchange.now.invoke()).longValue();
                    String reason2 = o3.getReason();
                    durationMs = back.getDurationMs();
                    if (durationMs != null) {
                        jLongValue = durationMs.longValue();
                    } else {
                        jLongValue = ((Number) userExchange.now.invoke()).longValue() - since;
                    }
                    function2.invoke(new RunEvent.Takeover(jLongValue4, reason2, str3, Boxing.boxLong(jLongValue), back.getInputCount()));
                    if (back.getOutcome() == HandBackOutcome.aborted) {
                        return null;
                    }
                    userExchange.setState.invoke(running2);
                    builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "outcome", back.getOutcome().name());
                    if (back.getOutcome() == HandBackOutcome.complete) {
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(true));
                        durationMs2 = back.getDurationMs();
                        if (durationMs2 != null) {
                            jLongValue2 = durationMs2.longValue();
                        } else {
                            jLongValue2 = ((Number) userExchange.now.invoke()).longValue() - since;
                        }
                        JsonElementBuildersKt.put(builder$iv, "durationMs", Boxing.boxLong(jLongValue2));
                        inputCount = back.getInputCount();
                        if (inputCount != null) {
                            JsonElementBuildersKt.put(builder$iv, "inputCount", Boxing.boxInt(inputCount.intValue()));
                        }
                        it2 = back.getStoppedAt();
                        if (it2 != null) {
                            JsonElementBuildersKt.put(builder$iv, "stoppedAt", it2);
                        }
                        JsonElementBuildersKt.put(builder$iv, "note", INSTANCE.getHANDBACK_NOTE());
                        if (back.getUserFinished()) {
                            z = true;
                            JsonElementBuildersKt.put(builder$iv, "userFinished", Boxing.boxBoolean(true));
                            JsonElementBuildersKt.put(builder$iv, "instruction", INSTANCE.getUSER_FINISHED_PROMPT());
                        } else {
                            z = true;
                        }
                        it3 = back.getNote();
                        if (it3 != null) {
                            if (StringsKt.isBlank(it3) ? false : z) {
                                it4 = it3;
                            } else {
                                it4 = null;
                            }
                            if (it4 != null) {
                                JsonElementBuildersKt.put(builder$iv, "userNote", it4);
                            }
                        }
                    } else {
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                        if (back.getOutcome() == HandBackOutcome.skipped) {
                            str = "takeover_skipped";
                        } else {
                            str = "takeover_timeout";
                        }
                        JsonElementBuildersKt.put(builder$iv, "reason", str);
                        JsonElementBuildersKt.put(builder$iv, "counts_as_failure", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(builder$iv, "note", INSTANCE.getNO_HANDBACK_NOTE());
                    }
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                } catch (Throwable th2) {
                    th = th2;
                    userExchange = userExchange2;
                    userExchange.takeoverReply = null;
                    userExchange.resolve(ask2);
                    throw th;
                }
            case 2:
                long since3 = c00252.J$0;
                ask2 = (Delivery.Ask) c00252.L$3;
                running2 = (TaskState) c00252.L$2;
                o3 = (Outcome.Takeover) c00252.L$1;
                userExchange = (UserExchange) c00252.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    since = since3;
                    objAwait = $result;
                    back = (HandBack) objAwait;
                    userExchange.takeoverReply = null;
                    userExchange.resolve(ask2);
                    if (back == null) {
                        return null;
                    }
                    it = back.getNote();
                    if (it != null) {
                        userUtterances.add(it);
                    }
                    userExchange.tools.noteTakeover(o3.getReason(), back);
                    if (back.getUserFinished()) {
                        strName = back.getOutcome().name();
                    } else {
                        strName = back.getOutcome().name();
                    }
                    String str4 = strName;
                    Function1<RunEvent, Unit> function3 = userExchange.emit;
                    long jLongValue5 = ((Number) userExchange.now.invoke()).longValue();
                    String reason3 = o3.getReason();
                    durationMs = back.getDurationMs();
                    if (durationMs != null) {
                        jLongValue = durationMs.longValue();
                    } else {
                        jLongValue = ((Number) userExchange.now.invoke()).longValue() - since;
                    }
                    function3.invoke(new RunEvent.Takeover(jLongValue5, reason3, str4, Boxing.boxLong(jLongValue), back.getInputCount()));
                    if (back.getOutcome() == HandBackOutcome.aborted) {
                        return null;
                    }
                    userExchange.setState.invoke(running2);
                    builder$iv = new JsonObjectBuilder();
                    JsonElementBuildersKt.put(builder$iv, "outcome", back.getOutcome().name());
                    if (back.getOutcome() == HandBackOutcome.complete) {
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(true));
                        durationMs2 = back.getDurationMs();
                        if (durationMs2 != null) {
                            jLongValue2 = durationMs2.longValue();
                        } else {
                            jLongValue2 = ((Number) userExchange.now.invoke()).longValue() - since;
                        }
                        JsonElementBuildersKt.put(builder$iv, "durationMs", Boxing.boxLong(jLongValue2));
                        inputCount = back.getInputCount();
                        if (inputCount != null) {
                            JsonElementBuildersKt.put(builder$iv, "inputCount", Boxing.boxInt(inputCount.intValue()));
                        }
                        it2 = back.getStoppedAt();
                        if (it2 != null) {
                            JsonElementBuildersKt.put(builder$iv, "stoppedAt", it2);
                        }
                        JsonElementBuildersKt.put(builder$iv, "note", INSTANCE.getHANDBACK_NOTE());
                        if (back.getUserFinished()) {
                            z = true;
                            JsonElementBuildersKt.put(builder$iv, "userFinished", Boxing.boxBoolean(true));
                            JsonElementBuildersKt.put(builder$iv, "instruction", INSTANCE.getUSER_FINISHED_PROMPT());
                        } else {
                            z = true;
                        }
                        it3 = back.getNote();
                        if (it3 != null) {
                            if (StringsKt.isBlank(it3) ? false : z) {
                                it4 = it3;
                            } else {
                                it4 = null;
                            }
                            if (it4 != null) {
                                JsonElementBuildersKt.put(builder$iv, "userNote", it4);
                            }
                        }
                    } else {
                        JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(false));
                        if (back.getOutcome() == HandBackOutcome.skipped) {
                            str = "takeover_skipped";
                        } else {
                            str = "takeover_timeout";
                        }
                        JsonElementBuildersKt.put(builder$iv, "reason", str);
                        JsonElementBuildersKt.put(builder$iv, "counts_as_failure", Boxing.boxBoolean(false));
                        JsonElementBuildersKt.put(builder$iv, "note", INSTANCE.getNO_HANDBACK_NOTE());
                    }
                    return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                } catch (Throwable th3) {
                    th = th3;
                    userExchange.takeoverReply = null;
                    userExchange.resolve(ask2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x035f  */
    /* JADX WARN: Code duplicated, block: B:101:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:70:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x02bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x02c1 A[Catch: all -> 0x03b4, TRY_LEAVE, TryCatch #0 {all -> 0x03b4, blocks: (B:68:0x02b5, B:72:0x02c1, B:81:0x02f3), top: B:114:0x02b5 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x02db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x031b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x031c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0333  */
    /* JADX WARN: Code duplicated, block: B:90:0x0336  */
    /* JADX WARN: Code duplicated, block: B:93:0x0345  */
    /* JADX WARN: Code duplicated, block: B:94:0x0348  */
    /* JADX WARN: Code duplicated, block: B:96:0x034e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0350  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v54 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r15v1, types: [com.mibot.core.agent.UserExchange] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.mibot.core.agent.UserExchange, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32, types: [com.mibot.core.agent.UserExchange] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v17, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.mibot.core.run.Delivery$Ask] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v7, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final Object confirm(Outcome.Confirm confirm, int i, TaskState taskState, Continuation<? super ToolExecution> continuation) throws Throwable {
        C00231 c00231;
        ?? r15;
        TaskState taskState2;
        ConfirmationGate confirmationGate;
        Long lBoxLong;
        Long l;
        ConfirmationRequest confirmationRequest;
        Delivery.Ask ask;
        CompletableDeferred<ConfirmChoice> completableDeferred;
        ?? r1;
        String str;
        Object objWithTimeoutOrNull;
        ?? r16;
        ?? r0;
        ConfirmationGate confirmationGate2;
        Delivery.Ask ask2;
        TaskState taskState3;
        Object objAwait;
        ?? r17;
        ?? r2;
        ConfirmationGate confirmationGate3;
        Delivery.Ask ask3;
        TaskState taskState4;
        ConfirmChoice confirmChoice;
        ConfirmChoice confirmChoice2;
        String str2;
        if (continuation instanceof C00231) {
            c00231 = (C00231) continuation;
            if ((c00231.label & Integer.MIN_VALUE) != 0) {
                c00231.label -= Integer.MIN_VALUE;
            } else {
                c00231 = new C00231(continuation);
            }
        } else {
            c00231 = new C00231(continuation);
        }
        C00231 c00232 = c00231;
        Object objAnnounce = c00232.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r5 = c00232.label;
        String str3 = "ok";
        try {
            try {
                switch (r5) {
                    case 0:
                        ResultKt.throwOnFailure(objAnnounce);
                        r15 = this;
                        int i2 = i;
                        taskState2 = taskState;
                        confirmationGate = r15.confirmations;
                        if (confirmationGate == null) {
                            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(jsonObjectBuilder, "ok", Boxing.boxBoolean(false));
                            JsonElementBuildersKt.put(jsonObjectBuilder, "error", "unknown_tool");
                            JsonElementBuildersKt.put(jsonObjectBuilder, "tool", RequestConfirmation.INSTANCE.getName());
                            JsonElementBuildersKt.put(jsonObjectBuilder, "message", Feedback.INSTANCE.get("confirmation_unavailable"));
                            JsonElementBuildersKt.put(jsonObjectBuilder, "recoverable", Boxing.boxBoolean(true));
                            return new ToolExecution(jsonObjectBuilder.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                        }
                        ConfirmationRequest request = confirm.getRequest();
                        DeclareResult declareResultDeclare = confirmationGate.declare(request, confirm.getForegroundApp());
                        if (Intrinsics.areEqual(declareResultDeclare, DeclareResult.Mismatch.INSTANCE)) {
                            r15.emit.invoke(confirm$event(r15, request, "mismatch"));
                            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(jsonObjectBuilder2, "ok", Boxing.boxBoolean(false));
                            JsonElementBuildersKt.put(jsonObjectBuilder2, "error", "confirmation_mismatch");
                            Feedback feedback = Feedback.INSTANCE;
                            Pair[] pairArr = new Pair[2];
                            pairArr[0] = TuplesKt.to("app", request.getApp());
                            String foregroundApp = confirm.getForegroundApp();
                            if (foregroundApp == null) {
                                foregroundApp = "unknown";
                            }
                            pairArr[1] = TuplesKt.to("foreground", foregroundApp);
                            JsonElementBuildersKt.put(jsonObjectBuilder2, "message", feedback.format("confirm_app_mismatch", pairArr));
                            JsonElementBuildersKt.put(jsonObjectBuilder2, "recoverable", Boxing.boxBoolean(true));
                            return new ToolExecution(jsonObjectBuilder2.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                        }
                        if (Intrinsics.areEqual(declareResultDeclare, DeclareResult.Declined.INSTANCE)) {
                            r15.emit.invoke(confirm$event(r15, request, "declined_before"));
                            return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                        }
                        if (Intrinsics.areEqual(declareResultDeclare, DeclareResult.Unsupported.INSTANCE)) {
                            return confirm$error("payment_requires_takeover", Refusals.PAYMENT_TAKEOVER, true);
                        }
                        if (!Intrinsics.areEqual(declareResultDeclare, DeclareResult.Pending.INSTANCE)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (r15.provenance.getAttendance() == Attendance.Unattended || r15.provenance.getOrigin() == RunOrigin.Child) {
                            confirmationGate.decide(ConfirmChoice.Deny, i2);
                            r15.emit.invoke(confirm$event(r15, request, "declined_unattended"));
                            return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                        }
                        if (r15.provenance.getOrigin() != RunOrigin.Ui) {
                            confirmationGate.decide(ConfirmChoice.Deny, i2);
                            r15.emit.invoke(confirm$event(r15, request, "declined_remote"));
                            return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                        }
                        CompletableDeferred<ConfirmChoice> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
                        r15.confirmationReply = completableDeferredCompletableDeferred$default;
                        Delivery.Ask ask4 = r15.ask(Delivery.Ask.Kind.Confirm, request.getAction().name() + ": " + request.getTarget() + " " + request.getContent());
                        r15.activeAsk = ask4;
                        r15.setState.invoke(new TaskState.WaitingConfirmation(request));
                        r15.emit.invoke(confirm$event(r15, request, null));
                        if (r15.provenance.getAttendance() == Attendance.Reachable) {
                            Long l2 = r15.confirmTimeoutMs;
                            lBoxLong = Boxing.boxLong(l2 != null ? l2.longValue() : AgentLoop.DEFAULT_INPUT_TIMEOUT_MS);
                        } else {
                            lBoxLong = r15.confirmTimeoutMs;
                        }
                        l = lBoxLong;
                        try {
                            c00232.L$0 = r15;
                            c00232.L$1 = taskState2;
                            c00232.L$2 = confirmationGate;
                            c00232.L$3 = request;
                            c00232.L$4 = completableDeferredCompletableDeferred$default;
                            c00232.L$5 = ask4;
                            c00232.L$6 = l;
                            c00232.I$0 = i2;
                            c00232.label = 1;
                            objAnnounce = r15.announce(ask4, c00232);
                            if (objAnnounce == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            confirmationRequest = request;
                            ask = ask4;
                            completableDeferred = completableDeferredCompletableDeferred$default;
                            r1 = r15;
                            r5 = i2;
                            try {
                                if (objAnnounce == DeliveryState.Failed) {
                                    if (l == null) {
                                        long jLongValue = l.longValue();
                                        str = "message";
                                        UserExchange$confirm$answer$1 userExchange$confirm$answer$1 = new UserExchange$confirm$answer$1(completableDeferred, null);
                                        c00232.L$0 = r1;
                                        c00232.L$1 = taskState2;
                                        c00232.L$2 = confirmationGate;
                                        c00232.L$3 = confirmationRequest;
                                        c00232.L$4 = ask;
                                        c00232.L$5 = null;
                                        c00232.L$6 = null;
                                        c00232.I$0 = r5;
                                        c00232.label = 3;
                                        objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jLongValue, userExchange$confirm$answer$1, c00232);
                                        if (objWithTimeoutOrNull == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r16 = r1;
                                        r0 = r5;
                                        confirmationGate2 = confirmationGate;
                                        ask2 = ask;
                                        taskState3 = taskState2;
                                        confirmationGate = confirmationGate2;
                                        taskState2 = taskState3;
                                        ask = ask2;
                                        r5 = r0;
                                        confirmChoice = (ConfirmChoice) objWithTimeoutOrNull;
                                        r1 = r16;
                                        r15 = r16;
                                    } else {
                                        c00232.L$0 = r1;
                                        c00232.L$1 = taskState2;
                                        c00232.L$2 = confirmationGate;
                                        c00232.L$3 = confirmationRequest;
                                        c00232.L$4 = ask;
                                        c00232.L$5 = null;
                                        c00232.L$6 = null;
                                        c00232.I$0 = r5;
                                        c00232.label = 2;
                                        objAwait = completableDeferred.await(c00232);
                                        if (objAwait == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        r17 = r1;
                                        r2 = r5;
                                        confirmationGate3 = confirmationGate;
                                        ask3 = ask;
                                        taskState4 = taskState2;
                                        str = "message";
                                        str3 = "ok";
                                        confirmationGate = confirmationGate3;
                                        taskState2 = taskState4;
                                        ask = ask3;
                                        r5 = r2;
                                        confirmChoice = (ConfirmChoice) objAwait;
                                        r1 = r17;
                                        r15 = r17;
                                    }
                                    break;
                                } else {
                                    str = "message";
                                    str3 = "ok";
                                    confirmChoice = null;
                                }
                                r1.confirmationReply = null;
                                r1.resolve(ask);
                                if (confirmChoice == null) {
                                    confirmChoice2 = ConfirmChoice.Deny;
                                } else {
                                    confirmChoice2 = confirmChoice;
                                }
                                confirmationGate.decide(confirmChoice2, (int) r5);
                                r1.setState.invoke(taskState2);
                                Function1<RunEvent, Unit> function1 = r1.emit;
                                if (confirmChoice == null) {
                                    str2 = "timed_out";
                                } else if (confirmChoice2.getApproved()) {
                                    str2 = "approved";
                                } else {
                                    str2 = "declined";
                                }
                                function1.invoke(confirm$event(r1, confirmationRequest, str2));
                                if (confirmChoice2.getApproved()) {
                                    return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                                }
                                JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
                                JsonElementBuildersKt.put(jsonObjectBuilder3, str3, Boxing.boxBoolean(true));
                                JsonElementBuildersKt.put(jsonObjectBuilder3, "approved", Boxing.boxBoolean(true));
                                JsonElementBuildersKt.put(jsonObjectBuilder3, str, INSTANCE.getCONFIRMATION_APPROVED());
                                return new ToolExecution(jsonObjectBuilder3.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                            } catch (Throwable th) {
                                th = th;
                                r15 = r1;
                                r5 = ask;
                                r15.confirmationReply = null;
                                r15.resolve(r5);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r5 = ask4;
                            r15.confirmationReply = null;
                            r15.resolve(r5);
                            throw th;
                        }
                    case 1:
                        int i3 = c00232.I$0;
                        l = (Long) c00232.L$6;
                        ask = (Delivery.Ask) c00232.L$5;
                        completableDeferred = (CompletableDeferred) c00232.L$4;
                        ConfirmationRequest confirmationRequest2 = (ConfirmationRequest) c00232.L$3;
                        ConfirmationGate confirmationGate4 = (ConfirmationGate) c00232.L$2;
                        TaskState taskState5 = (TaskState) c00232.L$1;
                        UserExchange userExchange = (UserExchange) c00232.L$0;
                        try {
                            ResultKt.throwOnFailure(objAnnounce);
                            r1 = userExchange;
                            taskState2 = taskState5;
                            confirmationGate = confirmationGate4;
                            confirmationRequest = confirmationRequest2;
                            r5 = i3;
                            if (objAnnounce == DeliveryState.Failed) {
                                if (l == null) {
                                    long jLongValue2 = l.longValue();
                                    str = "message";
                                    UserExchange$confirm$answer$1 userExchange$confirm$answer$2 = new UserExchange$confirm$answer$1(completableDeferred, null);
                                    c00232.L$0 = r1;
                                    c00232.L$1 = taskState2;
                                    c00232.L$2 = confirmationGate;
                                    c00232.L$3 = confirmationRequest;
                                    c00232.L$4 = ask;
                                    c00232.L$5 = null;
                                    c00232.L$6 = null;
                                    c00232.I$0 = r5;
                                    c00232.label = 3;
                                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(jLongValue2, userExchange$confirm$answer$2, c00232);
                                    if (objWithTimeoutOrNull == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r16 = r1;
                                    r0 = r5;
                                    confirmationGate2 = confirmationGate;
                                    ask2 = ask;
                                    taskState3 = taskState2;
                                    confirmationGate = confirmationGate2;
                                    taskState2 = taskState3;
                                    ask = ask2;
                                    r5 = r0;
                                    confirmChoice = (ConfirmChoice) objWithTimeoutOrNull;
                                    r1 = r16;
                                    r15 = r16;
                                } else {
                                    c00232.L$0 = r1;
                                    c00232.L$1 = taskState2;
                                    c00232.L$2 = confirmationGate;
                                    c00232.L$3 = confirmationRequest;
                                    c00232.L$4 = ask;
                                    c00232.L$5 = null;
                                    c00232.L$6 = null;
                                    c00232.I$0 = r5;
                                    c00232.label = 2;
                                    objAwait = completableDeferred.await(c00232);
                                    if (objAwait == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    r17 = r1;
                                    r2 = r5;
                                    confirmationGate3 = confirmationGate;
                                    ask3 = ask;
                                    taskState4 = taskState2;
                                    str = "message";
                                    str3 = "ok";
                                    confirmationGate = confirmationGate3;
                                    taskState2 = taskState4;
                                    ask = ask3;
                                    r5 = r2;
                                    confirmChoice = (ConfirmChoice) objAwait;
                                    r1 = r17;
                                    r15 = r17;
                                }
                                break;
                            } else {
                                str = "message";
                                str3 = "ok";
                                confirmChoice = null;
                            }
                            r1.confirmationReply = null;
                            r1.resolve(ask);
                            if (confirmChoice == null) {
                                confirmChoice2 = ConfirmChoice.Deny;
                            } else {
                                confirmChoice2 = confirmChoice;
                            }
                            confirmationGate.decide(confirmChoice2, (int) r5);
                            r1.setState.invoke(taskState2);
                            Function1<RunEvent, Unit> function2 = r1.emit;
                            if (confirmChoice == null) {
                                str2 = "timed_out";
                            } else if (confirmChoice2.getApproved()) {
                                str2 = "approved";
                            } else {
                                str2 = "declined";
                            }
                            function2.invoke(confirm$event(r1, confirmationRequest, str2));
                            if (confirmChoice2.getApproved()) {
                                return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                            }
                            JsonObjectBuilder jsonObjectBuilder4 = new JsonObjectBuilder();
                            JsonElementBuildersKt.put(jsonObjectBuilder4, str3, Boxing.boxBoolean(true));
                            JsonElementBuildersKt.put(jsonObjectBuilder4, "approved", Boxing.boxBoolean(true));
                            JsonElementBuildersKt.put(jsonObjectBuilder4, str, INSTANCE.getCONFIRMATION_APPROVED());
                            return new ToolExecution(jsonObjectBuilder4.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                        } catch (Throwable th3) {
                            th = th3;
                            r15 = userExchange;
                            r5 = ask;
                            r15.confirmationReply = null;
                            r15.resolve(r5);
                            throw th;
                        }
                    case 2:
                        int i4 = c00232.I$0;
                        ask3 = (Delivery.Ask) c00232.L$4;
                        confirmationRequest = (ConfirmationRequest) c00232.L$3;
                        confirmationGate3 = (ConfirmationGate) c00232.L$2;
                        taskState4 = (TaskState) c00232.L$1;
                        UserExchange userExchange2 = (UserExchange) c00232.L$0;
                        ResultKt.throwOnFailure(objAnnounce);
                        objAwait = objAnnounce;
                        r2 = i4;
                        r17 = userExchange2;
                        str = "message";
                        str3 = "ok";
                        confirmationGate = confirmationGate3;
                        taskState2 = taskState4;
                        ask = ask3;
                        r5 = r2;
                        confirmChoice = (ConfirmChoice) objAwait;
                        r1 = r17;
                        r15 = r17;
                        r1.confirmationReply = null;
                        r1.resolve(ask);
                        if (confirmChoice == null) {
                            confirmChoice2 = ConfirmChoice.Deny;
                        } else {
                            confirmChoice2 = confirmChoice;
                        }
                        confirmationGate.decide(confirmChoice2, (int) r5);
                        r1.setState.invoke(taskState2);
                        Function1<RunEvent, Unit> function3 = r1.emit;
                        if (confirmChoice == null) {
                            str2 = "timed_out";
                        } else if (confirmChoice2.getApproved()) {
                            str2 = "approved";
                        } else {
                            str2 = "declined";
                        }
                        function3.invoke(confirm$event(r1, confirmationRequest, str2));
                        if (confirmChoice2.getApproved()) {
                            return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                        }
                        JsonObjectBuilder jsonObjectBuilder5 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder5, str3, Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder5, "approved", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder5, str, INSTANCE.getCONFIRMATION_APPROVED());
                        return new ToolExecution(jsonObjectBuilder5.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    case 3:
                        int i5 = c00232.I$0;
                        ask2 = (Delivery.Ask) c00232.L$4;
                        confirmationRequest = (ConfirmationRequest) c00232.L$3;
                        confirmationGate2 = (ConfirmationGate) c00232.L$2;
                        taskState3 = (TaskState) c00232.L$1;
                        UserExchange userExchange3 = (UserExchange) c00232.L$0;
                        ResultKt.throwOnFailure(objAnnounce);
                        objWithTimeoutOrNull = objAnnounce;
                        str = "message";
                        r0 = i5;
                        r16 = userExchange3;
                        confirmationGate = confirmationGate2;
                        taskState2 = taskState3;
                        ask = ask2;
                        r5 = r0;
                        confirmChoice = (ConfirmChoice) objWithTimeoutOrNull;
                        r1 = r16;
                        r15 = r16;
                        r1.confirmationReply = null;
                        r1.resolve(ask);
                        if (confirmChoice == null) {
                            confirmChoice2 = ConfirmChoice.Deny;
                        } else {
                            confirmChoice2 = confirmChoice;
                        }
                        confirmationGate.decide(confirmChoice2, (int) r5);
                        r1.setState.invoke(taskState2);
                        Function1<RunEvent, Unit> function4 = r1.emit;
                        if (confirmChoice == null) {
                            str2 = "timed_out";
                        } else if (confirmChoice2.getApproved()) {
                            str2 = "approved";
                        } else {
                            str2 = "declined";
                        }
                        function4.invoke(confirm$event(r1, confirmationRequest, str2));
                        if (confirmChoice2.getApproved()) {
                            return confirm$error("confirmation_declined", INSTANCE.getCONFIRMATION_DECLINED(), false);
                        }
                        JsonObjectBuilder jsonObjectBuilder6 = new JsonObjectBuilder();
                        JsonElementBuildersKt.put(jsonObjectBuilder6, str3, Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder6, "approved", Boxing.boxBoolean(true));
                        JsonElementBuildersKt.put(jsonObjectBuilder6, str, INSTANCE.getCONFIRMATION_APPROVED());
                        return new ToolExecution(jsonObjectBuilder6.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private static final RunEvent.Confirmation confirm$event(UserExchange this$0, ConfirmationRequest r, String decision) {
        long jLongValue = ((Number) this$0.now.invoke()).longValue();
        String strName = r.getAction().name();
        String strDetail = this$0.detail(r.getTarget());
        String strDetail2 = this$0.detail(r.getContent());
        String p0 = r.getAmount();
        return new RunEvent.Confirmation(jLongValue, strName, strDetail, strDetail2, p0 != null ? this$0.detail(p0) : null, decision);
    }

    private static final ToolExecution confirm$error(String code, String message, boolean recoverable) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", false);
        JsonElementBuildersKt.put(builder$iv, "error", code);
        JsonElementBuildersKt.put(builder$iv, "message", message);
        JsonElementBuildersKt.put(builder$iv, "recoverable", Boolean.valueOf(recoverable));
        JsonElementBuildersKt.put(builder$iv, "counts_as_failure", false);
        return new ToolExecution(builder$iv.build(), (byte[]) null, (Boolean) null, (Outcome) null, (byte[]) null, (List) null, (JsonObject) null, (JsonArray) null, (List) null, (List) null, (Place) null, 0L, 4094, (DefaultConstructorMarker) null);
    }

    private final String detail(String s) {
        return RunEvent.Companion.clip(Redactor.INSTANCE.text(s));
    }

    /* JADX INFO: compiled from: UserExchange.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/agent/UserExchange$Companion;", "", "<init>", "()V", "INPUT_TIMEOUT_MESSAGE", "", "getINPUT_TIMEOUT_MESSAGE", "()Ljava/lang/String;", "HANDBACK_NOTE", "getHANDBACK_NOTE", "NO_HANDBACK_NOTE", "getNO_HANDBACK_NOTE", "USER_FINISHED_PROMPT", "getUSER_FINISHED_PROMPT", "CONFIRMATION_DECLINED", "getCONFIRMATION_DECLINED", "CONFIRMATION_APPROVED", "getCONFIRMATION_APPROVED", "core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getINPUT_TIMEOUT_MESSAGE() {
            return Feedback.INSTANCE.get("no_answer_message");
        }

        public final String getHANDBACK_NOTE() {
            return Feedback.INSTANCE.get("handback_note");
        }

        public final String getNO_HANDBACK_NOTE() {
            return Feedback.INSTANCE.get("no_handback_note");
        }

        public final String getUSER_FINISHED_PROMPT() {
            return Feedback.INSTANCE.get("user_finished_prompt");
        }

        public final String getCONFIRMATION_DECLINED() {
            return Feedback.INSTANCE.get("confirmation_declined");
        }

        public final String getCONFIRMATION_APPROVED() {
            return Feedback.INSTANCE.get("confirmation_approved");
        }
    }
}
