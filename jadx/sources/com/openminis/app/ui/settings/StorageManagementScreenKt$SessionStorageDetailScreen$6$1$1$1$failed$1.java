package com.openminis.app.ui.settings;

import androidx.compose.runtime.MutableState;
import com.openminis.app.data.session.SessionStorage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StorageManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.StorageManagementScreenKt$SessionStorageDetailScreen$6$1$1$1$failed$1", f = "StorageManagementScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class StorageManagementScreenKt$SessionStorageDetailScreen$6$1$1$1$failed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
    final /* synthetic */ MutableState<List<String>> $memberIds$delegate;
    final /* synthetic */ SessionStorage $storage;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StorageManagementScreenKt$SessionStorageDetailScreen$6$1$1$1$failed$1(MutableState<List<String>> mutableState, SessionStorage sessionStorage, Continuation<? super StorageManagementScreenKt$SessionStorageDetailScreen$6$1$1$1$failed$1> continuation) {
        super(2, continuation);
        this.$memberIds$delegate = mutableState;
        this.$storage = sessionStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StorageManagementScreenKt$SessionStorageDetailScreen$6$1$1$1$failed$1(this.$memberIds$delegate, this.$storage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
        return ((StorageManagementScreenKt$SessionStorageDetailScreen$6$1$1$1$failed$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Iterable $this$flatMapTo$iv$iv = StorageManagementScreenKt.SessionStorageDetailScreen$lambda$73(this.$memberIds$delegate);
                SessionStorage sessionStorage = this.$storage;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
                    String it = (String) element$iv$iv;
                    Iterable list$iv$iv = sessionStorage.deleteFilesDetailed(it).getFailedPaths();
                    CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
                }
                return (List) destination$iv$iv;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
