package com.openminis.app.ui.settings.backup;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.InfoKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RestoreServersScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$RestoreServersScreenKt {
    public static final ComposableSingletons$RestoreServersScreenKt INSTANCE = new ComposableSingletons$RestoreServersScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f997lambda1 = ComposableLambdaKt.composableLambdaInstance(-1332479679, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.ComposableSingletons$RestoreServersScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C128@5885L44,129@5984L11,126@5773L261:RestoreServersScreen.kt#dyv0on");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1332479679, $changed, -1, "com.openminis.app.ui.settings.backup.ComposableSingletons$RestoreServersScreenKt.lambda-1.<anonymous> (RestoreServersScreen.kt:126)");
                }
                IconKt.m2682Iconww6aTOc(InfoKt.getInfo(Icons.Outlined.INSTANCE), StringResources_androidKt.stringResource(R.string.backup_dest_details, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2443getPrimary0d7_KjU(), $composer, 0, 4);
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
    public final Function2<Composer, Integer, Unit> m12608getLambda1$app_githubDebug() {
        return f997lambda1;
    }
}
