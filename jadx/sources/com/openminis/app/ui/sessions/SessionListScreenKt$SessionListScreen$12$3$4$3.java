package com.openminis.app.ui.sessions;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.sandbox.ContainerDns;
import com.openminis.app.ui.components.MinisMenuKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$SessionListScreen$12$3$4$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ BrowserTabPool $browserTabPool;
    final /* synthetic */ Function0<Unit> $onRootfsClick;
    final /* synthetic */ Function0<Unit> $onTerminalClick;
    final /* synthetic */ List<ChatSessionEntity> $sessions;
    final /* synthetic */ MutableState<Boolean> $showBrowserSettings$delegate;
    final /* synthetic */ MutableState<Boolean> $showBrowserSheet$delegate;
    final /* synthetic */ MutableState<Boolean> $showOverflowMenu$delegate;
    final /* synthetic */ SessionListViewModel $viewModel;

    SessionListScreenKt$SessionListScreen$12$3$4$3(List<ChatSessionEntity> list, SessionListViewModel sessionListViewModel, Function0<Unit> function0, Function0<Unit> function1, BrowserTabPool browserTabPool, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Boolean> mutableState3) {
        this.$sessions = list;
        this.$viewModel = sessionListViewModel;
        this.$onTerminalClick = function0;
        this.$onRootfsClick = function1;
        this.$browserTabPool = browserTabPool;
        this.$showOverflowMenu$delegate = mutableState;
        this.$showBrowserSheet$delegate = mutableState2;
        this.$showBrowserSettings$delegate = mutableState3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        Modifier modifier;
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C1097@58846L162,1095@58676L555,1107@59437L160,1105@59264L556,1115@59853L18,1118@60072L240,1116@59904L631,1129@60740L171,1127@60568L566:SessionListScreen.kt#k9x8lb");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(592350768, $changed, -1, "com.openminis.app.ui.sessions.SessionListScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:1082)");
            }
            $composer.startReplaceGroup(-865327540);
            ComposerKt.sourceInformation($composer, "1085@58120L191,1083@57943L611,1093@58591L18");
            if (this.$sessions.isEmpty()) {
                modifier = null;
            } else {
                Function2<Composer, Integer, Unit> function2M165getLambda5$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m165getLambda5$app_githubDebug();
                $composer.startReplaceGroup(-865320370);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$viewModel);
                final SessionListViewModel sessionListViewModel = this.$viewModel;
                final MutableState<Boolean> mutableState = this.$showOverflowMenu$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$12$3$4$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return SessionListScreenKt$SessionListScreen$12$3$4$3.invoke$lambda$1$lambda$0(sessionListViewModel, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2M165getLambda5$app_githubDebug, (Function0) it$iv, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m173getLambda6$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
                modifier = null;
                MinisMenuKt.MinisMenuDivider((Modifier) null, $composer, 0, 1);
            }
            $composer.endReplaceGroup();
            Function2<Composer, Integer, Unit> function2M174getLambda7$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m174getLambda7$app_githubDebug();
            $composer.startReplaceGroup(-865297167);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$onTerminalClick);
            final Function0<Unit> function0 = this.$onTerminalClick;
            final MutableState<Boolean> mutableState2 = this.$showOverflowMenu$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$12$3$4$3$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return SessionListScreenKt$SessionListScreen$12$3$4$3.invoke$lambda$3$lambda$2(function0, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            Modifier modifier2 = modifier;
            AndroidMenu_androidKt.DropdownMenuItem(function2M174getLambda7$app_githubDebug, (Function0) it$iv2, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m175getLambda8$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M176getLambda9$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m176getLambda9$app_githubDebug();
            $composer.startReplaceGroup(-865278257);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(this.$onRootfsClick);
            final Function0<Unit> function1 = this.$onRootfsClick;
            final MutableState<Boolean> mutableState3 = this.$showOverflowMenu$delegate;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$12$3$4$3$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return SessionListScreenKt$SessionListScreen$12$3$4$3.invoke$lambda$5$lambda$4(function1, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M176getLambda9$app_githubDebug, (Function0) it$iv3, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m122getLambda10$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            MinisMenuKt.MinisMenuDivider(modifier2, $composer, 0, 1);
            Function2<Composer, Integer, Unit> function2M123getLambda11$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m123getLambda11$app_githubDebug();
            $composer.startReplaceGroup(-865257857);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer.changedInstance(this.$browserTabPool);
            final BrowserTabPool browserTabPool = this.$browserTabPool;
            final MutableState<Boolean> mutableState4 = this.$showOverflowMenu$delegate;
            final MutableState<Boolean> mutableState5 = this.$showBrowserSheet$delegate;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$12$3$4$3$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return SessionListScreenKt$SessionListScreen$12$3$4$3.invoke$lambda$7$lambda$6(browserTabPool, mutableState4, mutableState5);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M123getLambda11$app_githubDebug, (Function0) it$iv4, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m124getLambda12$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M125getLambda13$app_githubDebug = ComposableSingletons$SessionListScreenKt.INSTANCE.m125getLambda13$app_githubDebug();
            $composer.startReplaceGroup(-865236550);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState6 = this.$showOverflowMenu$delegate;
            final MutableState<Boolean> mutableState7 = this.$showBrowserSettings$delegate;
            Object it$iv5 = $composer.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$SessionListScreen$12$3$4$3$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return SessionListScreenKt$SessionListScreen$12$3$4$3.invoke$lambda$9$lambda$8(mutableState6, mutableState7);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M125getLambda13$app_githubDebug, (Function0) it$iv5, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m126getLambda14$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3126, 500);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(SessionListViewModel $viewModel, MutableState $showOverflowMenu$delegate) {
        SessionListScreenKt.SessionListScreen$lambda$88($showOverflowMenu$delegate, false);
        $viewModel.isSelecting().setValue(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function0 $onTerminalClick, MutableState $showOverflowMenu$delegate) {
        SessionListScreenKt.SessionListScreen$lambda$88($showOverflowMenu$delegate, false);
        $onTerminalClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(Function0 $onRootfsClick, MutableState $showOverflowMenu$delegate) {
        SessionListScreenKt.SessionListScreen$lambda$88($showOverflowMenu$delegate, false);
        $onRootfsClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(BrowserTabPool $browserTabPool, MutableState $showOverflowMenu$delegate, MutableState $showBrowserSheet$delegate) {
        SessionListScreenKt.SessionListScreen$lambda$88($showOverflowMenu$delegate, false);
        $browserTabPool.ensureTabForUI();
        SessionListScreenKt.SessionListScreen$lambda$94($showBrowserSheet$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(MutableState $showOverflowMenu$delegate, MutableState $showBrowserSettings$delegate) {
        SessionListScreenKt.SessionListScreen$lambda$88($showOverflowMenu$delegate, false);
        SessionListScreenKt.SessionListScreen$lambda$97($showBrowserSettings$delegate, true);
        return Unit.INSTANCE;
    }
}
