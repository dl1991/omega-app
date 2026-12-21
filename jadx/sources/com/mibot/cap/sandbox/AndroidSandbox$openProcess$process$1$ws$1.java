package com.mibot.cap.sandbox;

import com.mibot.core.workspace.SandboxError;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.cap.sandbox.AndroidSandbox$openProcess$process$1$ws$1", f = "AndroidSandbox.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AndroidSandbox$openProcess$process$1$ws$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super File>, Object> {
    final /* synthetic */ boolean $network;
    final /* synthetic */ String $rel;
    final /* synthetic */ String $workspace;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidSandbox this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidSandbox$openProcess$process$1$ws$1(AndroidSandbox androidSandbox, String str, String str2, boolean z, Continuation<? super AndroidSandbox$openProcess$process$1$ws$1> continuation) {
        super(2, continuation);
        this.this$0 = androidSandbox;
        this.$workspace = str;
        this.$rel = str2;
        this.$network = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AndroidSandbox$openProcess$process$1$ws$1 androidSandbox$openProcess$process$1$ws$1 = new AndroidSandbox$openProcess$process$1$ws$1(this.this$0, this.$workspace, this.$rel, this.$network, continuation);
        androidSandbox$openProcess$process$1$ws$1.L$0 = obj;
        return androidSandbox$openProcess$process$1$ws$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super File> continuation) {
        return ((AndroidSandbox$openProcess$process$1$ws$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws SandboxError {
        Object objM13175constructorimpl;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                File it = this.this$0.dirs.workspace(this.$workspace);
                AndroidSandbox androidSandbox = this.this$0;
                String c = this.$rel;
                boolean z = this.$network;
                androidSandbox.dirs.ensureBindSources(it);
                androidSandbox.syncClientScript();
                if (!(c.length() > 0)) {
                    c = null;
                }
                if (c != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        androidSandbox.getFiles().mkdirs(it, c);
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    Result.m13174boximpl(objM13175constructorimpl);
                    break;
                }
                if (z) {
                    androidSandbox.writeResolvConf();
                }
                return it;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
