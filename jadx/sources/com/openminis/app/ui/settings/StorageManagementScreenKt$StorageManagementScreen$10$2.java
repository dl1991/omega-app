package com.openminis.app.ui.settings;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: StorageManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class StorageManagementScreenKt$StorageManagementScreen$10$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ StorageUsageViewModel $vm;

    StorageManagementScreenKt$StorageManagementScreen$10$2(StorageUsageViewModel storageUsageViewModel) {
        this.$vm = storageUsageViewModel;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(StorageUsageViewModel $vm) {
        $vm.consumeOrphanResult();
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C407@20049L28,407@20023L93:StorageManagementScreen.kt#jsbuih");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2125739313, $changed, -1, "com.openminis.app.ui.settings.StorageManagementScreen.<anonymous>.<anonymous> (StorageManagementScreen.kt:407)");
        }
        $composer.startReplaceGroup(-1663721251);
        ComposerKt.sourceInformation($composer, "CC(remember):StorageManagementScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$vm);
        final StorageUsageViewModel storageUsageViewModel = this.$vm;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.StorageManagementScreenKt$StorageManagementScreen$10$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StorageManagementScreenKt$StorageManagementScreen$10$2.invoke$lambda$1$lambda$0(storageUsageViewModel);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$StorageManagementScreenKt.INSTANCE.m12158getLambda6$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
