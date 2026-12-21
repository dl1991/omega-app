package com.omegabot.ui;

import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.ChatRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaDrawer.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.omegabot.ui.OmegaDrawerKt$OmegaDrawer$togglePin$1", f = "OmegaDrawer.kt", i = {}, l = {306}, m = "invokeSuspend", n = {}, s = {})
final class OmegaDrawerKt$OmegaDrawer$togglePin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $pinned;
    final /* synthetic */ ChatRepository $repo;
    final /* synthetic */ ChatSessionEntity $se;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OmegaDrawerKt$OmegaDrawer$togglePin$1(ChatRepository chatRepository, ChatSessionEntity chatSessionEntity, boolean z, Continuation<? super OmegaDrawerKt$OmegaDrawer$togglePin$1> continuation) {
        super(2, continuation);
        this.$repo = chatRepository;
        this.$se = chatSessionEntity;
        this.$pinned = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmegaDrawerKt$OmegaDrawer$togglePin$1(this.$repo, this.$se, this.$pinned, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((OmegaDrawerKt$OmegaDrawer$togglePin$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        ChatDao dao;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ChatRepository chatRepository = this.$repo;
                if (chatRepository != null && (dao = chatRepository.getDao()) != null) {
                    String id = this.$se.getId();
                    Long lBoxLong = this.$pinned ? null : Boxing.boxLong(System.currentTimeMillis());
                    this.label = 1;
                    if (ChatDao.DefaultImpls.updatePinnedAt$default(dao, id, lBoxLong, 0L, this, 4, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
