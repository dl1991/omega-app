package com.openminis.app.ui.navigation;

import androidx.lifecycle.Lifecycle;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.Navigator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SafeNavigate.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u001b\b\u0002\u0010\u0005\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\u0002\b\b\u001a\u001c\u0010\t\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n\u001a\n\u0010\t\u001a\u00020\n*\u00020\u0002¨\u0006\f"}, d2 = {"safeNavigate", "", "Landroidx/navigation/NavController;", "route", "", "builder", "Lkotlin/Function1;", "Landroidx/navigation/NavOptionsBuilder;", "Lkotlin/ExtensionFunctionType;", "safePopBackStack", "", "inclusive", "app_githubDebug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SafeNavigateKt {
    public static /* synthetic */ void safeNavigate$default(NavController navController, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        safeNavigate(navController, str, function1);
    }

    public static final void safeNavigate(NavController $this$safeNavigate, String route, Function1<? super NavOptionsBuilder, Unit> function1) {
        Lifecycle lifecycleRegistry;
        Intrinsics.checkNotNullParameter($this$safeNavigate, "<this>");
        Intrinsics.checkNotNullParameter(route, "route");
        NavBackStackEntry currentBackStackEntry = $this$safeNavigate.getCurrentBackStackEntry();
        if (((currentBackStackEntry == null || (lifecycleRegistry = currentBackStackEntry.getLifecycle()) == null) ? null : lifecycleRegistry.getState()) != Lifecycle.State.RESUMED) {
            return;
        }
        if (function1 != null) {
            $this$safeNavigate.navigate(route, function1);
        } else {
            NavController.navigate$default($this$safeNavigate, route, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        }
    }

    public static /* synthetic */ boolean safePopBackStack$default(NavController navController, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return safePopBackStack(navController, str, z);
    }

    public static final boolean safePopBackStack(NavController $this$safePopBackStack, String route, boolean inclusive) {
        Lifecycle lifecycleRegistry;
        Lifecycle.State state;
        Intrinsics.checkNotNullParameter($this$safePopBackStack, "<this>");
        Intrinsics.checkNotNullParameter(route, "route");
        NavBackStackEntry currentBackStackEntry = $this$safePopBackStack.getCurrentBackStackEntry();
        if (currentBackStackEntry == null || (lifecycleRegistry = currentBackStackEntry.getLifecycle()) == null || (state = lifecycleRegistry.getState()) == null || !state.isAtLeast(Lifecycle.State.STARTED)) {
            return false;
        }
        return NavController.popBackStack$default($this$safePopBackStack, route, inclusive, false, 4, (Object) null);
    }

    public static final boolean safePopBackStack(NavController $this$safePopBackStack) {
        Lifecycle lifecycleRegistry;
        Lifecycle.State state;
        Intrinsics.checkNotNullParameter($this$safePopBackStack, "<this>");
        NavBackStackEntry currentBackStackEntry = $this$safePopBackStack.getCurrentBackStackEntry();
        if (currentBackStackEntry == null || (lifecycleRegistry = currentBackStackEntry.getLifecycle()) == null || (state = lifecycleRegistry.getState()) == null || !state.isAtLeast(Lifecycle.State.STARTED)) {
            return false;
        }
        return $this$safePopBackStack.popBackStack();
    }
}
