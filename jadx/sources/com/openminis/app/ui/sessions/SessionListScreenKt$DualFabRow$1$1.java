package com.openminis.app.ui.sessions;

import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$1$1", f = "SessionListScreen.kt", i = {0}, l = {1863}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
final class SessionListScreenKt$DualFabRow$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isSearchActive;
    final /* synthetic */ SoftwareKeyboardController $keyboardController;
    final /* synthetic */ FocusRequester $searchFocusRequester;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SessionListScreenKt$DualFabRow$1$1(boolean z, SoftwareKeyboardController softwareKeyboardController, FocusRequester focusRequester, Continuation<? super SessionListScreenKt$DualFabRow$1$1> continuation) {
        super(2, continuation);
        this.$isSearchActive = z;
        this.$keyboardController = softwareKeyboardController;
        this.$searchFocusRequester = focusRequester;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SessionListScreenKt$DualFabRow$1$1 sessionListScreenKt$DualFabRow$1$1 = new SessionListScreenKt$DualFabRow$1$1(this.$isSearchActive, this.$keyboardController, this.$searchFocusRequester, continuation);
        sessionListScreenKt$DualFabRow$1$1.L$0 = obj;
        return sessionListScreenKt$DualFabRow$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SessionListScreenKt$DualFabRow$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        SoftwareKeyboardController softwareKeyboardController;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CoroutineScope $this$LaunchedEffect = (CoroutineScope) this.L$0;
                if (this.$isSearchActive) {
                    this.L$0 = $this$LaunchedEffect;
                    this.label = 1;
                    if (DelayKt.delay(50L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    FocusRequester focusRequester = this.$searchFocusRequester;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(FocusRequester.m4866requestFocus3ESFkO8$default(focusRequester, 0, 1, null)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    softwareKeyboardController = this.$keyboardController;
                    if (softwareKeyboardController != null) {
                        softwareKeyboardController.show();
                    }
                    break;
                }
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure($result);
                FocusRequester focusRequester2 = this.$searchFocusRequester;
                Result.Companion companion3 = Result.INSTANCE;
                Result.m13175constructorimpl(Boxing.boxBoolean(FocusRequester.m4866requestFocus3ESFkO8$default(focusRequester2, 0, 1, null)));
                softwareKeyboardController = this.$keyboardController;
                if (softwareKeyboardController != null) {
                    softwareKeyboardController.show();
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
