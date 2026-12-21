package com.openminis.app.ui.scheduled;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScheduledTasksScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
final class ScheduledTasksScreenKt$ScheduledTaskRow$1$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $menuExpanded$delegate;
    final /* synthetic */ Function0<Unit> $onDelete;
    final /* synthetic */ Function0<Unit> $onEdit;
    final /* synthetic */ Function0<Unit> $onViewRuns;

    ScheduledTasksScreenKt$ScheduledTaskRow$1$4(MutableState<Boolean> mutableState, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2) {
        this.$menuExpanded$delegate = mutableState;
        this.$onEdit = function0;
        this.$onViewRuns = function1;
        this.$onDelete = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C289@11946L34,286@11732L263,294@12254L38,291@12035L272,306@12789L36,296@12347L493:ScheduledTasksScreen.kt#1z5piv");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(235822699, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTaskRow.<anonymous>.<anonymous> (ScheduledTasksScreen.kt:286)");
            }
            Function2<Composer, Integer, Unit> function2M88getLambda9$app_githubDebug = ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m88getLambda9$app_githubDebug();
            $composer.startReplaceGroup(522206253);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$menuExpanded$delegate) | $composer.changed(this.$onEdit);
            final Function0<Unit> function0 = this.$onEdit;
            final MutableState<Boolean> mutableState = this.$menuExpanded$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTaskRow$1$4$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTasksScreenKt$ScheduledTaskRow$1$4.invoke$lambda$1$lambda$0(function0, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M88getLambda9$app_githubDebug, (Function0) it$iv, (Modifier) null, ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m76getLambda10$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M77getLambda11$app_githubDebug = ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m77getLambda11$app_githubDebug();
            $composer.startReplaceGroup(522216113);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$menuExpanded$delegate) | $composer.changed(this.$onViewRuns);
            final Function0<Unit> function1 = this.$onViewRuns;
            final MutableState<Boolean> mutableState2 = this.$menuExpanded$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTaskRow$1$4$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ScheduledTasksScreenKt$ScheduledTaskRow$1$4.invoke$lambda$3$lambda$2(function1, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M77getLambda11$app_githubDebug, (Function0) it$iv2, (Modifier) null, ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m78getLambda12$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M79getLambda13$app_githubDebug = ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m79getLambda13$app_githubDebug();
            $composer.startReplaceGroup(522233231);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTasksScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(this.$menuExpanded$delegate) | $composer.changed(this.$onDelete);
            final Function0<Unit> function2 = this.$onDelete;
            final MutableState<Boolean> mutableState3 = this.$menuExpanded$delegate;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTasksScreenKt$ScheduledTaskRow$1$4$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return ScheduledTasksScreenKt$ScheduledTaskRow$1$4.invoke$lambda$5$lambda$4(function2, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M79getLambda13$app_githubDebug, (Function0) it$iv3, (Modifier) null, ComposableSingletons$ScheduledTasksScreenKt.INSTANCE.m80getLambda14$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function0 $onEdit, MutableState $menuExpanded$delegate) {
        ScheduledTasksScreenKt.ScheduledTaskRow$lambda$16($menuExpanded$delegate, false);
        $onEdit.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function0 $onViewRuns, MutableState $menuExpanded$delegate) {
        ScheduledTasksScreenKt.ScheduledTaskRow$lambda$16($menuExpanded$delegate, false);
        $onViewRuns.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(Function0 $onDelete, MutableState $menuExpanded$delegate) {
        ScheduledTasksScreenKt.ScheduledTaskRow$lambda$16($menuExpanded$delegate, false);
        $onDelete.invoke();
        return Unit.INSTANCE;
    }
}
