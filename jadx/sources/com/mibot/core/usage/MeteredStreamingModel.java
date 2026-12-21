package com.mibot.core.usage;

import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.StreamingChatModel;
import com.mibot.core.model.ToolSpec;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MeteredModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJF\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00150\u0014H\u0096@¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/mibot/core/usage/MeteredStreamingModel;", "Lcom/mibot/core/usage/MeteredModel;", "Lcom/mibot/core/model/StreamingChatModel;", "inner", "source", "Lcom/mibot/core/usage/UsageSource;", "sink", "Lcom/mibot/core/usage/UsageSink;", "<init>", "(Lcom/mibot/core/model/StreamingChatModel;Lcom/mibot/core/usage/UsageSource;Lcom/mibot/core/usage/UsageSink;)V", "completeStreaming", "Lcom/mibot/core/model/ModelReply;", "system", "", "messages", "", "Lcom/mibot/core/model/Message;", "tools", "Lcom/mibot/core/model/ToolSpec;", "onText", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
final class MeteredStreamingModel extends MeteredModel implements StreamingChatModel {
    private final StreamingChatModel inner;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MeteredStreamingModel(StreamingChatModel inner, UsageSource source, UsageSink sink) {
        super(inner, source, sink);
        Intrinsics.checkNotNullParameter(inner, "inner");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.inner = inner;
    }

    /* JADX INFO: renamed from: com.mibot.core.usage.MeteredStreamingModel$completeStreaming$2, reason: invalid class name */
    /* JADX INFO: compiled from: MeteredModel.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/model/ModelReply;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.usage.MeteredStreamingModel$completeStreaming$2", f = "MeteredModel.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ModelReply>, Object> {
        final /* synthetic */ List<Message> $messages;
        final /* synthetic */ Function1<String, Unit> $onText;
        final /* synthetic */ String $system;
        final /* synthetic */ List<ToolSpec> $tools;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(String str, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$system = str;
            this.$messages = list;
            this.$tools = list2;
            this.$onText = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MeteredStreamingModel.this.new AnonymousClass2(this.$system, this.$messages, this.$tools, this.$onText, continuation);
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
                    Object objCompleteStreaming = MeteredStreamingModel.this.inner.completeStreaming(this.$system, this.$messages, this.$tools, this.$onText, this);
                    return objCompleteStreaming == coroutine_suspended ? coroutine_suspended : objCompleteStreaming;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // com.mibot.core.model.StreamingChatModel
    public Object completeStreaming(String system, List<Message> list, List<ToolSpec> list2, Function1<? super String, Unit> function1, Continuation<? super ModelReply> continuation) {
        return counted(new AnonymousClass2(system, list, list2, function1, null), continuation);
    }
}
