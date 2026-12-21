package com.openminis.app.ui.settings;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.openminis.app.ui.components.MinisButtonKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ConfigAuditDetailScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$8$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Pair<String, String>> $result$delegate;

    ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$8$2(MutableState<Pair<String, String>> mutableState) {
        this.$result$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $result$delegate) {
        $result$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C218@9928L17,218@9902L137:ConfigAuditDetailScreen.kt#jsbuih");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-865767939, $changed, -1, "com.openminis.app.ui.settings.ConfigAuditDetailScreen.<anonymous>.<anonymous> (ConfigAuditDetailScreen.kt:218)");
        }
        $composer.startReplaceGroup(484212222);
        ComposerKt.sourceInformation($composer, "CC(remember):ConfigAuditDetailScreen.kt#9igjgp");
        final MutableState<Pair<String, String>> mutableState = this.$result$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$8$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ConfigAuditDetailScreenKt$ConfigAuditDetailScreen$8$2.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        MinisButtonKt.MinisTextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ConfigAuditDetailScreenKt.INSTANCE.m11890getLambda5$app_githubDebug(), $composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
