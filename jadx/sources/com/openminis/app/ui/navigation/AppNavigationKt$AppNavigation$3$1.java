package com.openminis.app.ui.navigation;

import androidx.compose.runtime.State;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.openminis.app.share.ShareCoordinator;
import com.openminis.app.ui.chat.SendReturnMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: AppNavigation.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$3$1", f = "AppNavigation.kt", i = {}, l = {421}, m = "invokeSuspend", n = {}, s = {})
final class AppNavigationKt$AppNavigation$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ State<Integer> $shareBufferVersion$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppNavigationKt$AppNavigation$3$1(NavHostController navHostController, State<Integer> state, Continuation<? super AppNavigationKt$AppNavigation$3$1> continuation) {
        super(2, continuation);
        this.$navController = navHostController;
        this.$shareBufferVersion$delegate = state;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppNavigationKt$AppNavigation$3$1(this.$navController, this.$shareBufferVersion$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        NavBackStackEntry entry;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (AppNavigationKt.AppNavigation$lambda$3(this.$shareBufferVersion$delegate) != 0 && ShareCoordinator.INSTANCE.hasUnaddressedShare() && (entry = this.$navController.getCurrentBackStackEntry()) != null) {
                    String route = entry.getDestination().getRoute();
                    if (Intrinsics.areEqual(route, Routes.SESSION_LIST) || Intrinsics.areEqual(route, Routes.CHAT)) {
                        return Unit.INSTANCE;
                    }
                    this.label = 1;
                    if (FlowKt.first(entry.getLifecycle().getCurrentStateFlow(), new AnonymousClass1(null), (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            case SendReturnMode.PREF_SEND /* 1 */:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String draft = ChatSplitScaffoldKt.newDraftSessionId();
        if (ShareCoordinator.INSTANCE.addressTo(draft)) {
            this.$navController.navigate(Routes.INSTANCE.chat(draft), new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$3$1$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return AppNavigationKt$AppNavigation$3$1.invokeSuspend$lambda$1((NavOptionsBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppNavigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/lifecycle/Lifecycle$State;"}, k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$3$1$1", f = "AppNavigation.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<Lifecycle.State, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(Lifecycle.State state, Continuation<? super Boolean> continuation) {
            return create(state, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Lifecycle.State it = (Lifecycle.State) this.L$0;
                    return Boxing.boxBoolean(it.isAtLeast(Lifecycle.State.RESUMED));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(NavOptionsBuilder $this$navigate) {
        $this$navigate.popUpTo("omega_home", new Function1() { // from class: com.openminis.app.ui.navigation.AppNavigationKt$AppNavigation$3$1$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return AppNavigationKt$AppNavigation$3$1.invokeSuspend$lambda$1$lambda$0((PopUpToBuilder) obj);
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
