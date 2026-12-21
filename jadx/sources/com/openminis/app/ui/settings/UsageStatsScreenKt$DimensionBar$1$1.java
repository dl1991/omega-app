package com.openminis.app.ui.settings;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.material3.SegmentedButtonColors;
import androidx.compose.material3.SegmentedButtonDefaults;
import androidx.compose.material3.SegmentedButtonKt;
import androidx.compose.material3.SingleChoiceSegmentedButtonRowScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.usage.UsageGroupBy;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UsageStatsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class UsageStatsScreenKt$DimensionBar$1$1 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
    final /* synthetic */ List<Pair<UsageGroupBy, Integer>> $dims;
    final /* synthetic */ UsageGroupBy $groupBy;
    final /* synthetic */ Function1<UsageGroupBy, Unit> $onGroupBy;

    UsageStatsScreenKt$DimensionBar$1$1(List<? extends Pair<? extends UsageGroupBy, Integer>> list, UsageGroupBy usageGroupBy, Function1<? super UsageGroupBy, Unit> function1) {
        this.$dims = list;
        this.$groupBy = usageGroupBy;
        this.$onGroupBy = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((SingleChoiceSegmentedButtonRowScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(SingleChoiceSegmentedButtonRowScope $this$SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter($this$SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
        ComposerKt.sourceInformation(composer, "C*536@24813L16,537@24883L23,539@24957L45,534@24721L281:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= composer.changed($this$SingleChoiceSegmentedButtonRow) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1731465976, $dirty2, -1, "com.openminis.app.ui.settings.DimensionBar.<anonymous>.<anonymous> (UsageStatsScreen.kt:533)");
            }
            Iterable $this$forEachIndexed$iv = this.$dims;
            UsageGroupBy usageGroupBy = this.$groupBy;
            final Function1<UsageGroupBy, Unit> function1 = this.$onGroupBy;
            List<Pair<UsageGroupBy, Integer>> list = this.$dims;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) item$iv;
                final UsageGroupBy d = (UsageGroupBy) pair.component1();
                final int label = ((Number) pair.component2()).intValue();
                boolean z = d == usageGroupBy;
                composer.startReplaceGroup(-1300680735);
                ComposerKt.sourceInformation(composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                boolean invalid$iv = composer.changed(function1) | composer.changed(d);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$DimensionBar$1$1$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return UsageStatsScreenKt$DimensionBar$1$1.invoke$lambda$2$lambda$1$lambda$0(function1, d);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z, (Function0) it$iv, SegmentedButtonDefaults.INSTANCE.itemShape(index$iv, list.size(), (CornerBasedShape) null, $composer, 3072, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$UsageStatsScreenKt.INSTANCE.m490getLambda2$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-1338876987, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$DimensionBar$1$1$1$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C539@24964L21,539@24959L41:UsageStatsScreen.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1338876987, $changed2, -1, "com.openminis.app.ui.settings.DimensionBar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (UsageStatsScreen.kt:539)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(label, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 0, 3072, 122878);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), $composer, ($dirty2 & 14) | 805306368, 6, 248);
                composer = $composer;
                function1 = function1;
                usageGroupBy = usageGroupBy;
                list = list;
                index$iv = index$iv2;
                $dirty2 = $dirty2;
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
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onGroupBy, UsageGroupBy $d) {
        $onGroupBy.invoke($d);
        return Unit.INSTANCE;
    }
}
