package com.openminis.app.debug;

import android.content.Context;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.openminis.app.MinisApp;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.ui.chat.ChatViewModel;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.chat.ContextUsageHint;
import com.openminis.app.ui.chat.DebugUsageHint;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: UsageHintDebugMethods.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/chat/ContextUsageHint;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.debug.UsageHintDebugMethods$show$hint$1", f = "UsageHintDebugMethods.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class UsageHintDebugMethods$show$hint$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ContextUsageHint>, Object> {
    final /* synthetic */ MinisApp $app;
    final /* synthetic */ int $percent;
    final /* synthetic */ DebugUsageHint.Quota $quota;
    final /* synthetic */ String $quotaMode;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ ChatViewModelStore $store;
    final /* synthetic */ int $window;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UsageHintDebugMethods$show$hint$1(ChatViewModelStore chatViewModelStore, String str, MinisApp minisApp, int i, int i2, DebugUsageHint.Quota quota, String str2, Continuation<? super UsageHintDebugMethods$show$hint$1> continuation) {
        super(2, continuation);
        this.$store = chatViewModelStore;
        this.$sessionId = str;
        this.$app = minisApp;
        this.$percent = i;
        this.$window = i2;
        this.$quota = quota;
        this.$quotaMode = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UsageHintDebugMethods$show$hint$1(this.$store, this.$sessionId, this.$app, this.$percent, this.$window, this.$quota, this.$quotaMode, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ContextUsageHint> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                ViewModelStoreOwner viewModelStoreOwnerOwnerFor$default = ChatViewModelStore.ownerFor$default(this.$store, this.$sessionId, (ChatViewModelStore.PoolKind) null, 2, (Object) null);
                ChatViewModel.Companion companion = ChatViewModel.Companion;
                String str = this.$sessionId;
                ChatRepository chatRepository = this.$app.getChatRepository();
                ProviderRepository providerRepository = this.$app.getProviderRepository();
                Context applicationContext = this.$app.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                ChatViewModel vm = new ViewModelProvider(viewModelStoreOwnerOwnerFor$default, companion.factory(str, chatRepository, providerRepository, applicationContext, this.$app.getMemoryRepository(), this.$app.getSkillRepository(), this.$app.getMcpRepository())).get(ChatViewModel.class);
                return vm.debugShowContextUsageHint$app_githubDebug(this.$percent, this.$window, this.$quota, Intrinsics.areEqual(this.$quotaMode, "live"));
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
