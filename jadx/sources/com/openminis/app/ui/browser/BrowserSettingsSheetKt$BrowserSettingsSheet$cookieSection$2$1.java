package com.openminis.app.ui.browser;

import androidx.compose.runtime.ProduceStateScope;
import com.openminis.app.browser.BrowserHistoryStore;
import com.openminis.app.browser.SiteCookieCleaner;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: BrowserSettingsSheet.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/runtime/ProduceStateScope;", "Lcom/openminis/app/browser/SiteCookieCleaner$SectionState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1", f = "BrowserSettingsSheet.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
final class BrowserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1 extends SuspendLambda implements Function2<ProduceStateScope<SiteCookieCleaner.SectionState>, Continuation<? super Unit>, Object> {
    final /* synthetic */ BrowserHistoryStore $cookieHistory;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1(BrowserHistoryStore browserHistoryStore, Continuation<? super BrowserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1> continuation) {
        super(2, continuation);
        this.$cookieHistory = browserHistoryStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BrowserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1 browserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1 = new BrowserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1(this.$cookieHistory, continuation);
        browserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1.L$0 = obj;
        return browserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProduceStateScope<SiteCookieCleaner.SectionState> produceStateScope, Continuation<? super Unit> continuation) {
        return ((BrowserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1) create(produceStateScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: BrowserSettingsSheet.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/browser/SiteCookieCleaner$SectionState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.browser.BrowserSettingsSheetKt$BrowserSettingsSheet$cookieSection$2$1$1", f = "BrowserSettingsSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SiteCookieCleaner.SectionState>, Object> {
        final /* synthetic */ BrowserHistoryStore $cookieHistory;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BrowserHistoryStore browserHistoryStore, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$cookieHistory = browserHistoryStore;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$cookieHistory, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SiteCookieCleaner.SectionState> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return SiteCookieCleaner.loadSection$default(SiteCookieCleaner.INSTANCE, this.$cookieHistory.uniqueDomains(), null, 2, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        ProduceStateScope $this$produceState;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                $this$produceState = (ProduceStateScope) this.L$0;
                this.L$0 = $this$produceState;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$cookieHistory, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $result = objWithContext;
                break;
            case 1:
                ProduceStateScope produceStateScope = (ProduceStateScope) this.L$0;
                ResultKt.throwOnFailure($result);
                $this$produceState = produceStateScope;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        $this$produceState.setValue($result);
        return Unit.INSTANCE;
    }
}
