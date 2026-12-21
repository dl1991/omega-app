package com.openminis.app.ui.settings.backup;

import androidx.compose.material3.IconButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.profileinstaller.ProfileVerifier;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RestoreServersScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class RestoreServersScreenKt$RestoreServersScreen$4$3$1$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ DestinationDetailNav $detail;
    final /* synthetic */ RcloneRemoteStore.Remote $r;
    final /* synthetic */ RcloneDestinationsViewModel $vm;

    RestoreServersScreenKt$RestoreServersScreen$4$3$1$2(RcloneDestinationsViewModel rcloneDestinationsViewModel, RcloneRemoteStore.Remote remote, DestinationDetailNav destinationDetailNav) {
        this.$vm = rcloneDestinationsViewModel;
        this.$r = remote;
        this.$detail = destinationDetailNav;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C122@5622L119,122@5601L459:RestoreServersScreen.kt#dyv0on");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(363218468, $changed, -1, "com.openminis.app.ui.settings.backup.RestoreServersScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RestoreServersScreen.kt:122)");
        }
        $composer.startReplaceGroup(-1087481914);
        ComposerKt.sourceInformation($composer, "CC(remember):RestoreServersScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changedInstance(this.$r);
        final RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
        final DestinationDetailNav destinationDetailNav = this.$detail;
        final RcloneRemoteStore.Remote remote = this.$r;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreServersScreenKt$RestoreServersScreen$4$3$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RestoreServersScreenKt$RestoreServersScreen$4$3$1$2.invoke$lambda$1$lambda$0(rcloneDestinationsViewModel, destinationDetailNav, remote);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableSingletons$RestoreServersScreenKt.INSTANCE.m12608getLambda1$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(RcloneDestinationsViewModel $vm, DestinationDetailNav $detail, RcloneRemoteStore.Remote $r) {
        $vm.clearError();
        $detail.open($r.getName());
        return Unit.INSTANCE;
    }
}
