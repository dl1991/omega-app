package com.openminis.app.ui.chat;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.DragInteractionKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatAssistantMessageUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ChatAssistantMessageUIKt$ThinkingBlock$2$5 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
    final /* synthetic */ AssistantBlock $block;
    final /* synthetic */ boolean $canOpenFull;
    final /* synthetic */ int $charCount;
    final /* synthetic */ boolean $isStreaming;
    final /* synthetic */ MutableState<Boolean> $showFullContent$delegate;
    final /* synthetic */ long $thinkingBlue;
    final /* synthetic */ int $thinkingWindowSize;

    ChatAssistantMessageUIKt$ThinkingBlock$2$5(int i, int i2, AssistantBlock assistantBlock, boolean z, boolean z2, MutableState<Boolean> mutableState, long j) {
        this.$charCount = i;
        this.$thinkingWindowSize = i2;
        this.$block = assistantBlock;
        this.$isStreaming = z;
        this.$canOpenFull = z2;
        this.$showFullContent$delegate = mutableState;
        this.$thinkingBlue = j;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
        invoke(animatedVisibilityScope, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer, int $changed) {
        Object content;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation($composer, "C1278@63011L21,1285@63510L435,1301@64360L44,1305@64707L25,1306@64783L819,1306@64745L857,1335@66361L654,1335@66310L705,1348@67028L2270:ChatAssistantMessageUI.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-578928487, $changed, -1, "com.openminis.app.ui.chat.ThinkingBlock.<anonymous>.<anonymous> (ChatAssistantMessageUI.kt:1278)");
        }
        ScrollState scrollState = ScrollKt.rememberScrollState(0, $composer, 0, 1);
        boolean isTruncated = this.$charCount > this.$thinkingWindowSize;
        $composer.startReplaceGroup(1624928860);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
        boolean invalid$iv = $composer.changed(this.$charCount);
        AssistantBlock assistantBlock = this.$block;
        int i = this.$charCount;
        int i2 = this.$thinkingWindowSize;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            if (isTruncated) {
                String full = assistantBlock.getContent();
                int start = i - i2;
                int nl = StringsKt.indexOf$default((CharSequence) full, '\n', start, false, 4, (Object) null);
                if (start <= nl && nl < start + 200) {
                    content = full.substring(nl + 1);
                    Intrinsics.checkNotNullExpressionValue(content, "substring(...)");
                } else {
                    content = full.substring(start);
                    Intrinsics.checkNotNullExpressionValue(content, "substring(...)");
                }
            } else {
                content = assistantBlock.getContent();
            }
            Object value$iv = content;
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        String displayContent = (String) it$iv;
        $composer.endReplaceGroup();
        Object id = this.$block.getId();
        $composer.startReplaceGroup(1624955669);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
        boolean invalid$iv2 = $composer.changed(id);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        MutableState userScrolledAway$delegate = (MutableState) it$iv2;
        $composer.endReplaceGroup();
        State<Boolean> stateCollectIsDraggedAsState = DragInteractionKt.collectIsDraggedAsState(scrollState.getInteractionSource(), $composer, 0);
        String id2 = this.$block.getId();
        $composer.startReplaceGroup(1624969980);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
        boolean invalid$iv3 = $composer.changed(scrollState) | $composer.changed(stateCollectIsDraggedAsState) | $composer.changed(userScrolledAway$delegate);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
            Object value$iv3 = (Function2) new ChatAssistantMessageUIKt$ThinkingBlock$2$5$1$1(scrollState, stateCollectIsDraggedAsState, userScrolledAway$delegate, null);
            $composer.updateRememberedValue(value$iv3);
            it$iv3 = value$iv3;
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(scrollState, id2, (Function2) it$iv3, $composer, 0);
        String id3 = this.$block.getId();
        Boolean boolValueOf = Boolean.valueOf(this.$isStreaming);
        $composer.startReplaceGroup(1625020311);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
        boolean invalid$iv4 = $composer.changed(this.$isStreaming) | $composer.changed(scrollState) | $composer.changed(userScrolledAway$delegate);
        boolean z = this.$isStreaming;
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
            Object value$iv4 = (Function2) new ChatAssistantMessageUIKt$ThinkingBlock$2$5$2$1(z, scrollState, userScrolledAway$delegate, null);
            $composer.updateRememberedValue(value$iv4);
            it$iv4 = value$iv4;
        }
        $composer.endReplaceGroup();
        EffectsKt.LaunchedEffect(scrollState, id3, boolValueOf, (Function2) it$iv4, $composer, 0);
        Modifier modifier$iv$iv = ScrollKt.verticalScroll$default(SizeKt.m875heightInVpY3zN4$default(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null), 0.0f, Dp.m7946constructorimpl(300), 1, null), scrollState, false, null, false, 14, null);
        int i3 = this.$charCount;
        boolean z2 = this.$canOpenFull;
        final MutableState<Boolean> mutableState = this.$showFullContent$delegate;
        long j = this.$thinkingBlue;
        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
        int $changed$iv$iv = (0 << 3) & 112;
        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            function0 = constructor;
            $composer.createNode(function0);
        } else {
            function0 = constructor;
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
        }
        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
        int i4 = ($changed$iv$iv$iv >> 6) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
        int i5 = ((0 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, 1142157662, "C1389@69184L11,1386@69055L229:ChatAssistantMessageUI.kt#6dln9g");
        $composer.startReplaceGroup(1699411535);
        ComposerKt.sourceInformation($composer, "1355@67278L1742");
        if (isTruncated) {
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv2 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            int $changed2 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, $changed2);
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i7 = ((384 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u2410_u24lambda_u249 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1927634898, "C1357@67397L223,1363@67718L11,1356@67356L921:ChatAssistantMessageUI.kt#6dln9g");
            String strStringResource = StringResources_androidKt.stringResource(R.string.thinking_truncated_hint, new Object[]{Integer.valueOf(displayContent.length() / 1000), Integer.valueOf(i3 / 1000)}, $composer, 0);
            long sp = TextUnitKt.getSp(11);
            long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
            TextKt.m3225Text4IGK_g(strStringResource, $this$invoke_u24lambda_u2410_u24lambda_u249.weight(PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 1, null), 1.0f, false), Color.m5201copywmQWz5c(onSurface, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface) : 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface) : 0.0f), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131056);
            $composer.startReplaceGroup(-1877449104);
            ComposerKt.sourceInformation($composer, "1373@68428L39,1375@68541L43,1380@68853L26,1374@68496L476");
            if (z2) {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.thinking_show_full, $composer, 0);
                long sp2 = TextUnitKt.getSp(11);
                FontWeight medium = FontWeight.INSTANCE.getMedium();
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer.startReplaceGroup(-1877434591);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                boolean invalid$iv5 = $composer.changed(mutableState);
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$ThinkingBlock$2$5$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt$ThinkingBlock$2$5.invoke$lambda$10$lambda$9$lambda$8$lambda$7(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                $composer.endReplaceGroup();
                TextKt.m3225Text4IGK_g(strStringResource2, PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m300clickableoSLSa3U(companion, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv5), 0.0f, Dp.m7946constructorimpl(4), 1, null), j, sp2, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131024);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
        }
        $composer.endReplaceGroup();
        long sp3 = TextUnitKt.getSp(13);
        long onSurface2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface();
        TextKt.m3225Text4IGK_g(displayContent, (Modifier) null, Color.m5201copywmQWz5c(onSurface2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface2) : 0.45f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface2) : 0.0f), sp3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(19), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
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
    public static final boolean invoke$lambda$2(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean invoke$lambda$4(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$10$lambda$9$lambda$8$lambda$7(MutableState $showFullContent$delegate) {
        ChatAssistantMessageUIKt.ThinkingBlock$lambda$80($showFullContent$delegate, true);
        return Unit.INSTANCE;
    }
}
