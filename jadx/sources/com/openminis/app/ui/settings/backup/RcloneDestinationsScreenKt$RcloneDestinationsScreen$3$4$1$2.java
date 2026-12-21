package com.openminis.app.ui.settings.backup;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RcloneDestinationsScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$4$1$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ RcloneRemoteStore.Remote $r;
    final /* synthetic */ RcloneDestinationsViewModel $vm;

    RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$4$1$2(RcloneRemoteStore.Remote remote, RcloneDestinationsViewModel rcloneDestinationsViewModel) {
        this.$r = remote;
        this.$vm = rcloneDestinationsViewModel;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C184@8523L29,182@8404L179:RcloneDestinationsScreen.kt#dyv0on");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-296467620, $changed, -1, "com.openminis.app.ui.settings.backup.RcloneDestinationsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RcloneDestinationsScreen.kt:182)");
            }
            boolean enabled = this.$r.getEnabled();
            $composer.startReplaceGroup(-1426857894);
            ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changedInstance(this.$r);
            final RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
            final RcloneRemoteStore.Remote remote = this.$r;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$4$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$4$1$2.invoke$lambda$1$lambda$0(rcloneDestinationsViewModel, remote, ((Boolean) obj).booleanValue());
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.SettingsSwitch(enabled, (Function1) it$iv, null, false, null, $composer, 0, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(RcloneDestinationsViewModel $vm, RcloneRemoteStore.Remote $r, boolean it) {
        $vm.setEnabled($r.getName(), it);
        return Unit.INSTANCE;
    }
}
