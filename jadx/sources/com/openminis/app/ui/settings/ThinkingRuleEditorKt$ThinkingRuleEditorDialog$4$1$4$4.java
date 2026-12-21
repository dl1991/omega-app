package com.openminis.app.ui.settings;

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
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThinkingRuleEditor.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
final class ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$1$4$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<FormatChoice> $choice$delegate;
    final /* synthetic */ MutableState<Boolean> $formatMenuOpen$delegate;

    ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$1$4$4(MutableState<FormatChoice> mutableState, MutableState<Boolean> mutableState2) {
        this.$choice$delegate = mutableState;
        this.$formatMenuOpen$delegate = mutableState2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation($composer, "C*189@9115L36,190@9195L38,188@9058L206:ThinkingRuleEditor.kt#jsbuih");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1221943404, $changed, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ThinkingRuleEditor.kt:187)");
            }
            Iterable $this$forEach$iv = FormatChoice.getEntries();
            final MutableState<FormatChoice> mutableState = this.$choice$delegate;
            final MutableState<Boolean> mutableState2 = this.$formatMenuOpen$delegate;
            for (Object element$iv : $this$forEach$iv) {
                final FormatChoice c = (FormatChoice) element$iv;
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1957073883, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$1$4$4$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C189@9122L26,189@9117L32:ThinkingRuleEditor.kt#jsbuih");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1957073883, $changed2, -1, "com.openminis.app.ui.settings.ThinkingRuleEditorDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ThinkingRuleEditor.kt:189)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(c.getTitleRes(), $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54);
                $composer.startReplaceGroup(-263282711);
                ComposerKt.sourceInformation($composer, "CC(remember):ThinkingRuleEditor.kt#9igjgp");
                boolean invalid$iv = $composer.changed(c);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$1$4$4$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ThinkingRuleEditorKt$ThinkingRuleEditorDialog$4$1$4$4.invoke$lambda$2$lambda$1$lambda$0(c, mutableState, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
                mutableState = mutableState;
                mutableState2 = mutableState2;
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
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(FormatChoice $c, MutableState $choice$delegate, MutableState $formatMenuOpen$delegate) {
        $choice$delegate.setValue($c);
        ThinkingRuleEditorKt.ThinkingRuleEditorDialog$lambda$26($formatMenuOpen$delegate, false);
        return Unit.INSTANCE;
    }
}
