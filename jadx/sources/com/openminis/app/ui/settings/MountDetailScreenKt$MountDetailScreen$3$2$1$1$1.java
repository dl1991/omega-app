package com.openminis.app.ui.settings;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.runtime.MutableState;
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
@DebugMetadata(c = "com.openminis.app.ui.settings.MountDetailScreenKt$MountDetailScreen$3$2$1$1$1", f = "MountDetailScreen.kt", i = {}, l = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {}, s = {})
final class MountDetailScreenKt$MountDetailScreen$3$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $allowWrite$delegate;
    final /* synthetic */ boolean $allowWriteChanged;
    final /* synthetic */ MountedFoldersStore.Entry $entry;
    final /* synthetic */ boolean $nameChanged;
    final /* synthetic */ String $nameTrimmed;
    final /* synthetic */ Function0<Unit> $onBack;
    final /* synthetic */ MountedFoldersStore $store;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MountDetailScreenKt$MountDetailScreen$3$2$1$1$1(boolean z, MountedFoldersStore mountedFoldersStore, MountedFoldersStore.Entry entry, String str, boolean z2, Function0<Unit> function0, MutableState<Boolean> mutableState, Continuation<? super MountDetailScreenKt$MountDetailScreen$3$2$1$1$1> continuation) {
        super(2, continuation);
        this.$nameChanged = z;
        this.$store = mountedFoldersStore;
        this.$entry = entry;
        this.$nameTrimmed = str;
        this.$allowWriteChanged = z2;
        this.$onBack = function0;
        this.$allowWrite$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MountDetailScreenKt$MountDetailScreen$3$2$1$1$1(this.$nameChanged, this.$store, this.$entry, this.$nameTrimmed, this.$allowWriteChanged, this.$onBack, this.$allowWrite$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MountDetailScreenKt$MountDetailScreen$3$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (this.$nameChanged) {
                    this.label = 1;
                    if (this.$store.rename(this.$entry.getId(), this.$nameTrimmed, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (this.$allowWriteChanged) {
                    this.label = 2;
                    if (this.$store.setUserAllowWrite(this.$entry.getId(), MountDetailScreenKt.MountDetailScreen$lambda$8(this.$allowWrite$delegate), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$onBack.invoke();
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                if (this.$allowWriteChanged) {
                    this.label = 2;
                    if (this.$store.setUserAllowWrite(this.$entry.getId(), MountDetailScreenKt.MountDetailScreen$lambda$8(this.$allowWrite$delegate), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                this.$onBack.invoke();
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                this.$onBack.invoke();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
