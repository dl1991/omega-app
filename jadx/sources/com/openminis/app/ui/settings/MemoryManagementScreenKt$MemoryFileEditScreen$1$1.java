package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.openminis.app.data.repository.MemoryRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MemoryManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.MemoryManagementScreenKt$MemoryFileEditScreen$1$1", f = "MemoryManagementScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MemoryManagementScreenKt$MemoryFileEditScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $content$delegate;
    final /* synthetic */ String $fileName;
    final /* synthetic */ MemoryRepository $memoryRepository;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MemoryManagementScreenKt$MemoryFileEditScreen$1$1(MemoryRepository memoryRepository, String str, MutableState<String> mutableState, Continuation<? super MemoryManagementScreenKt$MemoryFileEditScreen$1$1> continuation) {
        super(2, continuation);
        this.$memoryRepository = memoryRepository;
        this.$fileName = str;
        this.$content$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryManagementScreenKt$MemoryFileEditScreen$1$1(this.$memoryRepository, this.$fileName, this.$content$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MemoryManagementScreenKt$MemoryFileEditScreen$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                MemoryManagementScreenKt.MemoryFileEditScreen$lambda$22(this.$content$delegate, this.$memoryRepository.readFile(this.$fileName));
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
