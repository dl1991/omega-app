package com.openminis.app.mibot.groups;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: GroupChats.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_MESSAGE, "Lcom/openminis/app/mibot/groups/GroupMessage;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.groups.GroupChats$send$job$1$result$1", f = "GroupChats.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class GroupChats$send$job$1$result$1 extends SuspendLambda implements Function2<GroupMessage, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $groupId;
    final /* synthetic */ GroupChatStore $st;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GroupChats$send$job$1$result$1(GroupChatStore groupChatStore, String str, Continuation<? super GroupChats$send$job$1$result$1> continuation) {
        super(2, continuation);
        this.$st = groupChatStore;
        this.$groupId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GroupChats$send$job$1$result$1 groupChats$send$job$1$result$1 = new GroupChats$send$job$1$result$1(this.$st, this.$groupId, continuation);
        groupChats$send$job$1$result$1.L$0 = obj;
        return groupChats$send$job$1$result$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(GroupMessage groupMessage, Continuation<? super Unit> continuation) {
        return ((GroupChats$send$job$1$result$1) create(groupMessage, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                GroupMessage msg = (GroupMessage) this.L$0;
                GroupChatStore.append$default(this.$st, this.$groupId, CollectionsKt.listOf(msg), 0L, 4, null);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
