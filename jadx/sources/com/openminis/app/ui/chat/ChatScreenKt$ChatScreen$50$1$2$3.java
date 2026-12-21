package com.openminis.app.ui.chat;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.window.PopupProperties;
import com.openminis.app.data.repository.MCPRepository;
import com.openminis.app.data.repository.MemoryRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.ui.chat.search.ChatSearchController;
import com.openminis.app.ui.components.MinisMenuKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$1$2$3 implements Function3<RowScope, Composer, Integer, Unit> {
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
    ChatScreenKt$ChatScreen$50$1$2$3(MutableState<Boolean> mutableState, ChatViewModel chatViewModel, State<Boolean> state, Function0<Unit> function0, Function1<? super String, Unit> function1, ChatSearchController chatSearchController, Function0<Unit> function2, Function0<Unit> function3, SkillRepository skillRepository, MCPRepository mCPRepository, MemoryRepository memoryRepository, MutableState<Boolean> mutableState2, State<? extends List<ChatMessage>> state2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5, MutableState<Boolean> mutableState6, MutableState<Boolean> mutableState7, MutableState<Boolean> mutableState8) {
        this.$showChatMenu$delegate = mutableState;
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
        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(RowScope $this$TopAppBar, Composer $composer, int $changed) {
        Function0 factory$iv$iv$iv;
        final MutableState<Boolean> mutableState;
        Intrinsics.checkNotNullParameter($this$TopAppBar, "$this$TopAppBar");
        ComposerKt.sourceInformation($composer, "C3426@202962L21523:ChatScreen.kt#6dln9g");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(750628914, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3426)");
        }
        final MutableState<Boolean> mutableState2 = this.$showChatMenu$delegate;
        ChatViewModel chatViewModel = this.$viewModel;
        State<Boolean> state = this.$isStreaming$delegate;
        Function0<Unit> function0 = this.$onNewChat;
        Function1<String, Unit> function1 = this.$openSharePicker;
        ChatSearchController chatSearchController = this.$chatSearch;
        Function0<Unit> function2 = this.$onOpenTerminal;
        Function0<Unit> function3 = this.$onBrowseChatFiles;
        SkillRepository skillRepository = this.$skillRepository;
        MCPRepository mCPRepository = this.$mcpRepository;
        MemoryRepository memoryRepository = this.$memoryRepository;
        MutableState<Boolean> mutableState3 = this.$showNewChatStopDialog$delegate;
        State<List<ChatMessage>> state2 = this.$messages$delegate;
        MutableState<Boolean> mutableState4 = this.$showClearChatDialog$delegate;
        MutableState<Boolean> mutableState5 = this.$showSkillsSheet$delegate;
        MutableState<Boolean> mutableState6 = this.$showMcpsSheet$delegate;
        MutableState<Boolean> mutableState7 = this.$showTokenUsageSheet$delegate;
        MutableState<Boolean> mutableState8 = this.$showEnhancedCacheDialog$delegate;
        MutableState<Boolean> mutableState9 = this.$showSpeedMenu$delegate;
        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        Modifier modifier$iv = Modifier.Companion;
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
        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
        }
        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
        int i = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScope boxScope = BoxScopeInstance.INSTANCE;
        int i2 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 85532787, "C3427@203013L23,3427@202992L157,3432@203285L24,3433@203337L19422,3430@203174L19585,3751@223106L25,3752@223159L1304,3749@222994L1469:ChatScreen.kt#6dln9g");
        $composer.startReplaceGroup(2080948328);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        Object value$iv = $composer.rememberedValue();
        if (value$iv == Composer.Companion.getEmpty()) {
            value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$50$1$2$3.invoke$lambda$6$lambda$1$lambda$0(mutableState2);
                }
            };
            $composer.updateRememberedValue(value$iv);
        }
        $composer.endReplaceGroup();
        IconButtonKt.IconButton((Function0) value$iv, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ChatScreenKt.INSTANCE.m387getLambda3$app_githubDebug(), $composer, 196614, 30);
        boolean zChatScreen$lambda$121 = ChatScreenKt.ChatScreen$lambda$121(mutableState2);
        $composer.startReplaceGroup(2080957033);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        Object value$iv2 = $composer.rememberedValue();
        if (value$iv2 == Composer.Companion.getEmpty()) {
            value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$$ExternalSyntheticLambda1
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$50$1$2$3.invoke$lambda$6$lambda$3$lambda$2(mutableState2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
        }
        $composer.endReplaceGroup();
        MinisMenuKt.MinisMenu--PrWQFw(zChatScreen$lambda$121, (Function0) value$iv2, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(-1238296194, true, new ChatScreenKt$ChatScreen$50$1$2$3$1$3(chatViewModel, state, function0, function1, chatSearchController, function2, function3, skillRepository, mCPRepository, memoryRepository, mutableState2, mutableState3, state2, mutableState4, mutableState5, mutableState6, mutableState7, mutableState8, mutableState9), $composer, 54), $composer, 48, 3072, 8188);
        boolean zChatScreen$lambda$124 = ChatScreenKt.ChatScreen$lambda$124(mutableState9);
        $composer.startReplaceGroup(2081591306);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.Companion.getEmpty()) {
            mutableState = mutableState9;
            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$3$$ExternalSyntheticLambda2
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$50$1$2$3.invoke$lambda$6$lambda$5$lambda$4(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv3);
            it$iv = value$iv3;
        } else {
            mutableState = mutableState9;
        }
        $composer.endReplaceGroup();
        MinisMenuKt.MinisMenu--PrWQFw(zChatScreen$lambda$124, (Function0) it$iv, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, 0L, 0.0f, 0.0f, (BorderStroke) null, 0.0f, false, ComposableLambdaKt.rememberComposableLambda(-207919243, true, new ChatScreenKt$ChatScreen$50$1$2$3$1$5(chatViewModel, mutableState), $composer, 54), $composer, 48, 3072, 8188);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$1$lambda$0(MutableState $showChatMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState $showChatMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$122($showChatMenu$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState $showSpeedMenu$delegate) {
        ChatScreenKt.ChatScreen$lambda$125($showSpeedMenu$delegate, false);
        return Unit.INSTANCE;
    }
}
