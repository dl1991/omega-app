package com.openminis.app.ui.settings;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubAgentsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SubAgentsScreenKt$SubAgentsScreen$1$2$2 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Function1<String, Unit> $onOpen;

    /* JADX WARN: Multi-variable type inference failed */
    SubAgentsScreenKt$SubAgentsScreen$1$2$2(Function1<? super String, Unit> function1) {
        this.$onOpen = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
        ComposerKt.sourceInformation($composer, "C190@9651L39,193@9800L515,189@9605L770:SubAgentsScreen.kt#jsbuih");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1279617639, $changed, -1, "com.openminis.app.ui.settings.SubAgentsScreen.<anonymous>.<anonymous>.<anonymous> (SubAgentsScreen.kt:189)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.sub_agents_add, $composer, 0);
            ImageVector add = AddKt.getAdd(Icons.INSTANCE.getDefault());
            $composer.startReplaceGroup(429353587);
            ComposerKt.sourceInformation($composer, "CC(remember):SubAgentsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onOpen);
            final Function1<String, Unit> function1 = this.$onOpen;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.SubAgentsScreenKt$SubAgentsScreen$1$2$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SubAgentsScreenKt$SubAgentsScreen$1$2$2.invoke$lambda$1$lambda$0(function1);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.m12363SettingsValueRowbogVsAg(strStringResource, "", null, add, 0L, 0L, (Function0) it$iv, false, $composer, 12582960, 52);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function1 $onOpen) {
        $onOpen.invoke(SubAgentsScreenKt.DRAFT_AGENT_ID);
        return Unit.INSTANCE;
    }
}
