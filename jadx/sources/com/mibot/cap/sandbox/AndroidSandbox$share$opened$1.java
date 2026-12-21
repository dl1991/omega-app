package com.mibot.cap.sandbox;

import com.mibot.core.workspace.GatedFile;
import com.mibot.core.workspace.WorkspaceFileGate;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AndroidSandbox.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/core/workspace/GatedFile;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$share$opened$1", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSandbox$share$opened$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GatedFile>, Object> {
    final /* synthetic */ String $rel;
    final /* synthetic */ File $within;
    int label;
    final /* synthetic */ AndroidSandbox this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSandbox$share$opened$1(AndroidSandbox androidSandbox, File file, String str, Continuation<? super AndroidSandbox$share$opened$1> continuation) {
        super(2, continuation);
        this.this$0 = androidSandbox;
        this.$within = file;
        this.$rel = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidSandbox$share$opened$1(this.this$0, this.$within, this.$rel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GatedFile> continuation) {
        return ((AndroidSandbox$share$opened$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return WorkspaceFileGate.openRead$default(this.this$0.getFiles(), this.$within, this.$rel, null, 4, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
