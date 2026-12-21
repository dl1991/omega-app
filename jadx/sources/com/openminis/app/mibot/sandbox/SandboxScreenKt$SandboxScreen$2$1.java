package com.openminis.app.mibot.sandbox;

import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import com.openminis.app.sandbox.RootfsManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SandboxScreen.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$2$1", f = "SandboxScreen.kt", i = {}, l = {83, 84}, m = "invokeSuspend", n = {}, s = {})
final class SandboxScreenKt$SandboxScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RootfsManager $mgr;
    final /* synthetic */ MutableLongState $size$delegate;
    final /* synthetic */ MutableState<String> $version$delegate;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SandboxScreenKt$SandboxScreen$2$1(RootfsManager rootfsManager, MutableLongState mutableLongState, MutableState<String> mutableState, Continuation<? super SandboxScreenKt$SandboxScreen$2$1> continuation) {
        super(2, continuation);
        this.$mgr = rootfsManager;
        this.$size$delegate = mutableLongState;
        this.$version$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SandboxScreenKt$SandboxScreen$2$1 sandboxScreenKt$SandboxScreen$2$1 = new SandboxScreenKt$SandboxScreen$2$1(this.$mgr, this.$size$delegate, this.$version$delegate, continuation);
        sandboxScreenKt$SandboxScreen$2$1.L$0 = obj;
        return sandboxScreenKt$SandboxScreen$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SandboxScreenKt$SandboxScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        MutableLongState mutableLongState;
        MutableLongState mutableLongState2;
        Long lBoxLong;
        MutableState<String> mutableState;
        Object objWithContext;
        MutableState<String> mutableState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    MutableLongState mutableLongState3 = this.$size$delegate;
                    RootfsManager rootfsManager = this.$mgr;
                    Result.Companion companion = Result.INSTANCE;
                    this.L$0 = mutableLongState3;
                    this.label = 1;
                    Object rootfsSize = rootfsManager.getRootfsSize(this);
                    if (rootfsSize == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = rootfsSize;
                    mutableLongState2 = mutableLongState3;
                    mutableLongState = null;
                    try {
                        $result = Result.m13175constructorimpl(Boxing.boxLong(((Number) $result).longValue()));
                        break;
                    } catch (Throwable th) {
                        mutableLongState = mutableLongState2;
                        th = th;
                        $result = $result;
                        Result.Companion companion2 = Result.INSTANCE;
                        mutableLongState2 = mutableLongState;
                        $result = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    lBoxLong = Boxing.boxLong(-1L);
                    if (Result.m13181isFailureimpl($result)) {
                        $result = lBoxLong;
                    }
                    mutableLongState2.setLongValue(((Number) $result).longValue());
                    mutableState = this.$version$delegate;
                    this.L$0 = mutableState;
                    this.label = 2;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(this.$mgr, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState2 = mutableState;
                    $result = objWithContext;
                    mutableState2.setValue((String) $result);
                    return Unit.INSTANCE;
                case 1:
                    MutableLongState mutableLongState4 = (MutableLongState) this.L$0;
                    ResultKt.throwOnFailure($result);
                    mutableLongState2 = mutableLongState4;
                    mutableLongState = null;
                    $result = Result.m13175constructorimpl(Boxing.boxLong(((Number) $result).longValue()));
                    lBoxLong = Boxing.boxLong(-1L);
                    if (Result.m13181isFailureimpl($result)) {
                        $result = lBoxLong;
                    }
                    mutableLongState2.setLongValue(((Number) $result).longValue());
                    mutableState = this.$version$delegate;
                    this.L$0 = mutableState;
                    this.label = 2;
                    objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(this.$mgr, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState2 = mutableState;
                    $result = objWithContext;
                    mutableState2.setValue((String) $result);
                    return Unit.INSTANCE;
                case 2:
                    mutableState2 = (MutableState) this.L$0;
                    ResultKt.throwOnFailure($result);
                    mutableState2.setValue((String) $result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxScreen.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.mibot.sandbox.SandboxScreenKt$SandboxScreen$2$1$2", f = "SandboxScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ RootfsManager $mgr;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(RootfsManager rootfsManager, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mgr = rootfsManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$mgr, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    RootfsManager rootfsManager = this.$mgr;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(StringsKt.trim((CharSequence) FilesKt.readText$default(new File(rootfsManager.getRootfsDir(), "etc/alpine-release"), null, 1, null)).toString());
                        break;
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        return null;
                    }
                    return objM13175constructorimpl;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
