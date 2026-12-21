package com.openminis.app.ui.settings.backup;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BackupDestinationBrowseScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class BackupDestinationBrowseScreenKt$BackupDestinationBrowseScreen$3$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<RcloneChunkedUpload.RemotePackage> $pendingDelete$delegate;

    BackupDestinationBrowseScreenKt$BackupDestinationBrowseScreen$3$3(MutableState<RcloneChunkedUpload.RemotePackage> mutableState) {
        this.$pendingDelete$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $pendingDelete$delegate) {
        BackupDestinationBrowseScreenKt.BackupDestinationBrowseScreen$lambda$5($pendingDelete$delegate, null);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C143@6098L24,143@6072L141:BackupDestinationBrowseScreen.kt#dyv0on");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1601622734, $changed, -1, "com.openminis.app.ui.settings.backup.BackupDestinationBrowseScreen.<anonymous>.<anonymous> (BackupDestinationBrowseScreen.kt:143)");
        }
        $composer.startReplaceGroup(-722546253);
        ComposerKt.sourceInformation($composer, "CC(remember):BackupDestinationBrowseScreen.kt#9igjgp");
        final MutableState<RcloneChunkedUpload.RemotePackage> mutableState = this.$pendingDelete$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationBrowseScreenKt$BackupDestinationBrowseScreen$3$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BackupDestinationBrowseScreenKt$BackupDestinationBrowseScreen$3$3.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$BackupDestinationBrowseScreenKt.INSTANCE.m12564getLambda2$app_githubDebug(), $composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
