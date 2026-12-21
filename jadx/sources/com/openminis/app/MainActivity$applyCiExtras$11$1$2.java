package com.openminis.app;

import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.data.repository.ChatRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "sid", "", InterfacesKt.DESCRIBED_ROLE, "parts"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.MainActivity$applyCiExtras$11$1$2", f = "MainActivity.kt", i = {}, l = {925}, m = "invokeSuspend", n = {}, s = {})
final class MainActivity$applyCiExtras$11$1$2 extends SuspendLambda implements Function4<String, String, String, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChatRepository $repo;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$applyCiExtras$11$1$2(ChatRepository chatRepository, Continuation<? super MainActivity$applyCiExtras$11$1$2> continuation) {
        super(4, continuation);
        this.$repo = chatRepository;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(String str, String str2, String str3, Continuation<? super Unit> continuation) {
        MainActivity$applyCiExtras$11$1$2 mainActivity$applyCiExtras$11$1$2 = new MainActivity$applyCiExtras$11$1$2(this.$repo, continuation);
        mainActivity$applyCiExtras$11$1$2.L$0 = str;
        mainActivity$applyCiExtras$11$1$2.L$1 = str2;
        mainActivity$applyCiExtras$11$1$2.L$2 = str3;
        return mainActivity$applyCiExtras$11$1$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String sid = (String) this.L$0;
                String role = (String) this.L$1;
                String parts = (String) this.L$2;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (this.$repo.appendMessage(sid, role, parts, (56 & 8) != 0 ? null : null, (56 & 16) != 0 ? null : null, (56 & 32) != 0 ? null : null, this) == coroutine_suspended) {
                    return coroutine_suspended;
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
