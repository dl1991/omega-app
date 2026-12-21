package com.omegabot.ui;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$5 implements Function3<LazyItemScope, Composer, Integer, Unit> {
    final /* synthetic */ String $omegaName;
    final /* synthetic */ String $q;
    final /* synthetic */ OmegaSkin $s;

    OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$5(String str, String str2, OmegaSkin omegaSkin) {
        this.$q = str;
        this.$omegaName = str2;
        this.$s = omegaSkin;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C:OmegaOpenBot.kt#ekthvz");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(35224729, $changed, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:506)");
        }
        if (this.$q.length() == 0) {
            $composer.startReplaceGroup(-831301607);
            ComposerKt.sourceInformation($composer, "510@29111L27,506@28897L316");
            String str = "在下面说第一句话，或点上面的 " + this.$omegaName + "。对话会出现在这里，左滑可归档或删除。";
            $composer.startReplaceGroup(-831295048);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$5$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return OmegaOpenBotKt$OmegaAgentHome$2$3$1$1$5.invoke$lambda$1$lambda$0();
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            OmegaInteractionsKt.m179OmegaIllustratedEmptyueL0Wzs("还没有对话", str, "开始新对话", (Function0) it$iv, OmegaIcons.INSTANCE.getNewChat(), null, 0L, null, null, null, $composer, 28038, 992);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(-230397);
            ComposerKt.sourceInformation($composer, "512@29219L194");
            TextKt.Text--4IGK_g("没有找到「" + this.$q + "」", PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(22), Dp.constructor-impl(12)), this.$s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getBody(), $composer, 48, 0, 65528);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0() {
        OmegaHomeChat.newChat$default(OmegaHomeChat.INSTANCE, null, 1, null);
        return Unit.INSTANCE;
    }
}
