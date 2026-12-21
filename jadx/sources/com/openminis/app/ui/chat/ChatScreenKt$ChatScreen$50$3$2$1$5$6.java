package com.openminis.app.ui.chat;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.material.icons.filled.DescriptionKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import com.openminis.app.data.FileMentionIndex;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$50$3$2$1$5$6 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Integer> $composerWidthPx$delegate;
    final /* synthetic */ MutableState<TextFieldValue> $inputFieldValue$delegate;
    final /* synthetic */ State<Boolean> $isMentionScanning$delegate;
    final /* synthetic */ State<List<FileMentionIndex.Entry>> $mentionEntries$delegate;
    final /* synthetic */ State<Integer> $mentionSelectedIndex$delegate;
    final /* synthetic */ ChatViewModel $viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    ChatScreenKt$ChatScreen$50$3$2$1$5$6(MutableState<Integer> mutableState, State<Integer> state, State<? extends List<FileMentionIndex.Entry>> state2, ChatViewModel chatViewModel, State<Boolean> state3, MutableState<TextFieldValue> mutableState2) {
        this.$composerWidthPx$delegate = mutableState;
        this.$mentionSelectedIndex$delegate = state;
        this.$mentionEntries$delegate = state2;
        this.$viewModel = chatViewModel;
        this.$isMentionScanning$delegate = state3;
        this.$inputFieldValue$delegate = mutableState2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
        invoke((Composer) p1, ((Number) p2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Modifier modifierFillMaxWidth$default;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        ComposerKt.sourceInformation($composer, "C6166@385690L10,6167@385785L10,6150@384747L10560:ChatScreen.kt#6dln9g");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-414581744, $changed, -1, "com.openminis.app.ui.chat.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:6150)");
            }
            Modifier.Companion companion = Modifier.Companion;
            $composer.startReplaceGroup(-596907678);
            ComposerKt.sourceInformation($composer, "*6158@385231L7");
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
            Modifier modifier$iv = BorderKt.border-xT4_qwU(BackgroundKt.background-bw27NRU(ShadowKt.shadow-s4CzXII$default(PaddingKt.padding-VpY3zN4$default(companion.then(modifierFillMaxWidth$default), Dp.constructor-impl(12), 0.0f, 2, (Object) null), Dp.constructor-impl(8), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), false, 0L, 0L, 28, (Object) null), ChatColorsKt.getChatColors($composer, 0).getInputBg-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), Dp.constructor-impl((float) 0.5d), ChatColorsKt.getChatColors($composer, 0).getToolBorder-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)));
            final State<Integer> state = this.$mentionSelectedIndex$delegate;
            final State<List<FileMentionIndex.Entry>> state2 = this.$mentionEntries$delegate;
            final ChatViewModel chatViewModel = this.$viewModel;
            State<Boolean> state3 = this.$isMentionScanning$delegate;
            final MutableState<TextFieldValue> mutableState = this.$inputFieldValue$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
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
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1329168345, "C:ChatScreen.kt#6dln9g");
            if (ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$127(state2).isEmpty()) {
                $composer.startReplaceGroup(-1329384881);
                ComposerKt.sourceInformation($composer, "6170@385956L1380");
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(10));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i4 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -812191300, "C6185@386906L225,6190@387239L10,6184@386853L449:ChatScreen.kt#6dln9g");
                $composer.startReplaceGroup(-1688768191);
                ComposerKt.sourceInformation($composer, "6180@386631L10,6177@386409L289,6182@386739L39");
                if (ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$128(state3)) {
                    ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), ChatColorsKt.getChatColors($composer, 0).getSecondaryText-0d7_KjU(), Dp.constructor-impl((float) 1.5d), 0L, 0, $composer, 390, 24);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                }
                $composer.endReplaceGroup();
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$128(state3) ? R.string.mention_scanning : R.string.mention_no_match, $composer, 0), (Modifier) null, ChatColorsKt.getChatColors($composer, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-1327746066);
                ComposerKt.sourceInformation($composer, "6198@387783L23,6203@388207L295,6203@388149L353,6220@389292L335,6228@389783L5468,6209@388535L6716");
                LazyListState mentionListState = LazyListStateKt.rememberLazyListState(0, 0, $composer, 0, 3);
                Integer numValueOf = Integer.valueOf(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$129(state));
                Integer numValueOf2 = Integer.valueOf(ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$127(state2).size());
                $composer.startReplaceGroup(-1843926730);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(state) | $composer.changed(state2) | $composer.changed(mentionListState);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function2) new ChatScreenKt$ChatScreen$50$3$2$1$5$6$2$2$1(mentionListState, state, state2, null);
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                EffectsKt.LaunchedEffect(numValueOf, numValueOf2, (Function2) it$iv, $composer, 0);
                Modifier modifierM172verticalScrollbarEnRY0Kc$default = ChatScreenKt.m172verticalScrollbarEnRY0Kc$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ChatScreenKt.m170slashPickerHeightRXtoU_s(TextUnitKt.getSp(13), TextUnitKt.getSp(11), Dp.constructor-impl(8), Dp.constructor-impl(16), $composer, 3510, 0)), mentionListState, 0.0f, 0L, 6, null);
                $composer.startReplaceGroup(-1843871125);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(state2) | $composer.changed(state) | $composer.changedInstance(chatViewModel);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$6$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ChatScreenKt$ChatScreen$50$3$2$1$5$6.invoke$lambda$10$lambda$9$lambda$8(state2, chatViewModel, state, mutableState, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifierM172verticalScrollbarEnRY0Kc$default, mentionListState, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv2, $composer, 0, 508);
                $composer.endReplaceGroup();
            }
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
    public static final Unit invoke$lambda$10$lambda$9$lambda$8(State $mentionEntries$delegate, final ChatViewModel $viewModel, final State $mentionSelectedIndex$delegate, final MutableState $inputFieldValue$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List items$iv = ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$127($mentionEntries$delegate);
        final Function2 key$iv = new Function2() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$6$$ExternalSyntheticLambda0
            public final Object invoke(Object obj, Object obj2) {
                return ChatScreenKt$ChatScreen$50$3$2$1$5$6.invoke$lambda$10$lambda$9$lambda$8$lambda$3(((Integer) obj).intValue(), (FileMentionIndex.Entry) obj2);
            }
        };
        $this$LazyColumn.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$6$invoke$lambda$10$lambda$9$lambda$8$$inlined$itemsIndexed$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(Integer.valueOf(index), items$iv.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$6$invoke$lambda$10$lambda$9$lambda$8$$inlined$itemsIndexed$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                items$iv.get(index);
                return null;
            }
        }, ComposableLambdaKt.composableLambdaInstance(2039820996, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$6$invoke$lambda$10$lambda$9$lambda$8$$inlined$itemsIndexed$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Function0 factory$iv$iv$iv;
                Function0 factory$iv$iv$iv2;
                ComposerKt.sourceInformation($composer, "CN(it)214@10668L26:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2039820996, $dirty, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                int $changed2 = ($dirty & 14) | ($dirty & 112);
                final FileMentionIndex.Entry entry = (FileMentionIndex.Entry) items$iv.get(it);
                $composer.startReplaceGroup(-418359941);
                ComposerKt.sourceInformation($composer, "CP(1)*6241@390691L906,6231@390018L5161:ChatScreen.kt#6dln9g");
                boolean isSelected = it == ChatScreenKt.AnonymousClass50.AnonymousClass3.invoke$lambda$219$lambda$218$lambda$169$lambda$129($mentionSelectedIndex$delegate);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer.startReplaceGroup(-2091699864);
                ComposerKt.sourceInformation($composer, "6236@390352L11");
                long j = isSelected ? Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.Companion.getTransparent-0d7_KjU();
                $composer.endReplaceGroup();
                Modifier modifier = BackgroundKt.background-bw27NRU$default(modifierFillMaxWidth$default, j, (Shape) null, 2, (Object) null);
                $composer.startReplaceGroup(-2091685610);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv = (((($changed2 & 896) ^ 384) > 256 && $composer.changed(entry)) || ($changed2 & 384) == 256) | $composer.changedInstance($viewModel);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    final ChatViewModel chatViewModel = $viewModel;
                    final MutableState mutableState = $inputFieldValue$delegate;
                    Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.ChatScreenKt$ChatScreen$50$3$2$1$5$6$2$3$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m255invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m255invoke() {
                            Pair<String, Integer> pairSelectMention = ChatViewModelMentionExtKt.selectMention(chatViewModel, entry, ChatScreenKt.ChatScreen$lambda$68(mutableState).getText(), TextRange.getEnd-impl(ChatScreenKt.ChatScreen$lambda$68(mutableState).getSelection-d9O1mEE()));
                            String newText = (String) pairSelectMention.component1();
                            int newCaret = ((Number) pairSelectMention.component2()).intValue();
                            chatViewModel.setInputText(newText);
                            mutableState.setValue(new TextFieldValue(newText, TextRangeKt.TextRange(newCaret), (TextRange) null, 4, (DefaultConstructorMarker) null));
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(8));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv3;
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
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2410_u24lambda_u249_u24lambda_u248_u24lambda_u247_u24lambda_u246 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 172762189, "C6265@392663L10,6262@392438L377,6268@392860L40,6269@392945L1145,6286@394135L39,6292@394617L10,6295@394832L10,6288@394309L828:ChatScreen.kt#6dln9g");
                IconKt.Icon-ww6aTOc(DescriptionKt.getDescription(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ChatColorsKt.getChatColors($composer, 0).getSecondaryText-0d7_KjU(), $composer, 432, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer, 6);
                Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u249_u24lambda_u248_u24lambda_u247_u24lambda_u246, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1042435161, "C6274@393329L10,6270@393034L520,6281@393817L10,6278@393603L441:ChatScreen.kt#6dln9g");
                TextKt.Text--4IGK_g(entry.getBasename(), (Modifier) null, ChatColorsKt.getChatColors($composer, 0).getPrimaryText-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 199680, 3120, 120786);
                TextKt.Text--4IGK_g(entry.getDisplayPath(), (Modifier) null, ChatColorsKt.getChatColors($composer, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 3072, 3120, 120818);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
                String mountName = entry.getMountName();
                if (mountName == null) {
                    mountName = entry.getScope().getDisplayLabel();
                }
                TextKt.Text--4IGK_g(mountName, PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(Modifier.Companion, ChatColorsKt.getChatColors($composer, 0).getToolCapsuleBg-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), Dp.constructor-impl(6), Dp.constructor-impl(2)), ChatColorsKt.getChatColors($composer, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 131024);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object invoke$lambda$10$lambda$9$lambda$8$lambda$3(int i, FileMentionIndex.Entry e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return e.getLinuxPath();
    }
}
