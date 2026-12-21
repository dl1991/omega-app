package com.openminis.app.ui.navigation;

import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.omegabot.ui.OmegaRoutes;
import com.openminis.app.deeplink.DeepLinkAction;
import com.openminis.app.deeplink.DeepLinkCoordinator;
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
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$1$1", f = "AppNavigation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AppNavigationKt$AppNavigation$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DeepLinkAction $initialDeepLink;
    final /* synthetic */ NavHostController $navController;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppNavigationKt$AppNavigation$1$1(DeepLinkAction deepLinkAction, NavHostController navHostController, Continuation<? super AppNavigationKt$AppNavigation$1$1> continuation) {
        super(2, continuation);
        this.$initialDeepLink = deepLinkAction;
        this.$navController = navHostController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppNavigationKt$AppNavigation$1$1(this.$initialDeepLink, this.$navController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AppNavigationKt$AppNavigation$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                DeepLinkAction deepLinkAction = this.$initialDeepLink;
                if (deepLinkAction instanceof DeepLinkAction.OpenTerminal) {
                    SafeNavigateKt.safeNavigate$default(this.$navController, Routes.terminal$default(Routes.INSTANCE, ((DeepLinkAction.OpenTerminal) this.$initialDeepLink).getInitCommand(), null, 2, null), null, 2, null);
                } else if (deepLinkAction instanceof DeepLinkAction.OpenSession) {
                    SafeNavigateKt.safeNavigate(this.$navController, Routes.INSTANCE.chat(((DeepLinkAction.OpenSession) this.$initialDeepLink).getSessionId()), new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$1$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AppNavigationKt$AppNavigation$1$1.invokeSuspend$lambda$1((NavOptionsBuilder) obj2);
                        }
                    });
                } else if (deepLinkAction instanceof DeepLinkAction.CreateEnvironmentVariable) {
                    DeepLinkCoordinator.INSTANCE.setPendingEnvVarCreate(((DeepLinkAction.CreateEnvironmentVariable) this.$initialDeepLink).getKey(), ((DeepLinkAction.CreateEnvironmentVariable) this.$initialDeepLink).getValue(), ((DeepLinkAction.CreateEnvironmentVariable) this.$initialDeepLink).getNote());
                    SafeNavigateKt.safeNavigate$default(this.$navController, Routes.ENV_VARS, null, 2, null);
                } else if (!(deepLinkAction instanceof DeepLinkAction.OpenSettingsScreen)) {
                    if (deepLinkAction instanceof DeepLinkAction.OpenPermissionSettings) {
                        SafeNavigateKt.safeNavigate$default(this.$navController, Routes.PERMISSIONS, null, 2, null);
                    } else if (!(deepLinkAction instanceof DeepLinkAction.OpenHtmlPreview) && !(deepLinkAction instanceof DeepLinkAction.NewChat) && !(deepLinkAction instanceof DeepLinkAction.NewVoiceChat)) {
                        boolean z = deepLinkAction instanceof DeepLinkAction.NewCameraChat;
                    }
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(NavOptionsBuilder $this$safeNavigate) {
        $this$safeNavigate.popUpTo(OmegaRoutes.HOME, new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppNavigationKt$AppNavigation$1$1.invokeSuspend$lambda$1$lambda$0((PopUpToBuilder) obj);
            }
        });
        $this$safeNavigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(PopUpToBuilder $this$popUpTo) {
        $this$popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }
}
