package com.openminis.app.ui.sandbox;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import com.openminis.app.ui.components.SettingsSectionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerDnsScreen.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$ContainerDnsScreenKt {
    public static final ComposableSingletons$ContainerDnsScreenKt INSTANCE = new ComposableSingletons$ContainerDnsScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f438lambda1 = ComposableLambdaKt.composableLambdaInstance(761132108, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$ContainerDnsScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C18@826L25:ContainerDnsScreen.kt#ov3rmr");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(761132108, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$ContainerDnsScreenKt.lambda-1.<anonymous> (ContainerDnsScreen.kt:18)");
            }
            ContainerNetworkSectionKt.ContainerNetworkSection($composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<ColumnScope, Composer, Integer, Unit> f439lambda2 = ComposableLambdaKt.composableLambdaInstance(1731523207, false, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.sandbox.ComposableSingletons$ContainerDnsScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C17@763L47,17@739L122:ContainerDnsScreen.kt#ov3rmr");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1731523207, $changed, -1, "com.openminis.app.ui.sandbox.ComposableSingletons$ContainerDnsScreenKt.lambda-2.<anonymous> (ContainerDnsScreen.kt:17)");
                }
                SettingsSectionKt.SettingsSection(StringResources_androidKt.stringResource(R.string.rootfs_network_section, $composer, 0), null, ComposableSingletons$ContainerDnsScreenKt.INSTANCE.m11505getLambda1$app_githubDebug(), $composer, 384, 2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m11505getLambda1$app_githubDebug() {
        return f438lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_githubDebug, reason: not valid java name */
    public final Function3<ColumnScope, Composer, Integer, Unit> m11506getLambda2$app_githubDebug() {
        return f439lambda2;
    }
}
