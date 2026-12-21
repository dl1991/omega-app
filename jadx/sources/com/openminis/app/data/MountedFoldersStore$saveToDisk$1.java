package com.openminis.app.data;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: MountedFoldersStore.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.data.MountedFoldersStore", f = "MountedFoldersStore.kt", i = {}, l = {341}, m = "saveToDisk-gIAlu-s", n = {}, s = {})
final class MountedFoldersStore$saveToDisk$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MountedFoldersStore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MountedFoldersStore$saveToDisk$1(MountedFoldersStore mountedFoldersStore, Continuation<? super MountedFoldersStore$saveToDisk$1> continuation) {
        super(continuation);
        this.this$0 = mountedFoldersStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM9599saveToDiskgIAlus = this.this$0.m9599saveToDiskgIAlus(null, this);
        return objM9599saveToDiskgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM9599saveToDiskgIAlus : Result.m13174boximpl(objM9599saveToDiskgIAlus);
    }
}
