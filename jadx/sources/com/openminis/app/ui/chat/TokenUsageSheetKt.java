package com.openminis.app.ui.chat;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import com.openminis.app.i18n.LocaleAwareCaseKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: TokenUsageSheet.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a(\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u000bH\u0003¢\u0006\u0002\u0010\f\u001a\u001d\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u0010\u001a\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002\u001a\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0014H\u0002¨\u0006\u0015²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002"}, d2 = {"TokenUsageSheet", "", "viewModel", "Lcom/openminis/app/ui/chat/ChatViewModel;", "onDismiss", "Lkotlin/Function0;", "(Lcom/openminis/app/ui/chat/ChatViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "StatSection", "title", "", "content", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "StatRow", "label", "value", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "formatTokens", "n", "", "", "app_githubDebug", "stats", "Lcom/openminis/app/ui/chat/ChatViewModel$SessionTokenStats;"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class TokenUsageSheetKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatRow$lambda$11(String str, String str2, int i, Composer composer, int i2) {
        StatRow(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatSection$lambda$9(String str, Function2 function2, int i, Composer composer, int i2) {
        StatSection(str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TokenUsageSheet$lambda$7(ChatViewModel chatViewModel, Function0 function0, int i, Composer composer, int i2) {
        TokenUsageSheet(chatViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TokenUsageSheet(final ChatViewModel viewModel, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(370119938);
        ComposerKt.sourceInformation($composer2, "C(TokenUsageSheet)P(1)52@2168L67,53@2260L48,54@2329L50,55@2399L37,57@2463L57,57@2442L78,62@2561L48,69@2977L3616,61@2526L4067:TokenUsageSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(370119938, $dirty2, -1, "com.openminis.app.ui.chat.TokenUsageSheet (TokenUsageSheet.kt:51)");
            }
            $composer2.startReplaceGroup(81236232);
            ComposerKt.sourceInformation($composer2, "CC(remember):TokenUsageSheet.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState stats$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(81239157);
            ComposerKt.sourceInformation($composer2, "CC(remember):TokenUsageSheet.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = viewModel.getCurrentModelContextWindow();
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final Integer contextWindow = (Integer) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(81241367);
            ComposerKt.sourceInformation($composer2, "CC(remember):TokenUsageSheet.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = viewModel.getCurrentModelMaxOutputTokens();
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final Integer maxOutput = (Integer) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(81243594);
            ComposerKt.sourceInformation($composer2, "CC(remember):TokenUsageSheet.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = viewModel.thinkingInfo();
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final ChatViewModel.ThinkingInfo thinking = (ChatViewModel.ThinkingInfo) it$iv4;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(81245662);
            ComposerKt.sourceInformation($composer2, "CC(remember):TokenUsageSheet.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(viewModel);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = (Function2) new TokenUsageSheetKt$TokenUsageSheet$1$1(viewModel, stats$delegate, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv5, $composer2, 6);
            StandardChatSheetKt.StandardChatSheet(StringResources_androidKt.stringResource(R.string.token_usage_sheet_title, $composer2, 0), function0, null, 0.5f, null, ComposableLambdaKt.rememberComposableLambda(-543804696, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.TokenUsageSheetKt.TokenUsageSheet.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    int i;
                    int i2;
                    ComposerKt.sourceInformation($composer3, "C73@3090L21,70@2987L3600:TokenUsageSheet.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-543804696, $changed2, -1, "com.openminis.app.ui.chat.TokenUsageSheet.<anonymous> (TokenUsageSheet.kt:70)");
                        }
                        Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(PaddingKt.padding-VpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(20), 0.0f, 2, (Object) null), 0.0f, Dp.constructor-impl(12), 0.0f, Dp.constructor-impl(24), 5, (Object) null);
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20));
                        final ChatViewModel.ThinkingInfo t = thinking;
                        MutableState<ChatViewModel.SessionTokenStats> mutableState = stats$delegate;
                        final Integer num = contextWindow;
                        final Integer num2 = maxOutput;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv2;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                        int i3 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i4 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -951039885, "C79@3339L34,80@3400L35,81@3462L35,82@3523L34,83@3590L52,83@3644L349,83@3570L423,97@4531L51,97@4584L317,97@4511L390,103@4935L50,103@4987L780,103@4915L852,121@6026L50,121@6078L287,121@6006L359,129@6399L55,129@6456L121,129@6379L198:TokenUsageSheet.kt#6dln9g");
                        final ChatViewModel.SessionTokenStats s = TokenUsageSheetKt.TokenUsageSheet$lambda$1(mutableState);
                        final String onText = StringResources_androidKt.stringResource(R.string.common_on, $composer3, 0);
                        final String offText = StringResources_androidKt.stringResource(R.string.common_off, $composer3, 0);
                        final String yesText = StringResources_androidKt.stringResource(R.string.common_yes, $composer3, 0);
                        final String noText = StringResources_androidKt.stringResource(R.string.common_no, $composer3, 0);
                        TokenUsageSheetKt.StatSection(StringResources_androidKt.stringResource(R.string.token_usage_section_context, $composer3, 0), ComposableLambdaKt.rememberComposableLambda(-1314597245, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.TokenUsageSheetKt$TokenUsageSheet$2$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C84@3670L49,84@3662L89,*86@3911L47,86@3903L74:TokenUsageSheet.kt#6dln9g");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1314597245, $changed3, -1, "com.openminis.app.ui.chat.TokenUsageSheet.<anonymous>.<anonymous>.<anonymous> (TokenUsageSheet.kt:84)");
                                    }
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.token_usage_context_used, $composer4, 0);
                                    ChatViewModel.SessionTokenStats sessionTokenStats = s;
                                    TokenUsageSheetKt.StatRow(strStringResource, TokenUsageSheetKt.formatTokens(sessionTokenStats != null ? sessionTokenStats.getContext() : 0), $composer4, 0);
                                    Integer num3 = num;
                                    $composer4.startReplaceGroup(-39776520);
                                    ComposerKt.sourceInformation($composer4, "*85@3797L51,85@3789L78");
                                    if (num3 != null) {
                                        int it = num3.intValue();
                                        TokenUsageSheetKt.StatRow(StringResources_androidKt.stringResource(R.string.token_usage_context_window, $composer4, 0), TokenUsageSheetKt.formatTokens(it), $composer4, 0);
                                        Unit unit2 = Unit.INSTANCE;
                                    }
                                    $composer4.endReplaceGroup();
                                    Integer num4 = num2;
                                    if (num4 != null) {
                                        int it2 = num4.intValue();
                                        TokenUsageSheetKt.StatRow(StringResources_androidKt.stringResource(R.string.token_usage_max_output, $composer4, 0), TokenUsageSheetKt.formatTokens(it2), $composer4, 0);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 48);
                        $composer3.startReplaceGroup(-2108868541);
                        ComposerKt.sourceInformation($composer3, "*90@4064L53,90@4119L364,90@4044L439");
                        if (t == null) {
                            i = 54;
                            i2 = 48;
                        } else {
                            i = 54;
                            i2 = 48;
                            TokenUsageSheetKt.StatSection(StringResources_androidKt.stringResource(R.string.token_usage_section_thinking, $composer3, 0), ComposableLambdaKt.rememberComposableLambda(2059239368, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.TokenUsageSheetKt$TokenUsageSheet$2$1$2$1
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed3) {
                                    ComposerKt.sourceInformation($composer4, "C91@4149L51,91@4141L96,93@4371L55,93@4363L102:TokenUsageSheet.kt#6dln9g");
                                    if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(2059239368, $changed3, -1, "com.openminis.app.ui.chat.TokenUsageSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TokenUsageSheet.kt:91)");
                                        }
                                        TokenUsageSheetKt.StatRow(StringResources_androidKt.stringResource(R.string.token_usage_thinking_label, $composer4, 0), t.getEnabled() ? onText : offText, $composer4, 0);
                                        $composer4.startReplaceGroup(-861013675);
                                        ComposerKt.sourceInformation($composer4, "92@4281L51,92@4273L69");
                                        if (t.getEnabled()) {
                                            TokenUsageSheetKt.StatRow(StringResources_androidKt.stringResource(R.string.token_usage_thinking_level, $composer4, 0), t.getLevel(), $composer4, 0);
                                        }
                                        $composer4.endReplaceGroup();
                                        TokenUsageSheetKt.StatRow(StringResources_androidKt.stringResource(R.string.token_usage_thinking_supported, $composer4, 0), t.getSupported() ? yesText : noText, $composer4, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer3, 54), $composer3, 48);
                        }
                        $composer3.endReplaceGroup();
                        TokenUsageSheetKt.StatSection(StringResources_androidKt.stringResource(R.string.token_usage_section_tokens, $composer3, 0), ComposableLambdaKt.rememberComposableLambda(2125929594, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.TokenUsageSheetKt$TokenUsageSheet$2$1$3
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C99@4707L53,99@4699L88,100@4812L43,100@4804L83:TokenUsageSheet.kt#6dln9g");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(2125929594, $changed3, -1, "com.openminis.app.ui.chat.TokenUsageSheet.<anonymous>.<anonymous>.<anonymous> (TokenUsageSheet.kt:98)");
                                    }
                                    ChatViewModel.SessionTokenStats sessionTokenStats = s;
                                    long input = sessionTokenStats != null ? sessionTokenStats.getInput() : 0L;
                                    ChatViewModel.SessionTokenStats sessionTokenStats2 = s;
                                    long cacheRead = input + (sessionTokenStats2 != null ? sessionTokenStats2.getCacheRead() : 0L);
                                    ChatViewModel.SessionTokenStats sessionTokenStats3 = s;
                                    long inputTotal = cacheRead + (sessionTokenStats3 != null ? sessionTokenStats3.getCacheWrite() : 0L);
                                    TokenUsageSheetKt.StatRow(StringResources_androidKt.stringResource(R.string.token_usage_input_with_cache, $composer4, 0), TokenUsageSheetKt.formatTokens(inputTotal), $composer4, 0);
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.token_usage_output, $composer4, 0);
                                    ChatViewModel.SessionTokenStats sessionTokenStats4 = s;
                                    TokenUsageSheetKt.StatRow(strStringResource, TokenUsageSheetKt.formatTokens(sessionTokenStats4 != null ? sessionTokenStats4.getOutput() : 0L), $composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, i), $composer3, i2);
                        TokenUsageSheetKt.StatSection(StringResources_androidKt.stringResource(R.string.token_usage_section_cache, $composer3, 0), ComposableLambdaKt.rememberComposableLambda(1765469883, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.TokenUsageSheetKt$TokenUsageSheet$2$1$4
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C104@5013L47,104@5005L90,105@5120L48,105@5112L92,*112@5587L51,111@5554L181:TokenUsageSheet.kt#6dln9g");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1765469883, $changed3, -1, "com.openminis.app.ui.chat.TokenUsageSheet.<anonymous>.<anonymous>.<anonymous> (TokenUsageSheet.kt:104)");
                                    }
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.token_usage_cache_read, $composer4, 0);
                                    ChatViewModel.SessionTokenStats sessionTokenStats = s;
                                    TokenUsageSheetKt.StatRow(strStringResource, TokenUsageSheetKt.formatTokens(sessionTokenStats != null ? sessionTokenStats.getCacheRead() : 0L), $composer4, 0);
                                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.token_usage_cache_write, $composer4, 0);
                                    ChatViewModel.SessionTokenStats sessionTokenStats2 = s;
                                    TokenUsageSheetKt.StatRow(strStringResource2, TokenUsageSheetKt.formatTokens(sessionTokenStats2 != null ? sessionTokenStats2.getCacheWrite() : 0L), $composer4, 0);
                                    ChatViewModel.SessionTokenStats sessionTokenStats3 = s;
                                    Double cacheHitRate = sessionTokenStats3 != null ? sessionTokenStats3.getCacheHitRate() : null;
                                    if (cacheHitRate != null) {
                                        double it = cacheHitRate.doubleValue();
                                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.token_usage_cache_hit_rate, $composer4, 0);
                                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                        String str = String.format(Locale.US, "%.1f%%", Arrays.copyOf(new Object[]{Double.valueOf(it)}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                        TokenUsageSheetKt.StatRow(strStringResource3, str, $composer4, 0);
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, i), $composer3, i2);
                        TokenUsageSheetKt.StatSection(StringResources_androidKt.stringResource(R.string.token_usage_section_speed, $composer3, 0), ComposableLambdaKt.rememberComposableLambda(1405010172, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.TokenUsageSheetKt$TokenUsageSheet$2$1$5
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                String str;
                                ComposerKt.sourceInformation($composer4, "C124@6178L49,123@6149L202:TokenUsageSheet.kt#6dln9g");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1405010172, $changed3, -1, "com.openminis.app.ui.chat.TokenUsageSheet.<anonymous>.<anonymous>.<anonymous> (TokenUsageSheet.kt:122)");
                                    }
                                    ChatViewModel.SessionTokenStats sessionTokenStats = s;
                                    Double speed = sessionTokenStats != null ? sessionTokenStats.getOutputTokensPerSecond() : null;
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.token_usage_output_speed, $composer4, 0);
                                    if (speed != null) {
                                        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                                        str = String.format(Locale.US, "%.1f tok/s", Arrays.copyOf(new Object[]{speed}, 1));
                                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                    } else {
                                        str = "—";
                                    }
                                    TokenUsageSheetKt.StatRow(strStringResource, str, $composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, i), $composer3, i2);
                        TokenUsageSheetKt.StatSection(StringResources_androidKt.stringResource(R.string.token_usage_section_agent_loop, $composer3, 0), ComposableLambdaKt.rememberComposableLambda(1044550461, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.TokenUsageSheetKt$TokenUsageSheet$2$1$6
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed3) {
                                ComposerKt.sourceInformation($composer4, "C130@6482L48,130@6474L89:TokenUsageSheet.kt#6dln9g");
                                if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1044550461, $changed3, -1, "com.openminis.app.ui.chat.TokenUsageSheet.<anonymous>.<anonymous>.<anonymous> (TokenUsageSheet.kt:130)");
                                    }
                                    String strStringResource = StringResources_androidKt.stringResource(R.string.token_usage_total_loops, $composer4, 0);
                                    ChatViewModel.SessionTokenStats sessionTokenStats = s;
                                    TokenUsageSheetKt.StatRow(strStringResource, String.valueOf(sessionTokenStats != null ? sessionTokenStats.getLoopCount() : 0), $composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, i), $composer3, i2);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, ($dirty2 & 112) | 199680, 20);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.TokenUsageSheetKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return TokenUsageSheetKt.TokenUsageSheet$lambda$7(viewModel, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatViewModel.SessionTokenStats TokenUsageSheet$lambda$1(MutableState<ChatViewModel.SessionTokenStats> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ChatViewModel.SessionTokenStats) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StatSection(final String title, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(1424623110);
        ComposerKt.sourceInformation($composer2, "C(StatSection)P(1)138@6687L348:TokenUsageSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1424623110, $dirty, -1, "com.openminis.app.ui.chat.StatSection (TokenUsageSheet.kt:137)");
            }
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Column = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv2;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv2;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 525713458, "C140@6785L21,143@6916L11,139@6754L257,146@7020L9:TokenUsageSheet.kt#6dln9g");
            TextKt.Text--4IGK_g(LocaleAwareCaseKt.uppercaseForDisplay(title, $composer2, $dirty & 14), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(6), 7, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 199728, 0, 131024);
            function2.invoke($composer2, Integer.valueOf(($dirty >> 3) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.TokenUsageSheetKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return TokenUsageSheetKt.StatSection$lambda$9(title, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StatRow(final String label, final String value, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-957202241);
        ComposerKt.sourceInformation($composer3, "C(StatRow)152@7107L593,174@7782L11,172@7705L129:TokenUsageSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(value) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-957202241, $dirty2, -1, "com.openminis.app.ui.chat.StatRow (TokenUsageSheet.kt:151)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((390 >> 6) & 112) | 6;
            RowScope $this$StatRow_u24lambda_u2410 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1460269809, "C161@7375L11,158@7279L128,163@7416L40,164@7465L38,169@7655L11,165@7512L182:TokenUsageSheet.kt#6dln9g");
            TextKt.Text--4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 3072, 0, 131058);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            SpacerKt.Spacer(RowScope.weight$default($this$StatRow_u24lambda_u2410, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
            TextKt.Text--4IGK_g(value, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, FontFamily.Companion.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 3072, 0, 130994);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, Dp.constructor-impl((float) 0.5d), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer2, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.TokenUsageSheetKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return TokenUsageSheetKt.StatRow$lambda$11(label, value, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatTokens(long n) {
        if (n >= 1000000) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.1fM", Arrays.copyOf(new Object[]{Double.valueOf(n / 1000000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (n < 1000) {
            return String.valueOf(n);
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%.1fK", Arrays.copyOf(new Object[]{Double.valueOf(n / 1000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatTokens(int n) {
        return formatTokens(n);
    }
}
