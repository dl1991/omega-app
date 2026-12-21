package com.openminis.app.ui.onboarding;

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
import com.openminis.app.data.repository.BackgroundSettingsRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OnboardingModelSelectionScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes29.dex */
@Metadata(k = 3, mv = {2, BackgroundSettingsRepository.DEFAULT_SCHEDULED_COUNTDOWN_LEAD, 0}, xi = 48)
final class OnboardingModelSelectionScreenKt$ModelFetchFailure$1$1$1$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ List<Pair<String, String>> $instances;
    final /* synthetic */ Function1<String, Unit> $onAddCustomModel;
    final /* synthetic */ MutableState<Boolean> $pickerOpen$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    OnboardingModelSelectionScreenKt$ModelFetchFailure$1$1$1$3(List<Pair<String, String>> list, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState) {
        this.$instances = list;
        this.$onAddCustomModel = function1;
        this.$pickerOpen$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation($composer, "C*372@16885L30,373@16959L147,371@16828L309:OnboardingModelSelectionScreen.kt#lgtpdr");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1045027452, $changed, -1, "com.openminis.app.ui.onboarding.ModelFetchFailure.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingModelSelectionScreen.kt:370)");
            }
            for (Pair<String, String> pair : this.$instances) {
                final String id = (String) pair.component1();
                final String label = (String) pair.component2();
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-355331088, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$ModelFetchFailure$1$1$1$3.1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C372@16887L26:OnboardingModelSelectionScreen.kt#lgtpdr");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1464391572, $changed2, -1, "com.openminis.app.ui.onboarding.ModelFetchFailure.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingModelSelectionScreen.kt:372)");
                        }
                        String str = label;
                        String str2 = id;
                        if (StringsKt.isBlank(str)) {
                            str = str2;
                        }
                        TextKt.Text--4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54);
                $composer.startReplaceGroup(-2034197607);
                ComposerKt.sourceInformation($composer, "CC(remember):OnboardingModelSelectionScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$onAddCustomModel) | $composer.changed(id);
                final Function1<String, Unit> function1 = this.$onAddCustomModel;
                final MutableState<Boolean> mutableState = this.$pickerOpen$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.onboarding.OnboardingModelSelectionScreenKt$ModelFetchFailure$1$1$1$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return OnboardingModelSelectionScreenKt$ModelFetchFailure$1$1$1$3.invoke$lambda$1$lambda$0(function1, id, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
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
    public static final Unit invoke$lambda$1$lambda$0(Function1 $onAddCustomModel, String $id, MutableState $pickerOpen$delegate) {
        OnboardingModelSelectionScreenKt.ModelFetchFailure$lambda$30($pickerOpen$delegate, false);
        $onAddCustomModel.invoke($id);
        return Unit.INSTANCE;
    }
}
