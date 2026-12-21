package com.openminis.app.ui.chat;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.data.SpeedTier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$1$2$3$1$5 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $showSpeedMenu$delegate;
    final /* synthetic */ ChatViewModel $viewModel;

    ChatScreenKt$ChatScreen$50$1$2$3$1$5(ChatViewModel chatViewModel, MutableState<Boolean> mutableState) {
        this.$viewModel = chatViewModel;
        this.$showSpeedMenu$delegate = mutableState;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedTier invoke$lambda$0(State<? extends SpeedTier> state) {
        Object thisObj$iv = state.getValue();
        return (SpeedTier) thisObj$iv;
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C3753@223237L16,*3756@223432L30,3757@223510L170,3761@223732L28,3762@223813L559,3755@223371L1036:ChatScreen.kt#6dln9g");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-207919243, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3753)");
            }
            boolean z = true;
            final State currentTier$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getDisplayedSpeedTier(), (CoroutineContext) null, $composer, 0, 1);
            for (final SpeedTier tier : SpeedTier.getEntries()) {
                Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1786865063, z, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$5.1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C3756@223439L20,3756@223434L26:ChatScreen.kt#6dln9g");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1786865063, $changed2, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3756)");
                        }
                        TextKt.Text--4IGK_g(ChatScreenKt.speedTierLabel(tier, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54);
                $composer.startReplaceGroup(-602078310);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$viewModel) | $composer.changed(tier);
                final ChatViewModel chatViewModel = this.$viewModel;
                final MutableState<Boolean> mutableState = this.$showSpeedMenu$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$5$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ChatScreenKt$ChatScreen$50$1$2$3$1$5.invoke$lambda$2$lambda$1(chatViewModel, tier, mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2RememberComposableLambda, (Function0) it$iv, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(28354538, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$5.3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C3761@223734L24:ChatScreen.kt#6dln9g");
                        if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(28354538, $changed2, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3761)");
                        }
                        ChatScreenKt.SpeedTierMenuGlyph(tier, $composer2, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer, 54), ComposableLambdaKt.rememberComposableLambda(-557815637, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$5.4
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C3767@224145L11,3764@223926L366:ChatScreen.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-557815637, $changed2, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3763)");
                            }
                            if (tier == ChatScreenKt$ChatScreen$50$1$2$3$1$5.invoke$lambda$0(currentTier$delegate)) {
                                IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer2, 432, 0);
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 27654, 484);
                z = true;
                currentTier$delegate = currentTier$delegate;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(ChatViewModel $viewModel, SpeedTier $tier, MutableState $showSpeedMenu$delegate) {
        $viewModel.setSpeedTier($tier);
        ChatScreenKt.ChatScreen$lambda$125($showSpeedMenu$delegate, false);
        return Unit.INSTANCE;
    }
}
