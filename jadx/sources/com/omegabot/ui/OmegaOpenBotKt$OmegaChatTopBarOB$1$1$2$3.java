package com.omegabot.ui;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.omegabot.core.OmegaEngine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ State<OmegaEngine.Snapshot> $engine$delegate;
    final /* synthetic */ OmegaChatModelInfo $info;
    final /* synthetic */ MutableState<Boolean> $menu$delegate;
    final /* synthetic */ Function0<Unit> $onConfigure;
    final /* synthetic */ Function0<Unit> $onNewChat;
    final /* synthetic */ Function0<Unit> $onOpenEngine;
    final /* synthetic */ OmegaSkin $s;

    OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3(Function0<Unit> function0, OmegaChatModelInfo omegaChatModelInfo, Function0<Unit> function1, Function0<Unit> function2, OmegaSkin omegaSkin, MutableState<Boolean> mutableState, State<OmegaEngine.Snapshot> state) {
        this.$onNewChat = function0;
        this.$info = omegaChatModelInfo;
        this.$onOpenEngine = function1;
        this.$onConfigure = function2;
        this.$s = omegaSkin;
        this.$menu$delegate = mutableState;
        this.$engine$delegate = state;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function0 $onNewChat, MutableState $menu$delegate) {
        OmegaOpenBotKt.OmegaChatTopBarOB$lambda$111($menu$delegate, false);
        $onNewChat.invoke();
        return Unit.INSTANCE;
    }

    public final void invoke(ColumnScope $this$DropdownMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation($composer, "C703@41883L30,703@41925L29,703@41859L96,704@42000L31,704@42043L35,704@41976L103,705@42124L60,705@42196L32,705@42100L129,706@42274L33,706@42319L31,706@42250L101:OmegaOpenBot.kt#ekthvz");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1458369216, $changed, -1, "com.omegabot.ui.OmegaChatTopBarOB.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:703)");
        }
        final OmegaSkin omegaSkin = this.$s;
        Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1739320592, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3.1
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                invoke((Composer) p1, ((Number) p2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer2, int $changed2) {
                ComposerKt.sourceInformation($composer2, "C703@41885L26:OmegaOpenBot.kt#ekthvz");
                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1739320592, $changed2, -1, "com.omegabot.ui.OmegaChatTopBarOB.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:703)");
                }
                TextKt.Text--4IGK_g("新对话", (Modifier) null, omegaSkin.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, $composer, 54);
        $composer.startReplaceGroup(1915764932);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$onNewChat);
        final Function0<Unit> function0 = this.$onNewChat;
        final MutableState<Boolean> mutableState = this.$menu$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3.invoke$lambda$1$lambda$0(function0, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
        final OmegaSkin omegaSkin2 = this.$s;
        Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-717146169, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3.3
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                invoke((Composer) p1, ((Number) p2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer2, int $changed2) {
                ComposerKt.sourceInformation($composer2, "C704@42002L27:OmegaOpenBot.kt#ekthvz");
                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-717146169, $changed2, -1, "com.omegabot.ui.OmegaChatTopBarOB.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:704)");
                }
                TextKt.Text--4IGK_g("选择模型", (Modifier) null, omegaSkin2.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, $composer, 54);
        $composer.startReplaceGroup(1915768714);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(this.$info);
        final OmegaChatModelInfo omegaChatModelInfo = this.$info;
        final MutableState<Boolean> mutableState2 = this.$menu$delegate;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3.invoke$lambda$3$lambda$2(omegaChatModelInfo, mutableState2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        $composer.endReplaceGroup();
        AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda2, (Function0) it$iv2, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
        final OmegaSkin omegaSkin3 = this.$s;
        final State<OmegaEngine.Snapshot> state = this.$engine$delegate;
        Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(915751560, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3.5
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                invoke((Composer) p1, ((Number) p2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer2, int $changed2) {
                ComposerKt.sourceInformation($composer2, "C705@42126L56:OmegaOpenBot.kt#ekthvz");
                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(915751560, $changed2, -1, "com.omegabot.ui.OmegaChatTopBarOB.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:705)");
                }
                TextKt.Text--4IGK_g("Omega 引擎 · " + OmegaOpenBotKt.OmegaChatTopBarOB$lambda$107(state).getStatus().getLabel(), (Modifier) null, omegaSkin3.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, $composer, 54);
        $composer.startReplaceGroup(1915773607);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
        boolean invalid$iv3 = $composer.changed(this.$onOpenEngine);
        final Function0<Unit> function1 = this.$onOpenEngine;
        final MutableState<Boolean> mutableState3 = this.$menu$delegate;
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
            Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3.invoke$lambda$5$lambda$4(function1, mutableState3);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        $composer.endReplaceGroup();
        AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda3, (Function0) it$iv3, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
        final OmegaSkin omegaSkin4 = this.$s;
        Function2 function2RememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-1746318007, true, new Function2<Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3.7
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                invoke((Composer) p1, ((Number) p2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer2, int $changed2) {
                ComposerKt.sourceInformation($composer2, "C706@42276L29:OmegaOpenBot.kt#ekthvz");
                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1746318007, $changed2, -1, "com.omegabot.ui.OmegaChatTopBarOB.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:706)");
                }
                TextKt.Text--4IGK_g("模型与服务商", (Modifier) null, omegaSkin4.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }, $composer, 54);
        $composer.startReplaceGroup(1915777542);
        ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
        boolean invalid$iv4 = $composer.changed(this.$onConfigure);
        final Function0<Unit> function2 = this.$onConfigure;
        final MutableState<Boolean> mutableState4 = this.$menu$delegate;
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
            Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3$$ExternalSyntheticLambda3
                public final Object invoke() {
                    return OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3.invoke$lambda$7$lambda$6(function2, mutableState4);
                }
            };
            $composer.updateRememberedValue(value$iv4);
            it$iv4 = value$iv4;
        }
        $composer.endReplaceGroup();
        AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda4, (Function0) it$iv4, (Modifier) null, (Function2) null, (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 6, 508);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(OmegaChatModelInfo $info, MutableState $menu$delegate) {
        OmegaOpenBotKt.OmegaChatTopBarOB$lambda$111($menu$delegate, false);
        $info.getOpenPicker().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(Function0 $onOpenEngine, MutableState $menu$delegate) {
        OmegaOpenBotKt.OmegaChatTopBarOB$lambda$111($menu$delegate, false);
        $onOpenEngine.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(Function0 $onConfigure, MutableState $menu$delegate) {
        OmegaOpenBotKt.OmegaChatTopBarOB$lambda$111($menu$delegate, false);
        $onConfigure.invoke();
        return Unit.INSTANCE;
    }
}
