package com.openminis.app.ui.chat;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.Toast;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.InsertDriveFileKt;
import androidx.compose.material.icons.filled.BuildKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.ChevronLeftKt;
import androidx.compose.material.icons.filled.ChevronRightKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.ErrorKt;
import androidx.compose.material.icons.filled.KeyboardArrowUpKt;
import androidx.compose.material.icons.filled.KeyboardKt;
import androidx.compose.material.icons.filled.MicKt;
import androidx.compose.material3.AndroidMenu_androidKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import coil.compose.SingletonAsyncImageKt;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.scheduled.ScriptedToolTurn;
import com.openminis.app.tools.BrowserUseTool;
import com.openminis.app.ui.components.DecorativeAnimationKt;
import com.openminis.app.ui.settings.AppearanceScreenKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: ChatComposerWidgets.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000~\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0001¢\u0006\u0002\u0010\b\u001a.\u0010\t\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u000bH\u0001¢\u0006\u0002\u0010\f\u001aI\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0001¢\u0006\u0002\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001aU\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010 \u001a\u00020!2\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\"\u0010#\u001ax\u0010$\u001a\u00020\u00012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00150&2%\b\u0002\u0010'\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0004\u0012\u00020\u0001\u0018\u00010(2\b\b\u0002\u0010,\u001a\u00020-2\u0014\b\u0002\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010(2\u0014\b\u0002\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010(H\u0001¢\u0006\u0002\u00100\u001a7\u00101\u001a\u00020\u00012\u0006\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u0002030&2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00010(H\u0001¢\u0006\u0002\u00106¨\u00067²\u0006\u0010\u00108\u001a\b\u0012\u0004\u0012\u0002090&X\u008a\u0084\u0002²\u0006\u0016\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020<0;X\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u0004\u0018\u00010>X\u008a\u0084\u0002²\u0006\f\u0010?\u001a\u0004\u0018\u00010>X\u008a\u0084\u0002²\u0006\n\u0010@\u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010A\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010B\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"AttachmentChip", "", "attachment", "Lcom/openminis/app/ui/chat/InputAttachment;", "onRemove", "Lkotlin/Function0;", "onClick", "onLongClick", "(Lcom/openminis/app/ui/chat/InputAttachment;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "InputCircleButton", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "MicButton", "isRecording", "", "localeBadge", "", "isVoiceActive", "(ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "rememberChildLiveToolBlock", "Lcom/openminis/app/ui/chat/AssistantBlock;", "childSessionId", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/chat/AssistantBlock;", "GenericThumbContent", "block", "toolAccent", "Landroidx/compose/ui/graphics/Color;", "GenericThumbContent-RPmYEkk", "(Lcom/openminis/app/ui/chat/AssistantBlock;JLandroidx/compose/runtime/Composer;I)V", "ToolPreviewThumbnail", "fallbackImagePath", "punchThroughDepth", "", "ToolPreviewThumbnail-OadGlvw", "(Lcom/openminis/app/ui/chat/AssistantBlock;JLkotlin/jvm/functions/Function0;Ljava/lang/String;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FloatingToolStatusBar", "toolBlocks", "", "onStop", "Lkotlin/Function1;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "blockId", "modifier", "Landroidx/compose/ui/Modifier;", "onOpenTerminalWithCommand", "onOpenDetail", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ThinkingLevelPicker", "current", "Lcom/openminis/app/data/model/ThinkingLevel;", "availableLevels", "onSelect", "(Lcom/openminis/app/data/model/ThinkingLevel;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "msgs", "Lcom/openminis/app/ui/chat/ChatMessage;", "streaming", "", "Lcom/openminis/app/ui/chat/StreamingDelta;", "bitmap", "Landroid/graphics/Bitmap;", "savedBitmap", "currentIndex", "showBarMenu", "showThumbMenu"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatComposerWidgetsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AttachmentChip$lambda$6(InputAttachment inputAttachment, Function0 function0, Function0 function1, Function0 function2, int i, int i2, Composer composer, int i3) {
        AttachmentChip(inputAttachment, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$107(List list, Function1 function1, Modifier modifier, Function1 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        FloatingToolStatusBar(list, function1, modifier, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$65(List list, Function1 function1, Modifier modifier, Function1 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        FloatingToolStatusBar(list, function1, modifier, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GenericThumbContent_RPmYEkk$lambda$22(AssistantBlock assistantBlock, long j, int i, Composer composer, int i2) {
        m10334GenericThumbContentRPmYEkk(assistantBlock, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputCircleButton$lambda$8(Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        InputCircleButton(function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MicButton$lambda$10(boolean z, String str, Function0 function0, Function0 function1, boolean z2, int i, int i2, Composer composer, int i3) {
        MicButton(z, str, function0, function1, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingLevelPicker$lambda$114(ThinkingLevel thinkingLevel, List list, Function1 function1, int i, Composer composer, int i2) {
        ThinkingLevelPicker(thinkingLevel, list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolPreviewThumbnail_OadGlvw$lambda$56(AssistantBlock assistantBlock, long j, Function0 function0, String str, int i, Function0 function1, int i2, int i3, Composer composer, int i4) throws Throwable {
        m10335ToolPreviewThumbnailOadGlvw(assistantBlock, j, function0, str, i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    public static final void AttachmentChip(final InputAttachment attachment, final Function0<Unit> onRemove, Function0<Unit> function0, Function0<Unit> function1, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function2;
        Function0<Unit> function3;
        Function0<Unit> function4;
        Function0<Unit> function5;
        Function0<ComposeUiNode> function6;
        Function0<ComposeUiNode> function7;
        Function0<ComposeUiNode> function8;
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        Intrinsics.checkNotNullParameter(onRemove, "onRemove");
        Composer $composer2 = $composer.startRestartGroup(-267713323);
        ComposerKt.sourceInformation($composer2, "C(AttachmentChip)P(!1,3)287@14474L2,300@15150L3299:ChatComposerWidgets.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(attachment) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onRemove) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function2 = function0;
        } else if (($changed & 384) == 0) {
            function2 = function0;
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        } else {
            function2 = function0;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function3 = function1;
        } else if (($changed & 3072) == 0) {
            function3 = function1;
            $dirty |= $composer2.changedInstance(function3) ? 2048 : 1024;
        } else {
            function3 = function1;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function5 = function2;
        } else {
            if (i2 != 0) {
                $composer2.startReplaceGroup(1046916963);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function4 = (Function0) it$iv;
                $composer2.endReplaceGroup();
            } else {
                function4 = function2;
            }
            Function0<Unit> function9 = i3 != 0 ? null : function3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-267713323, $dirty, -1, "com.openminis.app.ui.chat.AttachmentChip (ChatComposerWidgets.kt:289)");
            }
            RoundedCornerShape chipShape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8));
            Modifier modifier$iv = SizeKt.m889sizeVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(72), Dp.m7946constructorimpl(70));
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i5 = ((6 >> 6) & 112) | 6;
            BoxScope $this$AttachmentChip_u24lambda_u245 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1406203667, "C301@15221L2351,359@17939L11,360@18005L10,355@17790L653:ChatComposerWidgets.kt#6dln9g");
            Modifier modifier$iv2 = ClickableKt.m310combinedClickablehoGz1lA(ClipKt.clip(SizeKt.m887size3ABfNKs($this$AttachmentChip_u24lambda_u245.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), Dp.m7946constructorimpl(64)), chipShape), (239 & 1) != 0, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : function9, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, function4);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            function5 = function4;
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function6 = constructor2;
                $composer2.createNode(function6);
            } else {
                function6 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i7 = ((0 >> 6) & 112) | 6;
            BoxScope $this$AttachmentChip_u24lambda_u245_u24lambda_u243 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1714131015, "C:ChatComposerWidgets.kt#6dln9g");
            if (attachment.isImage()) {
                $composer2.startReplaceGroup(-1714149988);
                ComposerKt.sourceInformation($composer2, "321@16081L10,315@15801L391");
                SingletonAsyncImageKt.m8454AsyncImagegl8XCv8(attachment.getUri(), attachment.getFileName(), BorderKt.m272borderxT4_qwU(ClipKt.clip($this$AttachmentChip_u24lambda_u245_u24lambda_u243.matchParentSize(Modifier.INSTANCE), chipShape), Dp.m7946constructorimpl(1), ChatColorsKt.getChatColors($composer2, 0).m12750getThumbnailBorder0d7_KjU(), chipShape), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, $composer2, 1572864, 0, 4024);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-1713695683);
                ComposerKt.sourceInformation($composer2, "329@16446L11,330@16523L10,326@16305L1243");
                Modifier modifier$iv$iv = BorderKt.m272borderxT4_qwU(BackgroundKt.m259backgroundbw27NRU($this$AttachmentChip_u24lambda_u245_u24lambda_u243.matchParentSize(Modifier.INSTANCE), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant(), chipShape), Dp.m7946constructorimpl(1), ChatColorsKt.getChatColors($composer2, 0).m12750getThumbnailBorder0d7_KjU(), chipShape);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv3 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function7 = constructor3;
                    $composer2.createNode(function7);
                } else {
                    function7 = constructor3;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i9 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -231872628, "C337@16906L11,334@16737L277,340@17035L40,343@17200L10,344@17291L11,341@17096L434:ChatComposerWidgets.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(InsertDriveFileKt.getInsertDriveFile(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(2)), $composer2, 6);
                String fileName = attachment.getFileName();
                TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall();
                TextKt.m3225Text4IGK_g(fileName, PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall.m7406copyp1EtxEg((16777183 & 1) != 0 ? labelSmall.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? labelSmall.spanStyle.getFontSize() : TextUnitKt.getSp(9), (16777183 & 4) != 0 ? labelSmall.spanStyle.getFontWeight() : null, (16777183 & 8) != 0 ? labelSmall.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? labelSmall.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? labelSmall.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? labelSmall.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? labelSmall.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? labelSmall.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? labelSmall.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? labelSmall.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? labelSmall.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? labelSmall.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? labelSmall.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? labelSmall.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? labelSmall.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? labelSmall.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? labelSmall.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? labelSmall.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? labelSmall.platformStyle : null, (16777183 & 1048576) != 0 ? labelSmall.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? labelSmall.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? labelSmall.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? labelSmall.paragraphStyle.getTextMotion() : null), $composer2, 48, 3072, 56824);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier$iv3 = ClickableKt.m300clickableoSLSa3U(ClipKt.clip(BorderKt.m272borderxT4_qwU(BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs($this$AttachmentChip_u24lambda_u245.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface(), RoundedCornerShapeKt.getCircleShape()), Dp.m7946constructorimpl((float) 0.5d), ChatColorsKt.getChatColors($composer2, 0).m12750getThumbnailBorder0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, onRemove);
            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv4 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function8 = constructor4;
                $composer2.createNode(function8);
            } else {
                function8 = constructor4;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i11 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1711756291, "C368@18329L11,365@18202L231:ChatComposerWidgets.kt#6dln9g");
            ImageVector close = CloseKt.getClose(Icons.INSTANCE.getDefault());
            long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface();
            IconKt.m2682Iconww6aTOc(close, "Remove", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(13)), Color.m5201copywmQWz5c(onSurface, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface) : 0.0f), $composer2, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function3 = function9;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function10 = function5;
            final Function0<Unit> function11 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatComposerWidgetsKt.AttachmentChip$lambda$6(attachment, onRemove, function10, function11, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void InputCircleButton(final Function0<Unit> onClick, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-1314875410);
        ComposerKt.sourceInformation($composer2, "C(InputCircleButton)P(1)385@18730L10,386@18795L10,382@18648L338:ChatComposerWidgets.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onClick) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1314875410, $dirty2, -1, "com.openminis.app.ui.chat.InputCircleButton (ChatComposerWidgets.kt:381)");
            }
            Modifier modifier$iv = ClickableKt.m300clickableoSLSa3U(ClipKt.clip(BorderKt.m272borderxT4_qwU(BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(38)), ChatColorsKt.getChatColors($composer2, 0).m12735getInputIconBg0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), Dp.m7946constructorimpl((float) 0.5d), ChatColorsKt.getChatColors($composer2, 0).m12736getInputIconBorder0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, onClick);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 2039977697, "C391@18971L9:ChatComposerWidgets.kt#6dln9g");
            content.invoke($composer2, Integer.valueOf(($dirty2 >> 3) & 14));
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatComposerWidgetsKt.InputCircleButton$lambda$8(onClick, content, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MicButton(final boolean isRecording, final String localeBadge, final Function0<Unit> onClick, Function0<Unit> function0, boolean isVoiceActive, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function1;
        boolean isVoiceActive2;
        long jM12735getInputIconBg0d7_KjU;
        String str;
        Composer $composer2;
        Function0<Unit> function2;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer3 = $composer.startRestartGroup(1026679893);
        ComposerKt.sourceInformation($composer3, "C(MicButton)P(!1,2,3,4)418@19941L1177:ChatComposerWidgets.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(isRecording) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(localeBadge) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onClick) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            function1 = function0;
        } else if (($changed & 3072) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            isVoiceActive2 = isVoiceActive;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            isVoiceActive2 = isVoiceActive;
            $dirty |= $composer3.changed(isVoiceActive2) ? 16384 : 8192;
        } else {
            isVoiceActive2 = isVoiceActive;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function2 = function1;
        } else {
            Function0<Unit> function3 = i2 != 0 ? null : function1;
            boolean isVoiceActive3 = i3 != 0 ? false : isVoiceActive2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1026679893, $dirty, -1, "com.openminis.app.ui.chat.MicButton (ChatComposerWidgets.kt:412)");
            }
            $composer3.startReplaceGroup(-246323650);
            ComposerKt.sourceInformation($composer3, "414@19720L10");
            if (isRecording) {
                long jM5237getRed0d7_KjU = Color.INSTANCE.m5237getRed0d7_KjU();
                jM12735getInputIconBg0d7_KjU = Color.m5201copywmQWz5c(jM5237getRed0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5237getRed0d7_KjU) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5237getRed0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5237getRed0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5237getRed0d7_KjU) : 0.0f);
            } else {
                jM12735getInputIconBg0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12735getInputIconBg0d7_KjU();
            }
            $composer3.endReplaceGroup();
            long bg = jM12735getInputIconBg0d7_KjU;
            $composer3.startReplaceGroup(-246320352);
            ComposerKt.sourceInformation($composer3, "416@19819L11");
            long tint = isRecording ? Color.INSTANCE.m5237getRed0d7_KjU() : MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-246316791);
            ComposerKt.sourceInformation($composer3, "417@19910L10");
            long jM5238getTransparent0d7_KjU = isRecording ? Color.INSTANCE.m5238getTransparent0d7_KjU() : ChatColorsKt.getChatColors($composer3, 0).m12736getInputIconBorder0d7_KjU();
            $composer3.endReplaceGroup();
            long borderColor = jM5238getTransparent0d7_KjU;
            Modifier modifier$iv = ClickableKt.m310combinedClickablehoGz1lA(ClipKt.clip(BorderKt.m272borderxT4_qwU(BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(38)), bg, RoundedCornerShapeKt.getCircleShape()), Dp.m7946constructorimpl((float) 0.5d), borderColor, RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), (239 & 1) != 0, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : function3, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, onClick);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Function0<Unit> function4 = function3;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i5 = ((48 >> 6) & 112) | 6;
            BoxScope $this$MicButton_u24lambda_u249 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1173313956, "C430@20311L307:ChatComposerWidgets.kt#6dln9g");
            Icons.Filled filled = Icons.INSTANCE.getDefault();
            ImageVector keyboard = isVoiceActive3 ? KeyboardKt.getKeyboard(filled) : MicKt.getMic(filled);
            if (isVoiceActive3) {
                str = "Switch to keyboard";
            } else {
                str = isRecording ? "Stop recording" : "Voice input";
            }
            boolean isVoiceActive4 = isVoiceActive3;
            IconKt.m2682Iconww6aTOc(keyboard, str, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), tint, $composer3, 384, 0);
            $composer3.startReplaceGroup(377802955);
            ComposerKt.sourceInformation($composer3, "438@20675L427");
            String str2 = localeBadge;
            if (str2 == null || str2.length() == 0) {
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                TextKt.m3225Text4IGK_g(localeBadge, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(PaddingKt.m839paddingqDBjuR0$default($this$MicButton_u24lambda_u249.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd()), 0.0f, Dp.m7946constructorimpl(2), Dp.m7946constructorimpl(2), 0.0f, 9, null), Color.INSTANCE.m5240getWhite0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), Dp.m7946constructorimpl(3), Dp.m7946constructorimpl(1)), Color.INSTANCE.m5237getRed0d7_KjU(), TextUnitKt.getSp(8), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty >> 3) & 14) | 200064, 0, 131024);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean propagateMinConstraints$iv = ComposerKt.isTraceInProgress();
            if (propagateMinConstraints$iv) {
                ComposerKt.traceEventEnd();
            }
            function2 = function4;
            isVoiceActive2 = isVoiceActive4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function5 = function2;
            final boolean z = isVoiceActive2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatComposerWidgetsKt.MicButton$lambda$10(isRecording, localeBadge, onClick, function5, z, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final AssistantBlock rememberChildLiveToolBlock(String childSessionId, Composer $composer, int $changed) {
        Object objM13175constructorimpl;
        Object element$iv;
        Object obj;
        List<AssistantBlock> toolBlocks;
        Object obj2;
        Object element$iv2;
        $composer.startReplaceGroup(-573526827);
        ComposerKt.sourceInformation($composer, "C(rememberChildLiveToolBlock)481@22578L112,488@23036L16,489@23091L16,490@23119L795:ChatComposerWidgets.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-573526827, $changed, -1, "com.openminis.app.ui.chat.rememberChildLiveToolBlock (ChatComposerWidgets.kt:479)");
        }
        String str = childSessionId;
        if (str == null || str.length() == 0) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return null;
        }
        $composer.startReplaceGroup(1270989532);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatComposerWidgets.kt#9igjgp");
        boolean invalid$iv = ((($changed & 14) ^ 6) > 4 && $composer.changed(childSessionId)) || ($changed & 6) == 4;
        boolean invalid$iv2 = invalid$iv;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ChatViewModelStore.INSTANCE.existing(childSessionId));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            Object value$iv = (ChatViewModel) objM13175constructorimpl;
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        ChatViewModel chatViewModel = (ChatViewModel) it$iv;
        $composer.endReplaceGroup();
        if (chatViewModel == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return null;
        }
        ChatViewModel vm = chatViewModel;
        State msgs$delegate = SnapshotStateKt.collectAsState(vm.getMessages(), null, $composer, 0, 1);
        State streaming$delegate = SnapshotStateKt.collectAsState(vm.getStreamingById(), null, $composer, 0, 1);
        List<ChatMessage> listRememberChildLiveToolBlock$lambda$13 = rememberChildLiveToolBlock$lambda$13(msgs$delegate);
        Map<String, StreamingDelta> mapRememberChildLiveToolBlock$lambda$14 = rememberChildLiveToolBlock$lambda$14(streaming$delegate);
        $composer.startReplaceGroup(1271007527);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatComposerWidgets.kt#9igjgp");
        boolean invalid$iv3 = $composer.changed(listRememberChildLiveToolBlock$lambda$13) | $composer.changed(mapRememberChildLiveToolBlock$lambda$14);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
            List<ChatMessage> listRememberChildLiveToolBlock$lambda$14 = rememberChildLiveToolBlock$lambda$14(streaming$delegate).isEmpty() ? rememberChildLiveToolBlock$lambda$13(msgs$delegate) : ChatFlatItemsKt.streamingOverlaySubset(rememberChildLiveToolBlock$lambda$13(msgs$delegate), rememberChildLiveToolBlock$lambda$14(streaming$delegate));
            ListIterator<ChatMessage> listIterator = listRememberChildLiveToolBlock$lambda$14.listIterator(listRememberChildLiveToolBlock$lambda$14.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    element$iv = null;
                    break;
                }
                element$iv = listIterator.previous();
                ChatViewModel vm2 = vm;
                if (Intrinsics.areEqual(((ChatMessage) element$iv).getRole(), "assistant")) {
                    break;
                }
                vm = vm2;
            }
            ChatMessage chatMessage = (ChatMessage) element$iv;
            if (chatMessage == null) {
                List<ChatMessage> listRememberChildLiveToolBlock$lambda$15 = rememberChildLiveToolBlock$lambda$13(msgs$delegate);
                ListIterator<ChatMessage> listIterator2 = listRememberChildLiveToolBlock$lambda$15.listIterator(listRememberChildLiveToolBlock$lambda$15.size());
                while (true) {
                    if (!listIterator2.hasPrevious()) {
                        element$iv2 = null;
                        break;
                    }
                    element$iv2 = listIterator2.previous();
                    List<ChatMessage> list = listRememberChildLiveToolBlock$lambda$15;
                    if (Intrinsics.areEqual(((ChatMessage) element$iv2).getRole(), "assistant")) {
                        break;
                    }
                    listRememberChildLiveToolBlock$lambda$15 = list;
                }
                chatMessage = (ChatMessage) element$iv2;
            }
            if (chatMessage == null || (toolBlocks = chatMessage.getToolBlocks()) == null) {
                obj = null;
            } else {
                ListIterator<AssistantBlock> listIterator3 = toolBlocks.listIterator(toolBlocks.size());
                while (true) {
                    if (!listIterator3.hasPrevious()) {
                        obj2 = null;
                        break;
                    }
                    Object element$iv3 = listIterator3.previous();
                    AssistantBlock it = (AssistantBlock) element$iv3;
                    List<AssistantBlock> list2 = toolBlocks;
                    if (Intrinsics.areEqual(it.getKind(), ScriptedToolTurn.STOP_REASON) && (it.getToolStatus() == ToolBlockStatus.RUNNING || it.getToolStatus() == ToolBlockStatus.STREAMING || it.getToolStatus() == ToolBlockStatus.PENDING)) {
                        obj2 = element$iv3;
                        break;
                    }
                    toolBlocks = list2;
                }
                obj = (AssistantBlock) obj2;
            }
            Object value$iv2 = obj;
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        AssistantBlock assistantBlock = (AssistantBlock) it$iv2;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return assistantBlock;
    }

    private static final List<ChatMessage> rememberChildLiveToolBlock$lambda$13(State<? extends List<ChatMessage>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final Map<String, StreamingDelta> rememberChildLiveToolBlock$lambda$14(State<? extends Map<String, StreamingDelta>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: GenericThumbContent-RPmYEkk, reason: not valid java name */
    public static final void m10334GenericThumbContentRPmYEkk(final AssistantBlock block, final long toolAccent, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(751346265);
        ComposerKt.sourceInformation($composer2, "C(GenericThumbContent)P(!,1:c#ui.graphics.Color):ChatComposerWidgets.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(toolAccent) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(751346265, $dirty2, -1, "com.openminis.app.ui.chat.GenericThumbContent (ChatComposerWidgets.kt:510)");
            }
            if (block.getContent().length() > 0) {
                $composer2.startReplaceGroup(-949569872);
                ComposerKt.sourceInformation($composer2, "512@24139L826");
                Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(5));
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1815516930, "C520@24661L69,513@24225L730:ChatComposerWidgets.kt#6dln9g");
                String content = block.getContent();
                $composer2.startReplaceGroup(-1188347636);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                boolean invalid$iv = $composer2.changed(content);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = ToolTextTail.lastLines$default(ToolTextTail.INSTANCE, block.getContent(), 12, 0, 0, 12, null);
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                TextKt.m3225Text4IGK_g((String) it$iv, (Modifier) null, Color.m5201copywmQWz5c(toolAccent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(toolAccent) : 0.85f, (14 & 2) != 0 ? Color.m5209getRedimpl(toolAccent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(toolAccent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(toolAccent) : 0.0f), TextUnitKt.getSp(5.5d), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(6.5d), 0, false, 12, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3078, 121778);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-948747101);
                ComposerKt.sourceInformation($composer2, "529@24987L231");
                Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor2);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1816343545, "C530@25077L131:ChatComposerWidgets.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(ChatToolFormattingKt.toolIconFor(block.getToolName()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.m5201copywmQWz5c(toolAccent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(toolAccent) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(toolAccent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(toolAccent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(toolAccent) : 0.0f), $composer2, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatComposerWidgetsKt.GenericThumbContent_RPmYEkk$lambda$22(block, toolAccent, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 76801. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: ToolPreviewThumbnail-OadGlvw, reason: not valid java name */
    private static final void m10335ToolPreviewThumbnailOadGlvw(com.openminis.app.ui.chat.AssistantBlock r118, long r119, kotlin.jvm.functions.Function0<kotlin.Unit> r121, java.lang.String r122, int r123, kotlin.jvm.functions.Function0<kotlin.Unit> r124, androidx.compose.runtime.Composer r125, int r126, int r127) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 7680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.ChatComposerWidgetsKt.m10335ToolPreviewThumbnailOadGlvw(com.openminis.app.ui.chat.AssistantBlock, long, kotlin.jvm.functions.Function0, java.lang.String, int, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolPreviewThumbnail_OadGlvw$lambda$26$lambda$25(boolean $subAgentLive, long $subAgentGlow, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.drawContent();
        if (!$subAgentLive) {
            return Unit.INSTANCE;
        }
        float band = drawWithContent.mo422toPx0680j_4(Dp.m7946constructorimpl(32));
        float step = drawWithContent.mo422toPx0680j_4(Dp.m7946constructorimpl((float) 0.5d));
        float radius = drawWithContent.mo422toPx0680j_4(Dp.m7946constructorimpl(8));
        for (float inset = 0.0f; inset < band; inset += step) {
            float t = inset / band;
            float fade = 1.0f - t;
            float alpha = 0.11f * fade * fade * fade;
            long arg0$iv = drawWithContent.mo5782getSizeNHjbRc();
            int bits$iv$iv$iv = (int) (arg0$iv >> 32);
            float f = 2;
            float w = Float.intBitsToFloat(bits$iv$iv$iv) - (inset * f);
            long arg0$iv2 = drawWithContent.mo5782getSizeNHjbRc();
            int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
            float h = Float.intBitsToFloat(bits$iv$iv$iv2) - (f * inset);
            if (w <= 0.0f || h <= 0.0f) {
                break;
            }
            long jM5201copywmQWz5c = Color.m5201copywmQWz5c($subAgentGlow, (14 & 1) != 0 ? Color.m5205getAlphaimpl($subAgentGlow) : alpha, (14 & 2) != 0 ? Color.m5209getRedimpl($subAgentGlow) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl($subAgentGlow) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl($subAgentGlow) : 0.0f);
            long v1$iv$iv = Float.floatToRawIntBits(inset);
            long v2$iv$iv = Float.floatToRawIntBits(inset);
            long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            long v1$iv$iv2 = Float.floatToRawIntBits(w);
            long v2$iv$iv2 = Float.floatToRawIntBits(h);
            long jM5019constructorimpl = Size.m5019constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L));
            float x$iv = RangesKt.coerceAtLeast(radius - inset, 0.0f);
            long v1$iv$iv3 = Float.floatToRawIntBits(x$iv);
            long v2$iv$iv3 = Float.floatToRawIntBits(x$iv);
            DrawScope.m5778drawRoundRectuAw5IA$default(drawWithContent, jM5201copywmQWz5c, jM4951constructorimpl, jM5019constructorimpl, CornerRadius.m4913constructorimpl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), new Stroke(step * 2.0f, 0.0f, 0, 0, null, 30, null), 0.0f, null, 0, 224, null);
        }
        return Unit.INSTANCE;
    }

    private static final Bitmap ToolPreviewThumbnail_OadGlvw$lambda$55$lambda$48(State<Bitmap> state) {
        Object thisObj$iv = state.getValue();
        return (Bitmap) thisObj$iv;
    }

    private static final Bitmap ToolPreviewThumbnail_OadGlvw$lambda$55$lambda$51(State<Bitmap> state) {
        Object thisObj$iv = state.getValue();
        return (Bitmap) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$58$lambda$57(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$60$lambda$59(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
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
    public static final void FloatingToolStatusBar(final List<AssistantBlock> toolBlocks, Function1<? super String, Unit> function1, Modifier modifier, Function1<? super String, Unit> function2, Function1<? super String, Unit> function3, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function1<? super String, Unit> function4;
        Function1<? super String, Unit> function5;
        final Function1<? super String, Unit> function6;
        Function1<? super String, Unit> function7;
        Function1<? super String, Unit> function8;
        float barStartPadding;
        Modifier modifier3;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function9;
        Pair pair;
        Function0<ComposeUiNode> function10;
        final MutableState showBarMenu$delegate;
        Object value$iv;
        final List<AssistantBlock> list;
        final MutableState currentIndex$delegate;
        Composer $composer2;
        Function0<ComposeUiNode> function11;
        final MutableState showThumbMenu$delegate;
        Object obj;
        Function0<ComposeUiNode> function12;
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(toolBlocks, "toolBlocks");
        Composer $composer3 = $composer.startRestartGroup(-308349252);
        ComposerKt.sourceInformation($composer3, "C(FloatingToolStatusBar)P(4,3!1,2)1038@51727L2,1043@52030L2,1045@52062L66,1063@53283L806,1063@53242L847,1084@54481L26,1094@55033L7,1099@55352L7,1100@55383L34,1101@55443L34,1121@56367L10036:ChatComposerWidgets.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(toolBlocks) ? 4 : 2;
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
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            function4 = function3;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            function4 = function3;
            $dirty |= $composer3.changedInstance(function4) ? 16384 : 8192;
        } else {
            function4 = function3;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 8323) == 8322 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function7 = function1;
            function8 = function2;
            modifier3 = modifier2;
            function6 = function4;
            $composer2 = $composer3;
        } else {
            Function1<? super String, Unit> function13 = (i & 2) != 0 ? null : function1;
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if ((i & 8) != 0) {
                $composer3.startReplaceGroup(1433993395);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$58$lambda$57((String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer3.endReplaceGroup();
                function5 = (Function1) it$iv;
            } else {
                function5 = function2;
            }
            if (i3 != 0) {
                $composer3.startReplaceGroup(1434003091);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                Object it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$60$lambda$59((String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer3.endReplaceGroup();
                function6 = (Function1) it$iv2;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-308349252, $dirty2, -1, "com.openminis.app.ui.chat.FloatingToolStatusBar (ChatComposerWidgets.kt:1044)");
            }
            $composer3.startReplaceGroup(1434004179);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(RangesKt.coerceAtLeast(CollectionsKt.getLastIndex(toolBlocks), 0)), null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            MutableState currentIndex$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            int lastIndex = CollectionsKt.getLastIndex(toolBlocks);
            AssistantBlock assistantBlock = (AssistantBlock) CollectionsKt.getOrNull(toolBlocks, FloatingToolStatusBar$lambda$62(currentIndex$delegate2));
            ToolBlockStatus currentStatus = assistantBlock != null ? assistantBlock.getToolStatus() : null;
            Integer numValueOf = Integer.valueOf(lastIndex);
            $composer3.startReplaceGroup(1434043991);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(currentStatus) | $composer3.changedInstance(toolBlocks) | $composer3.changed(lastIndex);
            Object value$iv5 = $composer3.rememberedValue();
            if (invalid$iv || value$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new ChatComposerWidgetsKt$FloatingToolStatusBar$3$1(currentStatus, toolBlocks, lastIndex, currentIndex$delegate2, null);
                $composer3.updateRememberedValue(value$iv5);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, currentStatus, (Function2) value$iv5, $composer3, 0);
            final AssistantBlock block = (AssistantBlock) CollectionsKt.getOrNull(toolBlocks, FloatingToolStatusBar$lambda$62(currentIndex$delegate2));
            if (block == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Function1<? super String, Unit> function14 = function13;
                    final Modifier modifier5 = modifier4;
                    final Function1<? super String, Unit> function15 = function5;
                    final Function1<? super String, Unit> function16 = function6;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$65(toolBlocks, function14, modifier5, function15, function16, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer3.startReplaceGroup(1434081547);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
            boolean invalid$iv2 = (($dirty2 & 57344) == 16384) | $composer3.changed(block);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$67$lambda$66(function6, block);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv4 = value$iv6;
            }
            final Function0 onOpenCurrentDetail = (Function0) it$iv4;
            $composer3.endReplaceGroup();
            boolean isDone = block.getToolStatus() == ToolBlockStatus.SUCCESS;
            boolean isFailed = block.getToolStatus() == ToolBlockStatus.FAILED || block.getToolStatus() == ToolBlockStatus.TIMEOUT;
            boolean isCancelled = block.getToolStatus() == ToolBlockStatus.CANCELLED;
            boolean isRunning = block.getToolStatus() == ToolBlockStatus.RUNNING || block.getToolStatus() == ToolBlockStatus.STREAMING || block.getToolStatus() == ToolBlockStatus.PENDING;
            long toolAccent = ChatToolFormattingKt.toolAccentColor(block.getToolName());
            ProvidableCompositionLocal<Boolean> localToolPreviewEnabled = ChatMiscViewsKt.getLocalToolPreviewEnabled();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localToolPreviewEnabled);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean previewEnabled = ((Boolean) objConsume).booleanValue();
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            function7 = function13;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume2;
            $composer3.startReplaceGroup(1434110419);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
            Object value$iv7 = $composer3.rememberedValue();
            function8 = function5;
            if (value$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv7);
            }
            MutableState showBarMenu$delegate2 = (MutableState) value$iv7;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1434112339);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
            Object value$iv8 = $composer3.rememberedValue();
            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
            }
            MutableState showThumbMenu$delegate2 = (MutableState) value$iv8;
            $composer3.endReplaceGroup();
            float thumbnailWidth = Dp.m7946constructorimpl(100);
            float thumbnailHeight = FloatingToolBarMetrics.INSTANCE.m10661getTHUMBNAIL_HEIGHTD9Ej5fM();
            float barHeight = FloatingToolBarMetrics.INSTANCE.m10659getBAR_HEIGHTD9Ej5fM();
            float thumbnailOverhang = Dp.m7946constructorimpl(thumbnailHeight - barHeight);
            float thumbnailInset = Dp.m7946constructorimpl(10);
            if (previewEnabled) {
                float arg0$iv = Dp.m7946constructorimpl(thumbnailWidth + thumbnailInset);
                float other$iv = Dp.m7946constructorimpl(8);
                barStartPadding = Dp.m7946constructorimpl(arg0$iv + other$iv);
            } else {
                barStartPadding = Dp.m7946constructorimpl(12);
            }
            Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), 0.0f, previewEnabled ? thumbnailOverhang : Dp.m7946constructorimpl(0), 0.0f, 0.0f, 13, null);
            modifier3 = modifier4;
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor;
                $composer3.createNode(function0);
            } else {
                function0 = constructor;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i5 = ((0 >> 6) & 112) | 6;
            BoxScope $this$FloatingToolStatusBar_u24lambda_u24106 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -111986209, "C1133@56966L10,1134@57045L10,1127@56617L7732:ChatComposerWidgets.kt#6dln9g");
            Modifier modifierAlign = $this$FloatingToolStatusBar_u24lambda_u24106.align(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), barHeight), Alignment.INSTANCE.getBottomCenter());
            float fM7946constructorimpl = Dp.m7946constructorimpl(8);
            RoundedCornerShape roundedCornerShapeM1200RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10));
            long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
            long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.06f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f);
            long jM5229getBlack0d7_KjU2 = Color.INSTANCE.m5229getBlack0d7_KjU();
            Modifier modifier$iv2 = PaddingKt.m839paddingqDBjuR0$default(BorderKt.m272borderxT4_qwU(BackgroundKt.m259backgroundbw27NRU(ShadowKt.m4806shadows4CzXII$default(modifierAlign, fM7946constructorimpl, roundedCornerShapeM1200RoundedCornerShape0680j_4, false, jM5201copywmQWz5c, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU2) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU2) : 0.0f), 4, null), ChatColorsKt.getChatColors($composer3, 0).m12733getInputBg0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), Dp.m7946constructorimpl((float) 0.5d), ChatColorsKt.getChatColors($composer3, 0).m12753getToolBorder0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10))), barStartPadding, 0.0f, Dp.m7946constructorimpl(12), 0.0f, 10, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function9 = constructor2;
                $composer3.createNode(function9);
            } else {
                function9 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i7 = ((384 >> 6) & 112) | 6;
            RowScope $this$FloatingToolStatusBar_u24lambda_u24106_u24lambda_u2495 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -719828521, "C1160@58366L39,1169@58745L1314:ChatComposerWidgets.kt#6dln9g");
            if (isRunning) {
                $composer3.startReplaceGroup(-720014987);
                ComposerKt.sourceInformation($composer3, "1145@57674L171");
                DecorativeAnimationKt.m11092DecorativeSpinnereYu_1M(toolAccent, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(15)), Dp.m7946constructorimpl((float) 1.5d), 0.0f, 0, $composer3, 432, 24);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-719442324);
                ComposerKt.sourceInformation($composer3, "1157@58255L83");
                $composer3.startReplaceGroup(-1131585441);
                ComposerKt.sourceInformation($composer3, "1155@58192L11");
                if (isDone) {
                    pair = TuplesKt.to(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ChatScreenKt.getToolCheckColor()));
                } else if (isFailed) {
                    pair = TuplesKt.to(ErrorKt.getError(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ChatScreenKt.getToolErrorColor()));
                } else {
                    pair = isCancelled ? TuplesKt.to(CloseKt.getClose(Icons.INSTANCE.getDefault()), Color.m5193boximpl(ChatScreenKt.getToolCancelColor())) : TuplesKt.to(BuildKt.getBuild(Icons.INSTANCE.getDefault()), Color.m5193boximpl(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant()));
                }
                $composer3.endReplaceGroup();
                ImageVector icon = (ImageVector) pair.component1();
                long tint = ((Color) pair.component2()).m5213unboximpl();
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(15)), tint, $composer3, 432, 0);
                $composer3.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
            Modifier modifier$iv3 = RowScope.weight$default($this$FloatingToolStatusBar_u24lambda_u24106_u24lambda_u2495, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function10 = constructor3;
                $composer3.createNode(function10);
            } else {
                function10 = constructor3;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i9 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 2047498743, "C1171@58832L23,1174@58975L10,1180@59252L39,1181@59335L22,1182@59385L25,1170@58799L684,1185@59556L23,1185@59581L464,1185@59500L545:ChatComposerWidgets.kt#6dln9g");
            String strDisplayToolTitle = UserAskCardKt.displayToolTitle(block, $composer3, 0);
            long sp = TextUnitKt.getSp(13);
            FontWeight medium = FontWeight.INSTANCE.getMedium();
            long jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer3.startReplaceGroup(1728629621);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(value$iv9);
                it$iv5 = value$iv9;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1728632260);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
            Object value$iv10 = $composer3.rememberedValue();
            if (value$iv10 == Composer.INSTANCE.getEmpty()) {
                showBarMenu$delegate = showBarMenu$delegate2;
                value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$95$lambda$81$lambda$76$lambda$75(showBarMenu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv10);
            } else {
                showBarMenu$delegate = showBarMenu$delegate2;
            }
            Function0 function17 = (Function0) value$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1728633863);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(onOpenCurrentDetail);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$95$lambda$81$lambda$78$lambda$77(onOpenCurrentDetail);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv6;
            }
            $composer3.endReplaceGroup();
            TextKt.m3225Text4IGK_g(strDisplayToolTitle, ClickableKt.m304combinedClickableauXiCPI(modifierFillMaxWidth$default, mutableInteractionSource, null, (444 & 4) != 0, (444 & 8) != 0 ? null : null, (444 & 16) != 0 ? null : null, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function17, (444 & 128) != 0 ? null : null, (444 & 256) != 0, (Function0) value$iv), jM12739getPrimaryText0d7_KjU, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3120, 120784);
            boolean zFloatingToolStatusBar$lambda$69 = FloatingToolStatusBar$lambda$69(showBarMenu$delegate);
            $composer3.startReplaceGroup(1728639333);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
            Object value$iv11 = $composer3.rememberedValue();
            if (value$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$95$lambda$81$lambda$80$lambda$79(showBarMenu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv11);
            }
            $composer3.endReplaceGroup();
            AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zFloatingToolStatusBar$lambda$69, (Function0) value$iv11, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(71688263, true, new ChatComposerWidgetsKt$FloatingToolStatusBar$4$1$1$5(context, previewEnabled, showBarMenu$delegate), $composer3, 54), $composer3, 48, 48, 2044);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1131511458);
            ComposerKt.sourceInformation($composer3, "1199@60142L3958");
            if (toolBlocks.size() > 1) {
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(0));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv4 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv4 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function12 = constructor4;
                    $composer3.createNode(function12);
                } else {
                    function12 = constructor4;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i11 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2049092298, "C1219@61378L39,1220@61465L20,1221@61529L40,1203@60327L1296,1224@61664L174,1234@62134L11,1242@62748L90,1229@61859L1002,1260@63799L39,1261@63886L39,1262@63969L59,1246@62882L1200:ChatComposerWidgets.kt#6dln9g");
                ImageVector chevronLeft = ChevronLeftKt.getChevronLeft(Icons.INSTANCE.getDefault());
                if (FloatingToolStatusBar$lambda$62(currentIndex$delegate2) > 0) {
                    $composer3.startReplaceGroup(1728670167);
                    ComposerKt.sourceInformation($composer3, "1206@60508L11");
                    long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
                    $composer3.endReplaceGroup();
                    j = onSurface;
                } else {
                    $composer3.startReplaceGroup(1728672801);
                    ComposerKt.sourceInformation($composer3, "1207@60580L11");
                    long onSurface2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
                    long jM5201copywmQWz5c2 = Color.m5201copywmQWz5c(onSurface2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface2) : 0.25f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface2) : 0.0f);
                    $composer3.endReplaceGroup();
                    j = jM5201copywmQWz5c2;
                }
                Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18));
                boolean z = FloatingToolStatusBar$lambda$62(currentIndex$delegate2) > 0;
                $composer3.startReplaceGroup(1728697653);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                Object it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv12 = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv12);
                    it$iv7 = value$iv12;
                }
                MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) it$iv7;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1728700418);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                Object value$iv13 = $composer3.rememberedValue();
                if (value$iv13 == Composer.INSTANCE.getEmpty()) {
                    currentIndex$delegate = currentIndex$delegate2;
                    value$iv13 = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$95$lambda$94$lambda$84$lambda$83(currentIndex$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv13);
                } else {
                    currentIndex$delegate = currentIndex$delegate2;
                }
                Function0 function18 = (Function0) value$iv13;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1728702486);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                Object value$iv14 = $composer3.rememberedValue();
                if (value$iv14 == Composer.INSTANCE.getEmpty()) {
                    value$iv14 = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$95$lambda$94$lambda$86$lambda$85(currentIndex$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv14);
                }
                $composer3.endReplaceGroup();
                IconKt.m2682Iconww6aTOc(chevronLeft, "Previous", ClickableKt.m304combinedClickableauXiCPI(modifierM887size3ABfNKs, mutableInteractionSource2, null, (444 & 4) != 0 ? true : z, (444 & 8) != 0 ? null : null, (444 & 16) != 0 ? null : null, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function18, (444 & 128) != 0 ? null : null, (444 & 256) != 0, (Function0) value$iv14), j, $composer3, 48, 0);
                final String positionLabel = StringResources_androidKt.stringResource(R.string.tool_pager_position, new Object[]{Integer.valueOf(FloatingToolStatusBar$lambda$62(currentIndex$delegate) + 1), Integer.valueOf(toolBlocks.size())}, $composer3, 0);
                String str = (FloatingToolStatusBar$lambda$62(currentIndex$delegate) + 1) + "/" + toolBlocks.size();
                long sp2 = TextUnitKt.getSp(11);
                FontWeight medium2 = FontWeight.INSTANCE.getMedium();
                GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer3.startReplaceGroup(1728741544);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                boolean invalid$iv4 = $composer3.changed(positionLabel);
                Object it$iv8 = $composer3.rememberedValue();
                if (invalid$iv4 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv15 = new Function1() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$95$lambda$94$lambda$88$lambda$87(positionLabel, (SemanticsPropertyReceiver) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv15);
                    it$iv8 = value$iv15;
                }
                $composer3.endReplaceGroup();
                TextKt.m3225Text4IGK_g(str, SemanticsModifierKt.semantics$default(companion, false, (Function1) it$iv8, 1, null), onSurfaceVariant, sp2, (FontStyle) null, medium2, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 130960);
                ImageVector chevronRight = ChevronRightKt.getChevronRight(Icons.INSTANCE.getDefault());
                if (FloatingToolStatusBar$lambda$62(currentIndex$delegate) < CollectionsKt.getLastIndex(toolBlocks)) {
                    $composer3.startReplaceGroup(1728752439);
                    ComposerKt.sourceInformation($composer3, "1249@63079L11");
                    long onSurface3 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
                    $composer3.endReplaceGroup();
                    j2 = onSurface3;
                } else {
                    $composer3.startReplaceGroup(1728755073);
                    ComposerKt.sourceInformation($composer3, "1250@63151L11");
                    long onSurface4 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
                    long jM5201copywmQWz5c3 = Color.m5201copywmQWz5c(onSurface4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurface4) : 0.25f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurface4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurface4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurface4) : 0.0f);
                    $composer3.endReplaceGroup();
                    j2 = jM5201copywmQWz5c3;
                }
                Modifier modifierM887size3ABfNKs2 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18));
                boolean z2 = FloatingToolStatusBar$lambda$62(currentIndex$delegate) < CollectionsKt.getLastIndex(toolBlocks);
                $composer3.startReplaceGroup(1728775125);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                Object it$iv9 = $composer3.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv16 = InteractionSourceKt.MutableInteractionSource();
                    $composer3.updateRememberedValue(value$iv16);
                    it$iv9 = value$iv16;
                }
                MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) it$iv9;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1728777909);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                list = toolBlocks;
                $composer2 = $composer3;
                boolean invalid$iv5 = $composer2.changedInstance(list);
                Object it$iv10 = $composer3.rememberedValue();
                if (invalid$iv5 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv17 = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda22
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$95$lambda$94$lambda$91$lambda$90(list, currentIndex$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv17);
                    it$iv10 = value$iv17;
                }
                Function0 function19 = (Function0) it$iv10;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1728780585);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                boolean invalid$iv6 = $composer2.changedInstance(list);
                Object it$iv11 = $composer3.rememberedValue();
                if (invalid$iv6 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$95$lambda$94$lambda$93$lambda$92(list, currentIndex$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv18);
                    it$iv11 = value$iv18;
                }
                $composer3.endReplaceGroup();
                IconKt.m2682Iconww6aTOc(chevronRight, "Next", ClickableKt.m304combinedClickableauXiCPI(modifierM887size3ABfNKs2, mutableInteractionSource3, null, (444 & 4) != 0 ? true : z2, (444 & 8) != 0 ? null : null, (444 & 16) != 0 ? null : null, (444 & 32) != 0 ? null : null, (444 & 64) != 0 ? null : function19, (444 & 128) != 0 ? null : null, (444 & 256) != 0, (Function0) it$iv11), j2, $composer3, 48, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                list = toolBlocks;
                currentIndex$delegate = currentIndex$delegate2;
                $composer2 = $composer3;
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1665938117);
            ComposerKt.sourceInformation($composer3, "1274@64468L1919");
            if (previewEnabled) {
                Modifier modifier$iv5 = PaddingKt.m839paddingqDBjuR0$default($this$FloatingToolStatusBar_u24lambda_u24106.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart()), thumbnailInset, 0.0f, 0.0f, 0.0f, 14, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                int $changed$iv$iv5 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function11 = constructor5;
                    $composer3.createNode(function11);
                } else {
                    function11 = constructor5;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i13 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -712403246, "C1283@64955L578,1297@65682L25,1299@65802L24,1294@65550L295,1301@65920L25,1301@65947L426,1301@65862L511:ChatComposerWidgets.kt#6dln9g");
                String id = r3.getId();
                $composer3.startReplaceGroup(-1131359503);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                boolean invalid$iv7 = $composer2.changed(id) | $composer2.changed(list);
                Object it$iv12 = $composer3.rememberedValue();
                if (invalid$iv7 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                    if (Intrinsics.areEqual(r3.getToolName(), BrowserUseTool.NAME) && r3.getImageFilePath() == null) {
                        List<AssistantBlock> list2 = toolBlocks;
                        int $i$f$indexOfFirst = 0;
                        int index$iv = 0;
                        Iterator<AssistantBlock> it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                index$iv = -1;
                                break;
                            }
                            Object item$iv = it.next();
                            AssistantBlock it2 = (AssistantBlock) item$iv;
                            List<AssistantBlock> list3 = list2;
                            int $i$f$indexOfFirst2 = $i$f$indexOfFirst;
                            if (Intrinsics.areEqual(it2.getId(), block.getId())) {
                                break;
                            }
                            index$iv++;
                            list2 = list3;
                            $i$f$indexOfFirst = $i$f$indexOfFirst2;
                        }
                        int blockIdx = index$iv;
                        if (blockIdx > 0) {
                            Iterator<Integer> it3 = RangesKt.downTo(blockIdx - 1, 0).iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                int i14 = ((IntIterator) it3).nextInt();
                                AssistantBlock prev = list.get(i14);
                                Iterator<Integer> it4 = it3;
                                Object imageFilePath = Intrinsics.areEqual(prev.getToolName(), BrowserUseTool.NAME) ? prev.getImageFilePath() : null;
                                if (imageFilePath != null) {
                                    obj = imageFilePath;
                                    break;
                                }
                                it3 = it4;
                            }
                        } else {
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    Object value$iv19 = obj;
                    $composer3.updateRememberedValue(value$iv19);
                    it$iv12 = value$iv19;
                }
                String fallbackImagePath = (String) it$iv12;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1131336792);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                boolean invalid$iv8 = $composer3.changed(onOpenCurrentDetail);
                Object it$iv13 = $composer3.rememberedValue();
                if (invalid$iv8 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$105$lambda$100$lambda$99(onOpenCurrentDetail);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv20);
                    it$iv13 = value$iv20;
                }
                Function0 function20 = (Function0) it$iv13;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1131332953);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                Object value$iv21 = $composer3.rememberedValue();
                if (value$iv21 == Composer.INSTANCE.getEmpty()) {
                    showThumbMenu$delegate = showThumbMenu$delegate2;
                    value$iv21 = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$105$lambda$102$lambda$101(showThumbMenu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv21);
                } else {
                    showThumbMenu$delegate = showThumbMenu$delegate2;
                }
                $composer3.endReplaceGroup();
                m10335ToolPreviewThumbnailOadGlvw(r3, toolAccent, function20, fallbackImagePath, 0, (Function0) value$iv21, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 16);
                boolean zFloatingToolStatusBar$lambda$72 = FloatingToolStatusBar$lambda$72(showThumbMenu$delegate);
                $composer3.startReplaceGroup(-1131329176);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                Object value$iv22 = $composer3.rememberedValue();
                if (value$iv22 == Composer.INSTANCE.getEmpty()) {
                    value$iv22 = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$106$lambda$105$lambda$104$lambda$103(showThumbMenu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv22);
                }
                $composer3.endReplaceGroup();
                AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zFloatingToolStatusBar$lambda$72, (Function0) value$iv22, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(2049692720, true, new ChatComposerWidgetsKt$FloatingToolStatusBar$4$2$4(context, showThumbMenu$delegate), $composer3, 54), $composer3, 48, 48, 2044);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Function1<? super String, Unit> function21 = function7;
            final Modifier modifier6 = modifier3;
            final Function1<? super String, Unit> function22 = function8;
            final Function1<? super String, Unit> function23 = function6;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatComposerWidgetsKt.FloatingToolStatusBar$lambda$107(toolBlocks, function21, modifier6, function22, function23, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final int FloatingToolStatusBar$lambda$62(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FloatingToolStatusBar$lambda$63(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$67$lambda$66(Function1 $onOpenDetail, AssistantBlock $block) {
        $onOpenDetail.invoke($block.getId());
        return Unit.INSTANCE;
    }

    private static final boolean FloatingToolStatusBar$lambda$69(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FloatingToolStatusBar$lambda$70(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean FloatingToolStatusBar$lambda$72(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FloatingToolStatusBar$lambda$73(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FloatingToolStatusBar$setToolPreview(Context context, boolean on) {
        AppearanceScreenKt.getAppearancePrefs(context).edit().putBoolean(AppearanceScreenKt.KEY_TOOL_PREVIEW, on).apply();
        if (!on) {
            Toast.makeText(context, context.getString(R.string.tool_preview_closed_toast), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$95$lambda$81$lambda$76$lambda$75(MutableState $showBarMenu$delegate) {
        FloatingToolStatusBar$lambda$70($showBarMenu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$95$lambda$81$lambda$78$lambda$77(Function0 $onOpenCurrentDetail) {
        $onOpenCurrentDetail.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$95$lambda$81$lambda$80$lambda$79(MutableState $showBarMenu$delegate) {
        FloatingToolStatusBar$lambda$70($showBarMenu$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$95$lambda$94$lambda$84$lambda$83(MutableState $currentIndex$delegate) {
        FloatingToolStatusBar$lambda$63($currentIndex$delegate, 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$95$lambda$94$lambda$86$lambda$85(MutableState $currentIndex$delegate) {
        if (FloatingToolStatusBar$lambda$62($currentIndex$delegate) > 0) {
            FloatingToolStatusBar$lambda$63($currentIndex$delegate, FloatingToolStatusBar$lambda$62($currentIndex$delegate) - 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$95$lambda$94$lambda$88$lambda$87(String $positionLabel, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, $positionLabel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$95$lambda$94$lambda$91$lambda$90(List $toolBlocks, MutableState $currentIndex$delegate) {
        FloatingToolStatusBar$lambda$63($currentIndex$delegate, CollectionsKt.getLastIndex($toolBlocks));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$95$lambda$94$lambda$93$lambda$92(List $toolBlocks, MutableState $currentIndex$delegate) {
        if (FloatingToolStatusBar$lambda$62($currentIndex$delegate) < CollectionsKt.getLastIndex($toolBlocks)) {
            FloatingToolStatusBar$lambda$63($currentIndex$delegate, FloatingToolStatusBar$lambda$62($currentIndex$delegate) + 1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$105$lambda$100$lambda$99(Function0 $onOpenCurrentDetail) {
        $onOpenCurrentDetail.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$105$lambda$102$lambda$101(MutableState $showThumbMenu$delegate) {
        FloatingToolStatusBar$lambda$73($showThumbMenu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolStatusBar$lambda$106$lambda$105$lambda$104$lambda$103(MutableState $showThumbMenu$delegate) {
        FloatingToolStatusBar$lambda$73($showThumbMenu$delegate, false);
        return Unit.INSTANCE;
    }

    public static final void ThinkingLevelPicker(final ThinkingLevel current, final List<? extends ThinkingLevel> availableLevels, final Function1<? super ThinkingLevel, Unit> onSelect, Composer $composer, final int $changed) {
        Object element$iv;
        Function0<ComposeUiNode> function0;
        final boolean isHighlighted;
        long bg;
        Function0<ComposeUiNode> function1;
        ThinkingLevel it;
        Intrinsics.checkNotNullParameter(current, "current");
        Intrinsics.checkNotNullParameter(availableLevels, "availableLevels");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Composer $composer2 = $composer.startRestartGroup(-2059441724);
        ComposerKt.sourceInformation($composer2, "C(ThinkingLevelPicker)P(1)1332@67152L7,1333@67182L21,1347@68060L10,1344@67986L2621:ChatComposerWidgets.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(current) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(availableLevels) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(onSelect) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2059441724, $dirty, -1, "com.openminis.app.ui.chat.ThinkingLevelPicker (ChatComposerWidgets.kt:1331)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ScrollState scrollState = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
            ListIterator<? extends ThinkingLevel> listIterator = availableLevels.listIterator(availableLevels.size());
            do {
                if (listIterator.hasPrevious()) {
                    element$iv = listIterator.previous();
                    it = (ThinkingLevel) element$iv;
                } else {
                    element$iv = null;
                    break;
                }
            } while (!(it != ThinkingLevel.OFF));
            ThinkingLevel maxAvailable = (ThinkingLevel) element$iv;
            boolean isClamped = current.isEnabled() && maxAvailable != null && current.getRank() > maxAvailable.getRank();
            long clampOrange = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
            Modifier.Companion companion = Modifier.INSTANCE;
            long jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU();
            Modifier modifier$iv = ScrollKt.horizontalScroll$default(ClipKt.clip(BackgroundKt.m259backgroundbw27NRU(companion, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), scrollState, false, null, false, 14, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            int $changed$iv = 384;
            String str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            String str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Context context2 = context;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            String str4 = "C101@5233L9:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -938555059, "C:ChatComposerWidgets.kt#6dln9g");
            $composer2.startReplaceGroup(-307370138);
            ComposerKt.sourceInformation($composer2, "*1379@69855L61,1372@69441L1150");
            List<? extends ThinkingLevel> $this$forEach$iv = availableLevels;
            int $i$f$forEach = 0;
            for (Object element$iv2 : $this$forEach$iv) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final ThinkingLevel level = (ThinkingLevel) element$iv2;
                boolean isExactMatch = level == current;
                boolean isClampedHighlight = isClamped && level == maxAvailable;
                boolean isHighlighted2 = isExactMatch || isClampedHighlight;
                ThinkingLevel maxAvailable2 = maxAvailable;
                $composer2.startReplaceGroup(-307364480);
                ComposerKt.sourceInformation($composer2, "1366@69147L10");
                if (isClampedHighlight) {
                    bg = Color.m5201copywmQWz5c(clampOrange, (14 & 1) != 0 ? Color.m5205getAlphaimpl(clampOrange) : 0.75f, (14 & 2) != 0 ? Color.m5209getRedimpl(clampOrange) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(clampOrange) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(clampOrange) : 0.0f);
                    isHighlighted = isHighlighted2;
                } else {
                    isHighlighted = isHighlighted2;
                    bg = isHighlighted ? ChatColorsKt.getChatColors($composer2, 0).m12749getThinking0d7_KjU() : Color.INSTANCE.m5238getTransparent0d7_KjU();
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-307339381);
                ComposerKt.sourceInformation($composer2, "1371@69404L10");
                long fg = isHighlighted ? Color.INSTANCE.m5240getWhite0d7_KjU() : ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU();
                $composer2.endReplaceGroup();
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(Modifier.INSTANCE, bg, null, 2, null);
                int $changed$iv2 = $changed$iv;
                $composer2.startReplaceGroup(2135351275);
                ComposerKt.sourceInformation($composer2, "CC(remember):ChatComposerWidgets.kt#9igjgp");
                int $dirty2 = $dirty;
                boolean invalid$iv = (($dirty & 896) == 256) | $composer2.changed(isHighlighted) | $composer2.changed(level);
                Object value$iv = $composer2.rememberedValue();
                if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatComposerWidgetsKt.ThinkingLevelPicker$lambda$113$lambda$112$lambda$110$lambda$109(onSelect, isHighlighted, level);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                }
                $composer2.endReplaceGroup();
                int $changed$iv$iv$iv2 = $changed$iv$iv$iv;
                Modifier materialized$iv$iv2 = materialized$iv$iv;
                Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) value$iv), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, str);
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                String str5 = str;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                String str6 = str2;
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv2 << 6) & 896) | 6;
                String str7 = str3;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str7);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor2;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, str4);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i4 = ((384 >> 6) & 112) | 6;
                String str8 = str4;
                ComposerKt.sourceInformationMarkerStart($composer2, 1204513028, "C1382@70015L242:ChatComposerWidgets.kt#6dln9g");
                context2 = context2;
                String strLocalizedName = ThinkingLevelLocalizedKt.localizedName(level, context2);
                long sp = TextUnitKt.getSp(11);
                FontWeight.Companion companion2 = FontWeight.INSTANCE;
                TextKt.m3225Text4IGK_g(strLocalizedName, (Modifier) null, fg, sp, (FontStyle) null, isHighlighted ? companion2.getBold() : companion2.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131026);
                $composer2.startReplaceGroup(177410620);
                ComposerKt.sourceInformation($composer2, "1389@70320L239");
                if (isClampedHighlight) {
                    IconKt.m2682Iconww6aTOc(KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), fg, $composer2, 432, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $i$f$forEach = $i$f$forEach;
                $changed$iv = $changed$iv2;
                $dirty = $dirty2;
                $changed$iv$iv$iv = $changed$iv$iv$iv2;
                materialized$iv$iv = materialized$iv$iv2;
                str = str5;
                $this$forEach$iv = $this$forEach$iv2;
                maxAvailable = maxAvailable2;
                str2 = str6;
                str3 = str7;
                str4 = str8;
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
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatComposerWidgetsKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatComposerWidgetsKt.ThinkingLevelPicker$lambda$114(current, availableLevels, onSelect, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingLevelPicker$lambda$113$lambda$112$lambda$110$lambda$109(Function1 $onSelect, boolean $isHighlighted, ThinkingLevel $level) {
        $onSelect.invoke($isHighlighted ? ThinkingLevel.OFF : $level);
        return Unit.INSTANCE;
    }
}
