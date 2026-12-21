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
final class BackupAndRestoreScreenKt$RestoreTab$12$1$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $revealRestorePassphrase$delegate;
    final /* synthetic */ State<Boolean> $running$delegate;

    BackupAndRestoreScreenKt$RestoreTab$12$1$1(MutableState<Boolean> mutableState, State<Boolean> state) {
        this.$revealRestorePassphrase$delegate = mutableState;
        this.$running$delegate = state;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1201@56044L54,1203@56174L518,1200@55994L698:BackupAndRestoreScreen.kt#dyv0on");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(810679832, $changed, -1, "com.openminis.app.ui.settings.backup.RestoreTab.<anonymous>.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:1200)");
            }
            $composer.startReplaceGroup(1303111615);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupAndRestoreScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$revealRestorePassphrase$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreTab$12$1$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BackupAndRestoreScreenKt$RestoreTab$12$1$1.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function0 function0 = (Function0) it$iv;
            $composer.endReplaceGroup();
            boolean z = !BackupAndRestoreScreenKt.RestoreTab$lambda$101(this.$running$delegate);
            final MutableState<Boolean> mutableState2 = this.$revealRestorePassphrase$delegate;
            IconButtonKt.IconButton(function0, (Modifier) null, z, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1168650725, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupAndRestoreScreenKt$RestoreTab$12$1$1.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer2, int $changed2) {
                    ComposerKt.sourceInformation($composer2, "C1207@56415L220,1204@56204L462:BackupAndRestoreScreen.kt#dyv0on");
                    if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1168650725, $changed2, -1, "com.openminis.app.ui.settings.backup.RestoreTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupAndRestoreScreen.kt:1204)");
                        }
                        IconKt.Icon-ww6aTOc(BackupAndRestoreScreenKt.AnonymousClass12.invoke$lambda$3$lambda$1(mutableState2) ? VisibilityOffKt.getVisibilityOff(Icons.INSTANCE.getDefault()) : VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(BackupAndRestoreScreenKt.AnonymousClass12.invoke$lambda$3$lambda$1(mutableState2) ? R.string.backup_hide_passphrase : R.string.backup_show_passphrase, $composer2, 0), (Modifier) null, 0L, $composer2, 0, 12);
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
    public static final Unit invoke$lambda$1$lambda$0(MutableState $revealRestorePassphrase$delegate) {
        BackupAndRestoreScreenKt.AnonymousClass12.invoke$lambda$3$lambda$2($revealRestorePassphrase$delegate, !BackupAndRestoreScreenKt.AnonymousClass12.invoke$lambda$3$lambda$1($revealRestorePassphrase$delegate));
        return Unit.INSTANCE;
    }
}
