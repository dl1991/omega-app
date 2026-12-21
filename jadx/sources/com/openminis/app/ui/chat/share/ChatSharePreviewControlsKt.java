package com.openminis.app.ui.chat.share;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextKt;
import androidx.compose.foundation.text.TextAutoSize;
import androidx.compose.foundation.text.TextAutoSizeDefaults;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.outlined.DescriptionKt;
import androidx.compose.material.icons.outlined.ImageKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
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
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.theme.ChatPalette;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ChatSharePreviewControls.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aI\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00030\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u000e\u001aW\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00030\tH\u0003¢\u0006\u0002\u0010\u001a\u001a5\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u001f\u001a\u001b\u0010 \u001a\u00020\u00032\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0001¢\u0006\u0002\u0010$\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006%²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020'X\u008a\u0084\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0007X\u008a\u008e\u0002"}, d2 = {"FORMAT_SWITCH_CLEARANCE", "", "ChatShareFormatSwitch", "", "format", "Lcom/openminis/app/ui/chat/share/ChatExportOptions$Format;", "imageUnavailable", "", "onSelect", "Lkotlin/Function1;", "onBlockedImage", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/openminis/app/ui/chat/share/ChatExportOptions$Format;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "FormatSegment", "value", ChatSearchUnits.TITLE, "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", UiStates.SELECTED, "blocked", "onClick", "onFrame", "Lcom/openminis/app/ui/chat/share/SegmentFrame;", "(Lcom/openminis/app/ui/chat/share/ChatExportOptions$Format;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ChatShareToast", "message", "Lcom/openminis/app/ui/chat/share/ChatShareToastMessage;", "onDone", "(Lcom/openminis/app/ui/chat/share/ChatShareToastMessage;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ChatShareControlStrip", "items", "", "Lcom/openminis/app/ui/chat/share/ChatShareControl;", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "pillX", "Landroidx/compose/ui/unit/Dp;", "pillW", "shown", "visible"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatSharePreviewControlsKt {
    public static final float FORMAT_SWITCH_CLEARANCE = 56.0f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareControlStrip$lambda$36(List list, int i, Composer composer, int i2) {
        ChatShareControlStrip(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareFormatSwitch$lambda$17(ChatExportOptions.Format format, boolean z, Function1 function1, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ChatShareFormatSwitch(format, z, function1, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareToast$lambda$30(ChatShareToastMessage chatShareToastMessage, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ChatShareToast(chatShareToastMessage, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormatSegment$lambda$22(ChatExportOptions.Format format, String str, ImageVector imageVector, boolean z, boolean z2, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        FormatSegment(format, str, imageVector, z, z2, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0345  */
    /* JADX WARN: Code duplicated, block: B:118:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:121:0x0475  */
    /* JADX WARN: Code duplicated, block: B:124:0x0481  */
    /* JADX WARN: Code duplicated, block: B:125:0x0487  */
    /* JADX WARN: Code duplicated, block: B:136:0x052f  */
    /* JADX WARN: Code duplicated, block: B:137:0x0532  */
    /* JADX WARN: Code duplicated, block: B:140:0x0546  */
    /* JADX WARN: Code duplicated, block: B:141:0x0549  */
    /* JADX WARN: Code duplicated, block: B:144:0x0552  */
    /* JADX WARN: Code duplicated, block: B:145:0x0555  */
    /* JADX WARN: Code duplicated, block: B:148:0x055c  */
    /* JADX WARN: Code duplicated, block: B:149:0x055f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0567  */
    /* JADX WARN: Code duplicated, block: B:153:0x056a  */
    /* JADX WARN: Code duplicated, block: B:164:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:165:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:168:0x061a  */
    /* JADX WARN: Code duplicated, block: B:169:0x061d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0630  */
    /* JADX WARN: Code duplicated, block: B:173:0x0633  */
    /* JADX WARN: Code duplicated, block: B:176:0x063a  */
    /* JADX WARN: Code duplicated, block: B:177:0x063d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0644  */
    /* JADX WARN: Code duplicated, block: B:181:0x0647  */
    /* JADX WARN: Code duplicated, block: B:184:0x064f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0652  */
    /* JADX WARN: Code duplicated, block: B:192:0x066d  */
    /* JADX WARN: Code duplicated, block: B:195:0x069e  */
    /* JADX WARN: Code duplicated, block: B:199:0x06f1  */
    public static final void ChatShareFormatSwitch(final ChatExportOptions.Format format, final boolean imageUnavailable, final Function1<? super ChatExportOptions.Format, Unit> onSelect, final Function0<Unit> onBlockedImage, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        int $changed$iv;
        int compositeKeyHash$iv$iv;
        Composer $composer2;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean invalid$iv;
        Object it$iv;
        Object value$iv;
        final SnapshotStateMap frames;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean invalid$iv2;
        Object it$iv2;
        Object it$iv3;
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(onBlockedImage, "onBlockedImage");
        Composer $composer3 = $composer.startRestartGroup(-1565949081);
        ComposerKt.sourceInformation($composer3, "C(ChatShareFormatSwitch)P(!2,4,3)80@3534L7,81@3573L7,90@3894L72,92@4015L123,93@4156L127,96@4389L11,96@4424L11,97@4499L552,94@4288L2140:ChatSharePreviewControls.kt#nvadn7");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(format) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(imageUnavailable) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onSelect) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onBlockedImage) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            modifier2 = modifier;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $dirty = $dirty;
            $composer2 = $composer3;
        } else {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1565949081, $dirty, -1, "com.openminis.app.ui.chat.share.ChatShareFormatSwitch (ChatSharePreviewControls.kt:79)");
            }
            ProvidableCompositionLocal<ChatPalette> localChatPalette = ChatColorsKt.getLocalChatPalette();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localChatPalette);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ChatPalette palette = (ChatPalette) objConsume;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Density density = (Density) objConsume2;
            $composer3.startReplaceGroup(-141937671);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateMapOf();
                $composer3.updateRememberedValue(value$iv2);
                it$iv4 = value$iv2;
            }
            SnapshotStateMap frames2 = (SnapshotStateMap) it$iv4;
            $composer3.endReplaceGroup();
            SegmentFrame frame = (SegmentFrame) frames2.get(format);
            State<Dp> stateM143animateDpAsStateAjpBEmI = AnimateAsStateKt.m143animateDpAsStateAjpBEmI(density.mo418toDpu2uoSUM(frame != null ? frame.getX() : 0.0f), AnimationSpecKt.spring$default(0.8f, 500.0f, null, 4, null), "pillX", null, $composer3, 432, 8);
            State<Dp> stateM143animateDpAsStateAjpBEmI2 = AnimateAsStateKt.m143animateDpAsStateAjpBEmI(density.mo418toDpu2uoSUM(frame != null ? frame.getWidth() : 0.0f), AnimationSpecKt.spring$default(0.8f, 500.0f, null, 4, null), "pillW", null, $composer3, 432, 8);
            Modifier modifierM11010chatShareFloatingSurface0YGnOg8 = ChatShareSelectionScreenKt.m11010chatShareFloatingSurface0YGnOg8(modifier3, palette.isDark(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface(), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface());
            Boolean boolValueOf = Boolean.valueOf(imageUnavailable);
            $composer3.startReplaceGroup(-141917831);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            boolean invalid$iv3 = (($dirty & 7168) == 2048) | (($dirty & 112) == 32) | (($dirty & 14) == 4) | (($dirty & 896) == 256);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (PointerInputEventHandler) new ChatSharePreviewControlsKt$ChatShareFormatSwitch$1$1(imageUnavailable, onBlockedImage, format, onSelect);
                $composer3.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(SuspendingPointerInputFilterKt.pointerInput(modifierM11010chatShareFloatingSurface0YGnOg8, format, boolValueOf, (PointerInputEventHandler) it$iv5), Dp.m7946constructorimpl(3));
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier4 = modifier3;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor2;
                $composer3.createNode(function0);
            } else {
                function0 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1454031909, "C124@5593L829:ChatSharePreviewControls.kt#nvadn7");
                $composer3.startReplaceGroup(-1061475240);
                ComposerKt.sourceInformation($composer3, "114@5129L445");
                if (frame != null) {
                    Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, ChatShareFormatSwitch$lambda$2(stateM143animateDpAsStateAjpBEmI), 0.0f, 2, null), ChatShareFormatSwitch$lambda$4(stateM143animateDpAsStateAjpBEmI2)), Dp.m7944boximpl(density.mo418toDpu2uoSUM(frame.getHeight())).m7960unboximpl());
                    float fM7946constructorimpl = Dp.m7946constructorimpl(3);
                    RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                    long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                    long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f);
                    long jM5229getBlack0d7_KjU2 = Color.INSTANCE.m5229getBlack0d7_KjU();
                    Modifier modifierClip = ClipKt.clip(ShadowKt.m4806shadows4CzXII$default(modifierM873height3ABfNKs, fM7946constructorimpl, circleShape, false, jM5201copywmQWz5c, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU2) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU2) : 0.0f), 4, null), RoundedCornerShapeKt.getCircleShape());
                    long jM12725getBackground0d7_KjU = palette.m12725getBackground0d7_KjU();
                    $changed$iv = 0;
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM12725getBackground0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12725getBackground0d7_KjU) : 0.9f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12725getBackground0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12725getBackground0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12725getBackground0d7_KjU) : 0.0f), null, 2, null), $composer3, 0);
                } else {
                    $changed$iv = 0;
                }
                $composer3.endReplaceGroup();
                int $changed$iv2 = $changed$iv;
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, (($changed$iv2 >> 3) & 14) | (($changed$iv2 >> 3) & 112));
                int $changed$iv$iv2 = ($changed$iv2 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                $composer2 = $composer3;
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i6 = (($changed$iv2 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 874837523, "C126@5674L46,129@5883L42,130@5953L47,125@5611L404,133@6089L39,136@6284L40,137@6352L45,132@6028L384:ChatSharePreviewControls.kt#nvadn7");
                ChatExportOptions.Format format2 = ChatExportOptions.Format.IMAGE;
                String strStringResource = StringResources_androidKt.stringResource(R.string.chat_share_long_image, $composer3, 0);
                ImageVector image = ImageKt.getImage(Icons.Outlined.INSTANCE);
                if (format == ChatExportOptions.Format.IMAGE) {
                    z = true;
                } else {
                    z = false;
                }
                $composer3.startReplaceGroup(-1218697479);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
                if (($dirty & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z11 = z2 | z3;
                if (($dirty & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z12 = z11 | z4;
                if (($dirty & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                invalid$iv = z12 | z5;
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatSharePreviewControlsKt.ChatShareFormatSwitch$lambda$16$lambda$15$lambda$8$lambda$7(imageUnavailable, onBlockedImage, format, onSelect);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                }
                Function0 function2 = (Function0) it$iv;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1218695234);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
                value$iv = $composer3.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    frames = frames2;
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatSharePreviewControlsKt.ChatShareFormatSwitch$lambda$16$lambda$15$lambda$10$lambda$9(frames, (SegmentFrame) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    frames = frames2;
                }
                $composer3.endReplaceGroup();
                FormatSegment(format2, strStringResource, image, z, imageUnavailable, function2, (Function1) value$iv, $composer3, (($dirty << 9) & 57344) | 1572870);
                ChatExportOptions.Format format3 = ChatExportOptions.Format.PDF;
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.chat_share_pdf, $composer3, 0);
                ImageVector description = DescriptionKt.getDescription(Icons.Outlined.INSTANCE);
                if (format == ChatExportOptions.Format.PDF) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                $composer3.startReplaceGroup(-1218684649);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
                if (($dirty & 112) == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (($dirty & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                boolean z13 = z8 | z7;
                if (($dirty & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z14 = z13 | z9;
                if (($dirty & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                invalid$iv2 = z14 | z10;
                it$iv2 = $composer3.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatSharePreviewControlsKt.ChatShareFormatSwitch$lambda$16$lambda$15$lambda$12$lambda$11(imageUnavailable, onBlockedImage, format, onSelect);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    it$iv2 = value$iv5;
                }
                Function0 function3 = (Function0) it$iv2;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1218682468);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatSharePreviewControlsKt.ChatShareFormatSwitch$lambda$16$lambda$15$lambda$14$lambda$13(frames, (SegmentFrame) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    it$iv3 = value$iv6;
                }
                $composer3.endReplaceGroup();
                FormatSegment(format3, strStringResource2, description, z6, false, function3, (Function1) it$iv3, $composer3, 1597446);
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
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1454031909, "C124@5593L829:ChatSharePreviewControls.kt#nvadn7");
            $composer3.startReplaceGroup(-1061475240);
            ComposerKt.sourceInformation($composer3, "114@5129L445");
            if (frame != null) {
                Modifier modifierM873height3ABfNKs2 = SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, ChatShareFormatSwitch$lambda$2(stateM143animateDpAsStateAjpBEmI), 0.0f, 2, null), ChatShareFormatSwitch$lambda$4(stateM143animateDpAsStateAjpBEmI2)), Dp.m7944boximpl(density.mo418toDpu2uoSUM(frame.getHeight())).m7960unboximpl());
                float fM7946constructorimpl2 = Dp.m7946constructorimpl(3);
                RoundedCornerShape circleShape2 = RoundedCornerShapeKt.getCircleShape();
                long jM5229getBlack0d7_KjU3 = Color.INSTANCE.m5229getBlack0d7_KjU();
                long jM5201copywmQWz5c2 = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU3) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU3) : 0.0f);
                long jM5229getBlack0d7_KjU4 = Color.INSTANCE.m5229getBlack0d7_KjU();
                Modifier modifierClip2 = ClipKt.clip(ShadowKt.m4806shadows4CzXII$default(modifierM873height3ABfNKs2, fM7946constructorimpl2, circleShape2, false, jM5201copywmQWz5c2, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU4) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU4) : 0.0f), 4, null), RoundedCornerShapeKt.getCircleShape());
                long jM12725getBackground0d7_KjU2 = palette.m12725getBackground0d7_KjU();
                $changed$iv = 0;
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(jM12725getBackground0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12725getBackground0d7_KjU2) : 0.9f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12725getBackground0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12725getBackground0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12725getBackground0d7_KjU2) : 0.0f), null, 2, null), $composer3, 0);
            } else {
                $changed$iv = 0;
            }
            $composer3.endReplaceGroup();
            int $changed$iv3 = $changed$iv;
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, (($changed$iv3 >> 3) & 14) | (($changed$iv3 >> 3) & 112));
            int $changed$iv$iv3 = ($changed$iv3 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            $composer2 = $composer3;
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor;
                $composer3.createNode(function1);
            } else {
                function1 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i10 = (($changed$iv3 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 874837523, "C126@5674L46,129@5883L42,130@5953L47,125@5611L404,133@6089L39,136@6284L40,137@6352L45,132@6028L384:ChatSharePreviewControls.kt#nvadn7");
            ChatExportOptions.Format format4 = ChatExportOptions.Format.IMAGE;
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.chat_share_long_image, $composer3, 0);
            ImageVector image2 = ImageKt.getImage(Icons.Outlined.INSTANCE);
            if (format == ChatExportOptions.Format.IMAGE) {
                z = true;
            } else {
                z = false;
            }
            $composer3.startReplaceGroup(-1218697479);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            if (($dirty & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (($dirty & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z15 = z2 | z3;
            if (($dirty & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z16 = z15 | z4;
            if (($dirty & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            invalid$iv = z16 | z5;
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatSharePreviewControlsKt.ChatShareFormatSwitch$lambda$16$lambda$15$lambda$8$lambda$7(imageUnavailable, onBlockedImage, format, onSelect);
                }
            };
            $composer3.updateRememberedValue(value$iv7);
            it$iv = value$iv7;
            Function0 function4 = (Function0) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1218695234);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            value$iv = $composer3.rememberedValue();
            if (value$iv == Composer.INSTANCE.getEmpty()) {
                frames = frames2;
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatSharePreviewControlsKt.ChatShareFormatSwitch$lambda$16$lambda$15$lambda$10$lambda$9(frames, (SegmentFrame) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                frames = frames2;
            }
            $composer3.endReplaceGroup();
            FormatSegment(format4, strStringResource3, image2, z, imageUnavailable, function4, (Function1) value$iv, $composer3, (($dirty << 9) & 57344) | 1572870);
            ChatExportOptions.Format format5 = ChatExportOptions.Format.PDF;
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.chat_share_pdf, $composer3, 0);
            ImageVector description2 = DescriptionKt.getDescription(Icons.Outlined.INSTANCE);
            if (format == ChatExportOptions.Format.PDF) {
                z6 = true;
            } else {
                z6 = false;
            }
            $composer3.startReplaceGroup(-1218684649);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            if (($dirty & 112) == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (($dirty & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            boolean z17 = z8 | z7;
            if (($dirty & 14) == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z18 = z17 | z9;
            if (($dirty & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            invalid$iv2 = z18 | z10;
            it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2) {
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatSharePreviewControlsKt.ChatShareFormatSwitch$lambda$16$lambda$15$lambda$12$lambda$11(imageUnavailable, onBlockedImage, format, onSelect);
                    }
                };
                $composer3.updateRememberedValue(value$iv8);
                it$iv2 = value$iv8;
            } else {
                Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatSharePreviewControlsKt.ChatShareFormatSwitch$lambda$16$lambda$15$lambda$12$lambda$11(imageUnavailable, onBlockedImage, format, onSelect);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv2 = value$iv9;
            }
            Function0 function5 = (Function0) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1218682468);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatSharePreviewControlsKt.ChatShareFormatSwitch$lambda$16$lambda$15$lambda$14$lambda$13(frames, (SegmentFrame) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv10);
                it$iv3 = value$iv10;
            }
            $composer3.endReplaceGroup();
            FormatSegment(format5, strStringResource4, description2, z6, false, function5, (Function1) it$iv3, $composer3, 1597446);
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
            final Modifier modifier5 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatSharePreviewControlsKt.ChatShareFormatSwitch$lambda$17(format, imageUnavailable, onSelect, onBlockedImage, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatShareFormatSwitch$select(boolean $imageUnavailable, Function0<Unit> function0, ChatExportOptions.Format $format, Function1<? super ChatExportOptions.Format, Unit> function1, ChatExportOptions.Format value) {
        if (value == ChatExportOptions.Format.IMAGE && $imageUnavailable) {
            function0.invoke();
        } else if (value != $format) {
            function1.invoke(value);
        }
    }

    private static final float ChatShareFormatSwitch$lambda$2(State<Dp> state) {
        Object thisObj$iv = state.getValue();
        return ((Dp) thisObj$iv).m7960unboximpl();
    }

    private static final float ChatShareFormatSwitch$lambda$4(State<Dp> state) {
        Object thisObj$iv = state.getValue();
        return ((Dp) thisObj$iv).m7960unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareFormatSwitch$lambda$16$lambda$15$lambda$8$lambda$7(boolean $imageUnavailable, Function0 $onBlockedImage, ChatExportOptions.Format $format, Function1 $onSelect) {
        ChatShareFormatSwitch$select($imageUnavailable, $onBlockedImage, $format, $onSelect, ChatExportOptions.Format.IMAGE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareFormatSwitch$lambda$16$lambda$15$lambda$10$lambda$9(SnapshotStateMap $frames, SegmentFrame it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $frames.put(ChatExportOptions.Format.IMAGE, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareFormatSwitch$lambda$16$lambda$15$lambda$12$lambda$11(boolean $imageUnavailable, Function0 $onBlockedImage, ChatExportOptions.Format $format, Function1 $onSelect) {
        ChatShareFormatSwitch$select($imageUnavailable, $onBlockedImage, $format, $onSelect, ChatExportOptions.Format.PDF);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareFormatSwitch$lambda$16$lambda$15$lambda$14$lambda$13(SnapshotStateMap $frames, SegmentFrame it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $frames.put(ChatExportOptions.Format.PDF, it);
        return Unit.INSTANCE;
    }

    private static final void FormatSegment(final ChatExportOptions.Format value, final String title, final ImageVector icon, final boolean selected, final boolean blocked, final Function0<Unit> function0, final Function1<? super SegmentFrame, Unit> function1, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function2;
        Composer $composer2 = $composer.startRestartGroup(-1876058589);
        ComposerKt.sourceInformation($composer2, "C(FormatSegment)P(6,5,1,4)156@6862L11,162@7147L101,164@7323L39,158@6964L939:ChatSharePreviewControls.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(value) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(title) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(icon) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(selected) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changed(blocked) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 1048576 : 524288;
        }
        int $dirty2 = $dirty;
        if ((599187 & $dirty2) != 599186 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1876058589, $dirty2, -1, "com.openminis.app.ui.chat.share.FormatSegment (ChatSharePreviewControls.kt:155)");
            }
            long accent = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
            $composer2.startReplaceGroup(103065624);
            ComposerKt.sourceInformation($composer2, "157@6938L11");
            long color = selected ? accent : MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface();
            $composer2.endReplaceGroup();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(5));
            Modifier.Companion companion = Modifier.INSTANCE;
            $composer2.startReplaceGroup(103073632);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 3670016) == 1048576;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatSharePreviewControlsKt.FormatSegment$lambda$19$lambda$18(function1, (LayoutCoordinates) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifierClip = ClipKt.clip(OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) it$iv), RoundedCornerShapeKt.getCircleShape());
            $composer2.startReplaceGroup(103079202);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(AlphaKt.alpha(ClickableKt.m296clickableO2vRcR0(modifierClip, (MutableInteractionSource) it$iv2, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, function0), (value == ChatExportOptions.Format.IMAGE && blocked) ? 0.35f : 1.0f), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(7));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor;
                $composer2.createNode(function2);
            } else {
                function2 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 251140671, "C168@7567L84,169@7660L237:ChatSharePreviewControls.kt#nvadn7");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(15)), color, $composer2, (($dirty2 >> 6) & 14) | 432, 0);
            long sp = TextUnitKt.getSp(13);
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            TextKt.m3225Text4IGK_g(title, (Modifier) null, color, sp, (FontStyle) null, selected ? companion2.getSemiBold() : companion2.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 3072, 3456, 118738);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatSharePreviewControlsKt.FormatSegment$lambda$22(value, title, icon, selected, blocked, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormatSegment$lambda$19$lambda$18(Function1 $onFrame, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        long arg0$iv = LayoutCoordinatesKt.positionInParent(it);
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = it.mo6629getSizeYbymL2g();
        long arg0$iv3 = it.mo6629getSizeYbymL2g();
        $onFrame.invoke(new SegmentFrame(fIntBitsToFloat, (int) (arg0$iv2 >> 32), (int) (4294967295L & arg0$iv3)));
        return Unit.INSTANCE;
    }

    public static final void ChatShareToast(final ChatShareToastMessage message, final Function1<? super ChatShareToastMessage, Unit> onDone, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        Composer $composer3 = $composer.startRestartGroup(-517885475);
        ComposerKt.sourceInformation($composer3, "C(ChatShareToast)P(!1,2)189@8391L57,190@8468L34,191@8531L193,191@8507L217,207@9082L970,200@8729L1323:ChatSharePreviewControls.kt#nvadn7");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(message) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onDone) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            $composer2 = $composer3;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-517885475, $dirty2, -1, "com.openminis.app.ui.chat.share.ChatShareToast (ChatSharePreviewControls.kt:188)");
            }
            $composer3.startReplaceGroup(-1118039398);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState shown$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1118036957);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState visible$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1118034782);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
            Object value$iv3 = $composer3.rememberedValue();
            if (invalid$iv || value$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new ChatSharePreviewControlsKt$ChatShareToast$1$1(message, onDone, shown$delegate, visible$delegate, null);
                $composer3.updateRememberedValue(value$iv3);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(message, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv3, $composer3, $dirty2 & 14);
            $composer2 = $composer3;
            AnimatedVisibilityKt.AnimatedVisibility(ChatShareToast$lambda$27(visible$delegate), PaddingKt.m839paddingqDBjuR0$default(modifier3, Dp.m7946constructorimpl(24), 0.0f, Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(16), 2, null), EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(250, 0, r5, 6, r5), 0.0f, 2, r5), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(300, 0, r5, 6, r5), 0.0f, 2, 0), (String) null, ComposableLambdaKt.rememberComposableLambda(777038517, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt.ChatShareToast.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
                    invoke(animatedVisibilityScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    ComposerKt.sourceInformation($composer4, "C209@9143L903:ChatSharePreviewControls.kt#nvadn7");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(777038517, $changed2, -1, "com.openminis.app.ui.chat.share.ChatShareToast.<anonymous> (ChatSharePreviewControls.kt:208)");
                    }
                    ChatShareToastMessage m = ChatSharePreviewControlsKt.ChatShareToast$lambda$24(shown$delegate);
                    if (m == null) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                    Modifier modifierClip = ClipKt.clip(SizeKt.m894widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(520), 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM()));
                    long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                    Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.8f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), null, 2, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer4, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(constructor);
                    } else {
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i4 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1401504975, "C218@9567L224,224@9804L232:ChatSharePreviewControls.kt#nvadn7");
                    IconKt.m2682Iconww6aTOc(m.getInfo() ? InfoKt.getInfo(Icons.Filled.INSTANCE) : CheckCircleKt.getCheckCircle(Icons.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer4, 3504, 0);
                    TextKt.m3225Text4IGK_g(m.getText(), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3456, 3120, 120818);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer3, 200064, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatSharePreviewControlsKt.ChatShareToast$lambda$30(message, onDone, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ChatShareToastMessage ChatShareToast$lambda$24(MutableState<ChatShareToastMessage> mutableState) {
        MutableState<ChatShareToastMessage> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean ChatShareToast$lambda$27(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatShareToast$lambda$28(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void ChatShareControlStrip(final List<ChatShareControl> items, Composer $composer, final int $changed) {
        long color;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Intrinsics.checkNotNullParameter(items, "items");
        Composer $composer2 = $composer.startRestartGroup(-79176346);
        ComposerKt.sourceInformation($composer2, "C(ChatShareControlStrip)253@10797L11,256@10892L11,254@10821L1767:ChatSharePreviewControls.kt#nvadn7");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(items) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-79176346, $dirty, -1, "com.openminis.app.ui.chat.share.ChatShareControlStrip (ChatSharePreviewControls.kt:252)");
            }
            long accent = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
            Modifier modifier$iv = PaddingKt.m838paddingqDBjuR0(WindowInsetsPadding_androidKt.navigationBarsPadding(BackgroundKt.m260backgroundbw27NRU$default(Modifier.INSTANCE, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainer(), null, 2, null)), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(4));
            int $changed$iv = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            Modifier modifier$iv$iv = modifier$iv;
            int $i$f$Layout = 0;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Row = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            int i2 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changed2 = ((0 >> 6) & 112) | 6;
            RowScope $this$ChatShareControlStrip_u24lambda_u2435 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1326420697, "C:ChatSharePreviewControls.kt#nvadn7");
            $composer2.startReplaceGroup(511401564);
            ComposerKt.sourceInformation($composer2, "*262@11208L1364");
            Iterator<ChatShareControl> it = items.iterator();
            while (it.hasNext()) {
                final ChatShareControl item = it.next();
                Iterator<ChatShareControl> it2 = it;
                $composer2.startReplaceGroup(511401568);
                ComposerKt.sourceInformation($composer2, "261@11139L11");
                if (item.getActive()) {
                    color = accent;
                } else {
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    int $changed$iv2 = MaterialTheme.$stable;
                    color = materialTheme.getColorScheme($composer2, $changed$iv2).getOnSurface();
                }
                $composer2.endReplaceGroup();
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                int $changed$iv$iv$iv2 = $changed$iv$iv$iv;
                int i3 = i2;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
                int $changed3 = $changed2;
                int $changed$iv$iv2 = $changed$iv$iv;
                Modifier modifier$iv$iv2 = modifier$iv$iv;
                Modifier modifier$iv$iv3 = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m300clickableoSLSa3U(ClipKt.clip(RowScope.weight$default($this$ChatShareControlStrip_u24lambda_u2435, Modifier.INSTANCE, 1.0f, false, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, item.getOnClick()), 0.0f, Dp.m7946constructorimpl(6), 1, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerHorizontally, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv3);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = ((((432 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str2);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function0 = constructor2;
                    $composer2.createNode(function0);
                } else {
                    function0 = constructor2;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                int $i$f$Layout2 = $i$f$Layout;
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i4 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i5 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -508216437, "C271@11605L372,279@12027L531:ChatSharePreviewControls.kt#nvadn7");
                Modifier modifier$iv2 = SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(26));
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                String str3 = str;
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = ((((54 << 3) & 112) << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str2);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor3;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor3;
                    $composer2.useNode();
                }
                String str4 = str2;
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i7 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 83904325, "C276@11903L33,272@11703L256:ChatSharePreviewControls.kt#nvadn7");
                ImageVector icon = item.getIcon();
                Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20));
                $composer2.startReplaceGroup(-1105665889);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatSharePreviewControls.kt#9igjgp");
                boolean invalid$iv = $composer2.changed(item);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatSharePreviewControlsKt.ChatShareControlStrip$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(item, (GraphicsLayerScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                IconKt.m2682Iconww6aTOc(icon, (String) null, GraphicsLayerModifierKt.graphicsLayer(modifierM887size3ABfNKs, (Function1) it$iv), color, $composer2, 48, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                BasicTextKt.m1235BasicTextRWo7tUw(item.getLabel(), (Modifier) null, new TextStyle(color, TextUnitKt.getSp(11), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, TextAlign.INSTANCE.m7802getCentere0LSkKk(), 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null), (Function1<? super TextLayoutResult, Unit>) null, 0, false, 1, 0, (ColorProducer) null, TextAutoSize.INSTANCE.m1331StepBasedvU0ePk((4 & 1) != 0 ? TextAutoSizeDefaults.INSTANCE.m1333getMinFontSizeXSAIIZE() : TextUnitKt.getSp(8.8d), (4 & 2) != 0 ? TextAutoSizeDefaults.INSTANCE.m1332getMaxFontSizeXSAIIZE() : TextUnitKt.getSp(11), (4 & 4) != 0 ? TextUnitKt.getSp(0.25d) : 0L), $composer2, 1769472, 410);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $changed$iv$iv = $changed$iv$iv2;
                $changed2 = $changed3;
                modifier$iv$iv = modifier$iv$iv2;
                it = it2;
                $changed$iv = $changed$iv;
                $changed$iv$iv$iv = $changed$iv$iv$iv2;
                i2 = i3;
                $i$f$Layout = $i$f$Layout2;
                str = str3;
                str2 = str4;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.share.ChatSharePreviewControlsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatSharePreviewControlsKt.ChatShareControlStrip$lambda$36(items, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatShareControlStrip$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(ChatShareControl $item, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setRotationZ($item.getIconRotation());
        return Unit.INSTANCE;
    }
}
