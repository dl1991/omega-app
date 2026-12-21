package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.openminis.app.ui.settings.SkillSourceUrl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionSkillsSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class SessionSkillsSheetKt$SessionSkillsSheet$4$2$3$1$1$5 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $menuExpanded$delegate;
    final /* synthetic */ String $sourceUrl;

    SessionSkillsSheetKt$SessionSkillsSheet$4$2$3$1$1$5(MutableState<Boolean> mutableState, Context context, String str) {
        this.$menuExpanded$delegate = mutableState;
        this.$context = context;
        this.$sourceUrl = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C283@13797L204,280@13495L549:SessionSkillsSheet.kt#6dln9g");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1060934299, $changed, -1, "com.openminis.app.ui.chat.SessionSkillsSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SessionSkillsSheet.kt:280)");
            }
            Function2<Composer, Integer, Unit> function2M10629getLambda4$app_githubDebug = ComposableSingletons$SessionSkillsSheetKt.INSTANCE.m10629getLambda4$app_githubDebug();
            $composer.startReplaceGroup(1508968383);
            ComposerKt.sourceInformation($composer, "CC(remember):SessionSkillsSheet.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$menuExpanded$delegate) | $composer.changedInstance(this.$context) | $composer.changed(this.$sourceUrl);
            final Context context = this.$context;
            final String str = this.$sourceUrl;
            final MutableState<Boolean> mutableState = this.$menuExpanded$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SessionSkillsSheetKt$SessionSkillsSheet$4$2$3$1$1$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SessionSkillsSheetKt$SessionSkillsSheet$4$2$3$1$1$5.invoke$lambda$1$lambda$0(context, str, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M10629getLambda4$app_githubDebug, (Function0) it$iv, null, ComposableSingletons$SessionSkillsSheetKt.INSTANCE.m10630getLambda5$app_githubDebug(), null, false, null, null, null, $composer, 3078, 500);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Context $context, String $sourceUrl, MutableState $menuExpanded$delegate) {
        SessionSkillsSheetKt$SessionSkillsSheet$4$2$3.invoke$lambda$13$lambda$2($menuExpanded$delegate, false);
        SkillSourceUrl.INSTANCE.copy($context, $sourceUrl);
        return Unit.INSTANCE;
    }
}
