package com.openminis.app.ui.chat;

import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.agent.jobs.HelperRunner;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatViewModel.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$startBackgroundHelper$mirror$1", f = "ChatViewModel.kt", i = {0, SendReturnMode.PREF_SEND}, l = {14917, 14931}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
final class ChatViewModel$startBackgroundHelper$mirror$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $childId;
    final /* synthetic */ ChatViewModel $childVm;
    final /* synthetic */ HelperRunner $hr;
    final /* synthetic */ long $startedAt;
    final /* synthetic */ String $title;
    final /* synthetic */ String $toolId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChatViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatViewModel$startBackgroundHelper$mirror$1(ChatViewModel chatViewModel, ChatViewModel chatViewModel2, String str, HelperRunner helperRunner, String str2, String str3, long j, Continuation<? super ChatViewModel$startBackgroundHelper$mirror$1> continuation) {
        super(2, continuation);
        this.$childVm = chatViewModel;
        this.this$0 = chatViewModel2;
        this.$toolId = str;
        this.$hr = helperRunner;
        this.$childId = str2;
        this.$title = str3;
        this.$startedAt = j;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Continuation<Unit> chatViewModel$startBackgroundHelper$mirror$1 = new ChatViewModel$startBackgroundHelper$mirror$1(this.$childVm, this.this$0, this.$toolId, this.$hr, this.$childId, this.$title, this.$startedAt, continuation);
        chatViewModel$startBackgroundHelper$mirror$1.L$0 = obj;
        return chatViewModel$startBackgroundHelper$mirror$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00c2 -> B:24:0x00c5). Please report as a decompilation issue!!! */
    public final Object invokeSuspend(Object $result) {
        CoroutineScope $this$launch;
        ChatViewModel$startBackgroundHelper$mirror$1 chatViewModel$startBackgroundHelper$mirror$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$launch = (CoroutineScope) this.L$0;
                chatViewModel$startBackgroundHelper$mirror$1 = this;
                if (!CoroutineScopeKt.isActive($this$launch) && ((Boolean) chatViewModel$startBackgroundHelper$mirror$1.$childVm.isStreaming().getValue()).booleanValue()) {
                    chatViewModel$startBackgroundHelper$mirror$1.L$0 = $this$launch;
                    chatViewModel$startBackgroundHelper$mirror$1.label = 1;
                    if (DelayKt.delay(1000L, (Continuation) chatViewModel$startBackgroundHelper$mirror$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AgentJobRegistry.INSTANCE.drainIfStalled();
                    if (!CoroutineScopeKt.isActive($this$launch) && ((Boolean) chatViewModel$startBackgroundHelper$mirror$1.$childVm.isStreaming().getValue()).booleanValue()) {
                        Pair pairStartBackgroundHelper$childCurrentTool$397 = ChatViewModel.startBackgroundHelper$childCurrentTool$397(chatViewModel$startBackgroundHelper$mirror$1.this$0, chatViewModel$startBackgroundHelper$mirror$1.$childVm);
                        String tool = (String) pairStartBackgroundHelper$childCurrentTool$397.component1();
                        String activity = (String) pairStartBackgroundHelper$childCurrentTool$397.component2();
                        chatViewModel$startBackgroundHelper$mirror$1.L$0 = $this$launch;
                        chatViewModel$startBackgroundHelper$mirror$1.label = 2;
                        if (BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass1(chatViewModel$startBackgroundHelper$mirror$1.this$0, chatViewModel$startBackgroundHelper$mirror$1.$toolId, chatViewModel$startBackgroundHelper$mirror$1.$hr, chatViewModel$startBackgroundHelper$mirror$1.$childId, chatViewModel$startBackgroundHelper$mirror$1.$title, tool, activity, chatViewModel$startBackgroundHelper$mirror$1.$startedAt, null), (Continuation) chatViewModel$startBackgroundHelper$mirror$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (!CoroutineScopeKt.isActive($this$launch)) {
                        }
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            case SendReturnMode.PREF_SEND /* 1 */:
                $this$launch = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure($result);
                chatViewModel$startBackgroundHelper$mirror$1 = this;
                AgentJobRegistry.INSTANCE.drainIfStalled();
                if (!CoroutineScopeKt.isActive($this$launch)) {
                    break;
                }
                return Unit.INSTANCE;
            case 2:
                $this$launch = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure($result);
                chatViewModel$startBackgroundHelper$mirror$1 = this;
                if (!CoroutineScopeKt.isActive($this$launch)) {
                    break;
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatViewModel$startBackgroundHelper$mirror$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.chat.ChatViewModel$startBackgroundHelper$mirror$1$1", f = "ChatViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $activity;
        final /* synthetic */ String $childId;
        final /* synthetic */ HelperRunner $hr;
        final /* synthetic */ long $startedAt;
        final /* synthetic */ String $title;
        final /* synthetic */ String $tool;
        final /* synthetic */ String $toolId;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ChatViewModel chatViewModel, String str, HelperRunner helperRunner, String str2, String str3, String str4, String str5, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = chatViewModel;
            this.$toolId = str;
            this.$hr = helperRunner;
            this.$childId = str2;
            this.$title = str3;
            this.$tool = str4;
            this.$activity = str5;
            this.$startedAt = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$toolId, this.$hr, this.$childId, this.$title, this.$tool, this.$activity, this.$startedAt, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    ChatViewModel chatViewModel = this.this$0;
                    String str = this.$toolId;
                    HelperRunner helperRunner = this.$hr;
                    String str2 = this.$childId;
                    String str3 = this.$title;
                    String str4 = this.$tool;
                    String str5 = this.$activity;
                    if (str5.length() == 0) {
                        str5 = "running in background";
                    }
                    chatViewModel.writeDelegateBlock$app_githubDebug(str, helperRunner.progressJson(str2, str3, str4, str5, System.currentTimeMillis() - this.$startedAt, true), ToolBlockStatus.RUNNING);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
