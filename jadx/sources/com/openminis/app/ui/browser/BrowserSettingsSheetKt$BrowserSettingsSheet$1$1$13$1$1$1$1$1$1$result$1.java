package com.openminis.app.ui.browser;

import com.openminis.app.browser.SiteCookieCleaner;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BrowserSettingsSheet.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/browser/SiteCookieCleaner$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$1$1$1$result$1", f = "BrowserSettingsSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$1$1$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SiteCookieCleaner.Result>, Object> {
    final /* synthetic */ String $domain;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$1$1$1$result$1(String str, Continuation<? super BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$1$1$1$result$1> continuation) {
        super(2, continuation);
        this.$domain = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$1$1$1$result$1(this.$domain, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SiteCookieCleaner.Result> continuation) {
        return ((BrowserSettingsSheetKt$BrowserSettingsSheet$1$1$13$1$1$1$1$1$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                return SiteCookieCleaner.clear$default(SiteCookieCleaner.INSTANCE, this.$domain, null, 2, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
