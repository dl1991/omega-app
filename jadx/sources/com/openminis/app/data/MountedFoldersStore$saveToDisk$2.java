package com.openminis.app.data;

import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.internal.ArrayListSerializer;

/* JADX INFO: compiled from: MountedFoldersStore.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.data.MountedFoldersStore$saveToDisk$2", f = "MountedFoldersStore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MountedFoldersStore$saveToDisk$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ List<MountedFoldersStore.Entry> $list;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MountedFoldersStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MountedFoldersStore$saveToDisk$2(MountedFoldersStore mountedFoldersStore, List<MountedFoldersStore.Entry> list, Continuation<? super MountedFoldersStore$saveToDisk$2> continuation) {
        super(2, continuation);
        this.this$0 = mountedFoldersStore;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MountedFoldersStore$saveToDisk$2 mountedFoldersStore$saveToDisk$2 = new MountedFoldersStore$saveToDisk$2(this.this$0, this.$list, continuation);
        mountedFoldersStore$saveToDisk$2.L$0 = obj;
        return mountedFoldersStore$saveToDisk$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
        return ((MountedFoldersStore$saveToDisk$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM13175constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                MountedFoldersStore mountedFoldersStore = this.this$0;
                List<MountedFoldersStore.Entry> list = this.$list;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    File storeFile = mountedFoldersStore.getStoreFile();
                    StringFormat $this$encodeToString$iv = MountedFoldersStore.JSON;
                    $this$encodeToString$iv.getSerializersModule();
                    FilesKt.writeText$default(storeFile, $this$encodeToString$iv.encodeToString(new ArrayListSerializer(MountedFoldersStore.Entry.INSTANCE.serializer()), list), null, 2, null);
                    objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    break;
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m13174boximpl(objM13175constructorimpl);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
