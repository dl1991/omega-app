package com.openminis.app.ui.settings;

import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import com.openminis.app.data.MountedFoldersStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MountedFoldersScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$1$1", f = "MountedFoldersScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SwipeToDismissBoxState $dismissState;
    final /* synthetic */ MountedFoldersStore.Entry $entry;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MountedFoldersStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$1$1(SwipeToDismissBoxState swipeToDismissBoxState, CoroutineScope coroutineScope, MountedFoldersStore mountedFoldersStore, MountedFoldersStore.Entry entry, Continuation<? super MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$1$1> continuation) {
        super(2, continuation);
        this.$dismissState = swipeToDismissBoxState;
        this.$scope = coroutineScope;
        this.$store = mountedFoldersStore;
        this.$entry = entry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$1$1(this.$dismissState, this.$scope, this.$store, this.$entry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (this.$dismissState.getCurrentValue() == SwipeToDismissBoxValue.EndToStart) {
                    BuildersKt__Builders_commonKt.launch$default(this.$scope, null, null, new AnonymousClass1(this.$store, this.$entry, null), 3, null);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: MountedFoldersScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.MountedFoldersScreenKt$MountedFoldersScreen$3$1$2$1$2$1$1$1", f = "MountedFoldersScreen.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MountedFoldersStore.Entry $entry;
        final /* synthetic */ MountedFoldersStore $store;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MountedFoldersStore mountedFoldersStore, MountedFoldersStore.Entry entry, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$store = mountedFoldersStore;
            this.$entry = entry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$store, this.$entry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return Unit.INSTANCE;
        }
    }
}
