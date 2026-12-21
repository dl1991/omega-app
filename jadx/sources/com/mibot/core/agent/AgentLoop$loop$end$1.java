package com.mibot.core.agent;

import com.mibot.core.model.ChatModel;
import com.mibot.core.model.ModelReply;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AgentLoop.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* synthetic */ class AgentLoop$loop$end$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    final /* synthetic */ long $latencyMs;
    final /* synthetic */ long $repliedAtMs;
    final /* synthetic */ Ref.ObjectRef<ModelReply> $reply;
    final /* synthetic */ long $retryWaitMs;
    final /* synthetic */ int $step;
    final /* synthetic */ String $text;
    final /* synthetic */ String $tool;
    final /* synthetic */ Ref.ObjectRef<ChatModel> $used;
    final /* synthetic */ AgentLoop this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AgentLoop$loop$end$1(AgentLoop agentLoop, int i, String str, String str2, Ref.ObjectRef<ModelReply> objectRef, long j, Ref.ObjectRef<ChatModel> objectRef2, long j2, long j3) {
        super(1, Intrinsics.Kotlin.class, "recordReply", "loop$recordReply(Lcom/mibot/core/agent/AgentLoop;ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/Ref$ObjectRef;JLkotlin/jvm/internal/Ref$ObjectRef;JJLjava/lang/String;)V", 0);
        this.this$0 = agentLoop;
        this.$step = i;
        this.$text = str;
        this.$tool = str2;
        this.$reply = objectRef;
        this.$latencyMs = j;
        this.$used = objectRef2;
        this.$retryWaitMs = j2;
        this.$repliedAtMs = j3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        AgentLoop.loop$recordReply(this.this$0, this.$step, this.$text, this.$tool, this.$reply, this.$latencyMs, this.$used, this.$retryWaitMs, this.$repliedAtMs, p0);
    }
}
