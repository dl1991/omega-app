package com.openminis.app.ui.chat;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ChevronRightKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.BuildConfig;
import com.openminis.app.data.SpeedTier;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.ui.chat.search.ChatSearchController;
import com.openminis.app.ui.components.MinisMenuKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
final class ChatScreenKt$ChatScreen$50$1$2$3$1$3 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ ChatSearchController $chatSearch;
    final /* synthetic */ State<Boolean> $isStreaming$delegate;
    final /* synthetic */ MCPRepository $mcpRepository;
    final /* synthetic */ MemoryRepository $memoryRepository;
    final /* synthetic */ State<List<ChatMessage>> $messages$delegate;
    final /* synthetic */ Function0<Unit> $onBrowseChatFiles;
    final /* synthetic */ Function0<Unit> $onNewChat;
    final /* synthetic */ Function0<Unit> $onOpenTerminal;
    final /* synthetic */ Function1<String, Unit> $openSharePicker;
    final /* synthetic */ MutableState<Boolean> $showChatMenu$delegate;
    final /* synthetic */ MutableState<Boolean> $showClearChatDialog$delegate;
    final /* synthetic */ MutableState<Boolean> $showEnhancedCacheDialog$delegate;
    final /* synthetic */ MutableState<Boolean> $showMcpsSheet$delegate;
    final /* synthetic */ MutableState<Boolean> $showNewChatStopDialog$delegate;
    final /* synthetic */ MutableState<Boolean> $showSkillsSheet$delegate;
    final /* synthetic */ MutableState<Boolean> $showSpeedMenu$delegate;
    final /* synthetic */ MutableState<Boolean> $showTokenUsageSheet$delegate;
    final /* synthetic */ SkillRepository $skillRepository;
    final /* synthetic */ ChatViewModel $viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$1$2$3$1$3(ChatViewModel chatViewModel, State<Boolean> state, Function0<Unit> function0, Function1<? super String, Unit> function1, ChatSearchController chatSearchController, Function0<Unit> function2, Function0<Unit> function3, SkillRepository skillRepository, MCPRepository mCPRepository, MemoryRepository memoryRepository, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, State<? extends List<ChatMessage>> state2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8) {
        this.$viewModel = chatViewModel;
        this.$isStreaming$delegate = state;
        this.$onNewChat = function0;
        this.$openSharePicker = function1;
        this.$chatSearch = chatSearchController;
        this.$onOpenTerminal = function2;
        this.$onBrowseChatFiles = function3;
        this.$skillRepository = skillRepository;
        this.$mcpRepository = mCPRepository;
        this.$memoryRepository = memoryRepository;
        this.$showChatMenu$delegate = mutableState;
        this.$showNewChatStopDialog$delegate = mutableState2;
        this.$messages$delegate = state2;
        this.$showClearChatDialog$delegate = mutableState3;
        this.$showSkillsSheet$delegate = mutableState4;
        this.$showMcpsSheet$delegate = mutableState5;
        this.$showTokenUsageSheet$delegate = mutableState6;
        this.$showEnhancedCacheDialog$delegate = mutableState7;
        this.$showSpeedMenu$delegate = mutableState8;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$0(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    public final void invoke(ColumnScope $this$MinisMenu, Composer $composer, int $changed) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter($this$MinisMenu, "$this$MinisMenu");
        ComposerKt.sourceInformation($composer, "C3440@203873L16,3451@204707L351,3449@204553L696,3468@205678L150,3465@205456L560,3481@206404L150,3478@206184L555,3489@206768L18,3493@207072L155,3491@206875L578,3501@207482L18,3505@207784L145,3503@207625L492,3516@208361L159,3514@208203L505,3527@208997L148,3525@208834L497,3535@209360L18,3575@211602L18,3579@211861L155,3577@211705L494,3593@212743L16,3594@212842L16,3644@216202L16,3645@216298L16,3646@216394L16,3703@220301L16,3706@220504L51,3710@220768L289,3704@220346L742,3723@221570L18,3731@222037L290,3724@221621L1082:ChatScreen.kt#6dln9g");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1238296194, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3440)");
            }
            State menuMemoryEnabled$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getMemoryEnabled(), (CoroutineContext) null, $composer, 0, 1);
            Function2<Composer, Integer, Unit> function2M398getLambda4$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m398getLambda4$app_githubDebug();
            $composer.startReplaceGroup(-602679825);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$isStreaming$delegate) | $composer.changed(this.$onNewChat);
            final Function0<Unit> function0 = this.$onNewChat;
            final MutableState<Boolean> mutableState = this.$showChatMenu$delegate;
            final State<Boolean> state = this.$isStreaming$delegate;
            final MutableState<Boolean> mutableState2 = this.$showNewChatStopDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$2$lambda$1(function0, mutableState, state, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M398getLambda4$app_githubDebug, (Function0) it$iv, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m408getLambda5$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            boolean z = !ChatScreenKt.ChatScreen$lambda$28(this.$messages$delegate).isEmpty();
            Function2<Composer, Integer, Unit> function2M409getLambda6$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m409getLambda6$app_githubDebug();
            $composer.startReplaceGroup(-602648954);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$openSharePicker);
            final Function1<String, Unit> function1 = this.$openSharePicker;
            final MutableState<Boolean> mutableState3 = this.$showChatMenu$delegate;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$4$lambda$3(function1, mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M409getLambda6$app_githubDebug, (Function0) it$iv2, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m410getLambda7$app_githubDebug(), (Function2) null, z, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 468);
            boolean z2 = !ChatScreenKt.ChatScreen$lambda$28(this.$messages$delegate).isEmpty();
            Function2<Composer, Integer, Unit> function2M411getLambda8$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m411getLambda8$app_githubDebug();
            $composer.startReplaceGroup(-602625722);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(this.$chatSearch);
            final ChatSearchController chatSearchController = this.$chatSearch;
            final MutableState<Boolean> mutableState4 = this.$showChatMenu$delegate;
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$6$lambda$5(chatSearchController, mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M411getLambda8$app_githubDebug, (Function0) it$iv3, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m412getLambda9$app_githubDebug(), (Function2) null, z2, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 468);
            MinisMenuKt.MinisMenuDivider((Modifier) null, $composer, 0, 1);
            Function2<Composer, Integer, Unit> function2M366getLambda10$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m366getLambda10$app_githubDebug();
            $composer.startReplaceGroup(-602604341);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState5 = this.$showChatMenu$delegate;
            final MutableState<Boolean> mutableState6 = this.$showClearChatDialog$delegate;
            Object it$iv4 = $composer.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda15
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$8$lambda$7(mutableState5, mutableState6);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M366getLambda10$app_githubDebug, (Function0) it$iv4, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m367getLambda11$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3126, 500);
            MinisMenuKt.MinisMenuDivider((Modifier) null, $composer, 0, 1);
            Function2<Composer, Integer, Unit> function2M368getLambda12$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m368getLambda12$app_githubDebug();
            $composer.startReplaceGroup(-602581567);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(this.$onOpenTerminal);
            final Function0<Unit> function2 = this.$onOpenTerminal;
            final MutableState<Boolean> mutableState7 = this.$showChatMenu$delegate;
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$10$lambda$9(function2, mutableState7);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M368getLambda12$app_githubDebug, (Function0) it$iv5, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m369getLambda13$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M370getLambda14$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m370getLambda14$app_githubDebug();
            $composer.startReplaceGroup(-602563089);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv5 = $composer.changedInstance(this.$viewModel);
            final ChatViewModel chatViewModel = this.$viewModel;
            final MutableState<Boolean> mutableState8 = this.$showChatMenu$delegate;
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$12$lambda$11(chatViewModel, mutableState8);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M370getLambda14$app_githubDebug, (Function0) it$iv6, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m371getLambda15$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            Function2<Composer, Integer, Unit> function2M372getLambda16$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m372getLambda16$app_githubDebug();
            $composer.startReplaceGroup(-602542748);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv6 = $composer.changed(this.$onBrowseChatFiles);
            final Function0<Unit> function3 = this.$onBrowseChatFiles;
            final MutableState<Boolean> mutableState9 = this.$showChatMenu$delegate;
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$14$lambda$13(function3, mutableState9);
                    }
                };
                $composer.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M372getLambda16$app_githubDebug, (Function0) it$iv7, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m373getLambda17$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            MinisMenuKt.MinisMenuDivider((Modifier) null, $composer, 0, 1);
            $composer.startReplaceGroup(-602527263);
            ComposerKt.sourceInformation($composer, "3540@209693L163,3538@209529L532");
            if (this.$skillRepository != null) {
                Function2<Composer, Integer, Unit> function2M374getLambda18$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m374getLambda18$app_githubDebug();
                $composer.startReplaceGroup(-602520461);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState10 = this.$showChatMenu$delegate;
                final MutableState<Boolean> mutableState11 = this.$showSkillsSheet$delegate;
                Object it$iv8 = $composer.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$16$lambda$15(mutableState10, mutableState11);
                        }
                    };
                    $composer.updateRememberedValue(value$iv8);
                    it$iv8 = value$iv8;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2M374getLambda18$app_githubDebug, (Function0) it$iv8, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m375getLambda19$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3126, 500);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-602503398);
            ComposerKt.sourceInformation($composer, "3553@210435L161,3551@210273L527");
            if (this.$mcpRepository != null) {
                Function2<Composer, Integer, Unit> function2M377getLambda20$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m377getLambda20$app_githubDebug();
                $composer.startReplaceGroup(-602496719);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState12 = this.$showChatMenu$delegate;
                final MutableState<Boolean> mutableState13 = this.$showMcpsSheet$delegate;
                Object it$iv9 = $composer.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$18$lambda$17(mutableState12, mutableState13);
                        }
                    };
                    $composer.updateRememberedValue(value$iv9);
                    it$iv9 = value$iv9;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2M377getLambda20$app_githubDebug, (Function0) it$iv9, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m378getLambda21$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3126, 500);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-602480769);
            ComposerKt.sourceInformation($composer, "3566@211167L170,3564@211003L540");
            if (this.$memoryRepository != null && invoke$lambda$0(menuMemoryEnabled$delegate)) {
                Function2<Composer, Integer, Unit> function2M379getLambda22$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m379getLambda22$app_githubDebug();
                $composer.startReplaceGroup(-602473286);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv7 = $composer.changedInstance(this.$viewModel);
                final ChatViewModel chatViewModel2 = this.$viewModel;
                final MutableState<Boolean> mutableState14 = this.$showChatMenu$delegate;
                Object it$iv10 = $composer.rememberedValue();
                if (invalid$iv7 || it$iv10 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$20$lambda$19(chatViewModel2, mutableState14);
                        }
                    };
                    $composer.updateRememberedValue(value$iv10);
                    it$iv10 = value$iv10;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2M379getLambda22$app_githubDebug, (Function0) it$iv10, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m380getLambda23$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3078, 500);
            }
            $composer.endReplaceGroup();
            MinisMenuKt.MinisMenuDivider((Modifier) null, $composer, 0, 1);
            Function2<Composer, Integer, Unit> function2M381getLambda24$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m381getLambda24$app_githubDebug();
            $composer.startReplaceGroup(-602451093);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState15 = this.$showChatMenu$delegate;
            final MutableState<Boolean> mutableState16 = this.$showTokenUsageSheet$delegate;
            Object it$iv11 = $composer.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$22$lambda$21(mutableState15, mutableState16);
                    }
                };
                $composer.updateRememberedValue(value$iv11);
                it$iv11 = value$iv11;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M381getLambda24$app_githubDebug, (Function0) it$iv11, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m382getLambda25$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3126, 500);
            State showEnhancedCache$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getShowEnhancedCacheToggle(), (CoroutineContext) null, $composer, 0, 1);
            final State enhancedCacheOn$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getEnhancedCacheEnabled(), (CoroutineContext) null, $composer, 0, 1);
            $composer.startReplaceGroup(-602416375);
            ComposerKt.sourceInformation($composer, "3598@213112L593,3611@213926L937,3596@212944L1954");
            if (invoke$lambda$23(showEnhancedCache$delegate)) {
                Function2<Composer, Integer, Unit> function2M383getLambda26$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m383getLambda26$app_githubDebug();
                $composer.startReplaceGroup(-602410623);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv8 = $composer.changed(enhancedCacheOn$delegate) | $composer.changedInstance(this.$viewModel);
                final ChatViewModel chatViewModel3 = this.$viewModel;
                final MutableState<Boolean> mutableState17 = this.$showChatMenu$delegate;
                final MutableState<Boolean> mutableState18 = this.$showEnhancedCacheDialog$delegate;
                Object it$iv12 = $composer.rememberedValue();
                if (invalid$iv8 || it$iv12 == Composer.Companion.getEmpty()) {
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda8
                        public final Object invoke() {
                            return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$26$lambda$25(chatViewModel3, enhancedCacheOn$delegate, mutableState17, mutableState18);
                        }
                    };
                    $composer.updateRememberedValue(value$iv12);
                    it$iv12 = value$iv12;
                }
                $composer.endReplaceGroup();
                str = "CC(remember):ChatScreen.kt#9igjgp";
                AndroidMenu_androidKt.DropdownMenuItem(function2M383getLambda26$app_githubDebug, (Function0) it$iv12, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m384getLambda27$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(313609126, true, new AnonymousClass13(enhancedCacheOn$delegate, this.$viewModel, this.$showChatMenu$delegate, this.$showEnhancedCacheDialog$delegate), $composer, 54), false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 27654, 484);
            } else {
                str = "CC(remember):ChatScreen.kt#9igjgp";
            }
            $composer.endReplaceGroup();
            State showFastMode$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getShowFastModeToggle(), (CoroutineContext) null, $composer, 0, 1);
            State showUltrafast$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getShowUltrafastOption(), (CoroutineContext) null, $composer, 0, 1);
            final State shownSpeedTier$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getDisplayedSpeedTier(), (CoroutineContext) null, $composer, 0, 1);
            boolean fastModeOn = invoke$lambda$29(shownSpeedTier$delegate) != SpeedTier.STANDARD;
            if (invoke$lambda$27(showFastMode$delegate) && invoke$lambda$28(showUltrafast$delegate)) {
                $composer.startReplaceGroup(-1491373371);
                ComposerKt.sourceInformation($composer, "3654@217021L161,3664@217668L971,3649@216613L2061");
                Function2<Composer, Integer, Unit> function2M385getLambda28$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m385getLambda28$app_githubDebug();
                $composer.startReplaceGroup(-602285967);
                String str3 = str;
                ComposerKt.sourceInformation($composer, str3);
                final MutableState<Boolean> mutableState19 = this.$showChatMenu$delegate;
                final MutableState<Boolean> mutableState20 = this.$showSpeedMenu$delegate;
                Object it$iv13 = $composer.rememberedValue();
                if (it$iv13 == Composer.Companion.getEmpty()) {
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda9
                        public final Object invoke() {
                            return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$31$lambda$30(mutableState19, mutableState20);
                        }
                    };
                    $composer.updateRememberedValue(value$iv13);
                    it$iv13 = value$iv13;
                }
                $composer.endReplaceGroup();
                str2 = str3;
                AndroidMenu_androidKt.DropdownMenuItem(function2M385getLambda28$app_githubDebug, (Function0) it$iv13, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m386getLambda29$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(301501607, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3.15
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void invoke(Composer $composer2, int $changed2) throws NoWhenBranchMatchedException {
                        Function0 factory$iv$iv$iv;
                        ComposerKt.sourceInformation($composer2, "C3665@217710L891:ChatScreen.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(301501607, $changed2, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3665)");
                            }
                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                            State<SpeedTier> state2 = shownSpeedTier$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Modifier modifier$iv = Modifier.Companion;
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScope rowScope = RowScopeInstance.INSTANCE;
                            int i2 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -979359482, "C3667@217862L30,3668@217964L10,3669@218057L11,3666@217808L324,3674@218403L11,3671@218177L382:ChatScreen.kt#6dln9g");
                            TextKt.Text--4IGK_g(ChatScreenKt.speedTierLabel(ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$29(state2), $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65530);
                            IconKt.Icon-ww6aTOc(ChevronRightKt.getChevronRight(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), $composer2, 432, 0);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 27702, 484);
                $composer.endReplaceGroup();
            } else {
                final boolean fastModeOn2 = fastModeOn;
                str2 = str;
                if (invoke$lambda$27(showFastMode$delegate)) {
                    $composer.startReplaceGroup(-1489275756);
                    ComposerKt.sourceInformation($composer, "3683@218925L45,3689@219382L303,3681@218762L958");
                    Function2<Composer, Integer, Unit> function2M388getLambda30$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m388getLambda30$app_githubDebug();
                    $composer.startReplaceGroup(-602225155);
                    ComposerKt.sourceInformation($composer, str2);
                    boolean invalid$iv9 = $composer.changedInstance(this.$viewModel) | $composer.changed(fastModeOn2);
                    final ChatViewModel chatViewModel4 = this.$viewModel;
                    Object it$iv14 = $composer.rememberedValue();
                    if (invalid$iv9 || it$iv14 == Composer.Companion.getEmpty()) {
                        Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda10
                            public final Object invoke() {
                                return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$33$lambda$32(chatViewModel4, fastModeOn2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv14);
                        it$iv14 = value$iv14;
                    }
                    $composer.endReplaceGroup();
                    AndroidMenu_androidKt.DropdownMenuItem(function2M388getLambda30$app_githubDebug, (Function0) it$iv14, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m389getLambda31$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1561494608, true, new AnonymousClass17(fastModeOn2, this.$viewModel), $composer, 54), false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 27654, 484);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1488293614);
                    $composer.endReplaceGroup();
                }
            }
            final State autoCompactOn$delegate = SnapshotStateKt.collectAsState(this.$viewModel.getAutoCompactEnabled(), (CoroutineContext) null, $composer, 0, 1);
            Function2<Composer, Integer, Unit> function2M390getLambda32$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m390getLambda32$app_githubDebug();
            $composer.startReplaceGroup(-602174621);
            ComposerKt.sourceInformation($composer, str2);
            boolean invalid$iv10 = $composer.changedInstance(this.$viewModel) | $composer.changed(autoCompactOn$delegate);
            final ChatViewModel chatViewModel5 = this.$viewModel;
            Object it$iv15 = $composer.rememberedValue();
            if (invalid$iv10 || it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$36$lambda$35(chatViewModel5, autoCompactOn$delegate);
                    }
                };
                $composer.updateRememberedValue(value$iv15);
                it$iv15 = value$iv15;
            }
            $composer.endReplaceGroup();
            AndroidMenu_androidKt.DropdownMenuItem(function2M390getLambda32$app_githubDebug, (Function0) it$iv15, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m391getLambda33$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(918425296, true, new AnonymousClass19(this.$viewModel, autoCompactOn$delegate), $composer, 54), false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 27654, 484);
            if (BuildConfig.DEBUG) {
                MinisMenuKt.MinisMenuDivider((Modifier) null, $composer, 0, 1);
                Function2<Composer, Integer, Unit> function2M392getLambda34$app_githubDebug = ComposableSingletons$ChatScreenKt.INSTANCE.m392getLambda34$app_githubDebug();
                $composer.startReplaceGroup(-602125326);
                ComposerKt.sourceInformation($composer, str2);
                final MutableState<Boolean> mutableState21 = this.$showChatMenu$delegate;
                Object it$iv16 = $composer.rememberedValue();
                if (it$iv16 == Composer.Companion.getEmpty()) {
                    Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$38$lambda$37(mutableState21);
                        }
                    };
                    $composer.updateRememberedValue(value$iv16);
                    it$iv16 = value$iv16;
                }
                $composer.endReplaceGroup();
                AndroidMenu_androidKt.DropdownMenuItem(function2M392getLambda34$app_githubDebug, (Function0) it$iv16, (Modifier) null, ComposableSingletons$ChatScreenKt.INSTANCE.m393getLambda35$app_githubDebug(), (Function2) null, false, (MenuItemColors) null, (PaddingValues) null, (MutableInteractionSource) null, $composer, 3126, 500);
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
    public static final Unit invoke$lambda$2$lambda$1(Function0 $onNewChat, MutableState $showChatMenu$delegate, State $isStreaming$delegate, MutableState $showNewChatStopDialog$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        if (ChatScreenKt.ChatScreen$lambda$33($isStreaming$delegate)) {
            ChatScreenKt.ChatScreen$lambda$149($showNewChatStopDialog$delegate, true);
        } else {
            $onNewChat.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3(Function1 $openSharePicker, MutableState $showChatMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        $openSharePicker.invoke((Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5(ChatSearchController $chatSearch, MutableState $showChatMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        ChatSearchController.activate$default($chatSearch, (String) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8$lambda$7(MutableState $showChatMenu$delegate, MutableState $showClearChatDialog$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        ChatScreenKt.ChatScreen$lambda$140($showClearChatDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9(Function0 $onOpenTerminal, MutableState $showChatMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        $onOpenTerminal.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11(ChatViewModel $viewModel, MutableState $showChatMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        ChatViewModelUiStateExtKt.toggleBrowserSheet($viewModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$14$lambda$13(Function0 $onBrowseChatFiles, MutableState $showChatMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        $onBrowseChatFiles.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$16$lambda$15(MutableState $showChatMenu$delegate, MutableState $showSkillsSheet$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        ChatScreenKt.ChatScreen$lambda$128($showSkillsSheet$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$18$lambda$17(MutableState $showChatMenu$delegate, MutableState $showMcpsSheet$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        ChatScreenKt.ChatScreen$lambda$131($showMcpsSheet$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$20$lambda$19(ChatViewModel $viewModel, MutableState $showChatMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        ChatViewModelUiStateExtKt.toggleMemorySheet($viewModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$22$lambda$21(MutableState $showChatMenu$delegate, MutableState $showTokenUsageSheet$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        ChatScreenKt.ChatScreen$lambda$134($showTokenUsageSheet$delegate, true);
        return Unit.INSTANCE;
    }

    private static final boolean invoke$lambda$23(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$24(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$26$lambda$25(ChatViewModel $viewModel, State $enhancedCacheOn$delegate, MutableState $showChatMenu$delegate, MutableState $showEnhancedCacheDialog$delegate) {
        if (invoke$lambda$24($enhancedCacheOn$delegate)) {
            $viewModel.setEnhancedCacheEnabled(false);
        } else if (!$viewModel.isEnhancedCacheConfirmed()) {
            ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
            ChatScreenKt.ChatScreen$lambda$157($showEnhancedCacheDialog$delegate, true);
        } else {
            $viewModel.setEnhancedCacheEnabled(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$13, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass13 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ State<Boolean> $enhancedCacheOn$delegate;
        final /* synthetic */ MutableState<Boolean> $showChatMenu$delegate;
        final /* synthetic */ MutableState<Boolean> $showEnhancedCacheDialog$delegate;
        final /* synthetic */ ChatViewModel $viewModel;

        AnonymousClass13(State<Boolean> state, ChatViewModel chatViewModel, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
            this.$enhancedCacheOn$delegate = state;
            this.$viewModel = chatViewModel;
            this.$showChatMenu$delegate = mutableState;
            this.$showEnhancedCacheDialog$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3614@214117L665,3612@213968L857:ChatScreen.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(313609126, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3612)");
                }
                boolean zInvoke$lambda$24 = ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$24(this.$enhancedCacheOn$delegate);
                $composer.startReplaceGroup(-1849497240);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$enhancedCacheOn$delegate) | $composer.changedInstance(this.$viewModel);
                final ChatViewModel chatViewModel = this.$viewModel;
                final State<Boolean> state = this.$enhancedCacheOn$delegate;
                final MutableState<Boolean> mutableState = this.$showChatMenu$delegate;
                final MutableState<Boolean> mutableState2 = this.$showEnhancedCacheDialog$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$13$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ChatScreenKt$ChatScreen$50$1$2$3$1$3.AnonymousClass13.invoke$lambda$1$lambda$0(chatViewModel, state, mutableState, mutableState2, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.SettingsSwitch(zInvoke$lambda$24, (Function1) it$iv, (Modifier) null, false, (SwitchColors) null, $composer, 0, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ChatViewModel $viewModel, State $enhancedCacheOn$delegate, MutableState $showChatMenu$delegate, MutableState $showEnhancedCacheDialog$delegate, boolean it) {
            if (ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$24($enhancedCacheOn$delegate)) {
                $viewModel.setEnhancedCacheEnabled(false);
            } else if (!$viewModel.isEnhancedCacheConfirmed()) {
                ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
                ChatScreenKt.ChatScreen$lambda$157($showEnhancedCacheDialog$delegate, true);
            } else {
                $viewModel.setEnhancedCacheEnabled(true);
            }
            return Unit.INSTANCE;
        }
    }

    private static final boolean invoke$lambda$27(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final boolean invoke$lambda$28(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpeedTier invoke$lambda$29(State<? extends SpeedTier> state) {
        Object thisObj$iv = state.getValue();
        return (SpeedTier) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$31$lambda$30(MutableState $showChatMenu$delegate, MutableState $showSpeedMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        ChatScreenKt.ChatScreen$lambda$125($showSpeedMenu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$33$lambda$32(ChatViewModel $viewModel, boolean $fastModeOn) {
        $viewModel.setFastModeEnabled(!$fastModeOn);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$17, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass17 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ boolean $fastModeOn;
        final /* synthetic */ ChatViewModel $viewModel;

        AnonymousClass17(boolean z, ChatViewModel chatViewModel) {
            this.$fastModeOn = z;
            this.$viewModel = chatViewModel;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3692@219568L36,3690@219424L223:ChatScreen.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1561494608, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3690)");
                }
                boolean z = this.$fastModeOn;
                $composer.startReplaceGroup(-1849323437);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$viewModel);
                final ChatViewModel chatViewModel = this.$viewModel;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$17$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ChatScreenKt$ChatScreen$50$1$2$3$1$3.AnonymousClass17.invoke$lambda$1$lambda$0(chatViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.SettingsSwitch(z, (Function1) it$iv, (Modifier) null, false, (SwitchColors) null, $composer, 0, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ChatViewModel $viewModel, boolean it) {
            $viewModel.setFastModeEnabled(it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$34(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$36$lambda$35(ChatViewModel $viewModel, State $autoCompactOn$delegate) {
        $viewModel.setAutoCompactEnabled(!invoke$lambda$34($autoCompactOn$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$19, reason: invalid class name */
    /* JADX INFO: compiled from: ChatScreen.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass19 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ State<Boolean> $autoCompactOn$delegate;
        final /* synthetic */ ChatViewModel $viewModel;

        AnonymousClass19(ChatViewModel chatViewModel, State<Boolean> state) {
            this.$viewModel = chatViewModel;
            this.$autoCompactOn$delegate = state;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C3713@220945L39,3711@220806L217:ChatScreen.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(918425296, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3711)");
                }
                boolean zInvoke$lambda$34 = ChatScreenKt$ChatScreen$50$1$2$3$1$3.invoke$lambda$34(this.$autoCompactOn$delegate);
                $composer.startReplaceGroup(-1849279370);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$viewModel);
                final ChatViewModel chatViewModel = this.$viewModel;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$1$3$19$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return ChatScreenKt$ChatScreen$50$1$2$3$1$3.AnonymousClass19.invoke$lambda$1$lambda$0(chatViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.SettingsSwitch(zInvoke$lambda$34, (Function1) it$iv, (Modifier) null, false, (SwitchColors) null, $composer, 0, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ChatViewModel $viewModel, boolean it) {
            $viewModel.setAutoCompactEnabled(it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$38$lambda$37(MutableState $showChatMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        throw new RuntimeException("Debug crash triggered by user (T287)");
    }
}
