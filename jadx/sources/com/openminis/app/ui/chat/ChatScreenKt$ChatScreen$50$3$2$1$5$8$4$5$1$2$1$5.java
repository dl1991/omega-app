package com.openminis.app.ui.chat;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$5$1$2$1$5 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ InputAttachment $attachment;
    final /* synthetic */ MutableState<Boolean> $webAppMenuExpanded$delegate;
    final /* synthetic */ MutableState<InputAttachment> $webAppSheetTarget$delegate;

    ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$5$1$2$1$5(MutableState<Boolean> mutableState, InputAttachment inputAttachment, MutableState<InputAttachment> mutableState2) {
        this.$webAppMenuExpanded$delegate = mutableState;
        this.$attachment = inputAttachment;
        this.$webAppSheetTarget$delegate = mutableState2;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
        invoke(columnScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C6769@425837L201,6761@425290L791:ChatScreen.kt#6dln9g");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-13781246, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:6761)");
            }
            Function2<Composer, Integer, Unit> function2M10553getLambda38$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m10553getLambda38$app_githubDebug();
            $composer.startReplaceGroup(798705939);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$webAppMenuExpanded$delegate) | $composer.changedInstance(this.$attachment);
            final InputAttachment inputAttachment = this.$attachment;
            final MutableState<Boolean> mutableState = this.$webAppMenuExpanded$delegate;
            final MutableState<InputAttachment> mutableState2 = this.$webAppSheetTarget$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$8$4$5$1$2$1$5$1$1
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$168$lambda$165$lambda$164$lambda$163$lambda$162$lambda$156(mutableState, false);
                        ChatScreenKt.ChatScreen$lambda$314(mutableState2, inputAttachment);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M10553getLambda38$app_githubDebug, (Function0) it$iv, null, ComposableSingletons$ChatScreenKt.INSTANCE.m10554getLambda39$app_githubDebug(), null, false, null, null, null, $composer, 3078, 500);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }
}
