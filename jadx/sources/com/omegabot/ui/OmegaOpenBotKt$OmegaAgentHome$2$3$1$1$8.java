package com.omegabot.ui;

import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.omegabot.core.Plan;
import com.omegabot.core.PlanState;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$8 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<Integer, Unit> $onTab;
    final /* synthetic */ List<Plan> $tasks;
    final /* synthetic */ MutableState<Boolean> $tasksOpen$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$8(List<Plan> list, MutableState<Boolean> mutableState, Function1<? super Integer, Unit> function1) {
        this.$tasks = list;
        this.$tasksOpen$delegate = mutableState;
        this.$onTab = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(MutableState $tasksOpen$delegate) {
        OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$51($tasksOpen$delegate, !OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$50($tasksOpen$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(Function1 $onTab) {
        $onTab.invoke(1);
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        int $i$f$count;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C562@32902L26,562@32939L26,562@32825L141:OmegaOpenBot.kt#ekthvz");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1054773115, $changed, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:562)");
        }
        Iterable $this$count$iv = this.$tasks;
        if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
            $i$f$count = 0;
        } else {
            int count$iv = 0;
            for (Object element$iv : $this$count$iv) {
                Plan it = (Plan) element$iv;
                if ((it.getState() == PlanState.FAILED) && (count$iv = count$iv + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            $i$f$count = count$iv;
        }
        boolean zOmegaAgentHome_DzVHIIc$lambda$50 = OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$50(this.$tasksOpen$delegate);
        $composer.startReplaceGroup(-831173737);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$tasksOpen$delegate);
        final MutableState<Boolean> mutableState = this.$tasksOpen$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$8$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$8.invoke$lambda$2$lambda$1(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        Function0 function0 = (Function0) it$iv;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-831172553);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(this.$onTab);
        final Function1<Integer, Unit> function1 = this.$onTab;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$8$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$8.invoke$lambda$4$lambda$3(function1);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        OmegaOpenBotKt.SectionHeader("任务", $i$f$count, zOmegaAgentHome_DzVHIIc$lambda$50, function0, (Function0) it$iv2, $composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
