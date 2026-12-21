package com.openminis.app.ui.chat;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.window.AndroidPopup_androidKt;
import androidx.compose.ui.window.PopupProperties;
import com.openminis.app.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinisMarkdownTextToolbar.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a#\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\f\u001a\f\u0010\r\u001a\u00020\u000e*\u00020\u000fH\u0002¨\u0006\u0010"}, d2 = {"MinisMarkdownTextToolbarHost", "", "toolbar", "Lcom/openminis/app/ui/chat/MinisMarkdownTextToolbar;", "(Lcom/openminis/app/ui/chat/MinisMarkdownTextToolbar;Landroidx/compose/runtime/Composer;I)V", "ToolbarButton", "label", "", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ToolbarDivider", "(Landroidx/compose/runtime/Composer;I)V", "toIntRectRounded", "Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/geometry/Rect;", "app_githubDebug"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class MinisMarkdownTextToolbarKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisMarkdownTextToolbarHost$lambda$0(MinisMarkdownTextToolbar minisMarkdownTextToolbar, int i, Composer composer, int i2) {
        MinisMarkdownTextToolbarHost(minisMarkdownTextToolbar, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisMarkdownTextToolbarHost$lambda$5(MinisMarkdownTextToolbar minisMarkdownTextToolbar, int i, Composer composer, int i2) {
        MinisMarkdownTextToolbarHost(minisMarkdownTextToolbar, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolbarButton$lambda$6(String str, Function0 function0, int i, Composer composer, int i2) {
        ToolbarButton(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolbarDivider$lambda$7(int i, Composer composer, int i2) {
        ToolbarDivider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MinisMarkdownTextToolbarHost(final MinisMarkdownTextToolbar toolbar, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(toolbar, "toolbar");
        Composer $composer2 = $composer.startRestartGroup(-1359995765);
        ComposerKt.sourceInformation($composer2, "C(MinisMarkdownTextToolbarHost)306@13172L54,307@13254L60,310@13403L18,316@13590L7777,308@13319L8048:MinisMarkdownTextToolbar.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(toolbar) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1359995765, $dirty2, -1, "com.openminis.app.ui.chat.MinisMarkdownTextToolbarHost (MinisMarkdownTextToolbar.kt:303)");
            }
            final MinisMarkdownTextToolbar.ToolbarState state = toolbar.getState$app_githubDebug();
            if (!state.getVisible()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj, Object obj2) {
                            return MinisMarkdownTextToolbarKt.MinisMarkdownTextToolbarHost$lambda$0(toolbar, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Rect rect = state.getRect();
            $composer2.startReplaceGroup(343402259);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(rect);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = toIntRectRounded(state.getRect());
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            IntRect anchor = (IntRect) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(343404889);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(anchor);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new FloatingToolbarPositionProvider(anchor);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            FloatingToolbarPositionProvider positionProvider = (FloatingToolbarPositionProvider) it$iv2;
            $composer2.endReplaceGroup();
            FloatingToolbarPositionProvider floatingToolbarPositionProvider = positionProvider;
            $composer2.startReplaceGroup(343409615);
            ComposerKt.sourceInformation($composer2, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(toolbar);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return MinisMarkdownTextToolbarKt.MinisMarkdownTextToolbarHost$lambda$4$lambda$3(toolbar);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            AndroidPopup_androidKt.Popup(floatingToolbarPositionProvider, (Function0) it$iv3, new PopupProperties(false, true, true, false, 8, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-849579351, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt.MinisMarkdownTextToolbarHost.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C323@14083L11,331@14398L11,333@14470L6891,324@14124L7237:MinisMarkdownTextToolbar.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-849579351, $changed2, -1, "com.openminis.app.ui.chat.MinisMarkdownTextToolbarHost.<anonymous> (MinisMarkdownTextToolbar.kt:323)");
                        }
                        long barColor = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh-0d7_KjU();
                        SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), barColor, 0L, Dp.constructor-impl(3), Dp.constructor-impl(8), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float) 0.5d), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(1895223982, true, new AnonymousClass1(barColor, state, toolbar), $composer3, 54), $composer3, 12804096, 9);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1, reason: invalid class name */
                /* JADX INFO: compiled from: MinisMarkdownTextToolbar.kt */
                @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
                    final /* synthetic */ long $barColor;
                    final /* synthetic */ MinisMarkdownTextToolbar.ToolbarState $state;
                    final /* synthetic */ MinisMarkdownTextToolbar $toolbar;

                    AnonymousClass1(long j, MinisMarkdownTextToolbar.ToolbarState toolbarState, MinisMarkdownTextToolbar minisMarkdownTextToolbar) {
                        this.$barColor = j;
                        this.$state = toolbarState;
                        this.$toolbar = minisMarkdownTextToolbar;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer, int $changed) {
                        Function0 factory$iv$iv$iv;
                        ComposerKt.sourceInformation($composer, "C342@15113L21,343@15147L6204:MinisMarkdownTextToolbar.kt#6dln9g");
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1895223982, $changed, -1, "com.openminis.app.ui.chat.MinisMarkdownTextToolbarHost.<anonymous>.<anonymous> (MinisMarkdownTextToolbar.kt:342)");
                        }
                        ScrollState toolbarScroll = ScrollKt.rememberScrollState(0, $composer, 0, 1);
                        Modifier modifier$iv = ScrollKt.horizontalScroll$default(SizeKt.height-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), this.$barColor, (Shape) null, 2, (Object) null), Dp.constructor-impl(40)), toolbarScroll, false, (FlingBehavior) null, false, 14, (Object) null);
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                        final MinisMarkdownTextToolbar.ToolbarState toolbarState = this.$state;
                        final MinisMarkdownTextToolbar minisMarkdownTextToolbar = this.$toolbar;
                        ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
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
                        ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        int i2 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 1801991196, "C351@15490L39,351@15531L106,351@15468L169:MinisMarkdownTextToolbar.kt#6dln9g");
                        String strStringResource = StringResources_androidKt.stringResource(R.string.selection_copy, $composer, 0);
                        $composer.startReplaceGroup(-1188800988);
                        ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(toolbarState) | $composer.changedInstance(minisMarkdownTextToolbar);
                        Object value$iv = $composer.rememberedValue();
                        if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                            value$iv = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$1$lambda$0(toolbarState, minisMarkdownTextToolbar);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        }
                        $composer.endReplaceGroup();
                        MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource, (Function0) value$iv, $composer, 0);
                        $composer.startReplaceGroup(-1188783727);
                        ComposerKt.sourceInformation($composer, "362@16112L16,364@16196L52,365@16272L116,363@16149L239");
                        if (minisMarkdownTextToolbar.getCanAddToInput$app_githubDebug()) {
                            MinisMarkdownTextToolbarKt.ToolbarDivider($composer, 0);
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.selection_add_to_chat_input, $composer, 0);
                            $composer.startReplaceGroup(-1188777266);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changedInstance(minisMarkdownTextToolbar);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda3
                                    public final Object invoke() {
                                        return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$3$lambda$2(minisMarkdownTextToolbar);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource2, (Function0) it$iv, $composer, 0);
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1188769986);
                        ComposerKt.sourceInformation($composer, "372@16545L16,373@16604L44,373@16650L118,373@16582L186");
                        if (minisMarkdownTextToolbar.getCanSearchInChat$app_githubDebug()) {
                            MinisMarkdownTextToolbarKt.ToolbarDivider($composer, 0);
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.chat_search_in_chat, $composer, 0);
                            $composer.startReplaceGroup(-1188765168);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                            boolean invalid$iv3 = $composer.changedInstance(minisMarkdownTextToolbar);
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv3 || it$iv2 == Composer.Companion.getEmpty()) {
                                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda4
                                    public final Object invoke() {
                                        return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$5$lambda$4(minisMarkdownTextToolbar);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                                it$iv2 = value$iv3;
                            }
                            $composer.endReplaceGroup();
                            MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource3, (Function0) it$iv2, $composer, 0);
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1188748728);
                        ComposerKt.sourceInformation($composer, "384@17205L16,386@17289L45,387@17358L115,385@17242L231");
                        if (minisMarkdownTextToolbar.getCanReadAloud$app_githubDebug()) {
                            MinisMarkdownTextToolbarKt.ToolbarDivider($composer, 0);
                            String strStringResource4 = StringResources_androidKt.stringResource(R.string.selection_read_aloud, $composer, 0);
                            $composer.startReplaceGroup(-1188742515);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                            boolean invalid$iv4 = $composer.changedInstance(minisMarkdownTextToolbar);
                            Object it$iv3 = $composer.rememberedValue();
                            if (invalid$iv4 || it$iv3 == Composer.Companion.getEmpty()) {
                                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda5
                                    public final Object invoke() {
                                        return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$7$lambda$6(minisMarkdownTextToolbar);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv4);
                                it$iv3 = value$iv4;
                            }
                            $composer.endReplaceGroup();
                            MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource4, (Function0) it$iv3, $composer, 0);
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1188726548);
                        ComposerKt.sourceInformation($composer, "398@17902L16,400@17986L50,401@18060L110,399@17939L231");
                        if (minisMarkdownTextToolbar.getCanReadFromStart$app_githubDebug()) {
                            MinisMarkdownTextToolbarKt.ToolbarDivider($composer, 0);
                            String strStringResource5 = StringResources_androidKt.stringResource(R.string.selection_read_from_start, $composer, 0);
                            $composer.startReplaceGroup(-1188720056);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                            boolean invalid$iv5 = $composer.changedInstance(minisMarkdownTextToolbar);
                            Object it$iv4 = $composer.rememberedValue();
                            if (invalid$iv5 || it$iv4 == Composer.Companion.getEmpty()) {
                                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda6
                                    public final Object invoke() {
                                        return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$9$lambda$8(minisMarkdownTextToolbar);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv5);
                                it$iv4 = value$iv5;
                            }
                            $composer.endReplaceGroup();
                            MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource5, (Function0) it$iv4, $composer, 0);
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1188691793);
                        ComposerKt.sourceInformation($composer, "418@18973L16,419@19032L53,419@19087L109,419@19010L186,423@19217L16,424@19276L54,424@19332L109,424@19254L187,432@19777L16,433@19836L55,433@19893L110,433@19814L189");
                        if (toolbarState.getOriginatingMarkdown() != null) {
                            MinisMarkdownTextToolbarKt.ToolbarDivider($composer, 0);
                            String strStringResource6 = StringResources_androidKt.stringResource(R.string.selection_copy_full_markdown, $composer, 0);
                            $composer.startReplaceGroup(-1188687193);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                            boolean invalid$iv6 = $composer.changedInstance(minisMarkdownTextToolbar);
                            Object it$iv5 = $composer.rememberedValue();
                            if (invalid$iv6 || it$iv5 == Composer.Companion.getEmpty()) {
                                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda7
                                    public final Object invoke() {
                                        return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$11$lambda$10(minisMarkdownTextToolbar);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv6);
                                it$iv5 = value$iv6;
                            }
                            $composer.endReplaceGroup();
                            MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource6, (Function0) it$iv5, $composer, 0);
                            MinisMarkdownTextToolbarKt.ToolbarDivider($composer, 0);
                            String strStringResource7 = StringResources_androidKt.stringResource(R.string.selection_copy_full_rich_text, $composer, 0);
                            $composer.startReplaceGroup(-1188679353);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                            boolean invalid$iv7 = $composer.changedInstance(minisMarkdownTextToolbar);
                            Object it$iv6 = $composer.rememberedValue();
                            if (invalid$iv7 || it$iv6 == Composer.Companion.getEmpty()) {
                                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda8
                                    public final Object invoke() {
                                        return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$13$lambda$12(minisMarkdownTextToolbar);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv7);
                                it$iv6 = value$iv7;
                            }
                            $composer.endReplaceGroup();
                            MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource7, (Function0) it$iv6, $composer, 0);
                            MinisMarkdownTextToolbarKt.ToolbarDivider($composer, 0);
                            String strStringResource8 = StringResources_androidKt.stringResource(R.string.selection_copy_full_plain_text, $composer, 0);
                            $composer.startReplaceGroup(-1188661400);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                            boolean invalid$iv8 = $composer.changedInstance(minisMarkdownTextToolbar);
                            Object it$iv7 = $composer.rememberedValue();
                            if (invalid$iv8 || it$iv7 == Composer.Companion.getEmpty()) {
                                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda9
                                    public final Object invoke() {
                                        return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$15$lambda$14(minisMarkdownTextToolbar);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv8);
                                it$iv7 = value$iv8;
                            }
                            $composer.endReplaceGroup();
                            MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource8, (Function0) it$iv7, $composer, 0);
                        }
                        $composer.endReplaceGroup();
                        SelectionController selectionController = minisMarkdownTextToolbar.getSelectionController();
                        final SelectionController.TableActions tableActions = selectionController != null ? selectionController.selectionTableActions() : null;
                        $composer.startReplaceGroup(-1188644192);
                        ComposerKt.sourceInformation($composer, "444@20465L16,445@20524L50,445@20576L119,445@20502L193,449@20716L16,450@20775L56,450@20833L116,450@20753L196");
                        if (tableActions != null) {
                            MinisMarkdownTextToolbarKt.ToolbarDivider($composer, 0);
                            String strStringResource9 = StringResources_androidKt.stringResource(R.string.markdown_table_copy_table, $composer, 0);
                            $composer.startReplaceGroup(-1188639535);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                            boolean invalid$iv9 = $composer.changed(tableActions) | $composer.changedInstance(minisMarkdownTextToolbar);
                            Object it$iv8 = $composer.rememberedValue();
                            if (invalid$iv9 || it$iv8 == Composer.Companion.getEmpty()) {
                                Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda10
                                    public final Object invoke() {
                                        return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$17$lambda$16(tableActions, minisMarkdownTextToolbar);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv9);
                                it$iv8 = value$iv9;
                            }
                            $composer.endReplaceGroup();
                            MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource9, (Function0) it$iv8, $composer, 0);
                            MinisMarkdownTextToolbarKt.ToolbarDivider($composer, 0);
                            String strStringResource10 = StringResources_androidKt.stringResource(R.string.markdown_table_copy_table_image, $composer, 0);
                            $composer.startReplaceGroup(-1188631314);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                            boolean invalid$iv10 = $composer.changed(tableActions) | $composer.changedInstance(minisMarkdownTextToolbar);
                            Object it$iv9 = $composer.rememberedValue();
                            if (invalid$iv10 || it$iv9 == Composer.Companion.getEmpty()) {
                                Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda1
                                    public final Object invoke() {
                                        return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$19$lambda$18(tableActions, minisMarkdownTextToolbar);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv10);
                                it$iv9 = value$iv10;
                            }
                            $composer.endReplaceGroup();
                            MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource10, (Function0) it$iv9, $composer, 0);
                        }
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1188623951);
                        ComposerKt.sourceInformation($composer, "457@21106L16,458@21165L46,458@21213L106,458@21143L176");
                        if (minisMarkdownTextToolbar.getCanShareChat$app_githubDebug()) {
                            MinisMarkdownTextToolbarKt.ToolbarDivider($composer, 0);
                            String strStringResource11 = StringResources_androidKt.stringResource(R.string.chat_share_share_chat, $composer, 0);
                            $composer.startReplaceGroup(-1188619164);
                            ComposerKt.sourceInformation($composer, "CC(remember):MinisMarkdownTextToolbar.kt#9igjgp");
                            boolean invalid$iv11 = $composer.changedInstance(minisMarkdownTextToolbar);
                            Object it$iv10 = $composer.rememberedValue();
                            if (invalid$iv11 || it$iv10 == Composer.Companion.getEmpty()) {
                                Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$MinisMarkdownTextToolbarHost$3$1$$ExternalSyntheticLambda2
                                    public final Object invoke() {
                                        return MinisMarkdownTextToolbarKt.AnonymousClass3.AnonymousClass1.invoke$lambda$22$lambda$21$lambda$20(minisMarkdownTextToolbar);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv11);
                                it$iv10 = value$iv11;
                            }
                            $composer.endReplaceGroup();
                            MinisMarkdownTextToolbarKt.ToolbarButton(strStringResource11, (Function0) it$iv10, $composer, 0);
                        }
                        $composer.endReplaceGroup();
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
                    public static final Unit invoke$lambda$22$lambda$1$lambda$0(MinisMarkdownTextToolbar.ToolbarState $state, MinisMarkdownTextToolbar $toolbar) {
                        Function0<Unit> onCopyRequested = $state.getOnCopyRequested();
                        if (onCopyRequested != null) {
                            onCopyRequested.invoke();
                        }
                        $toolbar.hide();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$3$lambda$2(MinisMarkdownTextToolbar $toolbar) {
                        $toolbar.addSelectionToInput$app_githubDebug();
                        $toolbar.hide();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$5$lambda$4(MinisMarkdownTextToolbar $toolbar) {
                        $toolbar.searchSelectionInChat$app_githubDebug();
                        $toolbar.hide();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$7$lambda$6(MinisMarkdownTextToolbar $toolbar) {
                        $toolbar.readAloudSelection$app_githubDebug();
                        $toolbar.hide();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$9$lambda$8(MinisMarkdownTextToolbar $toolbar) {
                        $toolbar.readFromStart$app_githubDebug();
                        $toolbar.hide();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$11$lambda$10(MinisMarkdownTextToolbar $toolbar) {
                        $toolbar.copyMarkdown$app_githubDebug();
                        $toolbar.hide();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$13$lambda$12(MinisMarkdownTextToolbar $toolbar) {
                        $toolbar.copyRichText$app_githubDebug();
                        $toolbar.hide();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$15$lambda$14(MinisMarkdownTextToolbar $toolbar) {
                        $toolbar.copyPlainText$app_githubDebug();
                        $toolbar.hide();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$17$lambda$16(SelectionController.TableActions $tableActions, MinisMarkdownTextToolbar $toolbar) {
                        $tableActions.getCopyTableMarkdown().invoke();
                        $toolbar.hide();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$19$lambda$18(SelectionController.TableActions $tableActions, MinisMarkdownTextToolbar $toolbar) {
                        $tableActions.getCopyTableImage().invoke();
                        $toolbar.hide();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$22$lambda$21$lambda$20(MinisMarkdownTextToolbar $toolbar) {
                        $toolbar.hide();
                        $toolbar.shareChat$app_githubDebug();
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, 3456, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return MinisMarkdownTextToolbarKt.MinisMarkdownTextToolbarHost$lambda$5(toolbar, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisMarkdownTextToolbarHost$lambda$4$lambda$3(MinisMarkdownTextToolbar $toolbar) {
        $toolbar.hide();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ToolbarButton(final String label, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-2037394177);
        ComposerKt.sourceInformation($composer3, "C(ToolbarButton)478@21925L10,479@21978L11,476@21867L317:MinisMarkdownTextToolbar.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2037394177, $dirty2, -1, "com.openminis.app.ui.chat.ToolbarButton (MinisMarkdownTextToolbar.kt:469)");
            }
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(label, PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(Modifier.Companion, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(10)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelLarge(), $composer2, $dirty2 & 14, 3456, 53240);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return MinisMarkdownTextToolbarKt.ToolbarButton$lambda$6(label, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ToolbarDivider(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1910436725);
        ComposerKt.sourceInformation($composer2, "C(ToolbarDivider)495@22400L11,490@22235L218:MinisMarkdownTextToolbar.kt#6dln9g");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1910436725, $changed, -1, "com.openminis.app.ui.chat.ToolbarDivider (MinisMarkdownTextToolbar.kt:489)");
            }
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.width-3ABfNKs(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 1, (Object) null), Dp.constructor-impl((float) 0.5d)), 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.MinisMarkdownTextToolbarKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return MinisMarkdownTextToolbarKt.ToolbarDivider$lambda$7($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final IntRect toIntRectRounded(Rect $this$toIntRectRounded) {
        return new IntRect((int) $this$toIntRectRounded.getLeft(), (int) $this$toIntRectRounded.getTop(), (int) $this$toIntRectRounded.getRight(), (int) $this$toIntRectRounded.getBottom());
    }
}
