package com.openminis.app.ui.quota;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.openminis.app.sandbox.ContainerDns;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderQuotaSection.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes20.dex */
@Metadata(k = ContainerDns.RESOLVER_MAX_SERVERS, mv = {2, 1, 0}, xi = 48)
final class ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3$1$1 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $consoleUrl$delegate;
    final /* synthetic */ String $linkUrl;

    ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3$1$1(String str, MutableState<String> mutableState) {
        this.$linkUrl = str;
        this.$consoleUrl$delegate = mutableState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(String $linkUrl, MutableState $consoleUrl$delegate) {
        $consoleUrl$delegate.setValue($linkUrl);
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$SheetSection, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$SheetSection, "$this$SheetSection");
        ComposerKt.sourceInformation($composer, "C394@17524L24,394@17486L63:ProviderQuotaSection.kt#flmudw");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(36972710, $changed, -1, "com.openminis.app.ui.quota.QuotaDetailSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProviderQuotaSection.kt:394)");
        }
        String str = this.$linkUrl;
        $composer.startReplaceGroup(2095630339);
        ComposerKt.sourceInformation($composer, "CC(remember):ProviderQuotaSection.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$linkUrl);
        final String str2 = this.$linkUrl;
        final MutableState<String> mutableState = this.$consoleUrl$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.openminis.app.ui.quota.ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3$1$1$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return ProviderQuotaSectionKt$QuotaDetailSheet$1$1$3$1$1.invoke$lambda$1$lambda$0(str2, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        QuotaUiKt.QuotaConsoleLinkRow(str, (Function0) it$iv, null, $composer, 0, 4);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
