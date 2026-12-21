package com.openminis.app.ui.sessions;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.sandbox.ContainerDns;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionListScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class SessionListScreenKt$DualFabRow$chatFab$1$3$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<String, Unit> $onNewChatWithGroup;
    final /* synthetic */ MutableState<Boolean> $showGroupMenu$delegate;
    final /* synthetic */ List<ModelGroup> $topGroups;

    /* JADX WARN: Multi-variable type inference failed */
    SessionListScreenKt$DualFabRow$chatFab$1$3$3(List<ModelGroup> list, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState) {
        this.$topGroups = list;
        this.$onNewChatWithGroup = function1;
        this.$showGroupMenu$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation($composer, "C*1935@104987L20,1937@105140L134,1934@104938L359:SessionListScreen.kt#k9x8lb");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1120130348, $changed, -1, "com.openminis.app.ui.sessions.DualFabRow.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:1933)");
            }
            Iterable $this$forEach$iv = this.$topGroups;
            final Function1<String, Unit> function1 = this.$onNewChatWithGroup;
            final MutableState<Boolean> mutableState = this.$showGroupMenu$delegate;
            for (Object element$iv : $this$forEach$iv) {
                final ModelGroup group = (ModelGroup) element$iv;
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1507403441, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$chatFab$1$3$3$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C1935@104989L16:SessionListScreen.kt#k9x8lb");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1507403441, $changed2, -1, "com.openminis.app.ui.sessions.DualFabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionListScreen.kt:1935)");
                        }
                        TextKt.Text--4IGK_g(group.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54);
                $composer.startReplaceGroup(143843550);
                ComposerKt.sourceInformation($composer, "CC(remember):SessionListScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(group);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.sessions.SessionListScreenKt$DualFabRow$chatFab$1$3$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return SessionListScreenKt$DualFabRow$chatFab$1$3$3.invoke$lambda$2$lambda$1$lambda$0(function1, group, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, ComposableSingletons$SessionListScreenKt.INSTANCE.m136getLambda23$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
                function1 = function1;
                mutableState = mutableState;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onNewChatWithGroup, ModelGroup $group, MutableState $showGroupMenu$delegate) {
        SessionListScreenKt.DualFabRow$lambda$213($showGroupMenu$delegate, false);
        $onNewChatWithGroup.invoke($group.getId());
        return Unit.INSTANCE;
    }
}
