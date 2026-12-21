package com.mibot.core.agent;

import com.mibot.core.model.ChatModel;
import com.mibot.core.model.Message;
import com.mibot.core.model.ModelReply;
import com.mibot.core.model.Part;
import com.mibot.core.prompt.Prompts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* JADX INFO: compiled from: OutcomeJudge.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/agent/JudgedOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.agent.OutcomeJudge$judge$result$1", f = "OutcomeJudge.kt", i = {}, l = {LockFreeTaskQueueCore.CLOSED_SHIFT}, m = "invokeSuspend", n = {}, s = {})
final class OutcomeJudge$judge$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JudgedOutcome>, Object> {
    final /* synthetic */ ChatModel $candidate;
    final /* synthetic */ List<Message> $messages;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OutcomeJudge$judge$result$1(ChatModel chatModel, List<Message> list, Continuation<? super OutcomeJudge$judge$result$1> continuation) {
        super(2, continuation);
        this.$candidate = chatModel;
        this.$messages = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OutcomeJudge$judge$result$1(this.$candidate, this.$messages, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JudgedOutcome> continuation) {
        return ((OutcomeJudge$judge$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object objComplete = this.$candidate.complete(Prompts.INSTANCE.role("outcome_judge"), this.$messages, CollectionsKt.emptyList(), this);
                if (objComplete == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objComplete;
                break;
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ModelReply reply = (ModelReply) $result;
        OutcomeJudge.Companion companion = OutcomeJudge.INSTANCE;
        Iterable $this$filterIsInstanceTo$iv$iv = reply.getParts();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
            if (element$iv$iv instanceof Part.Text) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        return companion.parse(CollectionsKt.joinToString$default((List) destination$iv$iv, "", null, null, 0, null, new Function1() { // from class: com.mibot.core.agent.OutcomeJudge$judge$result$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OutcomeJudge$judge$result$1.invokeSuspend$lambda$0((Part.Text) obj);
            }
        }, 30, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$0(Part.Text it) {
        return it.getText();
    }
}
