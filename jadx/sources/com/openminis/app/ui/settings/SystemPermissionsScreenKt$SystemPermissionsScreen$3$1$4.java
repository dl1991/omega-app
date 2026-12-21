package com.openminis.app.ui.settings;

import android.app.Activity;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.BatteryAlertKt;
import androidx.compose.material.icons.outlined.RestartAltKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.power.PowerOptimizationManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemPermissionsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Activity $activity;

    SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$4(Activity activity) {
        this.$activity = activity;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
        ComposerKt.sourceInformation($composer, "C273@14562L62,274@14661L66,275@14763L243,270@14389L640,284@15225L60,285@15322L64,286@15422L254,281@15050L694:SystemPermissionsScreen.kt#jsbuih");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(220019959, $changed, -1, "com.openminis.app.ui.settings.SystemPermissionsScreen.<anonymous>.<anonymous>.<anonymous> (SystemPermissionsScreen.kt:270)");
            }
            ImageVector restartAlt = RestartAltKt.getRestartAlt(Icons.Outlined.INSTANCE);
            long jM9419getWarn0d7_KjU = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
            String strStringResource = StringResources_androidKt.stringResource(R.string.system_permissions_a11y_oem_autostart, $composer, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.system_permissions_a11y_oem_autostart_sub, $composer, 0);
            $composer.startReplaceGroup(-1963967318);
            ComposerKt.sourceInformation($composer, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$activity);
            final Activity activity = this.$activity;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$4.invoke$lambda$1$lambda$0(activity);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource, strStringResource2, restartAlt, jM9419getWarn0d7_KjU, (Function0) it$iv, false, false, 0L, null, 0.0f, null, $composer, 0, 0, 2016);
            ImageVector batteryAlert = BatteryAlertKt.getBatteryAlert(Icons.Outlined.INSTANCE);
            long jM9419getWarn0d7_KjU2 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.system_permissions_a11y_oem_battery, $composer, 0);
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.system_permissions_a11y_oem_battery_sub, $composer, 0);
            $composer.startReplaceGroup(-1963946219);
            ComposerKt.sourceInformation($composer, "CC(remember):SystemPermissionsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(this.$activity);
            final Activity activity2 = this.$activity;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$4$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SystemPermissionsScreenKt$SystemPermissionsScreen$3$1$4.invoke$lambda$3$lambda$2(activity2);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.m12361SettingsRowGQfvpZY(strStringResource3, strStringResource4, batteryAlert, jM9419getWarn0d7_KjU2, (Function0) it$iv2, false, false, 0L, null, 0.0f, null, $composer, 1572864, 0, 1952);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Activity $activity) {
        if (!PowerOptimizationManager.INSTANCE.openOemAutostartSettings($activity)) {
            PowerOptimizationManager.INSTANCE.openAppDetailsSettings($activity);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Activity $activity) {
        if (!PowerOptimizationManager.INSTANCE.requestBatteryOptimizationExemption($activity)) {
            PowerOptimizationManager.INSTANCE.openAppDetailsSettings($activity);
        }
        return Unit.INSTANCE;
    }
}
