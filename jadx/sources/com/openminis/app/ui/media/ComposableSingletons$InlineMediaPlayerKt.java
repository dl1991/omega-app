package com.openminis.app.ui.media;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.StopKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: InlineMediaPlayer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$InlineMediaPlayerKt {
    public static final ComposableSingletons$InlineMediaPlayerKt INSTANCE = new ComposableSingletons$InlineMediaPlayerKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f404lambda1 = ComposableLambdaKt.composableLambdaInstance(1857837263, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.media.ComposableSingletons$InlineMediaPlayerKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C212@8580L11,209@8408L296:InlineMediaPlayer.kt#fj57sw");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1857837263, $changed, -1, "com.openminis.app.ui.media.ComposableSingletons$InlineMediaPlayerKt.lambda-1.<anonymous> (InlineMediaPlayer.kt:209)");
                }
                IconKt.m2682Iconww6aTOc(StopKt.getStop(Icons.INSTANCE.getDefault()), "Stop", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2438getOnSurfaceVariant0d7_KjU(), $composer, 432, 0);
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
    public final Function2<Composer, Integer, Unit> m11283getLambda1$app_githubDebug() {
        return f404lambda1;
    }
}
