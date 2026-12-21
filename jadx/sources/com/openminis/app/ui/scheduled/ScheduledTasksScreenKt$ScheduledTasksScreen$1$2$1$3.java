package com.openminis.app.ui.scheduled;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.SwitchColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledTasksScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
final class ScheduledTasksScreenKt$ScheduledTasksScreen$1$2$1$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ State<Boolean> $showHomeBadge$delegate;
    final /* synthetic */ ScheduledTasksViewModel $vm;

    ScheduledTasksScreenKt$ScheduledTasksScreen$1$2$1$3(ScheduledTasksViewModel scheduledTasksViewModel, State<Boolean> state) {
        this.$vm = scheduledTasksViewModel;
        this.$showHomeBadge$delegate = state;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C125@5694L39,126@5782L277,123@5527L563:ScheduledTasksScreen.kt#1z5piv");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-852650537, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduledTasksScreen.kt:123)");
            }
            Function2<Composer, Integer, Unit> function2M83getLambda4$app_githubDebug = ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m83getLambda4$app_githubDebug();
            $composer.startReplaceGroup(-693610635);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changed(this.$showHomeBadge$delegate);
            final ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
            final State<Boolean> state = this.$showHomeBadge$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$1$2$1$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTasksScreenKt$ScheduledTasksScreen$1$2$1$3.invoke$lambda$1$lambda$0(scheduledTasksViewModel, state);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M83getLambda4$app_githubDebug, (Function0) it$iv, (Modifier) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(202252459, true, new AnonymousClass2(this.$vm, this.$showHomeBadge$delegate), $composer, 54), false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 24582, 492);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$1$2$1$3$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTasksScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ State<Boolean> $showHomeBadge$delegate;
        final /* synthetic */ ScheduledTasksViewModel $vm;

        AnonymousClass2(ScheduledTasksViewModel scheduledTasksViewModel, State<Boolean> state) {
            this.$vm = scheduledTasksViewModel;
            this.$showHomeBadge$delegate = state;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C129@5959L27,127@5820L205:ScheduledTasksScreen.kt#1z5piv");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(202252459, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTasksScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduledTasksScreen.kt:127)");
                }
                boolean zScheduledTasksScreen$lambda$4 = ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$4(this.$showHomeBadge$delegate);
                $composer.startReplaceGroup(-362752632);
                ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$vm);
                final ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTasksScreen$1$2$1$3$2$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ScheduledTasksScreenKt$ScheduledTasksScreen$1$2$1$3.AnonymousClass2.invoke$lambda$1$lambda$0(scheduledTasksViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.SettingsSwitch(zScheduledTasksScreen$lambda$4, (Function1) it$iv, (Modifier) null, false, (SwitchColors) null, $composer, 0, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ScheduledTasksViewModel $vm, boolean it) {
            $vm.setShowHomeBadge(it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ScheduledTasksViewModel $vm, State $showHomeBadge$delegate) {
        $vm.setShowHomeBadge(!ScheduledTasksScreenKt.ScheduledTasksScreen$lambda$4($showHomeBadge$delegate));
        return Unit.INSTANCE;
    }
}
