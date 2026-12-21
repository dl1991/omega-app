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
final class ScheduledTaskEditScreenKt$EditFormBody$2$1$1 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<TargetKind, Unit> $onTargetKindChange;
    final /* synthetic */ TargetKind $targetKind;
    final /* synthetic */ List<Pair<TargetKind, Integer>> $targetOpts;

    /* JADX WARN: Multi-variable type inference failed */
    ScheduledTaskEditScreenKt$EditFormBody$2$1$1(List<? extends Pair<? extends TargetKind, Integer>> list, TargetKind targetKind, Function1<? super TargetKind, Unit> function1) {
        this.$targetOpts = list;
        this.$targetKind = targetKind;
        this.$onTargetKindChange = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceSegmentedButtonRowScope singleChoiceSegmentedButtonRowScope, Composer composer, Integer num) {
        invoke(singleChoiceSegmentedButtonRowScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(SingleChoiceSegmentedButtonRowScope SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter(SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
        ComposerKt.sourceInformation(composer, "C*451@21602L28,452@21688L31,453@21743L49,449@21496L296:ScheduledTaskEditScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= composer.changed(SingleChoiceSegmentedButtonRow) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1811990368, $dirty2, -1, "com.openminis.app.ui.scheduled.EditFormBody.<anonymous>.<anonymous>.<anonymous> (ScheduledTaskEditScreen.kt:448)");
            }
            Iterable $this$forEachIndexed$iv = this.$targetOpts;
            TargetKind targetKind = this.$targetKind;
            final Function1<TargetKind, Unit> function1 = this.$onTargetKindChange;
            List<Pair<TargetKind, Integer>> list = this.$targetOpts;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Pair pair = (Pair) item$iv;
                final TargetKind kind = (TargetKind) pair.component1();
                final int resId = ((Number) pair.component2()).intValue();
                boolean z = targetKind == kind;
                composer.startReplaceGroup(-1022862291);
                ComposerKt.sourceInformation(composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                boolean invalid$iv = composer.changed(function1) | composer.changed(kind);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$2$1$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt$EditFormBody$2$1$1.invoke$lambda$2$lambda$1$lambda$0(function1, kind);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SegmentedButtonKt.SegmentedButton(SingleChoiceSegmentedButtonRow, z, (Function0<Unit>) it$iv, SegmentedButtonDefaults.INSTANCE.itemShape(index$iv, list.size(), null, $composer, 3072, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(277695341, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$2$1$1$1$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C453@21750L21,453@21745L45:ScheduledTaskEditScreen.kt#1z5piv");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(277695341, $changed2, -1, "com.openminis.app.ui.scheduled.EditFormBody.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduledTaskEditScreen.kt:453)");
                        }
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(resId, $composer2, 0), (Modifier) null, 0L, TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131062);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), $composer, $dirty2 & 14, 6, TarConstants.SPARSELEN_GNU_SPARSE);
                composer = $composer;
                targetKind = targetKind;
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
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onTargetKindChange, TargetKind $kind) {
        $onTargetKindChange.invoke($kind);
        return Unit.INSTANCE;
    }
}
