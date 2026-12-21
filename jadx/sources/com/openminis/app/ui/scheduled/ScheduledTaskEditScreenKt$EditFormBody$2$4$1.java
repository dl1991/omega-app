package com.openminis.app.ui.scheduled;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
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
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.scheduled.ScheduledRepeatMode;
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
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ScheduledTaskEditScreenKt$EditFormBody$2$4$1 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<ScheduledRepeatMode, Unit> $onRepeatModeChange;
    final /* synthetic */ List<Pair<ScheduledRepeatMode, Integer>> $options;
    final /* synthetic */ ScheduledRepeatMode $repeatMode;

    /* JADX WARN: Multi-variable type inference failed */
    ScheduledTaskEditScreenKt$EditFormBody$2$4$1(List<? extends Pair<? extends ScheduledRepeatMode, Integer>> list, ScheduledRepeatMode scheduledRepeatMode, Function1<? super ScheduledRepeatMode, Unit> function1) {
        this.$options = list;
        this.$repeatMode = scheduledRepeatMode;
        this.$onRepeatModeChange = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceSegmentedButtonRowScope singleChoiceSegmentedButtonRowScope, Composer composer, Integer num) {
        invoke(singleChoiceSegmentedButtonRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(SingleChoiceSegmentedButtonRowScope SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter(SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
        ComposerKt.sourceInformation(composer, "C*513@24607L28,514@24693L28,515@24745L49,511@24501L293:ScheduledTaskEditScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= composer.changed(SingleChoiceSegmentedButtonRow) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1232374259, $dirty2, -1, "com.openminis.app.ui.scheduled.EditFormBody.<anonymous>.<anonymous>.<anonymous> (ScheduledTaskEditScreen.kt:510)");
            }
            Iterable $this$forEachIndexed$iv = this.$options;
            ScheduledRepeatMode scheduledRepeatMode = this.$repeatMode;
            final Function1<ScheduledRepeatMode, Unit> function1 = this.$onRepeatModeChange;
            List<Pair<ScheduledRepeatMode, Integer>> list = this.$options;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) item$iv;
                final ScheduledRepeatMode mode = (ScheduledRepeatMode) pair.component1();
                final int resId = ((Number) pair.component2()).intValue();
                boolean z = scheduledRepeatMode == mode;
                composer.startReplaceGroup(-1022766131);
                ComposerKt.sourceInformation(composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                boolean invalid$iv = composer.changed(function1) | composer.changed(mode);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$2$4$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt$EditFormBody$2$4$1.invoke$lambda$2$lambda$1$lambda$0(function1, mode);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SegmentedButtonKt.SegmentedButton(SingleChoiceSegmentedButtonRow, z, (Function0<Unit>) it$iv, SegmentedButtonDefaults.INSTANCE.itemShape(index$iv, list.size(), null, $composer, 3072, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1771843264, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$2$4$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C515@24752L21,515@24747L45:ScheduledTaskEditScreen.kt#1z5piv");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1771843264, $changed2, -1, "com.openminis.app.ui.scheduled.EditFormBody.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduledTaskEditScreen.kt:515)");
                        }
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(resId, $composer2, 0), (Modifier) null, 0L, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131062);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), $composer, $dirty2 & 14, 6, TarConstants.SPARSELEN_GNU_SPARSE);
                composer = $composer;
                scheduledRepeatMode = scheduledRepeatMode;
                list = list;
                function1 = function1;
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
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onRepeatModeChange, ScheduledRepeatMode $mode) {
        $onRepeatModeChange.invoke($mode);
        return Unit.INSTANCE;
    }
}
