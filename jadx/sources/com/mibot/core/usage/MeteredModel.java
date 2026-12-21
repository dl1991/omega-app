package com.mibot.core.usage;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.model.Capabilities;
import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.model.Usage;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: MeteredModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0012\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ2\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019H\u0096@¢\u0006\u0002\u0010\u001dJ,\u0010\u001e\u001a\u00020\u00162\u001c\u0010\u001f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160!\u0012\u0006\u0012\u0004\u0018\u00010\"0 H\u0084@¢\u0006\u0002\u0010#J$\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+H\u0002R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006,"}, d2 = {"Lcom/mibot/core/usage/MeteredModel;", "Lcom/mibot/core/model/ChatModel;", "inner", "source", "Lcom/mibot/core/usage/UsageSource;", "sink", "Lcom/mibot/core/usage/UsageSink;", "<init>", "(Lcom/mibot/core/model/ChatModel;Lcom/mibot/core/usage/UsageSource;Lcom/mibot/core/usage/UsageSink;)V", "getSource", "()Lcom/mibot/core/usage/UsageSource;", "getSink", "()Lcom/mibot/core/usage/UsageSink;", "capabilities", "Lcom/mibot/core/model/Capabilities;", "getCapabilities", "()Lcom/mibot/core/model/Capabilities;", HintConstants.AUTOFILL_HINT_NAME, "", "getName", "()Ljava/lang/String;", "complete", "Lcom/mibot/core/model/ModelReply;", "system", "messages", "", "Lcom/mibot/core/model/Message;", "tools", "Lcom/mibot/core/model/ToolSpec;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "counted", NotificationCompat.CATEGORY_CALL, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AppsAfterTask.KEY_NOTE, "", "usage", "Lcom/mibot/core/model/Usage;", "tally", "Lcom/mibot/core/usage/RunUsageTally;", "httpAttempts", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
class MeteredModel implements ChatModel {
    private final ChatModel inner;
    private final UsageSink sink;
    private final UsageSource source;

    /* JADX INFO: renamed from: com.mibot.core.usage.MeteredModel$counted$1, reason: invalid class name */
    /* JADX INFO: compiled from: MeteredModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.usage.MeteredModel", f = "MeteredModel.kt", i = {0, 0, 0}, l = {62}, m = "counted", n = {"this", "tally", "attempts"}, s = {"L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MeteredModel.this.counted(null, this);
        }
    }

    @Override // com.mibot.core.model.ChatModel
    public Object complete(String str, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) {
        return complete$suspendImpl(this, str, list, list2, continuation);
    }

    public MeteredModel(ChatModel inner, UsageSource source, UsageSink sink) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.inner = inner;
        this.source = source;
        this.sink = sink;
    }

    protected final UsageSink getSink() {
        return this.sink;
    }

    protected final UsageSource getSource() {
        return this.source;
    }

    @Override // com.mibot.core.model.ChatModel
    public Capabilities getCapabilities() {
        return this.inner.getCapabilities();
    }

    @Override // com.mibot.core.model.ChatModel
    public String getName() {
        return this.inner.getName();
    }

    /* JADX INFO: renamed from: com.mibot.core.usage.MeteredModel$complete$2, reason: invalid class name */
    /* JADX INFO: compiled from: MeteredModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/model/ModelReply;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.usage.MeteredModel$complete$2", f = "MeteredModel.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ModelReply>, Object> {
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ String $system;
        final /* synthetic */ List<ToolSpec> $tools;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<Message> list, List<ToolSpec> list2, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$system = str;
            this.$messages = list;
            this.$tools = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeteredModel.this.new AnonymousClass2(this.$system, this.$messages, this.$tools, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ModelReply> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objComplete = MeteredModel.this.inner.complete(this.$system, this.$messages, this.$tools, this);
                    return objComplete == coroutine_suspended ? coroutine_suspended : objComplete;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    static /* synthetic */ Object complete$suspendImpl(MeteredModel $this, String system, List<Message> list, List<ToolSpec> list2, Continuation<? super ModelReply> continuation) {
        return $this.counted($this.new AnonymousClass2(system, list, list2, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    protected final Object counted(Function1<? super Continuation<? super ModelReply>, ? extends Object> function1, Continuation<? super ModelReply> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        MeteredModel meteredModel;
        RunUsageTally tally;
        Throwable e;
        ModelHttpAttempts attempts;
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
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                meteredModel = this;
                RunUsageTally tally2 = (RunUsageTally) anonymousClass1.getContext().get(RunUsageTally.INSTANCE);
                ModelHttpAttempts attempts2 = new ModelHttpAttempts();
                try {
                    MeteredModel$counted$reply$1 meteredModel$counted$reply$1 = new MeteredModel$counted$reply$1(function1, null);
                    anonymousClass1.L$0 = meteredModel;
                    anonymousClass1.L$1 = tally2;
                    anonymousClass1.L$2 = attempts2;
                    anonymousClass1.label = 1;
                    objWithContext = BuildersKt.withContext(attempts2, meteredModel$counted$reply$1, anonymousClass1);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    tally = tally2;
                    attempts = attempts2;
                    ModelReply reply = (ModelReply) objWithContext;
                    meteredModel.note(reply.getUsage(), tally, attempts.getStarted());
                    return reply;
                } catch (Throwable th) {
                    tally = tally2;
                    e = th;
                    attempts = attempts2;
                    meteredModel.note(null, tally, attempts.getStarted());
                    throw e;
                }
            case 1:
                attempts = (ModelHttpAttempts) anonymousClass1.L$2;
                tally = (RunUsageTally) anonymousClass1.L$1;
                meteredModel = (MeteredModel) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    ModelReply reply2 = (ModelReply) objWithContext;
                    meteredModel.note(reply2.getUsage(), tally, attempts.getStarted());
                    return reply2;
                } catch (Throwable th2) {
                    e = th2;
                    meteredModel.note(null, tally, attempts.getStarted());
                    throw e;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void note(Usage usage, RunUsageTally tally, int httpAttempts) {
        try {
            Result.Companion companion = Result.INSTANCE;
            MeteredModel $this$note_u24lambda_u240 = this;
            $this$note_u24lambda_u240.sink.record($this$note_u24lambda_u240.source, usage, httpAttempts);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (tally != null) {
            tally.add(usage, httpAttempts);
        }
    }
}
