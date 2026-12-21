package com.openminis.app.ui.settings.backup;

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
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class BackupAndRestoreScreenKt$MaxFileSizeRow$1$2$2$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ int $current;
    final /* synthetic */ MutableState<Boolean> $expanded$delegate;
    final /* synthetic */ Function1<Integer, Unit> $onSelect;
    final /* synthetic */ List<Pair<Integer, String>> $options;

    /* JADX WARN: Multi-variable type inference failed */
    BackupAndRestoreScreenKt$MaxFileSizeRow$1$2$2$3(List<Pair<Integer, String>> list, int i, Function1<? super Integer, Unit> function1, MutableState<Boolean> mutableState) {
        this.$options = list;
        this.$current = i;
        this.$onSelect = function1;
        this.$expanded$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C*977@45382L14,981@45667L37,976@45329L402:BackupAndRestoreScreen.kt#dyv0on");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-170102806, $changed, -1, "com.openminis.app.ui.settings.backup.MaxFileSizeRow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:975)");
            }
            Iterable $this$forEach$iv = this.$options;
            int i = this.$current;
            final Function1<Integer, Unit> function1 = this.$onSelect;
            final MutableState<Boolean> mutableState = this.$expanded$delegate;
            for (Object element$iv : $this$forEach$iv) {
                Pair pair = (Pair) element$iv;
                final int value = ((Number) pair.component1()).intValue();
                final String text = (String) pair.component2();
                Function2<Composer, Integer, Unit> function2M85getLambda5$app_githubDebug = value == i ? ComposableSingletons$BackupAndRestoreScreenKt.INSTANCE.m85getLambda5$app_githubDebug() : null;
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1391856397, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$MaxFileSizeRow$1$2$2$3$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C977@45384L10:BackupAndRestoreScreen.kt#dyv0on");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1391856397, $changed2, -1, "com.openminis.app.ui.settings.backup.MaxFileSizeRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:977)");
                        }
                        TextKt.Text--4IGK_g(text, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54);
                $composer.startReplaceGroup(-101189154);
                ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function1) | $composer.changed(value);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$MaxFileSizeRow$1$2$2$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return BackupAndRestoreScreenKt$MaxFileSizeRow$1$2$2$3.invoke$lambda$2$lambda$1$lambda$0(function1, value, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, (Function2) null, function2M85getLambda5$app_githubDebug, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 492);
                mutableState = mutableState;
                i = i;
                function1 = function1;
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
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onSelect, int $value, MutableState $expanded$delegate) {
        $onSelect.invoke(Integer.valueOf($value));
        BackupAndRestoreScreenKt.MaxFileSizeRow$lambda$86($expanded$delegate, false);
        return Unit.INSTANCE;
    }
}
