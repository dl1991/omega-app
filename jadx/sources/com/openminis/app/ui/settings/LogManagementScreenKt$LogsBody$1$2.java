package com.openminis.app.ui.settings;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: LogManagementScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class LogManagementScreenKt$LogsBody$1$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ boolean $loggingVerbose;
    final /* synthetic */ Function1<Boolean, Unit> $onSetVerbose;

    /* JADX WARN: Multi-variable type inference failed */
    LogManagementScreenKt$LogsBody$1$2(boolean z, Function1<? super Boolean, Unit> function1) {
        this.$loggingVerbose = z;
        this.$onSetVerbose = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
        ComposerKt.sourceInformation($composer, "C248@10996L46,250@11123L23,247@10949L216,253@11229L49,255@11358L22,252@11182L258:LogManagementScreen.kt#jsbuih");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-762962356, $changed, -1, "com.openminis.app.ui.settings.LogsBody.<anonymous>.<anonymous> (LogManagementScreen.kt:247)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.log_detail_level_info, $composer, 0);
            boolean z = !this.$loggingVerbose;
            $composer.startReplaceGroup(1101590349);
            ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onSetVerbose);
            final Function1<Boolean, Unit> function1 = this.$onSetVerbose;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogsBody$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LogManagementScreenKt$LogsBody$1$2.invoke$lambda$1$lambda$0(function1);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.SettingsChoiceRow(strStringResource, z, (Function0) it$iv, null, false, $composer, 0, 24);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.log_detail_level_verbose, $composer, 0);
            boolean z2 = this.$loggingVerbose;
            $composer.startReplaceGroup(1101597868);
            ComposerKt.sourceInformation($composer, "CC(remember):LogManagementScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$onSetVerbose);
            final Function1<Boolean, Unit> function2 = this.$onSetVerbose;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.LogManagementScreenKt$LogsBody$1$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LogManagementScreenKt$LogsBody$1$2.invoke$lambda$3$lambda$2(function2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.SettingsChoiceRow(strStringResource2, z2, (Function0) it$iv2, null, false, $composer, CpioConstants.C_ISBLK, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 $onSetVerbose) {
        $onSetVerbose.invoke(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function1 $onSetVerbose) {
        $onSetVerbose.invoke(true);
        return Unit.INSTANCE;
    }
}
