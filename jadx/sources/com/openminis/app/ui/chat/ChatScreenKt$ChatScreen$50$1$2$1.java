package com.openminis.app.ui.chat;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.KeyboardArrowDownKt;
import androidx.compose.material.icons.filled.LayersKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.RippleKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.data.SpeedTier;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.quota.QuotaPickerHintsKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.theme.ThemeKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$1$2$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ State<List<ModelGroup>> $availableGroups$delegate;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ MutableState<ChatSessionEntity> $editingSession$delegate;
    final /* synthetic */ State<String> $modelName$delegate;
    final /* synthetic */ MutableInteractionSource $modelPickerInteraction;
    final /* synthetic */ State<String> $providerName$delegate;
    final /* synthetic */ ProviderRepository $providerRepository;
    final /* synthetic */ State<String> $selectedGroupId$delegate;
    final /* synthetic */ State<String> $selectedGroupName$delegate;
    final /* synthetic */ State<String> $sessionTitle$delegate;
    final /* synthetic */ MutableState<Boolean> $showChatTitlePill$delegate;
    final /* synthetic */ MutableState<Boolean> $showModelPicker$delegate;
    final /* synthetic */ MutableState<Boolean> $showThinkingLevelSheet$delegate;
    final /* synthetic */ ChatViewModel $viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$1$2$1(ChatViewModel chatViewModel, CoroutineScope coroutineScope, MutableInteractionSource mutableInteractionSource, MutableState<Boolean> mutableState, State<String> state, MutableState<ChatSessionEntity> mutableState2, MutableState<Boolean> mutableState3, ProviderRepository providerRepository, State<String> state2, State<String> state3, State<String> state4, State<? extends List<ModelGroup>> state5, State<String> state6, MutableState<Boolean> mutableState4) {
        this.$viewModel = chatViewModel;
        this.$coroutineScope = coroutineScope;
        this.$modelPickerInteraction = mutableInteractionSource;
        this.$showChatTitlePill$delegate = mutableState;
        this.$sessionTitle$delegate = state;
        this.$editingSession$delegate = mutableState2;
        this.$showModelPicker$delegate = mutableState3;
        this.$providerRepository = providerRepository;
        this.$modelName$delegate = state2;
        this.$selectedGroupName$delegate = state3;
        this.$selectedGroupId$delegate = state4;
        this.$availableGroups$delegate = state5;
        this.$providerName$delegate = state6;
        this.$showThinkingLevelSheet$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0762  */
    /* JADX WARN: Code duplicated, block: B:108:0x076e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0774  */
    /* JADX WARN: Code duplicated, block: B:120:0x081a  */
    /* JADX WARN: Code duplicated, block: B:121:0x081c  */
    /* JADX WARN: Code duplicated, block: B:124:0x084f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0851  */
    /* JADX WARN: Code duplicated, block: B:127:0x0854  */
    /* JADX WARN: Code duplicated, block: B:129:0x0866  */
    /* JADX WARN: Code duplicated, block: B:130:0x086e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0884  */
    /* JADX WARN: Code duplicated, block: B:136:0x089b A[LOOP:0: B:131:0x087e->B:136:0x089b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:140:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:141:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:143:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:145:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:148:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:149:0x08cc  */
    /* JADX WARN: Code duplicated, block: B:151:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:152:0x08de  */
    /* JADX WARN: Code duplicated, block: B:155:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:157:0x0917  */
    /* JADX WARN: Code duplicated, block: B:158:0x0919  */
    /* JADX WARN: Code duplicated, block: B:162:0x0921  */
    /* JADX WARN: Code duplicated, block: B:163:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:165:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:166:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:168:0x09f3  */
    /* JADX WARN: Code duplicated, block: B:170:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:172:0x0ac1  */
    /* JADX WARN: Code duplicated, block: B:175:0x0af8  */
    /* JADX WARN: Code duplicated, block: B:176:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:178:0x0afd  */
    /* JADX WARN: Code duplicated, block: B:180:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:181:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:183:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0b8f  */
    /* JADX WARN: Code duplicated, block: B:188:0x0b9b  */
    /* JADX WARN: Code duplicated, block: B:189:0x0ba1  */
    /* JADX WARN: Code duplicated, block: B:192:0x0bd2  */
    /* JADX WARN: Code duplicated, block: B:196:0x0be8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x0c63  */
    /* JADX WARN: Code duplicated, block: B:201:0x0c65  */
    /* JADX WARN: Code duplicated, block: B:203:0x0c68  */
    /* JADX WARN: Code duplicated, block: B:205:0x0c74  */
    /* JADX WARN: Code duplicated, block: B:206:0x0c76  */
    /* JADX WARN: Code duplicated, block: B:208:0x0c79  */
    /* JADX WARN: Code duplicated, block: B:209:0x0c9b  */
    /* JADX WARN: Code duplicated, block: B:212:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:214:0x0cab  */
    /* JADX WARN: Code duplicated, block: B:218:0x0d1b  */
    /* JADX WARN: Code duplicated, block: B:229:0x0d71 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:233:0x0ddd  */
    /* JADX WARN: Code duplicated, block: B:235:0x089e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x08a2 A[EDGE_INSN: B:236:0x08a2->B:138:0x08a2 BREAK  A[LOOP:0: B:131:0x087e->B:136:0x089b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0468  */
    /* JADX WARN: Code duplicated, block: B:74:0x0478  */
    /* JADX WARN: Code duplicated, block: B:75:0x0483  */
    /* JADX WARN: Code duplicated, block: B:86:0x0594  */
    /* JADX WARN: Code duplicated, block: B:90:0x0636  */
    /* JADX WARN: Code duplicated, block: B:93:0x0642  */
    /* JADX WARN: Code duplicated, block: B:94:0x0648  */
    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        ChatScreenKt$ChatScreen$50$1$2$1$1$1$1 value$iv;
        Function0<ComposeUiNode> function1;
        CompositionLocalMap localMap$iv$iv;
        State topBarSoul$delegate;
        String displayTitle;
        boolean invalid$iv;
        Object it$iv;
        Object it$iv2;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean z;
        boolean mibotNoModel;
        String strChatScreen$lambda$53;
        boolean z2;
        boolean mibotNoModel2;
        String strStringResource;
        boolean z3;
        boolean mibotNoModel3;
        String groupNameDisplay;
        boolean mibotNoModel4;
        boolean z4;
        boolean z5;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        boolean z6;
        String strChatScreen$lambda$43;
        String str;
        boolean z7;
        boolean z8;
        String defaultGroupId;
        Iterator it;
        Object element$iv;
        ModelGroup modelGroup;
        String strStringResource2;
        ModelGroup it2;
        ComposerKt.sourceInformation($composer, "C3000@173358L24212:ChatScreen.kt#6dln9g");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2016643581, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:3000)");
        }
        Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
        final ChatViewModel chatViewModel = this.$viewModel;
        final CoroutineScope coroutineScope = this.$coroutineScope;
        MutableInteractionSource mutableInteractionSource = this.$modelPickerInteraction;
        MutableState<Boolean> mutableState = this.$showChatTitlePill$delegate;
        State<String> state = this.$sessionTitle$delegate;
        final MutableState<ChatSessionEntity> mutableState2 = this.$editingSession$delegate;
        final MutableState<Boolean> mutableState3 = this.$showModelPicker$delegate;
        ProviderRepository providerRepository = this.$providerRepository;
        State<String> state2 = this.$modelName$delegate;
        State<String> state3 = this.$selectedGroupName$delegate;
        State<String> state4 = this.$selectedGroupId$delegate;
        State<List<ModelGroup>> state5 = this.$availableGroups$delegate;
        State<String> state6 = this.$providerName$delegate;
        final MutableState<Boolean> mutableState4 = this.$showThinkingLevelSheet$delegate;
        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
        int $changed$iv$iv = (54 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function0 = constructor4;
            $composer.createNode(function0);
        } else {
            function0 = constructor4;
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
        }
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
        int i = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        int i2 = ((54 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 56387362, "C3008@173887L16,3013@174272L70,3037@176091L107,3040@176266L147,3040@176223L190,3043@176438L21110:ChatScreen.kt#6dln9g");
        TextStyle noFontPad = new TextStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, new PlatformTextStyle(false), (LineHeightStyle) null, 0, 0, (TextMotion) null, 16252927, (DefaultConstructorMarker) null);
        State fallbackTrigger$delegate = SnapshotStateKt.collectAsState(chatViewModel.getFallbackTrigger(), null, $composer, 0, 1);
        $composer.startReplaceGroup(2080028663);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(chatViewModel);
        Object value$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = AnimatableKt.Animatable$default(0.0f, 0.0f, 2, null);
            $composer.updateRememberedValue(value$iv2);
        }
        Animatable fallbackPulseAlpha = (Animatable) value$iv2;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(2080086908);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv3 = $composer.changed(chatViewModel);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object value$iv3 = Integer.valueOf(chatViewModel.getFallbackTrigger().getValue().intValue());
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        int fallbackPulseBaseline = ((Number) it$iv3).intValue();
        $composer.endReplaceGroup();
        Integer numValueOf = Integer.valueOf(invoke$lambda$21$lambda$0(fallbackTrigger$delegate));
        $composer.startReplaceGroup(2080092548);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv4 = $composer.changed(fallbackTrigger$delegate) | $composer.changed(fallbackPulseBaseline) | $composer.changedInstance(fallbackPulseAlpha);
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
            value$iv = new ChatScreenKt$ChatScreen$50$1$2$1$1$1$1(fallbackPulseBaseline, fallbackPulseAlpha, fallbackTrigger$delegate, null);
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv4;
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(chatViewModel, numValueOf, (Function2) value$iv, $composer, 0);
        Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
        Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10)));
        long jM5237getRed0d7_KjU = Color.INSTANCE.m5237getRed0d7_KjU();
        Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM5237getRed0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5237getRed0d7_KjU) : ((Number) fallbackPulseAlpha.getValue()).floatValue() * 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5237getRed0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5237getRed0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5237getRed0d7_KjU) : 0.0f), null, 2, null), Dp.m7946constructorimpl(32), Dp.m7946constructorimpl(2));
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, centerHorizontally, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
        int $changed$iv$iv2 = (384 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function1 = constructor5;
            $composer.createNode(function1);
        } else {
            function1 = constructor5;
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
            localMap$iv$iv = localMap$iv$iv3;
            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1528807482, "C3070@178409L16,3083@179156L10,3089@179510L236,3078@178889L969,3117@181435L26,3100@180188L17334:ChatScreen.kt#6dln9g");
            topBarSoul$delegate = SnapshotStateKt.collectAsState(SoulStore.INSTANCE.getCachedMetadata(), null, $composer, 0, 1);
            $composer.startReplaceGroup(-603519277);
            ComposerKt.sourceInformation($composer, "3076@178797L33");
            if (!ChatScreenKt.ChatScreen$lambda$264(mutableState) && !StringsKt.isBlank(ChatScreenKt.ChatScreen$lambda$44(state)) && !Intrinsics.areEqual(ChatScreenKt.ChatScreen$lambda$44(state), "New Chat")) {
                displayTitle = ChatScreenKt.ChatScreen$lambda$44(state);
            } else if (StringsKt.isBlank(invoke$lambda$21$lambda$20$lambda$4(topBarSoul$delegate).getName())) {
                displayTitle = StringResources_androidKt.stringResource(R.string.app_name, $composer, 0);
            } else {
                displayTitle = invoke$lambda$21$lambda$20$lambda$4(topBarSoul$delegate).getName();
            }
            $composer.endReplaceGroup();
            long sp = TextUnitKt.getSp(16);
            long sp2 = TextUnitKt.getSp(19);
            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
            long jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer, 0).m12739getPrimaryText0d7_KjU();
            int iM7854getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
            Modifier modifierClip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)));
            $composer.startReplaceGroup(-603486244);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(chatViewModel);
            it$iv = $composer.rememberedValue();
            if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$1.invoke$lambda$21$lambda$20$lambda$6$lambda$5(coroutineScope, chatViewModel, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv = value$iv4;
            }
            $composer.endReplaceGroup();
            TextKt.m3225Text4IGK_g(displayTitle, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierClip2, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(2)), jM12739getPrimaryText0d7_KjU, sp, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp2, iM7854getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 199680, 3126, 54224);
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            Modifier modifierClip3 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)));
            IndicationNodeFactory indicationNodeFactoryM2936rippleH2RKhps$default = RippleKt.m2936rippleH2RKhps$default(false, 0.0f, 0L, 7, null);
            $composer.startReplaceGroup(-603424854);
            ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
            it$iv2 = $composer.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt$ChatScreen$50$1$2$1.invoke$lambda$21$lambda$20$lambda$8$lambda$7(mutableState3);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv2 = value$iv5;
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv$iv2 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m296clickableO2vRcR0(modifierClip3, mutableInteractionSource, indicationNodeFactoryM2936rippleH2RKhps$default, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(1));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, centerHorizontally2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function2 = constructor;
                $composer.createNode(function2);
            } else {
                function2 = constructor;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1531411074, "C3123@181822L9733:ChatScreen.kt#6dln9g");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv4 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function3 = constructor2;
                $composer.createNode(function3);
            } else {
                function3 = constructor2;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i8 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1014330458, "C3130@182317L295:ChatScreen.kt#6dln9g");
            if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                z = true;
            } else {
                z = false;
            }
            QuotaPickerHintsKt.ModelQuotaStatusDot(z, chatViewModel.getActiveEntryId(), providerRepository, $composer, 0);
            mibotNoModel = false;
            $composer.startReplaceGroup(-1695126638);
            ComposerKt.sourceInformation($composer, "*3207@188038L55");
            $composer.startReplaceGroup(-1695159488);
            ComposerKt.sourceInformation($composer, "");
            strChatScreen$lambda$53 = ChatScreenKt.ChatScreen$lambda$53(state3);
            if (strChatScreen$lambda$53.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                $composer.startReplaceGroup(-1695157976);
                ComposerKt.sourceInformation($composer, "3199@187495L39");
                if (ChatScreenKt.ChatScreen$lambda$49(state4) == null) {
                    mibotNoModel2 = false;
                    strStringResource2 = ChatScreenKt.ChatScreen$lambda$43(state2);
                } else {
                    defaultGroupId = providerRepository.getDefaultPrimaryGroupId();
                    Iterable $this$firstOrNull$iv = ChatScreenKt.ChatScreen$lambda$48(state5);
                    it = $this$firstOrNull$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            mibotNoModel2 = mibotNoModel;
                            element$iv = null;
                            break;
                        }
                        element$iv = it.next();
                        it2 = (ModelGroup) element$iv;
                        mibotNoModel2 = mibotNoModel;
                        if (Intrinsics.areEqual(it2.getId(), defaultGroupId)) {
                            break;
                        } else {
                            mibotNoModel = mibotNoModel2;
                        }
                    }
                    modelGroup = (ModelGroup) element$iv;
                    if (modelGroup != null) {
                        strStringResource2 = modelGroup.getName();
                    } else {
                        strStringResource2 = null;
                    }
                    if (strStringResource2 == null) {
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.common_default, $composer, 0);
                    }
                }
                $composer.endReplaceGroup();
                strChatScreen$lambda$53 = strStringResource2;
            } else {
                mibotNoModel2 = false;
            }
            $composer.endReplaceGroup();
            strStringResource = strChatScreen$lambda$53;
            if (strStringResource.length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                strStringResource = StringResources_androidKt.stringResource(R.string.model_picker_no_model_selected, $composer, 0);
                mibotNoModel3 = true;
            } else {
                mibotNoModel3 = mibotNoModel2;
            }
            groupNameDisplay = strStringResource;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-1695109263);
            ComposerKt.sourceInformation($composer, "3209@188232L7");
            if (mibotNoModel3) {
                ProvidableCompositionLocal<Boolean> localMibotActive = ThemeKt.getLocalMibotActive();
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer.consume(localMibotActive);
                ComposerKt.sourceInformationMarkerEnd($composer);
                mibotNoModel4 = ((Boolean) objConsume).booleanValue();
                $composer.endReplaceGroup();
                if (mibotNoModel4) {
                    $composer.startReplaceGroup(-1008679035);
                    ComposerKt.sourceInformation($composer, "3213@188531L25,3217@188835L11,3221@189130L11,3212@188443L863");
                    String str2 = LangKt.t("选择模型", "Choose model", $composer, 54) + " ›";
                    long sp3 = TextUnitKt.getSp(12);
                    long sp4 = TextUnitKt.getSp(14);
                    FontWeight semiBold2 = FontWeight.INSTANCE.getSemiBold();
                    long primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                    Modifier modifierClip4 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long primary2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                    TextKt.m3225Text4IGK_g(str2, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip4, Color.m5201copywmQWz5c(primary2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(primary2) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(primary2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(primary2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(primary2) : 0.0f), null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(2)), primary, sp3, (FontStyle) null, semiBold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp4, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 3078, 121808);
                    $composer.endReplaceGroup();
                } else {
                    if (groupNameDisplay.length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        $composer.startReplaceGroup(-1007512164);
                        ComposerKt.sourceInformation($composer, "3246@190906L10,3241@190577L517,3253@191340L10,3250@191135L348");
                        $composer.startReplaceGroup(-1695048376);
                        ComposerKt.sourceInformation($composer, "3237@190343L10,3234@190137L357");
                        if (ChatScreenKt.ChatScreen$lambda$49(state4) != null) {
                            IconKt.m2682Iconww6aTOc(LayersKt.getLayers(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), $composer, 432, 0);
                        }
                        $composer.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(groupNameDisplay, (Modifier) null, ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(14), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 199680, 3078, 56274);
                        IconKt.m2682Iconww6aTOc(KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), $composer, 432, 0);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-1005459468);
                        $composer.endReplaceGroup();
                    }
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(-1850160322);
                ComposerKt.sourceInformation($composer, "3281@193435L16,3282@193488L3970");
                if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    State thinkingLevelBadgeState$delegate = SnapshotStateKt.collectAsState(chatViewModel.getThinkingLevel(), null, $composer, 0, 1);
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv3 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_5, centerVertically2, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv5 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function4 = constructor3;
                        $composer.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i10 = ((432 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1002433960, "C3295@194528L16,3296@194585L31,3305@195211L10,3297@194657L1076:ChatScreen.kt#6dln9g");
                    State navSpeedTier$delegate = SnapshotStateKt.collectAsState(chatViewModel.getDisplayedSpeedTier(), null, $composer, 0, 1);
                    ChatScreenKt.m10380SpeedTierNavBadgeKmRG4DE(invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(navSpeedTier$delegate), 0L, $composer, 0, 2);
                    if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            str = ChatScreenKt.ChatScreen$lambda$54(state6) + ScheduledTaskDetailModel.CARD_SEPARATOR + ChatScreenKt.ChatScreen$lambda$43(state2);
                        } else {
                            strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                            if (strChatScreen$lambda$43.length() == 0) {
                                strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                            }
                            str = strChatScreen$lambda$43;
                        }
                    } else {
                        strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                        if (strChatScreen$lambda$43.length() == 0) {
                            strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                        }
                        str = strChatScreen$lambda$43;
                    }
                    TextKt.m3225Text4IGK_g(str, $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u2418.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(13), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 3072, 3126, 54256);
                    $composer.startReplaceGroup(-1694834846);
                    ComposerKt.sourceInformation($composer, "3333@197298L33,3331@197139L239");
                    if (chatViewModel.getAvailableThinkingLevels().isEmpty() && (invoke$lambda$21$lambda$20$lambda$19$lambda$13(thinkingLevelBadgeState$delegate).isEnabled() || chatViewModel.getCurrentModelSupportsReasoning())) {
                        ThinkingLevel thinkingLevelInvoke$lambda$21$lambda$20$lambda$19$lambda$13 = invoke$lambda$21$lambda$20$lambda$19$lambda$13(thinkingLevelBadgeState$delegate);
                        $composer.startReplaceGroup(-1694817265);
                        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                        Object it$iv5 = $composer.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$1$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt$ChatScreen$50$1$2$1.invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(mutableState4);
                                }
                            };
                            $composer.updateRememberedValue(value$iv6);
                            it$iv5 = value$iv6;
                        }
                        $composer.endReplaceGroup();
                        ChatScreenKt.ThinkingLevelBadge(thinkingLevelInvoke$lambda$21$lambda$20$lambda$19$lambda$13, (Function0) it$iv5, $composer, 48);
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                } else {
                    if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        State thinkingLevelBadgeState$delegate2 = SnapshotStateKt.collectAsState(chatViewModel.getThinkingLevel(), null, $composer, 0, 1);
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_6 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv4 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_6, centerVertically3, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv6 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function4 = constructor3;
                            $composer.createNode(function4);
                        } else {
                            function4 = constructor3;
                            $composer.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i12 = ((432 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u2419 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer, -1002433960, "C3295@194528L16,3296@194585L31,3305@195211L10,3297@194657L1076:ChatScreen.kt#6dln9g");
                        State navSpeedTier$delegate2 = SnapshotStateKt.collectAsState(chatViewModel.getDisplayedSpeedTier(), null, $composer, 0, 1);
                        ChatScreenKt.m10380SpeedTierNavBadgeKmRG4DE(invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(navSpeedTier$delegate2), 0L, $composer, 0, 2);
                        if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (z6) {
                            strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                            if (strChatScreen$lambda$43.length() == 0) {
                                strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                            }
                            str = strChatScreen$lambda$43;
                        } else {
                            if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                str = ChatScreenKt.ChatScreen$lambda$54(state6) + ScheduledTaskDetailModel.CARD_SEPARATOR + ChatScreenKt.ChatScreen$lambda$43(state2);
                            } else {
                                strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                                if (strChatScreen$lambda$43.length() == 0) {
                                    strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                                }
                                str = strChatScreen$lambda$43;
                            }
                        }
                        TextKt.m3225Text4IGK_g(str, $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u2419.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(13), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 3072, 3126, 54256);
                        $composer.startReplaceGroup(-1694834846);
                        ComposerKt.sourceInformation($composer, "3333@197298L33,3331@197139L239");
                        if (chatViewModel.getAvailableThinkingLevels().isEmpty()) {
                        }
                        $composer.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                    }
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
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
            $composer.endReplaceGroup();
            if (mibotNoModel4) {
                $composer.startReplaceGroup(-1008679035);
                ComposerKt.sourceInformation($composer, "3213@188531L25,3217@188835L11,3221@189130L11,3212@188443L863");
                String str3 = LangKt.t("选择模型", "Choose model", $composer, 54) + " ›";
                long sp5 = TextUnitKt.getSp(12);
                long sp6 = TextUnitKt.getSp(14);
                FontWeight semiBold3 = FontWeight.INSTANCE.getSemiBold();
                long primary3 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                Modifier modifierClip5 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long primary4 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                TextKt.m3225Text4IGK_g(str3, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip5, Color.m5201copywmQWz5c(primary4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(primary4) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(primary4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(primary4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(primary4) : 0.0f), null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(2)), primary3, sp5, (FontStyle) null, semiBold3, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp6, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 3078, 121808);
                $composer.endReplaceGroup();
            } else {
                if (groupNameDisplay.length() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    $composer.startReplaceGroup(-1007512164);
                    ComposerKt.sourceInformation($composer, "3246@190906L10,3241@190577L517,3253@191340L10,3250@191135L348");
                    $composer.startReplaceGroup(-1695048376);
                    ComposerKt.sourceInformation($composer, "3237@190343L10,3234@190137L357");
                    if (ChatScreenKt.ChatScreen$lambda$49(state4) != null) {
                        IconKt.m2682Iconww6aTOc(LayersKt.getLayers(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), $composer, 432, 0);
                    }
                    $composer.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(groupNameDisplay, (Modifier) null, ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(14), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 199680, 3078, 56274);
                    IconKt.m2682Iconww6aTOc(KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), $composer, 432, 0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1005459468);
                    $composer.endReplaceGroup();
                }
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(-1850160322);
            ComposerKt.sourceInformation($composer, "3281@193435L16,3282@193488L3970");
            if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                State thinkingLevelBadgeState$delegate3 = SnapshotStateKt.collectAsState(chatViewModel.getThinkingLevel(), null, $composer, 0, 1);
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_7 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv5 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_7, centerVertically4, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv7 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor3;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i14 = ((432 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24110 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1002433960, "C3295@194528L16,3296@194585L31,3305@195211L10,3297@194657L1076:ChatScreen.kt#6dln9g");
                State navSpeedTier$delegate3 = SnapshotStateKt.collectAsState(chatViewModel.getDisplayedSpeedTier(), null, $composer, 0, 1);
                ChatScreenKt.m10380SpeedTierNavBadgeKmRG4DE(invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(navSpeedTier$delegate3), 0L, $composer, 0, 2);
                if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                    if (strChatScreen$lambda$43.length() == 0) {
                        strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                    }
                    str = strChatScreen$lambda$43;
                } else {
                    if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        str = ChatScreenKt.ChatScreen$lambda$54(state6) + ScheduledTaskDetailModel.CARD_SEPARATOR + ChatScreenKt.ChatScreen$lambda$43(state2);
                    } else {
                        strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                        if (strChatScreen$lambda$43.length() == 0) {
                            strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                        }
                        str = strChatScreen$lambda$43;
                    }
                }
                TextKt.m3225Text4IGK_g(str, $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24110.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(13), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 3072, 3126, 54256);
                $composer.startReplaceGroup(-1694834846);
                ComposerKt.sourceInformation($composer, "3333@197298L33,3331@197139L239");
                if (chatViewModel.getAvailableThinkingLevels().isEmpty()) {
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            } else {
                if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z8) {
                    State thinkingLevelBadgeState$delegate4 = SnapshotStateKt.collectAsState(chatViewModel.getThinkingLevel(), null, $composer, 0, 1);
                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_8 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv6 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_8, centerVertically5, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv8 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function4 = constructor3;
                        $composer.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i16 = ((432 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24111 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1002433960, "C3295@194528L16,3296@194585L31,3305@195211L10,3297@194657L1076:ChatScreen.kt#6dln9g");
                    State navSpeedTier$delegate4 = SnapshotStateKt.collectAsState(chatViewModel.getDisplayedSpeedTier(), null, $composer, 0, 1);
                    ChatScreenKt.m10380SpeedTierNavBadgeKmRG4DE(invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(navSpeedTier$delegate4), 0L, $composer, 0, 2);
                    if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                        if (strChatScreen$lambda$43.length() == 0) {
                            strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                        }
                        str = strChatScreen$lambda$43;
                    } else {
                        if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            str = ChatScreenKt.ChatScreen$lambda$54(state6) + ScheduledTaskDetailModel.CARD_SEPARATOR + ChatScreenKt.ChatScreen$lambda$43(state2);
                        } else {
                            strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                            if (strChatScreen$lambda$43.length() == 0) {
                                strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                            }
                            str = strChatScreen$lambda$43;
                        }
                    }
                    TextKt.m3225Text4IGK_g(str, $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24111.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(13), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 3072, 3126, 54256);
                    $composer.startReplaceGroup(-1694834846);
                    ComposerKt.sourceInformation($composer, "3333@197298L33,3331@197139L239");
                    if (chatViewModel.getAvailableThinkingLevels().isEmpty()) {
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                }
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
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
        localMap$iv$iv = localMap$iv$iv3;
        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash2);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
        int i17 = ($changed$iv$iv$iv2 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
        int i18 = ((384 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -1528807482, "C3070@178409L16,3083@179156L10,3089@179510L236,3078@178889L969,3117@181435L26,3100@180188L17334:ChatScreen.kt#6dln9g");
        topBarSoul$delegate = SnapshotStateKt.collectAsState(SoulStore.INSTANCE.getCachedMetadata(), null, $composer, 0, 1);
        $composer.startReplaceGroup(-603519277);
        ComposerKt.sourceInformation($composer, "3076@178797L33");
        if (!ChatScreenKt.ChatScreen$lambda$264(mutableState)) {
            if (StringsKt.isBlank(invoke$lambda$21$lambda$20$lambda$4(topBarSoul$delegate).getName())) {
                displayTitle = invoke$lambda$21$lambda$20$lambda$4(topBarSoul$delegate).getName();
            } else {
                displayTitle = StringResources_androidKt.stringResource(R.string.app_name, $composer, 0);
            }
        } else if (StringsKt.isBlank(invoke$lambda$21$lambda$20$lambda$4(topBarSoul$delegate).getName())) {
            displayTitle = invoke$lambda$21$lambda$20$lambda$4(topBarSoul$delegate).getName();
        } else {
            displayTitle = StringResources_androidKt.stringResource(R.string.app_name, $composer, 0);
        }
        $composer.endReplaceGroup();
        long sp7 = TextUnitKt.getSp(16);
        long sp8 = TextUnitKt.getSp(19);
        FontWeight semiBold4 = FontWeight.INSTANCE.getSemiBold();
        long jM12739getPrimaryText0d7_KjU2 = ChatColorsKt.getChatColors($composer, 0).m12739getPrimaryText0d7_KjU();
        int iM7854getEllipsisgIe3tQ9 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
        Modifier modifierClip6 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)));
        $composer.startReplaceGroup(-603486244);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(chatViewModel);
        it$iv = $composer.rememberedValue();
        if (!invalid$iv) {
        }
        Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ChatScreenKt$ChatScreen$50$1$2$1.invoke$lambda$21$lambda$20$lambda$6$lambda$5(coroutineScope, chatViewModel, mutableState2);
            }
        };
        $composer.updateRememberedValue(value$iv7);
        it$iv = value$iv7;
        $composer.endReplaceGroup();
        TextKt.m3225Text4IGK_g(displayTitle, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierClip6, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(2)), jM12739getPrimaryText0d7_KjU2, sp7, (FontStyle) null, semiBold4, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp8, iM7854getEllipsisgIe3tQ9, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 199680, 3126, 54224);
        Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
        Modifier modifierClip7 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)));
        IndicationNodeFactory indicationNodeFactoryM2936rippleH2RKhps$default2 = RippleKt.m2936rippleH2RKhps$default(false, 0.0f, 0L, 7, null);
        $composer.startReplaceGroup(-603424854);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$1$2$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$50$1$2$1.invoke$lambda$21$lambda$20$lambda$8$lambda$7(mutableState3);
                }
            };
            $composer.updateRememberedValue(value$iv8);
            it$iv2 = value$iv8;
        }
        $composer.endReplaceGroup();
        Modifier modifier$iv$iv3 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m296clickableO2vRcR0(modifierClip7, mutableInteractionSource, indicationNodeFactoryM2936rippleH2RKhps$default2, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(1));
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
        MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, centerHorizontally3, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
        int $changed$iv$iv9 = (384 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv10 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv3);
        constructor = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function2 = constructor;
            $composer.createNode(function2);
        } else {
            function2 = constructor;
            $composer.useNode();
        }
        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
        }
        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash9);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
        int i19 = ($changed$iv$iv$iv9 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
        int i20 = ((384 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -1531411074, "C3123@181822L9733:ChatScreen.kt#6dln9g");
        Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_9 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
        Modifier modifier$iv7 = Modifier.INSTANCE;
        MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_9, centerVertically6, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
        int $changed$iv$iv10 = (432 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv11 = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer, modifier$iv7);
        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function3 = constructor2;
            $composer.createNode(function3);
        } else {
            function3 = constructor2;
            $composer.useNode();
        }
        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
        }
        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
        int i21 = ($changed$iv$iv$iv10 >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
        int i22 = ((432 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -1014330458, "C3130@182317L295:ChatScreen.kt#6dln9g");
        if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
            z = true;
        } else {
            z = false;
        }
        QuotaPickerHintsKt.ModelQuotaStatusDot(z, chatViewModel.getActiveEntryId(), providerRepository, $composer, 0);
        mibotNoModel = false;
        $composer.startReplaceGroup(-1695126638);
        ComposerKt.sourceInformation($composer, "*3207@188038L55");
        $composer.startReplaceGroup(-1695159488);
        ComposerKt.sourceInformation($composer, "");
        strChatScreen$lambda$53 = ChatScreenKt.ChatScreen$lambda$53(state3);
        if (strChatScreen$lambda$53.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            $composer.startReplaceGroup(-1695157976);
            ComposerKt.sourceInformation($composer, "3199@187495L39");
            if (ChatScreenKt.ChatScreen$lambda$49(state4) == null) {
                mibotNoModel2 = false;
                strStringResource2 = ChatScreenKt.ChatScreen$lambda$43(state2);
            } else {
                defaultGroupId = providerRepository.getDefaultPrimaryGroupId();
                Iterable $this$firstOrNull$iv2 = ChatScreenKt.ChatScreen$lambda$48(state5);
                it = $this$firstOrNull$iv2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        mibotNoModel2 = mibotNoModel;
                        element$iv = null;
                        break;
                    }
                    element$iv = it.next();
                    it2 = (ModelGroup) element$iv;
                    mibotNoModel2 = mibotNoModel;
                    if (Intrinsics.areEqual(it2.getId(), defaultGroupId)) {
                        break;
                        break;
                    }
                    mibotNoModel = mibotNoModel2;
                }
                modelGroup = (ModelGroup) element$iv;
                if (modelGroup != null) {
                    strStringResource2 = modelGroup.getName();
                } else {
                    strStringResource2 = null;
                }
                if (strStringResource2 == null) {
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.common_default, $composer, 0);
                }
            }
            $composer.endReplaceGroup();
            strChatScreen$lambda$53 = strStringResource2;
        } else {
            mibotNoModel2 = false;
        }
        $composer.endReplaceGroup();
        strStringResource = strChatScreen$lambda$53;
        if (strStringResource.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            strStringResource = StringResources_androidKt.stringResource(R.string.model_picker_no_model_selected, $composer, 0);
            mibotNoModel3 = true;
        } else {
            mibotNoModel3 = mibotNoModel2;
        }
        groupNameDisplay = strStringResource;
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1695109263);
        ComposerKt.sourceInformation($composer, "3209@188232L7");
        if (mibotNoModel3) {
            ProvidableCompositionLocal<Boolean> localMibotActive2 = ThemeKt.getLocalMibotActive();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer.consume(localMibotActive2);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (((Boolean) objConsume2).booleanValue()) {
            }
            $composer.endReplaceGroup();
            if (mibotNoModel4) {
                $composer.startReplaceGroup(-1008679035);
                ComposerKt.sourceInformation($composer, "3213@188531L25,3217@188835L11,3221@189130L11,3212@188443L863");
                String str4 = LangKt.t("选择模型", "Choose model", $composer, 54) + " ›";
                long sp9 = TextUnitKt.getSp(12);
                long sp10 = TextUnitKt.getSp(14);
                FontWeight semiBold5 = FontWeight.INSTANCE.getSemiBold();
                long primary5 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                Modifier modifierClip8 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long primary6 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                TextKt.m3225Text4IGK_g(str4, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip8, Color.m5201copywmQWz5c(primary6, (14 & 1) != 0 ? Color.m5205getAlphaimpl(primary6) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(primary6) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(primary6) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(primary6) : 0.0f), null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(2)), primary5, sp9, (FontStyle) null, semiBold5, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp10, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 3078, 121808);
                $composer.endReplaceGroup();
            } else {
                if (groupNameDisplay.length() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    $composer.startReplaceGroup(-1007512164);
                    ComposerKt.sourceInformation($composer, "3246@190906L10,3241@190577L517,3253@191340L10,3250@191135L348");
                    $composer.startReplaceGroup(-1695048376);
                    ComposerKt.sourceInformation($composer, "3237@190343L10,3234@190137L357");
                    if (ChatScreenKt.ChatScreen$lambda$49(state4) != null) {
                        IconKt.m2682Iconww6aTOc(LayersKt.getLayers(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), $composer, 432, 0);
                    }
                    $composer.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(groupNameDisplay, (Modifier) null, ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(14), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 199680, 3078, 56274);
                    IconKt.m2682Iconww6aTOc(KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), $composer, 432, 0);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-1005459468);
                    $composer.endReplaceGroup();
                }
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.startReplaceGroup(-1850160322);
            ComposerKt.sourceInformation($composer, "3281@193435L16,3282@193488L3970");
            if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                State thinkingLevelBadgeState$delegate5 = SnapshotStateKt.collectAsState(chatViewModel.getThinkingLevel(), null, $composer, 0, 1);
                Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_10 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv8 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_10, centerVertically7, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv11 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer, modifier$iv8);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor3;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                int i110 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i111 = ((432 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24112 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1002433960, "C3295@194528L16,3296@194585L31,3305@195211L10,3297@194657L1076:ChatScreen.kt#6dln9g");
                State navSpeedTier$delegate5 = SnapshotStateKt.collectAsState(chatViewModel.getDisplayedSpeedTier(), null, $composer, 0, 1);
                ChatScreenKt.m10380SpeedTierNavBadgeKmRG4DE(invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(navSpeedTier$delegate5), 0L, $composer, 0, 2);
                if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                    if (strChatScreen$lambda$43.length() == 0) {
                        strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                    }
                    str = strChatScreen$lambda$43;
                } else {
                    if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        str = ChatScreenKt.ChatScreen$lambda$54(state6) + ScheduledTaskDetailModel.CARD_SEPARATOR + ChatScreenKt.ChatScreen$lambda$43(state2);
                    } else {
                        strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                        if (strChatScreen$lambda$43.length() == 0) {
                            strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                        }
                        str = strChatScreen$lambda$43;
                    }
                }
                TextKt.m3225Text4IGK_g(str, $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24112.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(13), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 3072, 3126, 54256);
                $composer.startReplaceGroup(-1694834846);
                ComposerKt.sourceInformation($composer, "3333@197298L33,3331@197139L239");
                if (chatViewModel.getAvailableThinkingLevels().isEmpty()) {
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            } else {
                if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z8) {
                    State thinkingLevelBadgeState$delegate6 = SnapshotStateKt.collectAsState(chatViewModel.getThinkingLevel(), null, $composer, 0, 1);
                    Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_11 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv9 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_11, centerVertically8, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv12 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv13 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer, modifier$iv9);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function4 = constructor3;
                        $composer.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash12);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                    int i112 = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i113 = ((432 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24113 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -1002433960, "C3295@194528L16,3296@194585L31,3305@195211L10,3297@194657L1076:ChatScreen.kt#6dln9g");
                    State navSpeedTier$delegate6 = SnapshotStateKt.collectAsState(chatViewModel.getDisplayedSpeedTier(), null, $composer, 0, 1);
                    ChatScreenKt.m10380SpeedTierNavBadgeKmRG4DE(invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(navSpeedTier$delegate6), 0L, $composer, 0, 2);
                    if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                        if (strChatScreen$lambda$43.length() == 0) {
                            strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                        }
                        str = strChatScreen$lambda$43;
                    } else {
                        if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            str = ChatScreenKt.ChatScreen$lambda$54(state6) + ScheduledTaskDetailModel.CARD_SEPARATOR + ChatScreenKt.ChatScreen$lambda$43(state2);
                        } else {
                            strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                            if (strChatScreen$lambda$43.length() == 0) {
                                strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                            }
                            str = strChatScreen$lambda$43;
                        }
                    }
                    TextKt.m3225Text4IGK_g(str, $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24113.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(13), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 3072, 3126, 54256);
                    $composer.startReplaceGroup(-1694834846);
                    ComposerKt.sourceInformation($composer, "3333@197298L33,3331@197139L239");
                    if (chatViewModel.getAvailableThinkingLevels().isEmpty()) {
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                }
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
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
        $composer.endReplaceGroup();
        if (mibotNoModel4) {
            $composer.startReplaceGroup(-1008679035);
            ComposerKt.sourceInformation($composer, "3213@188531L25,3217@188835L11,3221@189130L11,3212@188443L863");
            String str5 = LangKt.t("选择模型", "Choose model", $composer, 54) + " ›";
            long sp11 = TextUnitKt.getSp(12);
            long sp12 = TextUnitKt.getSp(14);
            FontWeight semiBold6 = FontWeight.INSTANCE.getSemiBold();
            long primary7 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
            Modifier modifierClip9 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
            long primary8 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
            TextKt.m3225Text4IGK_g(str5, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip9, Color.m5201copywmQWz5c(primary8, (14 & 1) != 0 ? Color.m5205getAlphaimpl(primary8) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(primary8) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(primary8) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(primary8) : 0.0f), null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(2)), primary7, sp11, (FontStyle) null, semiBold6, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp12, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 3078, 121808);
            $composer.endReplaceGroup();
        } else {
            if (groupNameDisplay.length() > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                $composer.startReplaceGroup(-1007512164);
                ComposerKt.sourceInformation($composer, "3246@190906L10,3241@190577L517,3253@191340L10,3250@191135L348");
                $composer.startReplaceGroup(-1695048376);
                ComposerKt.sourceInformation($composer, "3237@190343L10,3234@190137L357");
                if (ChatScreenKt.ChatScreen$lambda$49(state4) != null) {
                    IconKt.m2682Iconww6aTOc(LayersKt.getLayers(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), $composer, 432, 0);
                }
                $composer.endReplaceGroup();
                TextKt.m3225Text4IGK_g(groupNameDisplay, (Modifier) null, ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(14), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 199680, 3078, 56274);
                IconKt.m2682Iconww6aTOc(KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), $composer, 432, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1005459468);
                $composer.endReplaceGroup();
            }
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.startReplaceGroup(-1850160322);
        ComposerKt.sourceInformation($composer, "3281@193435L16,3282@193488L3970");
        if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            State thinkingLevelBadgeState$delegate7 = SnapshotStateKt.collectAsState(chatViewModel.getThinkingLevel(), null, $composer, 0, 1);
            Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_12 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv10 = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_12, centerVertically9, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv13 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv14 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer, modifier$iv10);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function4 = constructor3;
                $composer.createNode(function4);
            } else {
                function4 = constructor3;
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash13);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
            int i114 = ($changed$iv$iv$iv13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i115 = ((432 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24114 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1002433960, "C3295@194528L16,3296@194585L31,3305@195211L10,3297@194657L1076:ChatScreen.kt#6dln9g");
            State navSpeedTier$delegate7 = SnapshotStateKt.collectAsState(chatViewModel.getDisplayedSpeedTier(), null, $composer, 0, 1);
            ChatScreenKt.m10380SpeedTierNavBadgeKmRG4DE(invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(navSpeedTier$delegate7), 0L, $composer, 0, 2);
            if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                if (strChatScreen$lambda$43.length() == 0) {
                    strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                }
                str = strChatScreen$lambda$43;
            } else {
                if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    str = ChatScreenKt.ChatScreen$lambda$54(state6) + ScheduledTaskDetailModel.CARD_SEPARATOR + ChatScreenKt.ChatScreen$lambda$43(state2);
                } else {
                    strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                    if (strChatScreen$lambda$43.length() == 0) {
                        strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                    }
                    str = strChatScreen$lambda$43;
                }
            }
            TextKt.m3225Text4IGK_g(str, $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24114.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(13), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 3072, 3126, 54256);
            $composer.startReplaceGroup(-1694834846);
            ComposerKt.sourceInformation($composer, "3333@197298L33,3331@197139L239");
            if (chatViewModel.getAvailableThinkingLevels().isEmpty()) {
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
        } else {
            if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (z8) {
                State thinkingLevelBadgeState$delegate8 = SnapshotStateKt.collectAsState(chatViewModel.getThinkingLevel(), null, $composer, 0, 1);
                Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_13 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv11 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_13, centerVertically10, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv14 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv15 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer, modifier$iv11);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor3;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash14);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                int i116 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i117 = ((432 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24115 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1002433960, "C3295@194528L16,3296@194585L31,3305@195211L10,3297@194657L1076:ChatScreen.kt#6dln9g");
                State navSpeedTier$delegate8 = SnapshotStateKt.collectAsState(chatViewModel.getDisplayedSpeedTier(), null, $composer, 0, 1);
                ChatScreenKt.m10380SpeedTierNavBadgeKmRG4DE(invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(navSpeedTier$delegate8), 0L, $composer, 0, 2);
                if (ChatScreenKt.ChatScreen$lambda$54(state6).length() > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                    if (strChatScreen$lambda$43.length() == 0) {
                        strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                    }
                    str = strChatScreen$lambda$43;
                } else {
                    if (ChatScreenKt.ChatScreen$lambda$43(state2).length() > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        str = ChatScreenKt.ChatScreen$lambda$54(state6) + ScheduledTaskDetailModel.CARD_SEPARATOR + ChatScreenKt.ChatScreen$lambda$43(state2);
                    } else {
                        strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$43(state2);
                        if (strChatScreen$lambda$43.length() == 0) {
                            strChatScreen$lambda$43 = ChatScreenKt.ChatScreen$lambda$54(state6);
                        }
                        str = strChatScreen$lambda$43;
                    }
                }
                TextKt.m3225Text4IGK_g(str, $this$invoke_u24lambda_u2421_u24lambda_u2420_u24lambda_u2419_u24lambda_u24115.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(13), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, noFontPad, $composer, 3072, 3126, 54256);
                $composer.startReplaceGroup(-1694834846);
                ComposerKt.sourceInformation($composer, "3333@197298L33,3331@197139L239");
                if (chatViewModel.getAvailableThinkingLevels().isEmpty()) {
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
            }
        }
        $composer.endReplaceGroup();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endNode();
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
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
    public static final int invoke$lambda$21$lambda$0(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).intValue();
    }

    private static final SoulMetadata invoke$lambda$21$lambda$20$lambda$4(State<SoulMetadata> state) {
        Object thisObj$iv = state.getValue();
        return (SoulMetadata) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$21$lambda$20$lambda$6$lambda$5(CoroutineScope $coroutineScope, ChatViewModel $viewModel, MutableState $editingSession$delegate) {
        BuildersKt__Builders_commonKt.launch$default($coroutineScope, null, null, new ChatScreenKt$ChatScreen$50$1$2$1$1$2$1$1$1($viewModel, $editingSession$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$21$lambda$20$lambda$8$lambda$7(MutableState $showModelPicker$delegate) {
        ChatScreenKt.ChatScreen$lambda$106($showModelPicker$delegate, true);
        return Unit.INSTANCE;
    }

    private static final ThinkingLevel invoke$lambda$21$lambda$20$lambda$19$lambda$13(State<? extends ThinkingLevel> state) {
        Object thisObj$iv = state.getValue();
        return (ThinkingLevel) thisObj$iv;
    }

    private static final SpeedTier invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$14(State<? extends SpeedTier> state) {
        Object thisObj$iv = state.getValue();
        return (SpeedTier) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(MutableState $showThinkingLevelSheet$delegate) {
        ChatScreenKt.ChatScreen$lambda$116($showThinkingLevelSheet$delegate, true);
        return Unit.INSTANCE;
    }
}
