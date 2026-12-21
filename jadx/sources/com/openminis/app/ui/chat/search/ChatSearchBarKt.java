package com.openminis.app.ui.chat.search;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import com.openminis.app.ui.theme.ChatColorsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatSearchBar.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes31.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"ChatSearchBar", "", "controller", "Lcom/openminis/app/ui/chat/search/ChatSearchController;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/openminis/app/ui/chat/search/ChatSearchController;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug"}, k = 2, mv = {2, VoiceCorrectionDb.SCHEMA_VERSION, 0}, xi = 48)
public final class ChatSearchBarKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSearchBar$lambda$22(ChatSearchController chatSearchController, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ChatSearchBar(chatSearchController, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void ChatSearchBar(final ChatSearchController controller, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Function0 factory$iv$iv$iv;
        Composer $composer2;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(controller, "controller");
        Composer $composer3 = $composer.startRestartGroup(-1921781753);
        ComposerKt.sourceInformation($composer3, "C(ChatSearchBar)79@3575L29,80@3649L85,80@3609L125,83@3757L48,86@3908L4832:ChatSearchBar.kt#togkyu");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(controller) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            Modifier modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1921781753, $dirty, -1, "com.openminis.app.ui.chat.search.ChatSearchBar (ChatSearchBar.kt:78)");
            }
            $composer3.startReplaceGroup(1653385948);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSearchBar.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new FocusRequester();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            FocusRequester focus = (FocusRequester) it$iv;
            $composer3.endReplaceGroup();
            Integer numValueOf = Integer.valueOf(controller.getFocusRequest());
            $composer3.startReplaceGroup(1653388372);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSearchBar.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new ChatSearchBarKt$ChatSearchBar$1$1(controller, focus, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2) it$iv2, $composer3, 0);
            final String placeholder = StringResources_androidKt.stringResource(R.string.chat_search_placeholder, $composer3, 0);
            String q = controller.getQuery();
            boolean hasQuery = ChatSearchMatcher.INSTANCE.normalizedQuery(q).length() > 0;
            Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null);
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            Modifier modifier4 = modifier3;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            boolean hasQuery2 = hasQuery;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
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
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1031507572, "C104@4773L10,101@4676L4058:ChatSearchBar.kt#togkyu");
            ChatSearchController.Notice n = controller.getNotice();
            $composer3.startReplaceGroup(1418744281);
            ComposerKt.sourceInformation($composer3, "*89@4084L203,94@4361L11,97@4496L10,88@4055L602");
            if (n != null) {
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(n == ChatSearchController.Notice.WRAPPED_TO_FIRST ? R.string.chat_search_wrapped_first : R.string.chat_search_wrapped_last, $composer3, 0), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(6), 7, (Object) null), ChatColorsKt.getChatColors($composer3, 0).getToolCapsuleBg-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), Dp.constructor-impl(12), Dp.constructor-impl(5)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131056);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(BackgroundKt.background-bw27NRU(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), ChatColorsKt.getChatColors($composer3, 0).getInputBg-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getCard-D9Ej5fM())), Dp.constructor-impl(12), 0.0f, Dp.constructor-impl(4), 0.0f, 10, (Object) null), Dp.constructor-impl(52));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope $this$ChatSearchBar_u24lambda_u2421_u24lambda_u2420 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1464616567, "C111@5109L10,109@5015L166,113@5194L28,114@5235L1194,168@8092L25,168@8071L235,171@8340L21,171@8319L229,174@8582L27,174@8561L163:ChatSearchBar.kt#togkyu");
            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), ChatColorsKt.getChatColors($composer3, 0).getSecondaryText-0d7_KjU(), $composer3, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$ChatSearchBar_u24lambda_u2421_u24lambda_u2420, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenterStart();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1331530357, "C122@5724L11,123@5807L11,128@6174L21,132@6360L36,120@5571L30,118@5488L927:ChatSearchBar.kt#togkyu");
            $composer3.startReplaceGroup(234141128);
            ComposerKt.sourceInformation($composer3, "116@5414L10,116@5370L83");
            if (q.length() == 0) {
                TextKt.Text--4IGK_g(placeholder, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 3072, 122866);
            }
            $composer3.endReplaceGroup();
            TextStyle textStyle = new TextStyle(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            int $changed$iv = MaterialTheme.$stable;
            Brush solidColor = new SolidColor(materialTheme.getColorScheme($composer3, $changed$iv).getPrimary-0d7_KjU(), (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getSearch-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            $composer3.startReplaceGroup(234167985);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSearchBar.kt#9igjgp");
            boolean invalid$iv2 = ($dirty & 14) == 4;
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.search.ChatSearchBarKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ChatSearchBarKt.ChatSearchBar$lambda$21$lambda$20$lambda$9$lambda$4$lambda$3(controller, (KeyboardActionScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer3.endReplaceGroup();
            KeyboardActions keyboardActions = new KeyboardActions((Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) it$iv3, (Function1) null, 47, (DefaultConstructorMarker) null);
            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), focus);
            $composer3.startReplaceGroup(234173952);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSearchBar.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(placeholder);
            Object value$iv4 = $composer3.rememberedValue();
            if (invalid$iv3 || value$iv4 == Composer.Companion.getEmpty()) {
                value$iv4 = new Function1() { // from class: com.openminis.app.ui.chat.search.ChatSearchBarKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj) {
                        return ChatSearchBarKt.ChatSearchBar$lambda$21$lambda$20$lambda$9$lambda$6$lambda$5(placeholder, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
            }
            $composer3.endReplaceGroup();
            Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifierFocusRequester, false, (Function1) value$iv4, 1, (Object) null);
            $composer3.startReplaceGroup(234148698);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSearchBar.kt#9igjgp");
            boolean invalid$iv4 = ($dirty & 14) == 4;
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.chat.search.ChatSearchBarKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj) {
                        return ChatSearchBarKt.ChatSearchBar$lambda$21$lambda$20$lambda$9$lambda$8$lambda$7(controller, (String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv4 = value$iv5;
            }
            $composer3.endReplaceGroup();
            BasicTextFieldKt.BasicTextField(q, (Function1) it$iv4, modifierSemantics$default, false, false, textStyle, keyboardOptions, keyboardActions, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, (Function3) null, $composer3, 102236160, 0, 48664);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(1892459363);
            ComposerKt.sourceInformation($composer3, "136@6501L30,136@6480L402");
            if (q.length() > 0) {
                $composer3.startReplaceGroup(1892460827);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatSearchBar.kt#9igjgp");
                boolean invalid$iv5 = ($dirty & 14) == 4;
                Object it$iv5 = $composer3.rememberedValue();
                if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.search.ChatSearchBarKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return ChatSearchBarKt.ChatSearchBar$lambda$21$lambda$20$lambda$11$lambda$10(controller);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    it$iv5 = value$iv6;
                }
                $composer3.endReplaceGroup();
                IconButtonKt.IconButton((Function0) it$iv5, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ChatSearchBarKt.INSTANCE.m65getLambda1$app_githubDebug(), $composer3, 196656, 28);
            }
            $composer3.endReplaceGroup();
            if (controller.isSearching()) {
                $composer3.startReplaceGroup(-1462799627);
                ComposerKt.sourceInformation($composer3, "146@6958L144");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(6), 0.0f, 2, (Object) null), Dp.constructor-impl(16)), 0L, Dp.constructor-impl(2), 0L, 0, $composer3, 390, 26);
                $composer3.endReplaceGroup();
                z = true;
                z2 = false;
            } else if (hasQuery2 && controller.getMatchCount() == 0) {
                $composer3.startReplaceGroup(-1462595523);
                ComposerKt.sourceInformation($composer3, "150@7187L47,151@7282L10,149@7161L232");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.chat_search_no_results, $composer3, 0), PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(4), 0.0f, 2, (Object) null), ChatColorsKt.getChatColors($composer3, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                $composer3.endReplaceGroup();
                z = true;
                z2 = false;
            } else if (hasQuery2) {
                $composer3.startReplaceGroup(-1462326133);
                ComposerKt.sourceInformation($composer3, "162@7815L10,163@7922L29,159@7687L287");
                Integer index = controller.getCurrentIndex();
                $composer3.startReplaceGroup(1892493272);
                ComposerKt.sourceInformation($composer3, "157@7556L80");
                final String a11y = index != null ? StringResources_androidKt.stringResource(R.string.chat_search_result_of, new Object[]{Integer.valueOf(index.intValue() + 1), Integer.valueOf(controller.getMatchCount())}, $composer3, 0) : "";
                $composer3.endReplaceGroup();
                String counterText = controller.getCounterText();
                long sp = TextUnitKt.getSp(13);
                long j = ChatColorsKt.getChatColors($composer3, 0).getSecondaryText-0d7_KjU();
                Modifier modifier5 = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(4), 0.0f, 2, (Object) null);
                $composer3.startReplaceGroup(1892506298);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatSearchBar.kt#9igjgp");
                boolean invalid$iv6 = $composer3.changed(a11y);
                Object it$iv6 = $composer3.rememberedValue();
                if (invalid$iv6 || it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.chat.search.ChatSearchBarKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return ChatSearchBarKt.ChatSearchBar$lambda$21$lambda$20$lambda$13$lambda$12(a11y, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv7);
                    it$iv6 = value$iv7;
                }
                $composer3.endReplaceGroup();
                z = true;
                z2 = false;
                TextKt.Text--4IGK_g(counterText, SemanticsModifierKt.semantics$default(modifier5, false, (Function1) it$iv6, 1, (Object) null), j, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131056);
                $composer3.endReplaceGroup();
            } else {
                z = true;
                z2 = false;
                $composer3.startReplaceGroup(-1461764475);
                $composer3.endReplaceGroup();
            }
            boolean canStep = controller.getMatchCount() > 0 ? z : z2;
            Modifier modifier6 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40));
            $composer3.startReplaceGroup(1892511734);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSearchBar.kt#9igjgp");
            boolean invalid$iv7 = ($dirty & 14) == 4 ? z : z2;
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.search.ChatSearchBarKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return ChatSearchBarKt.ChatSearchBar$lambda$21$lambda$20$lambda$15$lambda$14(controller);
                    }
                };
                $composer3.updateRememberedValue(value$iv8);
                it$iv7 = value$iv8;
            }
            $composer3.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv7, modifier6, canStep, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ChatSearchBarKt.INSTANCE.m66getLambda2$app_githubDebug(), $composer3, 196656, 24);
            Modifier modifier7 = SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40));
            $composer3.startReplaceGroup(1892519666);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSearchBar.kt#9igjgp");
            boolean invalid$iv8 = ($dirty & 14) == 4 ? z : z2;
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.search.ChatSearchBarKt$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return ChatSearchBarKt.ChatSearchBar$lambda$21$lambda$20$lambda$17$lambda$16(controller);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv8 = value$iv9;
            }
            $composer3.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv8, modifier7, canStep, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ChatSearchBarKt.INSTANCE.m67getLambda3$app_githubDebug(), $composer3, 196656, 24);
            $composer3.startReplaceGroup(1892527416);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSearchBar.kt#9igjgp");
            if (($dirty & 14) == 4) {
                z2 = z;
            }
            boolean invalid$iv9 = z2;
            Object it$iv9 = $composer3.rememberedValue();
            if (invalid$iv9 || it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.search.ChatSearchBarKt$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return ChatSearchBarKt.ChatSearchBar$lambda$21$lambda$20$lambda$19$lambda$18(controller);
                    }
                };
                $composer3.updateRememberedValue(value$iv10);
                it$iv9 = value$iv10;
            }
            $composer3.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv9, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ChatSearchBarKt.INSTANCE.m68getLambda4$app_githubDebug(), $composer3, 805306368, 510);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.search.ChatSearchBarKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return ChatSearchBarKt.ChatSearchBar$lambda$22(controller, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSearchBar$lambda$21$lambda$20$lambda$9$lambda$8$lambda$7(ChatSearchController $controller, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $controller.updateQuery(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSearchBar$lambda$21$lambda$20$lambda$9$lambda$4$lambda$3(ChatSearchController $controller, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        $controller.next();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSearchBar$lambda$21$lambda$20$lambda$9$lambda$6$lambda$5(String $placeholder, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $placeholder);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSearchBar$lambda$21$lambda$20$lambda$11$lambda$10(ChatSearchController $controller) {
        $controller.updateQuery("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSearchBar$lambda$21$lambda$20$lambda$13$lambda$12(String $a11y, SemanticsPropertyReceiver $this$semantics) {
        Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription($this$semantics, $a11y);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSearchBar$lambda$21$lambda$20$lambda$15$lambda$14(ChatSearchController $controller) {
        $controller.previous();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSearchBar$lambda$21$lambda$20$lambda$17$lambda$16(ChatSearchController $controller) {
        $controller.next();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatSearchBar$lambda$21$lambda$20$lambda$19$lambda$18(ChatSearchController $controller) {
        $controller.deactivate();
        return Unit.INSTANCE;
    }
}
