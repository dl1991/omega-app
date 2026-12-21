package com.openminis.app.ui.settings;

import com.openminis.app.data.MountedFoldersStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MountDetailScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$6$1$1$1", f = "MountDetailScreen.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
final class MountDetailScreenKt$MountDetailScreen$6$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MountedFoldersStore.Entry $entry;
    final /* synthetic */ Function0<Unit> $onBack;
    final /* synthetic */ MountedFoldersStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MountDetailScreenKt$MountDetailScreen$6$1$1$1(MountedFoldersStore mountedFoldersStore, MountedFoldersStore.Entry entry, Function0<Unit> function0, Continuation<? super MountDetailScreenKt$MountDetailScreen$6$1$1$1> continuation) {
        super(2, continuation);
        this.$store = mountedFoldersStore;
        this.$entry = entry;
        this.$onBack = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MountDetailScreenKt$MountDetailScreen$6$1$1$1(this.$store, this.$entry, this.$onBack, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MountDetailScreenKt$MountDetailScreen$6$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$store.remove(this.$entry.getId(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$onBack.invoke();
        return Unit.INSTANCE;
    }
}
