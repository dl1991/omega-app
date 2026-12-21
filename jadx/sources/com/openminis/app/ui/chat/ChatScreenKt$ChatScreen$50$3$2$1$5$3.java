package com.openminis.app.ui.chat;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.BlockKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.ui.navigation.Routes;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$3$2$1$5$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Integer> $composerWidthPx$delegate;
    final /* synthetic */ List<SlashCommand> $filteredSlashCommands;
    final /* synthetic */ FocusRequester $inputFocusRequester;
    final /* synthetic */ State<String> $inputText$delegate;
    final /* synthetic */ SoftwareKeyboardController $keyboardController;
    final /* synthetic */ State<Boolean> $memoryOnState$delegate;
    final /* synthetic */ State<ThinkingLevel> $thinkingLevelState$delegate;
    final /* synthetic */ boolean $thinkingSupported;
    final /* synthetic */ ChatViewModel $viewModel;

    ChatScreenKt$ChatScreen$50$3$2$1$5$3(MutableState<Integer> mutableState, List<SlashCommand> list, State<? extends ThinkingLevel> state, boolean z, ChatViewModel chatViewModel, State<String> state2, SoftwareKeyboardController softwareKeyboardController, State<Boolean> state3, FocusRequester focusRequester) {
        this.$composerWidthPx$delegate = mutableState;
        this.$filteredSlashCommands = list;
        this.$thinkingLevelState$delegate = state;
        this.$thinkingSupported = z;
        this.$viewModel = chatViewModel;
        this.$inputText$delegate = state2;
        this.$keyboardController = softwareKeyboardController;
        this.$memoryOnState$delegate = state3;
        this.$inputFocusRequester = focusRequester;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:39:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    public final void invoke(Composer $composer, int $changed) {
        Modifier modifierFillMaxWidth$default;
        Function0 factory$iv$iv$iv;
        State<Boolean> state;
        final State<Boolean> state2;
        boolean invalid$iv;
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C5951@370892L23,5975@372466L10,5976@372561L10,5952@370940L10892:ChatScreen.kt#6dln9g");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1834742041, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:5951)");
            }
            LazyListState slashListState = LazyListStateKt.rememberLazyListState(0, 0, $composer, 0, 3);
            Modifier.Companion companion = Modifier.Companion;
            $composer.startReplaceGroup(-597336286);
            ComposerKt.sourceInformation($composer, "*5965@371837L7");
            if (ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$115(this.$composerWidthPx$delegate) > 0) {
                Modifier modifier = Modifier.Companion;
                CompositionLocal this_$iv = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer.consume(this_$iv);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Density $this$invoke_u24lambda_u240 = (Density) objConsume;
                modifierFillMaxWidth$default = SizeKt.width-3ABfNKs(modifier, $this$invoke_u24lambda_u240.toDp-u2uoSUM(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$115(this.$composerWidthPx$delegate)));
            } else {
                modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU(ShadowKt.shadow-s4CzXII$default(PaddingKt.padding-VpY3zN4$default(companion.then(modifierFillMaxWidth$default), Dp.constructor-impl(12), 0.0f, 2, (Object) null), Dp.constructor-impl(3), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), false, 0L, 0L, 28, (Object) null), ChatColorsKt.getChatColors($composer, 0).getInputBg-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), Dp.constructor-impl((float) 0.5d), ChatColorsKt.getChatColors($composer, 0).getToolBorder-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)));
            final List<SlashCommand> list = this.$filteredSlashCommands;
            final State<ThinkingLevel> state3 = this.$thinkingLevelState$delegate;
            final boolean z = this.$thinkingSupported;
            final ChatViewModel chatViewModel = this.$viewModel;
            final State<String> state4 = this.$inputText$delegate;
            final SoftwareKeyboardController softwareKeyboardController = this.$keyboardController;
            State<Boolean> state5 = this.$memoryOnState$delegate;
            final FocusRequester focusRequester = this.$inputFocusRequester;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                state = state5;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1342294334, "C5985@373146L19,5987@373269L8537,5978@372701L9105:ChatScreen.kt#6dln9g");
                state2 = state;
                Modifier modifierM172verticalScrollbarEnRY0Kc$default = ChatScreenKt.m172verticalScrollbarEnRY0Kc$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ChatScreenKt.m170slashPickerHeightRXtoU_s(0L, 0L, 0.0f, 0.0f, $composer, 0, 15)), slashListState, 0.0f, 0L, 6, null);
                $composer.startReplaceGroup(-1844396504);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                invalid$iv = $composer.changedInstance(list) | $composer.changed(state3) | $composer.changed(z) | $composer.changedInstance(chatViewModel) | $composer.changed(state4) | $composer.changed(softwareKeyboardController) | $composer.changed(state2);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$3$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ChatScreenKt$ChatScreen$50$3$2$1$5$3.invoke$lambda$11$lambda$10$lambda$9(list, z, state3, chatViewModel, state4, softwareKeyboardController, focusRequester, state2, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierM172verticalScrollbarEnRY0Kc$default, slashListState, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer, 0, 508);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            state = state5;
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1342294334, "C5985@373146L19,5987@373269L8537,5978@372701L9105:ChatScreen.kt#6dln9g");
            state2 = state;
            Modifier modifierM172verticalScrollbarEnRY0Kc$default2 = ChatScreenKt.m172verticalScrollbarEnRY0Kc$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ChatScreenKt.m170slashPickerHeightRXtoU_s(0L, 0L, 0.0f, 0.0f, $composer, 0, 15)), slashListState, 0.0f, 0L, 6, null);
            $composer.startReplaceGroup(-1844396504);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv = $composer.changedInstance(list) | $composer.changed(state3) | $composer.changed(z) | $composer.changedInstance(chatViewModel) | $composer.changed(state4) | $composer.changed(softwareKeyboardController) | $composer.changed(state2);
            value$iv = $composer.rememberedValue();
            if (!invalid$iv) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$3$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ChatScreenKt$ChatScreen$50$3$2$1$5$3.invoke$lambda$11$lambda$10$lambda$9(list, z, state3, chatViewModel, state4, softwareKeyboardController, focusRequester, state2, (LazyListScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$3$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ChatScreenKt$ChatScreen$50$3$2$1$5$3.invoke$lambda$11$lambda$10$lambda$9(list, z, state3, chatViewModel, state4, softwareKeyboardController, focusRequester, state2, (LazyListScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierM172verticalScrollbarEnRY0Kc$default2, slashListState, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv, $composer, 0, 508);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10$lambda$9(final List $filteredSlashCommands, final boolean $thinkingSupported, final State $thinkingLevelState$delegate, final ChatViewModel $viewModel, final State $inputText$delegate, final SoftwareKeyboardController $keyboardController, final FocusRequester $inputFocusRequester, final State $memoryOnState$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final Function2 key$iv = new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$3$$ExternalSyntheticLambda1
            public final Object invoke(Object obj, Object obj2) {
                return ChatScreenKt$ChatScreen$50$3$2$1$5$3.invoke$lambda$11$lambda$10$lambda$9$lambda$1(((Integer) obj).intValue(), (SlashCommand) obj2);
            }
        };
        $this$LazyColumn.items($filteredSlashCommands.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$3$invoke$lambda$11$lambda$10$lambda$9$$inlined$itemsIndexed$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), $filteredSlashCommands.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$3$invoke$lambda$11$lambda$10$lambda$9$$inlined$itemsIndexed$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                $filteredSlashCommands.get(index);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$3$invoke$lambda$11$lambda$10$lambda$9$$inlined$itemsIndexed$default$3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) throws NoWhenBranchMatchedException {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
                long j;
                long subtitleColor;
                long j2;
                int i;
                Modifier modifier;
                Function0 factory$iv$iv$iv;
                Function0 factory$iv$iv$iv2;
                long j3;
                ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                boolean z = true;
                if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                    }
                    int $changed2 = ($dirty & 14) | ($dirty & 112);
                    final SlashCommand cmd = (SlashCommand) $filteredSlashCommands.get(it);
                    Composer $composer2 = $composer;
                    $composer2.startReplaceGroup(-434242698);
                    ComposerKt.sourceInformation($composer2, "CP(1)*6011@375099L6647:ChatScreen.kt#6dln9g");
                    $composer2.startReplaceGroup(-2092225277);
                    ComposerKt.sourceInformation($composer2, "5998@374081L10,5996@373954L292");
                    if (cmd.isSkill() && it > 0 && !((SlashCommand) $filteredSlashCommands.get(it - 1)).isSkill()) {
                        DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(8), Dp.constructor-impl(2)), Dp.constructor-impl((float) 0.5d), ChatColorsKt.getChatColors($composer2, 0).getToolBorder-0d7_KjU(), $composer2, 54, 0);
                    }
                    $composer2.endReplaceGroup();
                    boolean isThinking = Intrinsics.areEqual(cmd.getId(), "thinking");
                    boolean isThinkingActive = isThinking && ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$121($thinkingLevelState$delegate).isEnabled() && $thinkingSupported;
                    if (isThinkingActive) {
                        $composer2.startReplaceGroup(-2092202954);
                        ComposerKt.sourceInformation($composer2, "6004@374541L10");
                        j = ChatColorsKt.getChatColors($composer2, 0).getSendButton-0d7_KjU();
                    } else {
                        $composer2.startReplaceGroup(-2092202089);
                        ComposerKt.sourceInformation($composer2, "6004@374568L10");
                        j = ChatColorsKt.getChatColors($composer2, 0).getPrimaryText-0d7_KjU();
                    }
                    $composer2.endReplaceGroup();
                    long titleColor = j;
                    if (isThinking && !$thinkingSupported) {
                        $composer2.startReplaceGroup(-433651498);
                        ComposerKt.sourceInformation($composer2, "6006@374719L10");
                        long j4 = ChatColorsKt.getChatColors($composer2, 0).getSecondaryText-0d7_KjU();
                        $composer2.endReplaceGroup();
                        subtitleColor = j4;
                    } else if (isThinkingActive) {
                        $composer2.startReplaceGroup(-433527994);
                        ComposerKt.sourceInformation($composer2, "6008@374843L10");
                        long j5 = Color.copy-wmQWz5c$default(ChatColorsKt.getChatColors($composer2, 0).getSendButton-0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                        $composer2.endReplaceGroup();
                        subtitleColor = j5;
                    } else {
                        $composer2.startReplaceGroup(-2092190727);
                        ComposerKt.sourceInformation($composer2, "6009@374923L10");
                        long j6 = ChatColorsKt.getChatColors($composer2, 0).getSecondaryText-0d7_KjU();
                        $composer2.endReplaceGroup();
                        subtitleColor = j6;
                    }
                    if (isThinkingActive) {
                        $composer2.startReplaceGroup(-2092187722);
                        ComposerKt.sourceInformation($composer2, "6010@375017L10");
                        j2 = ChatColorsKt.getChatColors($composer2, 0).getSendButton-0d7_KjU();
                    } else {
                        $composer2.startReplaceGroup(-2092186857);
                        ComposerKt.sourceInformation($composer2, "6010@375044L10");
                        j2 = ChatColorsKt.getChatColors($composer2, 0).getPrimaryText-0d7_KjU();
                    }
                    $composer2.endReplaceGroup();
                    long iconTint = j2;
                    $composer2.startReplaceGroup(-2092177562);
                    ComposerKt.sourceInformation($composer2, "");
                    Modifier it2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    String str = "CC(remember):ChatScreen.kt#9igjgp";
                    if (isThinking) {
                        str = "CC(remember):ChatScreen.kt#9igjgp";
                        i = 384;
                        $composer2 = $composer2;
                        if ($thinkingSupported) {
                            $composer2.startReplaceGroup(158025997);
                            ComposerKt.sourceInformation($composer2, "6044@377718L285");
                            $composer2.startReplaceGroup(282194184);
                            ComposerKt.sourceInformation($composer2, str);
                            boolean invalid$iv = $composer2.changed($thinkingLevelState$delegate) | $composer2.changedInstance($viewModel);
                            Object it$iv = $composer2.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                final ChatViewModel chatViewModel = $viewModel;
                                final State state = $thinkingLevelState$delegate;
                                Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$3$2$1$1$2$1$2$1
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m252invoke();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m252invoke() {
                                        ThinkingLevel newLevel = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$121(state).isEnabled() ? ThinkingLevel.OFF : ThinkingLevel.MEDIUM;
                                        chatViewModel.setThinkingLevel(newLevel);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer2.endReplaceGroup();
                            modifier = ClickableKt.clickable-oSLSa3U$default(it2, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(282204685);
                            $composer2.endReplaceGroup();
                            modifier = it2;
                        }
                    } else {
                        $composer2.startReplaceGroup(155772793);
                        ComposerKt.sourceInformation($composer2, "6016@375387L2193");
                        $composer2.startReplaceGroup(282121500);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
                        boolean zChangedInstance = $composer2.changedInstance($viewModel);
                        if (((($changed2 & 896) ^ 384) <= 256 || !$composer2.changed(cmd)) && ($changed2 & 384) != 256) {
                            z = false;
                        }
                        boolean invalid$iv2 = z | zChangedInstance | $composer2.changed($inputText$delegate) | $composer2.changed($keyboardController);
                        Object value$iv2 = $composer2.rememberedValue();
                        if (!invalid$iv2 && value$iv2 != Composer.Companion.getEmpty()) {
                            i = 384;
                        } else {
                            final ChatViewModel chatViewModel2 = $viewModel;
                            final FocusRequester focusRequester = $inputFocusRequester;
                            final SoftwareKeyboardController softwareKeyboardController = $keyboardController;
                            final State state2 = $inputText$delegate;
                            i = 384;
                            value$iv2 = new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$3$2$1$1$2$1$1$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m251invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m251invoke() {
                                    chatViewModel2.setInputText(chatViewModel2.executeSlashCommand(cmd, ChatScreenKt.ChatScreen$lambda$59(state2)));
                                    if (cmd.isSkill() || cmd.isMcp()) {
                                        try {
                                            FocusRequester.requestFocus-3ESFkO8$default(focusRequester, 0, 1, (Object) null);
                                        } catch (IllegalStateException e) {
                                        }
                                        SoftwareKeyboardController softwareKeyboardController2 = softwareKeyboardController;
                                        if (softwareKeyboardController2 != null) {
                                            softwareKeyboardController2.show();
                                        }
                                    }
                                }
                            };
                            $composer2.updateRememberedValue(value$iv2);
                        }
                        $composer2.endReplaceGroup();
                        modifier = ClickableKt.clickable-oSLSa3U$default(it2, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) value$iv2, 15, (Object) null);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endReplaceGroup();
                    Modifier modifier$iv = PaddingKt.padding-VpY3zN4(modifier, Dp.constructor-impl(14), Dp.constructor-impl(7));
                    Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                    int $changed$iv = i;
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
                    int $changed$iv$iv = ($changed$iv << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                    Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv3;
                        $composer2.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv3;
                        $composer2.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                    Composer $composer$iv = $composer2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i3 = (($changed$iv >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2411_u24lambda_u2410_u24lambda_u249_u24lambda_u248_u24lambda_u247 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 159033281, "C6056@378585L304,6062@378926L40,6063@379003L1462:ChatScreen.kt#6dln9g");
                    IconKt.Icon-ww6aTOc(cmd.getIcon(), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), iconTint, $composer$iv, 432, 0);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer$iv, 6);
                    Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u2411_u24lambda_u2410_u24lambda_u249_u24lambda_u248_u24lambda_u247, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv);
                    Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv2 = factory$iv$iv$iv4;
                        $composer$iv.createNode(factory$iv$iv$iv2);
                    } else {
                        factory$iv$iv$iv2 = factory$iv$iv$iv4;
                        $composer$iv.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i5 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1056263238, "C6064@379084L467,6078@380050L377:ChatScreen.kt#6dln9g");
                    String lowerCase = cmd.getTitle().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    TextKt.Text--4IGK_g("/" + lowerCase, (Modifier) null, titleColor, TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv, 199680, 3120, 120786);
                    TextKt.Text--4IGK_g(cmd.getSubtitle(), (Modifier) null, subtitleColor, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer$iv, 3072, 3120, 120818);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.startReplaceGroup(282283538);
                    ComposerKt.sourceInformation($composer$iv, "6087@380568L447");
                    if (Intrinsics.areEqual(cmd.getId(), Routes.MEMORY)) {
                        ImageVector checkCircle = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$122($memoryOnState$delegate) ? CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()) : BlockKt.getBlock(Icons.INSTANCE.getDefault());
                        if (ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$122($memoryOnState$delegate)) {
                            $composer$iv.startReplaceGroup(282294293);
                            ComposerKt.sourceInformation($composer$iv, "6090@380844L10");
                            long j7 = ChatColorsKt.getChatColors($composer$iv, 0).getSendButton-0d7_KjU();
                            $composer$iv.endReplaceGroup();
                            j3 = j7;
                        } else {
                            $composer$iv.startReplaceGroup(282295160);
                            ComposerKt.sourceInformation($composer$iv, "6090@380871L10");
                            long j8 = ChatColorsKt.getChatColors($composer$iv, 0).getSecondaryText-0d7_KjU();
                            $composer$iv.endReplaceGroup();
                            j3 = j8;
                        }
                        IconKt.Icon-ww6aTOc(checkCircle, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), j3, $composer$iv, 432, 0);
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(282302425);
                    ComposerKt.sourceInformation($composer$iv, "6100@381585L46,6095@381169L505");
                    if (isThinking && $thinkingSupported) {
                        ThinkingLevel thinkingLevelInvoke$lambda$219$lambda$218$lambda$169$lambda$121 = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$121($thinkingLevelState$delegate);
                        List<ThinkingLevel> availableThinkingLevels = $viewModel.getAvailableThinkingLevels();
                        $composer$iv.startReplaceGroup(282317689);
                        ComposerKt.sourceInformation($composer$iv, str);
                        boolean invalid$iv3 = $composer$iv.changedInstance($viewModel);
                        Object it$iv2 = $composer$iv.rememberedValue();
                        if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                            final ChatViewModel chatViewModel3 = $viewModel;
                            Object value$iv3 = (Function1) new Function1<ThinkingLevel, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$3$2$1$1$2$2$2$1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                                    invoke((ThinkingLevel) p1);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ThinkingLevel level) {
                                    Intrinsics.checkNotNullParameter(level, "level");
                                    chatViewModel3.setThinkingLevel(level);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv3);
                            it$iv2 = value$iv3;
                        }
                        $composer$iv.endReplaceGroup();
                        ChatComposerWidgetsKt.ThinkingLevelPicker(thinkingLevelInvoke$lambda$219$lambda$218$lambda$169$lambda$121, availableThinkingLevels, (Function1) it$iv2, $composer$iv, 0);
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invoke$lambda$11$lambda$10$lambda$9$lambda$1(int i, SlashCommand c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return c.getId();
    }
}
