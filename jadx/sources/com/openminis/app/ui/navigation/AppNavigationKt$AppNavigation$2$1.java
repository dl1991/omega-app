package com.openminis.app.ui.navigation;

import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.openminis.app.deeplink.DeepLinkAction;
import com.openminis.app.share.ShareCoordinator;
import com.openminis.app.ui.chat.SendReturnMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$2$1", f = "AppNavigation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AppNavigationKt$AppNavigation$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DeepLinkAction $initialDeepLink;
    final /* synthetic */ NavHostController $navController;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppNavigationKt$AppNavigation$2$1(DeepLinkAction deepLinkAction, NavHostController navHostController, Continuation<? super AppNavigationKt$AppNavigation$2$1> continuation) {
        super(2, continuation);
        this.$initialDeepLink = deepLinkAction;
        this.$navController = navHostController;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppNavigationKt$AppNavigation$2$1(this.$initialDeepLink, this.$navController, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                boolean hasDeepLink = (this.$initialDeepLink == null || (this.$initialDeepLink instanceof DeepLinkAction.Unknown)) ? false : true;
                if (hasDeepLink) {
                    return Unit.INSTANCE;
                }
                boolean hasPendingShare = ((Number) ShareCoordinator.INSTANCE.getBufferVersion().getValue()).intValue() > 0;
                if (hasPendingShare) {
                    String draft = ChatSplitScaffoldKt.newDraftSessionId();
                    if (ShareCoordinator.INSTANCE.addressTo(draft)) {
                        this.$navController.navigate(Routes.INSTANCE.chat(draft), new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$2$1$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj2) {
                                return AppNavigationKt$AppNavigation$2$1.invokeSuspend$lambda$1((NavOptionsBuilder) obj2);
                            }
                        });
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(NavOptionsBuilder $this$navigate) {
        $this$navigate.popUpTo("omega_home", new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$2$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return AppNavigationKt$AppNavigation$2$1.invokeSuspend$lambda$1$lambda$0((PopUpToBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(PopUpToBuilder $this$popUpTo) {
        $this$popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }
}
