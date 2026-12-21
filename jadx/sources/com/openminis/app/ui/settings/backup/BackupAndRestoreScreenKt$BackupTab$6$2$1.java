package com.openminis.app.ui.settings.backup;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BackupAndRestoreScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class BackupAndRestoreScreenKt$BackupTab$6$2$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $revealPassphrase$delegate;
    final /* synthetic */ State<Boolean> $running$delegate;

    BackupAndRestoreScreenKt$BackupTab$6$2$1(MutableState<Boolean> mutableState, State<Boolean> state) {
        this.$revealPassphrase$delegate = mutableState;
        this.$running$delegate = state;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C460@21921L40,462@22037L504,459@21871L670:BackupAndRestoreScreen.kt#dyv0on");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(196235577, $changed, -1, "com.openminis.app.ui.settings.backup.BackupTab.<anonymous>.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:459)");
            }
            $composer.startReplaceGroup(1102514099);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$revealPassphrase$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupTab$6$2$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt$BackupTab$6$2$1.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function0 function0 = (Function0) it$iv;
            $composer.endReplaceGroup();
            boolean z = !BackupAndRestoreScreenKt.BackupTab$lambda$37(this.$running$delegate);
            final MutableState<Boolean> mutableState2 = this.$revealPassphrase$delegate;
            IconButtonKt.IconButton(function0, (Modifier) null, z, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-501892292, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$BackupTab$6$2$1.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C466@22271L213,463@22067L448:BackupAndRestoreScreen.kt#dyv0on");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-501892292, $changed2, -1, "com.openminis.app.ui.settings.backup.BackupTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:463)");
                        }
                        IconKt.Icon-ww6aTOc(BackupAndRestoreScreenKt.AnonymousClass6.invoke$lambda$3(mutableState2) ? VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()) : VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(BackupAndRestoreScreenKt.AnonymousClass6.invoke$lambda$3(mutableState2) ? R.string.backup_hide_passphrase : R.string.backup_show_passphrase, $composer2, 0), (Modifier) null, 0L, $composer2, 0, 12);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer2.skipToGroupEnd();
                }
            }, $composer, 54), $composer, 196614, 26);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $revealPassphrase$delegate) {
        BackupAndRestoreScreenKt.AnonymousClass6.invoke$lambda$4($revealPassphrase$delegate, !BackupAndRestoreScreenKt.AnonymousClass6.invoke$lambda$3($revealPassphrase$delegate));
        return Unit.INSTANCE;
    }
}
