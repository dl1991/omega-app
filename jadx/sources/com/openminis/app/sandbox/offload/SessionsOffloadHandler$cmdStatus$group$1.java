package com.openminis.app.sandbox.offload;

import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.data.repository.ChatRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SessionsOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.sandbox.offload.SessionsOffloadHandler$cmdStatus$group$1", f = "SessionsOffloadHandler.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {})
final class SessionsOffloadHandler$cmdStatus$group$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ ChatSessionEntity $session;
    int label;
    final /* synthetic */ SessionsOffloadHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionsOffloadHandler$cmdStatus$group$1(ChatSessionEntity chatSessionEntity, SessionsOffloadHandler sessionsOffloadHandler, Continuation<? super SessionsOffloadHandler$cmdStatus$group$1> continuation) {
        super(2, continuation);
        this.$session = chatSessionEntity;
        this.this$0 = sessionsOffloadHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionsOffloadHandler$cmdStatus$group$1(this.$session, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((SessionsOffloadHandler$cmdStatus$group$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String name = null;
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String it = this.$session.getFolderId();
                if (it != null) {
                    ChatRepository chatRepository = this.this$0.repo;
                    this.label = 1;
                    Object folder = chatRepository.getFolder(it, this);
                    if (folder == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = folder;
                    FolderEntity folderEntity = (FolderEntity) $result;
                    name = folderEntity != null ? folderEntity.getName() : null;
                }
                return name;
            case 1:
                ResultKt.throwOnFailure($result);
                FolderEntity folderEntity2 = (FolderEntity) $result;
                if (folderEntity2 != null) {
                }
                return name;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
