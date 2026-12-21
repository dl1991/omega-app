package com.openminis.app.ui.browser;

import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserSettingsSheet.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$8$1$1", f = "BrowserSettingsSheet.kt", i = {}, l = {272}, m = "invokeSuspend", n = {}, s = {})
final class BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$8$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $h;
    final /* synthetic */ BrowserTabPool $tabPool;
    final /* synthetic */ Integer $w;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$8$1$1(BrowserTabPool browserTabPool, Integer num, Integer num2, Continuation<? super BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$8$1$1> continuation) {
        super(2, continuation);
        this.$tabPool = browserTabPool;
        this.$w = num;
        this.$h = num2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$8$1$1(this.$tabPool, this.$w, this.$h, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$8$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this.label = 1;
                if (this.$tabPool.setGlobalViewport(RangesKt.coerceIn(this.$w.intValue(), 200, 4096), RangesKt.coerceIn(this.$h.intValue(), 200, 4096), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AppLogger.INSTANCE.info("BrowserSettings", "viewport set to " + this.$w + "x" + this.$h + " (custom)");
        return Unit.INSTANCE;
    }
}
