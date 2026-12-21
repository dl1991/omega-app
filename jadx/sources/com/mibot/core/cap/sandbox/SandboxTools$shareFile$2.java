package com.mibot.core.cap.sandbox;

import androidx.autofill.HintConstants;
import com.mibot.core.tool.Args;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Ljava/io/File;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mibot.core.cap.sandbox.SandboxTools$shareFile$2", f = "SandboxTools.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class SandboxTools$shareFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends File, ? extends String>>, Object> {
    final /* synthetic */ Args $a;
    final /* synthetic */ String $ws;
    int label;
    final /* synthetic */ SandboxTools this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxTools$shareFile$2(SandboxTools sandboxTools, String str, Args args, Continuation<? super SandboxTools$shareFile$2> continuation) {
        super(2, continuation);
        this.this$0 = sandboxTools;
        this.$ws = str;
        this.$a = args;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SandboxTools$shareFile$2(this.this$0, this.$ws, this.$a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, ? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Pair<? extends File, String>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Pair<? extends File, String>> continuation) {
        return ((SandboxTools$shareFile$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ShareRules shareRules = ShareRules.INSTANCE;
                SandboxPort sandboxPort = this.this$0.sandbox;
                String str = this.$ws;
                String strStr$default = Args.str$default(this.$a, "path", 0, 4096, 2, null);
                Intrinsics.checkNotNull(strStr$default);
                return shareRules.check(sandboxPort, str, strStr$default, this.$a.str(HintConstants.AUTOFILL_HINT_NAME, 0, 200));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
