package com.openminis.app.ui.browser;

import androidx.compose.runtime.State;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserSheet.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$1$1", f = "BrowserSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BrowserSheetKt$BrowserSheet$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BrowserTabPool $tabPool;
    final /* synthetic */ State<List<BrowserTabPool.Tab>> $tabs$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BrowserSheetKt$BrowserSheet$1$1(BrowserTabPool browserTabPool, State<? extends List<BrowserTabPool.Tab>> state, Continuation<? super BrowserSheetKt$BrowserSheet$1$1> continuation) {
        super(2, continuation);
        this.$tabPool = browserTabPool;
        this.$tabs$delegate = state;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserSheetKt$BrowserSheet$1$1(this.$tabPool, this.$tabs$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                if (BrowserSheetKt.BrowserSheet$lambda$0(this.$tabs$delegate).isEmpty()) {
                    this.$tabPool.ensureTabForUI();
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
