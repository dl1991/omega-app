package com.openminis.app.webapp;

import com.openminis.app.MinisApp;
import com.openminis.app.data.db.WebAppShortcutEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WebAppActivity.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/db/WebAppShortcutEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.webapp.WebAppActivity$onCreate$3$shortcut$1", f = "WebAppActivity.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
final class WebAppActivity$onCreate$3$shortcut$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WebAppShortcutEntity>, Object> {
    final /* synthetic */ MinisApp $app;
    final /* synthetic */ String $shortcutId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebAppActivity$onCreate$3$shortcut$1(MinisApp minisApp, String str, Continuation<? super WebAppActivity$onCreate$3$shortcut$1> continuation) {
        super(2, continuation);
        this.$app = minisApp;
        this.$shortcutId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebAppActivity$onCreate$3$shortcut$1(this.$app, this.$shortcutId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WebAppShortcutEntity> continuation) {
        return ((WebAppActivity$onCreate$3$shortcut$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                Object obj = this.$app.getWebAppShortcutRepository().get(this.$shortcutId, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return obj;
            case 1:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
