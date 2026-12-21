package com.openminis.app.ui.browser;

import androidx.compose.runtime.MutableState;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.browser.BrowserUseManager;
import com.openminis.app.data.repository.BackgroundSettingsRepository;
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
@DebugMetadata(c = "com.openminis.app.ui.browser.BrowserSheetKt$BrowserSheet$6$1$1", f = "BrowserSheet.kt", i = {}, l = {471}, m = "invokeSuspend", n = {}, s = {})
final class BrowserSheetKt$BrowserSheet$6$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BrowserTabPool.Tab $selectedTab;
    final /* synthetic */ MutableState<Boolean> $showHistory$delegate;
    final /* synthetic */ BrowserTabPool $tabPool;
    final /* synthetic */ String $url;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrowserSheetKt$BrowserSheet$6$1$1(BrowserTabPool.Tab tab, BrowserTabPool browserTabPool, String str, MutableState<Boolean> mutableState, Continuation<? super BrowserSheetKt$BrowserSheet$6$1$1> continuation) {
        super(2, continuation);
        this.$selectedTab = tab;
        this.$tabPool = browserTabPool;
        this.$url = str;
        this.$showHistory$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BrowserSheetKt$BrowserSheet$6$1$1(this.$selectedTab, this.$tabPool, this.$url, this.$showHistory$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        BrowserTabPool.Tab tab;
        BrowserTabPool.Tab tab2;
        BrowserUseManager manager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                tab = this.$selectedTab;
                if (tab == null) {
                    this.label = 1;
                    Object objNewTabFromUI = this.$tabPool.newTabFromUI((Continuation) this);
                    if (objNewTabFromUI == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objNewTabFromUI;
                    tab = (BrowserTabPool.Tab) $result;
                }
                tab2 = tab;
                if (tab2 != null && (manager = tab2.getManager()) != null) {
                    manager.loadURL(this.$url);
                }
                BrowserSheetKt.BrowserSheet$lambda$8(this.$showHistory$delegate, false);
                return Unit.INSTANCE;
            case BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD /* 1 */:
                ResultKt.throwOnFailure($result);
                tab = (BrowserTabPool.Tab) $result;
                tab2 = tab;
                if (tab2 != null) {
                    manager.loadURL(this.$url);
                }
                BrowserSheetKt.BrowserSheet$lambda$8(this.$showHistory$delegate, false);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
