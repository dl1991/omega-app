package com.openminis.app.ui.markdown;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ContentCopyKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MarkdownText.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$MarkdownTextKt {
    public static final ComposableSingletons$MarkdownTextKt INSTANCE = new ComposableSingletons$MarkdownTextKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f403lambda1 = ComposableLambdaKt.composableLambdaInstance(-1940907441, false, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.markdown.ComposableSingletons$MarkdownTextKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C235@9836L58,237@9992L11,233@9718L321:MarkdownText.kt#vlnu6r");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1940907441, $changed, -1, "com.openminis.app.ui.markdown.ComposableSingletons$MarkdownTextKt.lambda-1.<anonymous> (MarkdownText.kt:233)");
                }
                IconKt.m2682Iconww6aTOc(ContentCopyKt.getContentCopy(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.copy_code_block, $composer, 0), SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).m2438getOnSurfaceVariant0d7_KjU(), $composer, 384, 0);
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
    public final Function2<Composer, Integer, Unit> m11260getLambda1$app_githubDebug() {
        return f403lambda1;
    }
}
