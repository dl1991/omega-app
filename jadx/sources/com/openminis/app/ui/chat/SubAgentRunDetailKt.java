package com.openminis.app.ui.chat;

import android.content.Context;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ListKt;
import androidx.compose.material.icons.automirrored.filled.NotesKt;
import androidx.compose.material.icons.automirrored.filled.SendKt;
import androidx.compose.material.icons.filled.BuildKt;
import androidx.compose.material.icons.filled.CancelKt;
import androidx.compose.material.icons.filled.ChatBubbleOutlineKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.LoopKt;
import androidx.compose.material.icons.filled.RemoveCircleKt;
import androidx.compose.material.icons.filled.StopCircleKt;
import androidx.compose.material.icons.filled.SwapVertKt;
import androidx.compose.material.icons.filled.TimerKt;
import androidx.compose.material.icons.filled.TuneKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.SystemFontFamily;
import androidx.compose.ui.text.input.VisualTransformation;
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
import androidx.compose.ui.window.DialogProperties;
import com.openminis.app.R;
import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.debug.HeadlessChatRunner;
import com.openminis.app.ui.components.DecorativeAnimationKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SubAgentRunDetail.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0000\u001a)\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0002\u0010\u0010\u001a\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a7\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0001H\u0003¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00012\b\b\u0002\u0010$\u001a\u00020\u0015H\u0001¢\u0006\u0002\u0010%\u001a\u0015\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(H\u0001¢\u0006\u0002\u0010)\u001a\u001f\u0010*\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010+\u001a\u00020\u000fH\u0001¢\u0006\u0002\u0010,\u001a\u0015\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/H\u0003¢\u0006\u0002\u00100\u001a\u0015\u00101\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0002\u00102\u001a\u001d\u00103\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u0015H\u0001¢\u0006\u0002\u00105\"\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018\"\u0010\u0010\u0019\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018¨\u00066²\u0006\n\u00107\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"subAgentClockLabel", "", "epochMs", "", "stopSubAgentByUser", "", "context", "Landroid/content/Context;", "childSessionId", "reason", "SubAgentStatChips", "digest", "Lcom/openminis/app/ui/chat/SubAgentRunDigest;", "remainingMs", "budgetMinutes", "", "(Lcom/openminis/app/ui/chat/SubAgentRunDigest;Ljava/lang/Long;Ljava/lang/Integer;Landroidx/compose/runtime/Composer;I)V", "chipTextStyle", "Landroidx/compose/ui/text/TextStyle;", "size", "mono", "", "STAT_CHIP_HEIGHT", "Landroidx/compose/ui/unit/Dp;", "F", "TOOL_CHIP_HEIGHT", "StatChip", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "text", "tint", "Landroidx/compose/ui/graphics/Color;", "label", "StatChip-drOMvmE", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/graphics/Color;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "SubAgentCollapsibleText", "monospaced", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "SubAgentTaskCard", "args", "Lcom/openminis/app/ui/chat/SubAgentTaskArgs;", "(Lcom/openminis/app/ui/chat/SubAgentTaskArgs;Landroidx/compose/runtime/Composer;I)V", "SubAgentToolTimelineCard", "limit", "(Lcom/openminis/app/ui/chat/SubAgentRunDigest;ILandroidx/compose/runtime/Composer;II)V", "TimelineRow", "call", "Lcom/openminis/app/ui/chat/SubAgentRunDigest$Call;", "(Lcom/openminis/app/ui/chat/SubAgentRunDigest$Call;Landroidx/compose/runtime/Composer;I)V", "SubAgentLatestOutputCard", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "SubAgentActionsCard", "canSteer", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "app_githubDebug", "expanded", "draft", "sentCount", "confirmStop"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class SubAgentRunDetailKt {
    private static final float STAT_CHIP_HEIGHT = Dp.constructor-impl(20);
    private static final float TOOL_CHIP_HEIGHT = Dp.constructor-impl(17);

    /* JADX INFO: compiled from: SubAgentRunDetail.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SubAgentRunDigest.CallState.values().length];
            try {
                iArr[SubAgentRunDigest.CallState.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SubAgentRunDigest.CallState.OK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SubAgentRunDigest.CallState.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[SubAgentRunDigest.CallState.CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatChip_drOMvmE$lambda$5(ImageVector imageVector, String str, Color color, String str2, int i, int i2, Composer composer, int i3) {
        m745StatChipdrOMvmE(imageVector, str, color, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentActionsCard$lambda$36(String str, boolean z, int i, Composer composer, int i2) {
        SubAgentActionsCard(str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentCollapsibleText$lambda$14(String str, boolean z, int i, int i2, Composer composer, int i3) {
        SubAgentCollapsibleText(str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentLatestOutputCard$lambda$23(String str, int i, Composer composer, int i2) {
        SubAgentLatestOutputCard(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentStatChips$lambda$1(SubAgentRunDigest subAgentRunDigest, Long l, Integer num, int i, Composer composer, int i2) {
        SubAgentStatChips(subAgentRunDigest, l, num, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentTaskCard$lambda$15(SubAgentTaskArgs subAgentTaskArgs, int i, Composer composer, int i2) {
        SubAgentTaskCard(subAgentTaskArgs, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentToolTimelineCard$lambda$16(SubAgentRunDigest subAgentRunDigest, int i, int i2, int i3, Composer composer, int i4) {
        SubAgentToolTimelineCard(subAgentRunDigest, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit TimelineRow$lambda$22(SubAgentRunDigest.Call call, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        TimelineRow(call, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final String subAgentClockLabel(long epochMs) {
        String str = new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date(epochMs));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final void stopSubAgentByUser(Context context, String childSessionId, String reason) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(childSessionId, "childSessionId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        AgentJob job = AgentJobRegistry.INSTANCE.jobForSession(childSessionId);
        if (job != null && job.isActive()) {
            AgentJobRegistry.INSTANCE.cancelSiblings(childSessionId, reason);
            return;
        }
        try {
            Result.Companion companion = Result.Companion;
            ChatViewModel.cancelStream$default(HeadlessChatRunner.INSTANCE.viewModelFor(context, childSessionId, ChatViewModelStore.PoolKind.CHILD), false, 1, null);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Result.box-impl(obj);
    }

    public static final void SubAgentStatChips(final SubAgentRunDigest digest, final Long remainingMs, final Integer budgetMinutes, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(digest, "digest");
        Composer $composer2 = $composer.startRestartGroup(-1601211598);
        ComposerKt.sourceInformation($composer2, "C(SubAgentStatChips)P(1,2)373@17076L1792,369@16872L1996:SubAgentRunDetail.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(digest) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(remainingMs) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(budgetMinutes) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1601211598, $dirty2, -1, "com.openminis.app.ui.chat.SubAgentStatChips (SubAgentRunDetail.kt:368)");
            }
            FlowLayoutKt.FlowRow(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(2), 0.0f, 2, (Object) null), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(5)), (Alignment.Vertical) null, 0, 0, ComposableLambdaKt.rememberComposableLambda(-1617964905, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt.SubAgentStatChips.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(FlowRowScope $this$FlowRow, Composer $composer3, int $changed2) {
                    Pair<Integer, Integer> pairRemainingLabel;
                    String str;
                    Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                    ComposerKt.sourceInformation($composer3, "C:SubAgentRunDetail.kt#6dln9g");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1617964905, $changed2, -1, "com.openminis.app.ui.chat.SubAgentStatChips.<anonymous> (SubAgentRunDetail.kt:374)");
                        }
                        $composer3.startReplaceGroup(1899462238);
                        ComposerKt.sourceInformation($composer3, "375@17152L86,375@17122L117");
                        if (digest.getTotal() > 0) {
                            SubAgentRunDetailKt.m745StatChipdrOMvmE(BuildKt.getBuild(Icons.INSTANCE.getDefault()), StringResources_androidKt.pluralStringResource(R.plurals.subagent_detail_tool_calls, digest.getTotal(), new Object[]{Integer.valueOf(digest.getTotal())}, $composer3, 0), null, null, $composer3, 0, 12);
                        }
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1899467832);
                        ComposerKt.sourceInformation($composer3, "380@17420L66,378@17296L205");
                        if (digest.getOkCount() > 0) {
                            SubAgentRunDetailKt.m745StatChipdrOMvmE(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), String.valueOf(digest.getOkCount()), Color.box-impl(HelperUiKt.getHelperStatusGreen()), StringResources_androidKt.stringResource(R.string.subagent_detail_succeeded, new Object[]{Integer.valueOf(digest.getOkCount())}, $composer3, 0), $composer3, 384, 0);
                        }
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1899476218);
                        ComposerKt.sourceInformation($composer3, "386@17683L67,384@17562L203");
                        if (digest.getFailedCount() > 0) {
                            SubAgentRunDetailKt.m745StatChipdrOMvmE(CancelKt.getCancel(Icons.INSTANCE.getDefault()), String.valueOf(digest.getFailedCount()), Color.box-impl(HelperUiKt.getHelperStatusRed()), StringResources_androidKt.stringResource(R.string.subagent_detail_failed, new Object[]{Integer.valueOf(digest.getFailedCount())}, $composer3, 0), $composer3, 384, 0);
                        }
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1899484568);
                        ComposerKt.sourceInformation($composer3, "390@17849L81,390@17820L111");
                        if (digest.getTurns() > 0) {
                            SubAgentRunDetailKt.m745StatChipdrOMvmE(LoopKt.getLoop(Icons.INSTANCE.getDefault()), StringResources_androidKt.pluralStringResource(R.plurals.subagent_detail_turns, digest.getTurns(), new Object[]{Integer.valueOf(digest.getTurns())}, $composer3, 0), null, null, $composer3, 0, 12);
                        }
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1899490017);
                        ComposerKt.sourceInformation($composer3, "395@18175L58,395@18118L116");
                        if (digest.getHasTokens()) {
                            String tin = SubAgentRunDigest.INSTANCE.compact(digest.getTokensIn());
                            String tout = SubAgentRunDigest.INSTANCE.compact(digest.getTokensOut());
                            SubAgentRunDetailKt.m745StatChipdrOMvmE(SwapVertKt.getSwapVert(Icons.INSTANCE.getDefault()), tin + " / " + tout, null, StringResources_androidKt.stringResource(R.string.subagent_detail_tokens, new Object[]{tin, tout}, $composer3, 0), $composer3, 0, 4);
                        }
                        $composer3.endReplaceGroup();
                        Long l = remainingMs;
                        if (l != null) {
                            long it = l.longValue();
                            pairRemainingLabel = SubAgentTimeBudget.INSTANCE.remainingLabel(it);
                        } else {
                            pairRemainingLabel = null;
                        }
                        if (pairRemainingLabel != null) {
                            $composer3.startReplaceGroup(-1244953916);
                            ComposerKt.sourceInformation($composer3, "399@18363L331");
                            ImageVector timer = TimerKt.getTimer(Icons.INSTANCE.getDefault());
                            if (((Number) pairRemainingLabel.getFirst()).intValue() > 0) {
                                $composer3.startReplaceGroup(1899505660);
                                ComposerKt.sourceInformation($composer3, "401@18446L65");
                                String strStringResource = StringResources_androidKt.stringResource(R.string.subagent_detail_minutes_left, new Object[]{pairRemainingLabel.getFirst()}, $composer3, 0);
                                $composer3.endReplaceGroup();
                                str = strStringResource;
                            } else {
                                $composer3.startReplaceGroup(1899508445);
                                ComposerKt.sourceInformation($composer3, "402@18533L66");
                                String strStringResource2 = StringResources_androidKt.stringResource(R.string.subagent_detail_seconds_left, new Object[]{pairRemainingLabel.getSecond()}, $composer3, 0);
                                $composer3.endReplaceGroup();
                                str = strStringResource2;
                            }
                            SubAgentRunDetailKt.m745StatChipdrOMvmE(timer, str, remainingMs.longValue() < 60000 ? Color.box-impl(HelperUiKt.getHelperStatusYellow()) : null, null, $composer3, 0, 8);
                            $composer3.endReplaceGroup();
                        } else if (budgetMinutes != null) {
                            $composer3.startReplaceGroup(-1244576150);
                            ComposerKt.sourceInformation($composer3, "406@18781L70,406@18751L101");
                            SubAgentRunDetailKt.m745StatChipdrOMvmE(TimerKt.getTimer(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.subagent_detail_minutes_budget, new Object[]{budgetMinutes}, $composer3, 0), null, null, $composer3, 0, 12);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-1244456025);
                            $composer3.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 1573302, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentRunDetailKt.SubAgentStatChips$lambda$1(digest, remainingMs, budgetMinutes, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyle chipTextStyle(int size, boolean mono) {
        long sp = TextUnitKt.getSp(size);
        long sp2 = TextUnitKt.getSp(size + 2);
        FontWeight medium = FontWeight.Companion.getMedium();
        FontFamily.Companion companion = FontFamily.Companion;
        return new TextStyle(0L, sp, medium, (FontStyle) null, (FontSynthesis) null, (FontFamily) (mono ? companion.getMonospace() : companion.getDefault()), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, sp2, (TextIndent) null, new PlatformTextStyle(false), new LineHeightStyle(LineHeightStyle.Alignment.Companion.getCenter-PIaL0Z0(), LineHeightStyle.Trim.Companion.getBoth-EVpEnUU(), (DefaultConstructorMarker) null), 0, 0, (TextMotion) null, 15073241, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: StatChip-drOMvmE, reason: not valid java name */
    public static final void m745StatChipdrOMvmE(final ImageVector icon, final String text, Color tint, String label, Composer $composer, final int $changed, final int i) {
        Color color;
        String label2;
        Color tint2;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-585446610);
        ComposerKt.sourceInformation($composer3, "C(StatChip)P(!1,2,3:c#ui.graphics.Color)439@20268L10,446@20547L38,440@20332L609:SubAgentRunDetail.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(text) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            color = tint;
        } else if (($changed & 384) == 0) {
            color = tint;
            $dirty |= $composer3.changed(color) ? 256 : 128;
        } else {
            color = tint;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            label2 = label;
        } else if (($changed & 3072) == 0) {
            label2 = label;
            $dirty |= $composer3.changed(label2) ? 2048 : 1024;
        } else {
            label2 = label;
        }
        if (($dirty & 1171) != 1170 || !$composer3.getSkipping()) {
            tint2 = i2 != 0 ? null : color;
            final String label3 = i3 != 0 ? null : label2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-585446610, $dirty, -1, "com.openminis.app.ui.chat.StatChip (SubAgentRunDetail.kt:438)");
            }
            long bg = ColorKt.Color(ChatColorsKt.getChatColors($composer3, 0).isDark() ? 4281084974L : 4293256682L);
            Modifier modifier = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), bg, (Shape) null, 2, (Object) null), STAT_CHIP_HEIGHT), Dp.constructor-impl(7), 0.0f, 2, (Object) null);
            $composer3.startReplaceGroup(-1988153192);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentRunDetail.kt#9igjgp");
            boolean invalid$iv = (($dirty & 112) == 32) | (($dirty & 7168) == 2048);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj) {
                        return SubAgentRunDetailKt.StatChip_drOMvmE$lambda$3$lambda$2(label3, text, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv$iv = SemanticsModifierKt.clearAndSetSemantics(modifier, (Function1) it$iv);
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontal, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i5 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 507296602, "C450@20719L111,451@20898L10,451@20839L96:SubAgentRunDetail.kt#6dln9g");
            $composer3.startReplaceGroup(-1507654991);
            ComposerKt.sourceInformation($composer3, "450@20772L10");
            long j = tint2 == null ? ChatColorsKt.getChatColors($composer3, 0).getSecondaryText-0d7_KjU() : tint2.unbox-impl();
            $composer3.endReplaceGroup();
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), j, $composer3, ($dirty & 14) | 432, 0);
            String label4 = label3;
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(text, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).getPrimaryText-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, chipTextStyle(11, true), $composer3, ($dirty >> 3) & 14, 3072, 57338);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            label2 = label4;
        } else {
            $composer3.skipToGroupEnd();
            tint2 = color;
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Color color2 = tint2;
            final String str = label2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentRunDetailKt.StatChip_drOMvmE$lambda$5(icon, text, color2, str, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatChip_drOMvmE$lambda$3$lambda$2(String $label, String $text, SemanticsPropertyReceiver $this$clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter($this$clearAndSetSemantics, "$this$clearAndSetSemantics");
        SemanticsPropertiesKt.setContentDescription($this$clearAndSetSemantics, $label == null ? $text : $label);
        return Unit.INSTANCE;
    }

    public static final void SubAgentCollapsibleText(final String text, boolean monospaced, Composer $composer, final int $changed, final int i) {
        boolean z;
        final boolean monospaced2;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer2 = $composer.startRestartGroup(-1796213430);
        ComposerKt.sourceInformation($composer2, "C(SubAgentCollapsibleText)P(1)460@21202L51,461@21297L25,461@21274L48,462@21327L857:SubAgentRunDetail.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            z = monospaced;
        } else if (($changed & 48) == 0) {
            z = monospaced;
            $dirty |= $composer2.changed(z) ? 32 : 16;
        } else {
            z = monospaced;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            monospaced2 = z;
        } else {
            monospaced2 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1796213430, $dirty2, -1, "com.openminis.app.ui.chat.SubAgentCollapsibleText (SubAgentRunDetail.kt:459)");
            }
            $composer2.startReplaceGroup(-69315245);
            ComposerKt.sourceInformation($composer2, "CC(remember):SubAgentRunDetail.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                value$iv = Boolean.valueOf(SubAgentTextPreview.isLong$default(SubAgentTextPreview.INSTANCE, text, 0, 0, 6, null));
                $composer2.updateRememberedValue(value$iv);
            }
            final boolean zBooleanValue = ((Boolean) value$iv).booleanValue();
            $composer2.endReplaceGroup();
            Object[] objArr = {text};
            $composer2.startReplaceGroup(-69312231);
            ComposerKt.sourceInformation($composer2, "CC(remember):SubAgentRunDetail.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return SubAgentRunDetailKt.SubAgentCollapsibleText$lambda$8$lambda$7();
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer2.endReplaceGroup();
            final MutableState expanded$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv, $composer2, 48);
            Modifier modifier$iv$iv = AnimationModifierKt.animateContentSize$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), (FiniteAnimationSpec) null, (Function2) null, 3, (Object) null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1534674515, "C463@21470L362,463@21451L381:SubAgentRunDetail.kt#6dln9g");
            SelectionContainerKt.SelectionContainer((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1545563229, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentCollapsibleText$1$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C465@21538L10,464@21484L338:SubAgentRunDetail.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1545563229, $changed2, -1, "com.openminis.app.ui.chat.SubAgentCollapsibleText.<anonymous>.<anonymous> (SubAgentRunDetail.kt:464)");
                        }
                        long sp = TextUnitKt.getSp(13);
                        long j = ChatColorsKt.getChatColors($composer3, 0).getPrimaryText-0d7_KjU();
                        SystemFontFamily monospace = monospaced2 ? FontFamily.Companion.getMonospace() : FontFamily.Companion.getDefault();
                        TextKt.Text--4IGK_g(text, (Modifier) null, j, sp, (FontStyle) null, (FontWeight) null, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, (!zBooleanValue || SubAgentRunDetailKt.SubAgentCollapsibleText$lambda$9(expanded$delegate)) ? Integer.MAX_VALUE : 4, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 48, 120754);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 48, 1);
            $composer2.startReplaceGroup(-465135536);
            ComposerKt.sourceInformation($composer2, "473@21887L104,474@22067L14,475@22129L24,472@21865L303");
            if (zBooleanValue) {
                String strStringResource = StringResources_androidKt.stringResource(SubAgentCollapsibleText$lambda$9(expanded$delegate) ? R.string.subagent_detail_show_less : R.string.subagent_detail_show_more, $composer2, 0);
                long sp = TextUnitKt.getSp(12);
                FontWeight medium = FontWeight.Companion.getMedium();
                long jHelperAccent = HelperUiKt.helperAccent($composer2, 0);
                Modifier modifier = Modifier.Companion;
                $composer2.startReplaceGroup(-465126633);
                ComposerKt.sourceInformation($composer2, "CC(remember):SubAgentRunDetail.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changed(expanded$delegate);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return SubAgentRunDetailKt.SubAgentCollapsibleText$lambda$13$lambda$12$lambda$11(expanded$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer2.endReplaceGroup();
                TextKt.Text--4IGK_g(strStringResource, ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv2, 15, (Object) null), jHelperAccent, sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 199680, 0, 131024);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentRunDetailKt.SubAgentCollapsibleText$lambda$14(text, monospaced2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void SubAgentCollapsibleText$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState SubAgentCollapsibleText$lambda$8$lambda$7() {
        return SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SubAgentCollapsibleText$lambda$9(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentCollapsibleText$lambda$13$lambda$12$lambda$11(MutableState $expanded$delegate) {
        SubAgentCollapsibleText$lambda$10($expanded$delegate, !SubAgentCollapsibleText$lambda$9($expanded$delegate));
        return Unit.INSTANCE;
    }

    public static final void SubAgentTaskCard(final SubAgentTaskArgs args, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(args, "args");
        Composer $composer2 = $composer.startRestartGroup(1243909460);
        ComposerKt.sourceInformation($composer2, "C(SubAgentTaskCard)486@22470L45,486@22557L544,486@22446L655:SubAgentRunDetail.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(args) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1243909460, $dirty2, -1, "com.openminis.app.ui.chat.SubAgentTaskCard (SubAgentRunDetail.kt:485)");
            }
            HelperUiKt.m526AgentDetailCardT042LqI(StringResources_androidKt.stringResource(R.string.subagent_detail_task, $composer2, 0), NotesKt.getNotes(Icons.AutoMirrored.Filled.INSTANCE), 0L, null, ComposableLambdaKt.rememberComposableLambda(-1095431491, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt.SubAgentTaskCard.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    ComposerKt.sourceInformation($composer3, "C487@22567L528:SubAgentRunDetail.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1095431491, $changed2, -1, "com.openminis.app.ui.chat.SubAgentTaskCard.<anonymous> (SubAgentRunDetail.kt:487)");
                        }
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                        SubAgentTaskArgs subAgentTaskArgs = args;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.Companion;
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
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2009301787, "C488@22639L34:SubAgentRunDetail.kt#6dln9g");
                        SubAgentRunDetailKt.SubAgentCollapsibleText(subAgentTaskArgs.getTask(), false, $composer3, 0, 2);
                        $composer3.startReplaceGroup(1588838297);
                        ComposerKt.sourceInformation($composer3, "490@22761L10,490@22735L66,492@22844L48,493@22974L10,491@22818L199,495@23034L37");
                        if (subAgentTaskArgs.getContext().length() > 0) {
                            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(ChatColorsKt.getChatColors($composer3, 0).getSeparator-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 0, 3);
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.subagent_detail_context, $composer3, 0), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                            SubAgentRunDetailKt.SubAgentCollapsibleText(subAgentTaskArgs.getContext(), false, $composer3, 0, 2);
                        }
                        $composer3.endReplaceGroup();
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
            }, $composer2, 54), $composer2, 24576, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentRunDetailKt.SubAgentTaskCard$lambda$15(args, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SubAgentToolTimelineCard(final SubAgentRunDigest digest, final int limit, Composer $composer, final int $changed, final int i) {
        Intrinsics.checkNotNullParameter(digest, "digest");
        Composer $composer2 = $composer.startRestartGroup(714591226);
        ComposerKt.sourceInformation($composer2, "C(SubAgentToolTimelineCard)508@23451L58,516@23822L1411,507@23418L1815:SubAgentRunDetail.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(digest) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(limit) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                limit = 8;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(714591226, $dirty2, -1, "com.openminis.app.ui.chat.SubAgentToolTimelineCard (SubAgentRunDetail.kt:506)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.subagent_detail_recent_tool_calls, $composer2, 0);
            ImageVector list = ListKt.getList(Icons.AutoMirrored.Filled.INSTANCE);
            $composer2.startReplaceGroup(1854192461);
            ComposerKt.sourceInformation($composer2, "510@23604L199");
            Function2 function2 = digest.getTotal() > limit ? (Function2) ComposableLambdaKt.rememberComposableLambda(906923735, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt.SubAgentToolTimelineCard.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C512@23640L71,513@23755L10,511@23618L175:SubAgentRunDetail.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(906923735, $changed2, -1, "com.openminis.app.ui.chat.SubAgentToolTimelineCard.<anonymous> (SubAgentRunDetail.kt:511)");
                        }
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.subagent_detail_latest_of, new Object[]{Integer.valueOf(limit), Integer.valueOf(digest.getTotal())}, $composer3, 0), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).getTertiaryText-0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54) : null;
            $composer2.endReplaceGroup();
            HelperUiKt.m526AgentDetailCardT042LqI(strStringResource, list, 0L, function2, ComposableLambdaKt.rememberComposableLambda(-1888345807, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt.SubAgentToolTimelineCard.2
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) throws NoWhenBranchMatchedException {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void invoke(Composer $composer3, int $changed2) throws NoWhenBranchMatchedException {
                    Function0 factory$iv$iv$iv;
                    Function0 factory$iv$iv$iv2;
                    ComposerKt.sourceInformation($composer3, "C517@23832L1395:SubAgentRunDetail.kt#6dln9g");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1888345807, $changed2, -1, "com.openminis.app.ui.chat.SubAgentToolTimelineCard.<anonymous> (SubAgentRunDetail.kt:517)");
                    }
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                    SubAgentRunDigest subAgentRunDigest = digest;
                    int i3 = limit;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv = Modifier.Companion;
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                    Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv = factory$iv$iv$iv3;
                        $composer3.createNode(factory$iv$iv$iv);
                    } else {
                        factory$iv$iv$iv = factory$iv$iv$iv3;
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
                    int i4 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                    int i5 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1537927676, "C537@25076L141:SubAgentRunDetail.kt#6dln9g");
                    final List<Pair<String, Integer>> byTool = subAgentRunDigest.getByTool();
                    $composer3.startReplaceGroup(1335863775);
                    ComposerKt.sourceInformation($composer3, "520@24090L959,520@23980L1069");
                    if (byTool.size() > 1) {
                        FlowLayoutKt.FlowRow((Modifier) null, Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6)), Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(5)), (Alignment.Vertical) null, 0, 0, ComposableLambdaKt.rememberComposableLambda(909228155, true, new Function3<FlowRowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentToolTimelineCard$2$1$1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((FlowRowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(FlowRowScope $this$FlowRow, Composer $composer4, int $changed3) {
                                Function0 factory$iv$iv$iv4;
                                Iterator<Pair<String, Integer>> it;
                                Composer composer = $composer4;
                                Intrinsics.checkNotNullParameter($this$FlowRow, "$this$FlowRow");
                                ComposerKt.sourceInformation(composer, "C*525@24330L10,522@24167L842:SubAgentRunDetail.kt#6dln9g");
                                if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(909228155, $changed3, -1, "com.openminis.app.ui.chat.SubAgentToolTimelineCard.<anonymous>.<anonymous>.<anonymous> (SubAgentRunDetail.kt:521)");
                                    }
                                    Iterator<Pair<String, Integer>> it2 = byTool.iterator();
                                    while (it2.hasNext()) {
                                        Pair<String, Integer> next = it2.next();
                                        String tool = (String) next.component1();
                                        int count = ((Number) next.component2()).intValue();
                                        Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(BorderKt.border-xT4_qwU(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.constructor-impl((float) 0.5d), ChatColorsKt.getChatColors(composer, 0).getSeparator-0d7_KjU(), RoundedCornerShapeKt.RoundedCornerShape(50)), SubAgentRunDetailKt.TOOL_CHIP_HEIGHT), Dp.constructor-impl(7), 0.0f, 2, (Object) null);
                                        Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                                        Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(3));
                                        ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontal, centerVertically, composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                        int $changed$iv$iv2 = (432 << 3) & 112;
                                        ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                                        CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier(composer, modifier$iv$iv);
                                        Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                        ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                        if (!($composer4.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer4.startReusableNode();
                                        if ($composer4.getInserting()) {
                                            factory$iv$iv$iv4 = factory$iv$iv$iv5;
                                            composer.createNode(factory$iv$iv$iv4);
                                        } else {
                                            factory$iv$iv$iv4 = factory$iv$iv$iv5;
                                            $composer4.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                        Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                            it = it2;
                                        } else {
                                            it = it2;
                                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                            }
                                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                                            int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                                            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                            RowScope rowScope = RowScopeInstance.INSTANCE;
                                            int i7 = ((432 >> 6) & 112) | 6;
                                            ComposerKt.sourceInformationMarkerStart($composer4, -1344566189, "C531@24768L10,531@24707L118,532@24944L10,532@24854L129:SubAgentRunDetail.kt#6dln9g");
                                            IconKt.Icon-ww6aTOc(HelperUiKt.helperToolIcon(tool), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(9)), ChatColorsKt.getChatColors($composer4, 0).getSecondaryText-0d7_KjU(), $composer4, 432, 0);
                                            TextKt.Text--4IGK_g(HelperUiKt.helperToolLabel(tool) + " ×" + count, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).getSecondaryText-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, SubAgentRunDetailKt.chipTextStyle(10, false), $composer4, 0, 3072, 57338);
                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                            $composer4.endNode();
                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                            ComposerKt.sourceInformationMarkerEnd($composer4);
                                            composer = $composer4;
                                            it2 = it;
                                        }
                                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                                        int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                        RowScope rowScope2 = RowScopeInstance.INSTANCE;
                                        int i9 = ((432 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer4, -1344566189, "C531@24768L10,531@24707L118,532@24944L10,532@24854L129:SubAgentRunDetail.kt#6dln9g");
                                        IconKt.Icon-ww6aTOc(HelperUiKt.helperToolIcon(tool), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(9)), ChatColorsKt.getChatColors($composer4, 0).getSecondaryText-0d7_KjU(), $composer4, 432, 0);
                                        TextKt.Text--4IGK_g(HelperUiKt.helperToolLabel(tool) + " ×" + count, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).getSecondaryText-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, SubAgentRunDetailKt.chipTextStyle(10, false), $composer4, 0, 3072, 57338);
                                        ComposerKt.sourceInformationMarkerEnd($composer4);
                                        ComposerKt.sourceInformationMarkerEnd($composer4);
                                        $composer4.endNode();
                                        ComposerKt.sourceInformationMarkerEnd($composer4);
                                        ComposerKt.sourceInformationMarkerEnd($composer4);
                                        ComposerKt.sourceInformationMarkerEnd($composer4);
                                        composer = $composer4;
                                        it2 = it;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 1573296, 57);
                    }
                    $composer3.endReplaceGroup();
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv$iv = Modifier.Companion;
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                    int $i$f$Column = ((48 >> 3) & 14) | ((48 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, $i$f$Column);
                    int $changed$iv$iv2 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                    Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv2 = factory$iv$iv$iv4;
                        $composer3.createNode(factory$iv$iv$iv2);
                    } else {
                        factory$iv$iv$iv2 = factory$iv$iv$iv4;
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
                    int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i7 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 919595090, "C:SubAgentRunDetail.kt#6dln9g");
                    $composer3.startReplaceGroup(-663072303);
                    ComposerKt.sourceInformation($composer3, "*538@25186L17");
                    for (SubAgentRunDigest.Call call : subAgentRunDigest.recent(i3)) {
                        SubAgentRunDetailKt.TimelineRow(call, $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, 24576, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentRunDetailKt.SubAgentToolTimelineCard$lambda$16(digest, limit, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:102:0x0845  */
    /* JADX WARN: Code duplicated, block: B:50:0x028c  */
    /* JADX WARN: Code duplicated, block: B:52:0x029b  */
    /* JADX WARN: Code duplicated, block: B:53:0x0304  */
    /* JADX WARN: Code duplicated, block: B:54:0x0367  */
    /* JADX WARN: Code duplicated, block: B:55:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:58:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:62:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x059b  */
    /* JADX WARN: Code duplicated, block: B:74:0x059e  */
    /* JADX WARN: Code duplicated, block: B:77:0x062c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0638  */
    /* JADX WARN: Code duplicated, block: B:81:0x063e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0766  */
    /* JADX WARN: Code duplicated, block: B:93:0x0768  */
    /* JADX WARN: Code duplicated, block: B:95:0x076b  */
    /* JADX WARN: Code duplicated, block: B:99:0x07d4  */
    public static final void TimelineRow(final SubAgentRunDigest.Call call, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        MeasurePolicy measurePolicy$iv;
        String str;
        Composer $composer2;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        long nameColor;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        boolean z;
        Long durationMs;
        Composer $composer3 = $composer.startRestartGroup(-925564128);
        ComposerKt.sourceInformation($composer3, "C(TimelineRow)546@25322L14,547@25341L1991:SubAgentRunDetail.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(call) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-925564128, $dirty, -1, "com.openminis.app.ui.chat.TimelineRow (SubAgentRunDetail.kt:545)");
            }
            long accent = HelperUiKt.helperAccent($composer3, 0);
            Alignment.Vertical top = Alignment.Companion.getTop();
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontal, top, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv5);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((432 >> 6) & 112) | 6;
            RowScope $this$TimelineRow_u24lambda_u2421 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1825777185, "C548@25442L894,560@26345L800:SubAgentRunDetail.kt#6dln9g");
            Modifier modifier$iv2 = SizeKt.size-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14), Dp.constructor-impl(16));
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv6);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                measurePolicy$iv = measurePolicy$iv3;
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            } else {
                measurePolicy$iv = measurePolicy$iv3;
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i4 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -818296742, "C:SubAgentRunDetail.kt#6dln9g");
                switch (WhenMappings.$EnumSwitchMapping$0[call.getState().ordinal()]) {
                    case SendReturnMode.PREF_SEND /* 1 */:
                        $composer3.startReplaceGroup(-1966056963);
                        ComposerKt.sourceInformation($composer3, "551@25649L88");
                        $composer2 = $composer3;
                        DecorativeAnimationKt.DecorativeSpinner-eYu-_1M(accent, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(11)), Dp.constructor-impl((float) 1.6d), 0.0f, 0, $composer2, 432, 24);
                        $composer2.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer3.startReplaceGroup(-818065080);
                        ComposerKt.sourceInformation($composer3, "553@25808L117");
                        IconKt.Icon-ww6aTOc(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), HelperUiKt.getHelperStatusGreen(), $composer3, 3504, 0);
                        $composer3.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        $composer2 = $composer3;
                        break;
                    case 3:
                        $composer3.startReplaceGroup(-817874833);
                        ComposerKt.sourceInformation($composer3, "555@26000L110");
                        IconKt.Icon-ww6aTOc(CancelKt.getCancel(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), HelperUiKt.getHelperStatusRed(), $composer3, 3504, 0);
                        $composer3.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        $composer2 = $composer3;
                        break;
                    case 4:
                        $composer3.startReplaceGroup(-817687903);
                        ComposerKt.sourceInformation($composer3, "557@26255L10,557@26188L124");
                        IconKt.Icon-ww6aTOc(RemoveCircleKt.getRemoveCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), ChatColorsKt.getChatColors($composer3, 0).getTertiaryText-0d7_KjU(), $composer3, 432, 0);
                        $composer3.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                        $composer2 = $composer3;
                        break;
                    default:
                        $composer3.startReplaceGroup(-1966059319);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r13.endNode();
                ComposerKt.sourceInformationMarkerEnd((Composer) r13);
                ComposerKt.sourceInformationMarkerEnd((Composer) r13);
                ComposerKt.sourceInformationMarkerEnd((Composer) r13);
                Modifier modifier$iv3 = RowScope.weight$default($this$TimelineRow_u24lambda_u2421, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv3 = (48 << 3) & 112;
                String str2 = str;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str2);
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer3.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -817412529, "C562@26566L379:SubAgentRunDetail.kt#6dln9g");
                $composer3.startReplaceGroup(-1966030882);
                ComposerKt.sourceInformation($composer3, "561@26531L10");
                if (call.getState() == SubAgentRunDigest.CallState.RUNNING) {
                    nameColor = accent;
                } else {
                    nameColor = ChatColorsKt.getChatColors($composer3, 0).getPrimaryText-0d7_KjU();
                }
                $composer3.endReplaceGroup();
                Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
                Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv4 = Modifier.Companion;
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontal2, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv4 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str2);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer3.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i8 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -933765140, "C563@26688L109,564@26814L117:SubAgentRunDetail.kt#6dln9g");
                IconKt.Icon-ww6aTOc(HelperUiKt.helperToolIcon(call.getTool()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(11)), nameColor, $composer3, 432, 0);
                TextKt.Text--4IGK_g(HelperUiKt.helperToolLabel(call.getTool()), (Modifier) null, nameColor, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 3072, 122834);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-1966014986);
                ComposerKt.sourceInformation($composer3, "567@27048L10,567@27005L116");
                if (call.getTitle().length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TextKt.Text--4IGK_g(call.getTitle(), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 3120, 120818);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                durationMs = call.getDurationMs();
                $composer3.startReplaceGroup(-79597695);
                ComposerKt.sourceInformation($composer3, "*571@27292L10,571@27189L127");
                if (durationMs != null) {
                    long it = durationMs.longValue();
                    TextKt.Text--4IGK_g(SubAgentRunDigest.INSTANCE.durationLabel(it), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).getTertiaryText-0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, FontFamily.Companion.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 130994);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i10 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -818296742, "C:SubAgentRunDetail.kt#6dln9g");
            switch (WhenMappings.$EnumSwitchMapping$0[call.getState().ordinal()]) {
                case SendReturnMode.PREF_SEND /* 1 */:
                    $composer3.startReplaceGroup(-1966056963);
                    ComposerKt.sourceInformation($composer3, "551@25649L88");
                    $composer2 = $composer3;
                    DecorativeAnimationKt.DecorativeSpinner-eYu-_1M(accent, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(11)), Dp.constructor-impl((float) 1.6d), 0.0f, 0, $composer2, 432, 24);
                    $composer2.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                    break;
                case 2:
                    $composer3.startReplaceGroup(-818065080);
                    ComposerKt.sourceInformation($composer3, "553@25808L117");
                    IconKt.Icon-ww6aTOc(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), HelperUiKt.getHelperStatusGreen(), $composer3, 3504, 0);
                    $composer3.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                    $composer2 = $composer3;
                    break;
                case 3:
                    $composer3.startReplaceGroup(-817874833);
                    ComposerKt.sourceInformation($composer3, "555@26000L110");
                    IconKt.Icon-ww6aTOc(CancelKt.getCancel(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), HelperUiKt.getHelperStatusRed(), $composer3, 3504, 0);
                    $composer3.endReplaceGroup();
                    Unit unit9 = Unit.INSTANCE;
                    $composer2 = $composer3;
                    break;
                case 4:
                    $composer3.startReplaceGroup(-817687903);
                    ComposerKt.sourceInformation($composer3, "557@26255L10,557@26188L124");
                    IconKt.Icon-ww6aTOc(RemoveCircleKt.getRemoveCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), ChatColorsKt.getChatColors($composer3, 0).getTertiaryText-0d7_KjU(), $composer3, 432, 0);
                    $composer3.endReplaceGroup();
                    Unit unit10 = Unit.INSTANCE;
                    $composer2 = $composer3;
                    break;
                default:
                    $composer3.startReplaceGroup(-1966059319);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r13.endNode();
            ComposerKt.sourceInformationMarkerEnd((Composer) r13);
            ComposerKt.sourceInformationMarkerEnd((Composer) r13);
            ComposerKt.sourceInformationMarkerEnd((Composer) r13);
            Modifier modifier$iv5 = RowScope.weight$default($this$TimelineRow_u24lambda_u2421, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(2));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv5 = (48 << 3) & 112;
            String str3 = str;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer3.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv5);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i12 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -817412529, "C562@26566L379:SubAgentRunDetail.kt#6dln9g");
            $composer3.startReplaceGroup(-1966030882);
            ComposerKt.sourceInformation($composer3, "561@26531L10");
            if (call.getState() == SubAgentRunDigest.CallState.RUNNING) {
                nameColor = accent;
            } else {
                nameColor = ChatColorsKt.getChatColors($composer3, 0).getPrimaryText-0d7_KjU();
            }
            $composer3.endReplaceGroup();
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv6 = Modifier.Companion;
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontal3, centerVertically2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv6 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer3.createNode(factory$iv$iv$iv4);
            } else {
                factory$iv$iv$iv4 = factory$iv$iv$iv3;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i14 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -933765140, "C563@26688L109,564@26814L117:SubAgentRunDetail.kt#6dln9g");
            IconKt.Icon-ww6aTOc(HelperUiKt.helperToolIcon(call.getTool()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(11)), nameColor, $composer3, 432, 0);
            TextKt.Text--4IGK_g(HelperUiKt.helperToolLabel(call.getTool()), (Modifier) null, nameColor, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 3072, 122834);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-1966014986);
            ComposerKt.sourceInformation($composer3, "567@27048L10,567@27005L116");
            if (call.getTitle().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                TextKt.Text--4IGK_g(call.getTitle(), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 3120, 120818);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            durationMs = call.getDurationMs();
            $composer3.startReplaceGroup(-79597695);
            ComposerKt.sourceInformation($composer3, "*571@27292L10,571@27189L127");
            if (durationMs != null) {
                long it2 = durationMs.longValue();
                TextKt.Text--4IGK_g(SubAgentRunDigest.INSTANCE.durationLabel(it2), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).getTertiaryText-0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, FontFamily.Companion.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 130994);
                Unit unit11 = Unit.INSTANCE;
                Unit unit12 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentRunDetailKt.TimelineRow$lambda$22(call, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SubAgentLatestOutputCard(final String text, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer2 = $composer.startRestartGroup(1444795693);
        ComposerKt.sourceInformation($composer2, "C(SubAgentLatestOutputCard)581@27609L54,581@27705L45,581@27585L165:SubAgentRunDetail.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1444795693, $dirty2, -1, "com.openminis.app.ui.chat.SubAgentLatestOutputCard (SubAgentRunDetail.kt:580)");
            }
            HelperUiKt.m526AgentDetailCardT042LqI(StringResources_androidKt.stringResource(R.string.subagent_detail_latest_output, $composer2, 0), ChatBubbleOutlineKt.getChatBubbleOutline(Icons.INSTANCE.getDefault()), 0L, null, ComposableLambdaKt.rememberComposableLambda(-1940875050, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt.SubAgentLatestOutputCard.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C582@27715L29:SubAgentRunDetail.kt#6dln9g");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1940875050, $changed2, -1, "com.openminis.app.ui.chat.SubAgentLatestOutputCard.<anonymous> (SubAgentRunDetail.kt:582)");
                    }
                    SubAgentRunDetailKt.SubAgentCollapsibleText(text, false, $composer3, 0, 2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, 24576, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentRunDetailKt.SubAgentLatestOutputCard$lambda$23(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SubAgentActionsCard(final String childSessionId, final boolean canSteer, Composer $composer, final int $changed) {
        Composer $composer2;
        final MutableState confirmStop$delegate;
        Intrinsics.checkNotNullParameter(childSessionId, "childSessionId");
        Composer $composer3 = $composer.startRestartGroup(1165766688);
        ComposerKt.sourceInformation($composer3, "C(SubAgentActionsCard)P(1)591@28024L7,592@28066L7,593@28091L14,594@28156L22,594@28123L55,595@28200L49,596@28273L34,599@28371L48,599@28448L2815,599@28347L2916,657@31340L23,660@31576L269,666@31875L126,656@31296L716:SubAgentRunDetail.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(childSessionId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(canSteer) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1165766688, $dirty2, -1, "com.openminis.app.ui.chat.SubAgentActionsCard (SubAgentRunDetail.kt:590)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            CompositionLocal this_$iv2 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            FocusManager focus = (FocusManager) objConsume2;
            long accent = HelperUiKt.helperAccent($composer3, 0);
            Object[] objArr = {childSessionId};
            $composer3.startReplaceGroup(-1704319284);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentRunDetail.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return SubAgentRunDetailKt.SubAgentActionsCard$lambda$25$lambda$24();
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            MutableState draft$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv, $composer3, 48);
            $composer3.startReplaceGroup(-1704317849);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentRunDetail.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableIntState sentCount$delegate = (MutableIntState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1704315528);
            ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentRunDetail.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState confirmStop$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            boolean isBlank = StringsKt.isBlank(SubAgentActionsCard$lambda$26(draft$delegate));
            HelperUiKt.m526AgentDetailCardT042LqI(StringResources_androidKt.stringResource(R.string.subagent_detail_actions, $composer3, 0), TuneKt.getTune(Icons.INSTANCE.getDefault()), 0L, null, ComposableLambdaKt.rememberComposableLambda(1660641239, true, new AnonymousClass1(canSteer, accent, draft$delegate, isBlank, childSessionId, sentCount$delegate, focus, confirmStop$delegate2), $composer3, 54), $composer3, 24576, 12);
            if (SubAgentActionsCard$lambda$32(confirmStop$delegate2)) {
                $composer3.startReplaceGroup(-1704217395);
                ComposerKt.sourceInformation($composer3, "CC(remember):SubAgentRunDetail.kt#9igjgp");
                Object it$iv4 = $composer3.rememberedValue();
                if (it$iv4 == Composer.Companion.getEmpty()) {
                    confirmStop$delegate = confirmStop$delegate2;
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return SubAgentRunDetailKt.SubAgentActionsCard$lambda$35$lambda$34(confirmStop$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                } else {
                    confirmStop$delegate = confirmStop$delegate2;
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv4, ComposableLambdaKt.rememberComposableLambda(1783572979, true, new AnonymousClass3(context, childSessionId, confirmStop$delegate), $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1198801329, true, new AnonymousClass4(confirmStop$delegate), $composer3, 54), (Function2) null, ComposableSingletons$SubAgentRunDetailKt.INSTANCE.m479getLambda4$app_githubDebug(), ComposableSingletons$SubAgentRunDetailKt.INSTANCE.m480getLambda5$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            } else {
                $composer2 = $composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return SubAgentRunDetailKt.SubAgentActionsCard$lambda$36(childSessionId, canSteer, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState SubAgentActionsCard$lambda$25$lambda$24() {
        return SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SubAgentActionsCard$lambda$26(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentActionsCard$lambda$27(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SubAgentActionsCard$lambda$29(MutableIntState $sentCount$delegate) {
        IntState $this$getValue$iv = (IntState) $sentCount$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentActionsCard$lambda$30(MutableIntState $sentCount$delegate, int i) {
        $sentCount$delegate.setIntValue(i);
    }

    private static final boolean SubAgentActionsCard$lambda$32(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SubAgentActionsCard$lambda$33(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentActionsCard$1, reason: invalid class name */
    /* JADX INFO: compiled from: SubAgentRunDetail.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ long $accent;
        final /* synthetic */ boolean $canSteer;
        final /* synthetic */ String $childSessionId;
        final /* synthetic */ MutableState<Boolean> $confirmStop$delegate;
        final /* synthetic */ MutableState<String> $draft$delegate;
        final /* synthetic */ FocusManager $focus;
        final /* synthetic */ boolean $isBlank;
        final /* synthetic */ MutableIntState $sentCount$delegate;

        AnonymousClass1(boolean z, long j, MutableState<String> mutableState, boolean z2, String str, MutableIntState mutableIntState, FocusManager focusManager, MutableState<Boolean> mutableState2) {
            this.$canSteer = z;
            this.$accent = j;
            this.$draft$delegate = mutableState;
            this.$isBlank = z2;
            this.$childSessionId = str;
            this.$sentCount$delegate = mutableIntState;
            this.$focus = focusManager;
            this.$confirmStop$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Composer $composer2;
            String str;
            String str2;
            int i;
            ComposerKt.sourceInformation($composer, "C600@28458L2799:SubAgentRunDetail.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1660641239, $changed, -1, "com.openminis.app.ui.chat.SubAgentActionsCard.<anonymous> (SubAgentRunDetail.kt:600)");
                }
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10));
                boolean z = this.$canSteer;
                final long j = this.$accent;
                final MutableState<String> mutableState = this.$draft$delegate;
                final boolean z2 = this.$isBlank;
                final String str3 = this.$childSessionId;
                final MutableIntState mutableIntState = this.$sentCount$delegate;
                final FocusManager focusManager = this.$focus;
                final MutableState<Boolean> mutableState2 = this.$confirmStop$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.Companion;
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv);
                } else {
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
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i3 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 993089170, "C643@30712L22,638@30483L764:SubAgentRunDetail.kt#6dln9g");
                $composer.startReplaceGroup(-1491986296);
                ComposerKt.sourceInformation($composer, "602@28562L1649,634@30254L111,635@30413L10,633@30228L228");
                if (z) {
                    Alignment.Vertical bottom = Alignment.Companion.getBottom();
                    Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4));
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv2 = Modifier.Companion;
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontal, bottom, $composer, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv2 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                    Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        $composer.createNode(factory$iv$iv$iv2);
                    } else {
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
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i5 = ((432 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u248_u24lambda_u244 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 2099687013, "C607@29008L10,612@29318L10,610@29202L163,605@28776L14,603@28678L766,616@29481L45,619@29637L276,626@29937L256,617@29547L646:SubAgentRunDetail.kt#6dln9g");
                    String strSubAgentActionsCard$lambda$26 = SubAgentRunDetailKt.SubAgentActionsCard$lambda$26(mutableState);
                    TextStyle textStyle = new TextStyle(ChatColorsKt.getChatColors($composer, 0).getPrimaryText-0d7_KjU(), TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (DefaultConstructorMarker) null);
                    Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8));
                    str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    TextFieldColors textFieldColors = OutlinedTextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, (TextSelectionColors) null, j, ChatColorsKt.getChatColors($composer, 0).getSeparator-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 0, 0, 0, 0, 3072, 2147477503, 4095);
                    Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u248_u24lambda_u244, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    $composer.startReplaceGroup(-1040645183);
                    str2 = "CC(remember):SubAgentRunDetail.kt#9igjgp";
                    ComposerKt.sourceInformation($composer, str2);
                    boolean invalid$iv = $composer.changed(mutableState);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentActionsCard$1$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return SubAgentRunDetailKt.AnonymousClass1.invoke$lambda$8$lambda$4$lambda$1$lambda$0(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    OutlinedTextFieldKt.OutlinedTextField(strSubAgentActionsCard$lambda$26, (Function1) it$iv, modifierWeight$default, false, false, textStyle, (Function2) null, ComposableSingletons$SubAgentRunDetailKt.INSTANCE.m476getLambda1$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 4, 1, (MutableInteractionSource) null, shape, textFieldColors, $composer, 12582912, 905969664, 0, 1310552);
                    final String sendLabel = StringResources_androidKt.stringResource(R.string.subagent_detail_send, $composer, 0);
                    boolean z3 = !z2;
                    $composer.startReplaceGroup(-1040617369);
                    ComposerKt.sourceInformation($composer, str2);
                    boolean invalid$iv2 = $composer.changed(mutableState) | $composer.changed(str3) | $composer.changed(mutableIntState) | $composer.changedInstance(focusManager);
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentActionsCard$1$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return SubAgentRunDetailKt.AnonymousClass1.invoke$lambda$8$lambda$4$lambda$3$lambda$2(str3, focusManager, mutableState, mutableIntState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    i = 1;
                    IconButtonKt.IconButton((Function0) it$iv2, (Modifier) null, z3, (IconButtonColors) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-671192955, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentActionsCard$1$1$1$3
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C627@29963L208:SubAgentRunDetail.kt#6dln9g");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-671192955, $changed2, -1, "com.openminis.app.ui.chat.SubAgentActionsCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SubAgentRunDetail.kt:627)");
                                }
                                ImageVector send = SendKt.getSend(Icons.AutoMirrored.Filled.INSTANCE);
                                String str4 = sendLabel;
                                $composer3.startReplaceGroup(1186952802);
                                ComposerKt.sourceInformation($composer3, "629@30109L10");
                                long j2 = z2 ? ChatColorsKt.getChatColors($composer3, 0).getTertiaryText-0d7_KjU() : j;
                                $composer3.endReplaceGroup();
                                IconKt.Icon-ww6aTOc(send, str4, (Modifier) null, j2, $composer3, 0, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, 196608, 26);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer2 = $composer;
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(SubAgentRunDetailKt.SubAgentActionsCard$lambda$29(mutableIntState) > 0 ? R.string.subagent_detail_steer_sent : R.string.subagent_detail_steer_note, $composer2, 0), (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).getSecondaryText-0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                } else {
                    $composer2 = $composer;
                    str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    str2 = "CC(remember):SubAgentRunDetail.kt#9igjgp";
                    i = 1;
                }
                $composer2.endReplaceGroup();
                Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8))), Color.copy-wmQWz5c$default(HelperUiKt.getHelperStatusRed(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
                $composer2.startReplaceGroup(-1491918390);
                ComposerKt.sourceInformation($composer2, str2);
                Composer $this$cache$iv = $composer2;
                Object it$iv3 = $this$cache$iv.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentActionsCard$1$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return SubAgentRunDetailKt.AnonymousClass1.invoke$lambda$8$lambda$6$lambda$5(mutableState2);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv3, 15, (Object) null), 0.0f, Dp.constructor-impl(8), i, (Object) null);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv3 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv3);
                } else {
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                Composer $composer$iv = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i7 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2101891113, "C648@30938L114,649@31069L28,650@31119L36,650@31114L119:SubAgentRunDetail.kt#6dln9g");
                IconKt.Icon-ww6aTOc(StopCircleKt.getStopCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), HelperUiKt.getHelperStatusRed(), $composer$iv, 3504, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer$iv, 6);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.helper_stop, $composer$iv, 0), (Modifier) null, HelperUiKt.getHelperStatusRed(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv, 200064, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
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
        public static final Unit invoke$lambda$8$lambda$4$lambda$1$lambda$0(MutableState $draft$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SubAgentRunDetailKt.SubAgentActionsCard$lambda$27($draft$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$4$lambda$3$lambda$2(String $childSessionId, FocusManager $focus, MutableState $draft$delegate, MutableIntState $sentCount$delegate) {
            if (SubAgentUserSteer.INSTANCE.send(SubAgentRunDetailKt.SubAgentActionsCard$lambda$26($draft$delegate), $childSessionId)) {
                SubAgentRunDetailKt.SubAgentActionsCard$lambda$27($draft$delegate, "");
                SubAgentRunDetailKt.SubAgentActionsCard$lambda$30($sentCount$delegate, SubAgentRunDetailKt.SubAgentActionsCard$lambda$29($sentCount$delegate) + 1);
                FocusManager.clearFocus$default($focus, false, 1, (Object) null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$6$lambda$5(MutableState $confirmStop$delegate) {
            SubAgentRunDetailKt.SubAgentActionsCard$lambda$33($confirmStop$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SubAgentActionsCard$lambda$35$lambda$34(MutableState $confirmStop$delegate) {
        SubAgentActionsCard$lambda$33($confirmStop$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentActionsCard$3, reason: invalid class name */
    /* JADX INFO: compiled from: SubAgentRunDetail.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $childSessionId;
        final /* synthetic */ MutableState<Boolean> $confirmStop$delegate;
        final /* synthetic */ Context $context;

        AnonymousClass3(Context context, String str, MutableState<Boolean> mutableState) {
            this.$context = context;
            this.$childSessionId = str;
            this.$confirmStop$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C661@31615L143,661@31594L237:SubAgentRunDetail.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1783572979, $changed, -1, "com.openminis.app.ui.chat.SubAgentActionsCard.<anonymous> (SubAgentRunDetail.kt:661)");
            }
            $composer.startReplaceGroup(1570109604);
            ComposerKt.sourceInformation($composer, "CC(remember):SubAgentRunDetail.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changed(this.$childSessionId);
            final Context context = this.$context;
            final String str = this.$childSessionId;
            final MutableState<Boolean> mutableState = this.$confirmStop$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentActionsCard$3$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return SubAgentRunDetailKt.AnonymousClass3.invoke$lambda$1$lambda$0(context, str, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SubAgentRunDetailKt.INSTANCE.m477getLambda2$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context $context, String $childSessionId, MutableState $confirmStop$delegate) {
            SubAgentRunDetailKt.SubAgentActionsCard$lambda$33($confirmStop$delegate, false);
            SubAgentRunDetailKt.stopSubAgentByUser($context, $childSessionId, "user-stop-detail");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentActionsCard$4, reason: invalid class name */
    /* JADX INFO: compiled from: SubAgentRunDetail.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmStop$delegate;

        AnonymousClass4(MutableState<Boolean> mutableState) {
            this.$confirmStop$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmStop$delegate) {
            SubAgentRunDetailKt.SubAgentActionsCard$lambda$33($confirmStop$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C667@31914L23,667@31893L94:SubAgentRunDetail.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1198801329, $changed, -1, "com.openminis.app.ui.chat.SubAgentActionsCard.<anonymous> (SubAgentRunDetail.kt:667)");
            }
            $composer.startReplaceGroup(1570119052);
            ComposerKt.sourceInformation($composer, "CC(remember):SubAgentRunDetail.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmStop$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.SubAgentRunDetailKt$SubAgentActionsCard$4$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return SubAgentRunDetailKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$SubAgentRunDetailKt.INSTANCE.m478getLambda3$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }
}
