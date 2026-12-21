package com.openminis.app.ui.chat;

import android.content.Context;
import android.content.res.Configuration;
import android.text.format.DateFormat;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ErrorKt;
import androidx.compose.material.icons.filled.KeyboardArrowDownKt;
import androidx.compose.material.icons.filled.KeyboardArrowUpKt;
import androidx.compose.material.icons.filled.PsychologyKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.SpeedKt;
import androidx.compose.material.icons.filled.TuneKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.DatePickerDefaults;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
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
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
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
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.PointerIconCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaComponentsKt;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaSkin;
import com.omegabot.ui.OmegaSkinsKt;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.BuildConfig;
import com.openminis.app.R;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.scheduled.ScriptedToolTurn;
import com.openminis.app.ui.chat.search.ChatSearchHighlightsKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.DecorativeAnimationKt;
import com.openminis.app.ui.components.MinisMenuKt;
import com.openminis.app.ui.settings.AppearanceScreenKt;
import com.openminis.app.ui.settings.SoulSettingsScreenKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.util.ExpandToggleClickableKt;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ChatAssistantMessageUI.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u0004\u001a*\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0000\u001a!\u0010\u000e\u001a\u00020\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0001¢\u0006\u0002\u0010\u0012\u001a\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0002\u001a1\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010\u001c\u001a8\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00010\u001a¢\u0006\u0002\b\"H\u0001¢\u0006\u0002\u0010#\u001a'\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u00062\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001aH\u0001¢\u0006\u0002\u0010&\u001a%\u0010'\u001a\u00020\u00012\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a2\b\b\u0002\u0010)\u001a\u00020*H\u0003¢\u0006\u0002\u0010+\u001a\u0010\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020.H\u0000\u001aµ\u0001\u00100\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.2\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u00020.022\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001a2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001a2\u0014\b\u0002\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001042\u0014\b\u0002\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001042\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001a2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001a2\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001a2\b\b\u0002\u00109\u001a\u00020\u0015H\u0001¢\u0006\u0002\u0010:\u001a\u001f\u0010;\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u00032\b\u0010=\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0002\u0010>\u001a'\u0010?\u001a\u00020\u00012\u0006\u0010-\u001a\u00020.2\u0006\u0010<\u001a\u00020\u00032\b\b\u0002\u0010@\u001a\u00020\u0003H\u0001¢\u0006\u0002\u0010A\"\u000e\u0010/\u001a\u00020\u0015X\u0082T¢\u0006\u0002\n\u0000¨\u0006B²\u0006\n\u0010C\u001a\u00020DX\u008a\u0084\u0002²\u0006\n\u0010E\u001a\u00020DX\u008a\u0084\u0002²\u0006\n\u0010F\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010G\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010=\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010H\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\u0003X\u008a\u0084\u0002"}, d2 = {"AssistantHeader", "", "omega", "", "(ZLandroidx/compose/runtime/Composer;II)V", "formatReplyClock", "", "epochMs", "", "nowMs", "locale", "Ljava/util/Locale;", "zone", "Ljava/time/ZoneId;", "UsageCapsule", "usage", "Lcom/openminis/app/ui/chat/ChatTokenUsage;", "completedAt", "(Lcom/openminis/app/ui/chat/ChatTokenUsage;Ljava/lang/Long;Landroidx/compose/runtime/Composer;I)V", "formatTokenCount", "count", "", "AssistantMessageView", "message", "Lcom/openminis/app/ui/chat/ChatMessage;", "onRetry", "Lkotlin/Function0;", "revealed", "(Lcom/openminis/app/ui/chat/ChatMessage;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "BoundsTrackedBlock", "messageId", "slotKey", "markdown", "content", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "InlineErrorBanner", "error", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ToolStopButton", "onStop", "modifier", "Landroidx/compose/ui/Modifier;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "formatToolDetailsForClipboard", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "SHIMMER_PERIOD_MS", "ToolCallPill", "allToolBlocks", "", "onOpenTerminalWithCommand", "Lkotlin/Function1;", "onOpenDetail", "onRerunFromHere", "onCopyDetails", "onSearchInChat", "repeatCount", "(Lcom/openminis/app/ui/chat/AssistantBlock;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/Composer;II)V", "shouldAutoCollapseThinking", "isStreaming", "userIntent", "(ZLjava/lang/Boolean;)Z", "ThinkingBlock", "isLast", "(Lcom/openminis/app/ui/chat/AssistantBlock;ZZLandroidx/compose/runtime/Composer;II)V", "app_githubDebug", "soulO", "Lcom/openminis/app/agent/SoulMetadata;", "soulMeta", "showToolMenu", UiStates.EXPANDED, "showThinkingMenu", "showFullContent", "userScrolledAway", "userDragging"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChatAssistantMessageUIKt {
    private static final int SHIMMER_PERIOD_MS = 2800;

    /* JADX INFO: compiled from: ChatAssistantMessageUI.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ToolBlockStatus.values().length];
            try {
                iArr[ToolBlockStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ToolBlockStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ToolBlockStatus.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ToolBlockStatus.CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ToolBlockStatus.RUNNING.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ToolBlockStatus.STREAMING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ToolBlockStatus.PENDING.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssistantHeader$lambda$3(boolean z, int i, int i2, Composer composer, int i3) {
        AssistantHeader(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssistantHeader$lambda$7(boolean z, int i, int i2, Composer composer, int i3) {
        AssistantHeader(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssistantMessageView$lambda$23(ChatMessage chatMessage, Function0 function0, boolean z, int i, int i2, Composer composer, int i3) {
        AssistantMessageView(chatMessage, function0, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BoundsTrackedBlock$lambda$30(String str, String str2, String str3, Function2 function2, int i, Composer composer, int i2) {
        BoundsTrackedBlock(str, str2, str3, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineErrorBanner$lambda$37(String str, Function0 function0, int i, int i2, Composer composer, int i3) {
        InlineErrorBanner(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingBlock$lambda$92(AssistantBlock assistantBlock, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        ThinkingBlock(assistantBlock, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolCallPill$lambda$66(AssistantBlock assistantBlock, List list, Function0 function0, Function0 function1, Function1 function2, Function1 function3, Function0 function4, Function0 function5, Function0 function6, int i, int i2, int i3, Composer composer, int i4) {
        ToolCallPill(assistantBlock, list, function0, function1, function2, function3, function4, function5, function6, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolStopButton$lambda$40(Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ToolStopButton(function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageCapsule$lambda$15(ChatTokenUsage chatTokenUsage, Long l, int i, Composer composer, int i2) {
        UsageCapsule(chatTokenUsage, l, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageCapsule$lambda$8(ChatTokenUsage chatTokenUsage, Long l, int i, Composer composer, int i2) {
        UsageCapsule(chatTokenUsage, l, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AssistantHeader(boolean omega, Composer $composer, final int $changed, final int i) {
        final boolean omega2;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(1382133188);
        ComposerKt.sourceInformation($composer2, "C(AssistantHeader)308@15782L16,310@15901L1215:ChatAssistantMessageUI.kt#6dln9g");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            omega2 = omega;
        } else if (($changed & 6) == 0) {
            omega2 = omega;
            $dirty |= $composer2.changed(omega2) ? 4 : 2;
        } else {
            omega2 = omega;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            final boolean omega3 = i2 != 0 ? false : omega2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1382133188, $dirty, -1, "com.openminis.app.ui.chat.AssistantHeader (ChatAssistantMessageUI.kt:282)");
            }
            $composer2.startReplaceGroup(-625210839);
            ComposerKt.sourceInformation($composer2, "285@14539L16,286@14564L495");
            if (omega3) {
                State soulO$delegate = SnapshotStateKt.collectAsState(SoulStore.INSTANCE.getCachedMetadata(), null, $composer2, 0, 1);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Modifier modifier$iv$iv = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(12), 0.0f, Dp.m7946constructorimpl(4), 4, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv = (390 << 3) & 112;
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
                    function1 = constructor;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor;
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
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i4 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1769838001, "C287@14717L16,288@14746L39,292@15022L7,289@14798L251:ChatAssistantMessageUI.kt#6dln9g");
                OmegaComponentsKt.m9139OmegaFaceKz89ssw(Dp.m7946constructorimpl(20), null, false, $composer2, 6, 6);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), $composer2, 6);
                String name = AssistantHeader$lambda$0(soulO$delegate).getName();
                if (StringsKt.isBlank(name)) {
                    name = SoulMetadata.INSTANCE.getDEFAULT().getName();
                }
                String str = name;
                long sp = TextUnitKt.getSp(13);
                FontWeight medium = FontWeight.INSTANCE.getMedium();
                ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer2.consume(localOmegaSkin);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                TextKt.m3225Text4IGK_g(str, (Modifier) null, ((OmegaSkin) objConsume).m9385getInk20d7_KjU(), sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatAssistantMessageUIKt.AssistantHeader$lambda$3(omega3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            State soulMeta$delegate = SnapshotStateKt.collectAsState(SoulStore.INSTANCE.getCachedMetadata(), null, $composer2, 0, 1);
            String name2 = AssistantHeader$lambda$4(soulMeta$delegate).getName();
            if (StringsKt.isBlank(name2)) {
                name2 = SoulMetadata.INSTANCE.getDEFAULT().getName();
            }
            String displayName = name2;
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifier$iv$iv2 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(10), 0.0f, Dp.m7946constructorimpl(2), 5, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically2, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            boolean omega4 = omega3;
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i6 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1768186538, "C325@16715L158,331@16882L39,336@17078L11,332@16930L180:ChatAssistantMessageUI.kt#6dln9g");
            Brush sparkleGradient = Brush.INSTANCE.m5164linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(ChatScreenKt.getSparkleColor1()), Color.m5193boximpl(ChatScreenKt.getSparkleColor2())}), (14 & 2) != 0 ? Offset.INSTANCE.m4975getZeroF1C5BW0() : 0L, (14 & 4) != 0 ? Offset.INSTANCE.m4973getInfiniteF1C5BW0() : 0L, (14 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0);
            SoulSettingsScreenKt.m12425SoulIconGlyph53ZIcWk(AssistantHeader$lambda$4(soulMeta$delegate).getIcon(), Dp.m7946constructorimpl(18), TextUnitKt.getSp(15), sparkleGradient, $composer2, 3504, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
            TextKt.m3225Text4IGK_g(displayName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            omega2 = omega4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAssistantMessageUIKt.AssistantHeader$lambda$7(omega2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final SoulMetadata AssistantHeader$lambda$0(State<SoulMetadata> state) {
        Object thisObj$iv = state.getValue();
        return (SoulMetadata) thisObj$iv;
    }

    private static final SoulMetadata AssistantHeader$lambda$4(State<SoulMetadata> state) {
        Object thisObj$iv = state.getValue();
        return (SoulMetadata) thisObj$iv;
    }

    public static /* synthetic */ String formatReplyClock$default(long j, long j2, Locale locale, ZoneId zoneId, int i, Object obj) {
        ZoneId zoneIdSystemDefault;
        if ((i & 8) == 0) {
            zoneIdSystemDefault = zoneId;
        } else {
            zoneIdSystemDefault = ZoneId.systemDefault();
        }
        return formatReplyClock(j, j2, locale, zoneIdSystemDefault);
    }

    public static final String formatReplyClock(long epochMs, long nowMs, Locale locale, ZoneId zone) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(zone, "zone");
        ZonedDateTime at = Instant.ofEpochMilli(epochMs).atZone(zone);
        ZonedDateTime now = Instant.ofEpochMilli(nowMs).atZone(zone);
        String time = DateTimeFormatter.ofPattern("HH:mm", Locale.US).format(at);
        if (Intrinsics.areEqual(at.toLocalDate(), now.toLocalDate())) {
            Intrinsics.checkNotNull(time);
            return time;
        }
        String skeleton = at.getYear() == now.getYear() ? "MMMd" : DatePickerDefaults.YearAbbrMonthDaySkeleton;
        String pattern = DateFormat.getBestDateTimePattern(locale, skeleton);
        return DateTimeFormatter.ofPattern(pattern, locale).format(at) + StringUtils.SPACE + time;
    }

    public static final void UsageCapsule(final ChatTokenUsage usage, final Long completedAt, Composer $composer, final int $changed) {
        StringBuilder $this$UsageCapsule_u24lambda_u2410_u24lambda_u249;
        Object value$iv;
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-854885663);
        ComposerKt.sourceInformation($composer2, "C(UsageCapsule)P(1)382@19183L510,394@19888L145,397@20062L11,422@21587L10,398@20114L2518:ChatAssistantMessageUI.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(usage) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(completedAt) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-854885663, $dirty, -1, "com.openminis.app.ui.chat.UsageCapsule (ChatAssistantMessageUI.kt:378)");
            }
            if (usage == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatAssistantMessageUIKt.UsageCapsule$lambda$8(usage, completedAt, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-789062532);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                StringBuilder $this$UsageCapsule_u24lambda_u2410_u24lambda_u2410 = new StringBuilder();
                if (usage.getLatestContextTokens() > 0) {
                    $this$UsageCapsule_u24lambda_u2410_u24lambda_u249 = $this$UsageCapsule_u24lambda_u2410_u24lambda_u2410;
                    $this$UsageCapsule_u24lambda_u2410_u24lambda_u249.append("ctx:" + formatTokenCount(usage.getLatestContextTokens()) + StringUtils.SPACE);
                } else {
                    $this$UsageCapsule_u24lambda_u2410_u24lambda_u249 = $this$UsageCapsule_u24lambda_u2410_u24lambda_u2410;
                }
                $this$UsageCapsule_u24lambda_u2410_u24lambda_u249.append("in:" + formatTokenCount(usage.getInputTokens()));
                $this$UsageCapsule_u24lambda_u2410_u24lambda_u249.append(" out:" + formatTokenCount(usage.getOutputTokens()));
                if (usage.getCacheReadTokens() > 0) {
                    $this$UsageCapsule_u24lambda_u2410_u24lambda_u249.append(" cache:" + formatTokenCount(usage.getCacheReadTokens()));
                }
                if (usage.getCacheCreationTokens() > 0) {
                    $this$UsageCapsule_u24lambda_u2410_u24lambda_u249.append(" +cache:" + formatTokenCount(usage.getCacheCreationTokens()));
                }
                Object value$iv2 = $this$UsageCapsule_u24lambda_u2410_u24lambda_u2410.toString();
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            String summary = (String) it$iv;
            $composer2.endReplaceGroup();
            LocalDate today = LocalDate.now();
            $composer2.startReplaceGroup(-789040337);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(today) | (($dirty & 112) == 32);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                if (completedAt != null) {
                    long it = completedAt.longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    value$iv = formatReplyClock$default(it, jCurrentTimeMillis, locale, null, 8, null);
                } else {
                    value$iv = null;
                }
                $composer2.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            String clock = (String) it$iv2;
            $composer2.endReplaceGroup();
            long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
            long ink = Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(4));
            Modifier modifierClip = ClipKt.clip(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(2), 0.0f, Dp.m7946constructorimpl(2), 5, null), RoundedCornerShapeKt.RoundedCornerShape(50));
            long jM12755getUserBubble0d7_KjU = ChatColorsKt.getChatColors($composer2, 0).m12755getUserBubble0d7_KjU();
            Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM12755getUserBubble0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12755getUserBubble0d7_KjU) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12755getUserBubble0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12755getUserBubble0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12755getUserBubble0d7_KjU) : 0.0f), null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(3));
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -823728238, "C427@21806L156,433@21971L203:ChatAssistantMessageUI.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(SpeedKt.getSpeed(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(11)), ink, $composer2, 432, 0);
            TextKt.m3225Text4IGK_g(summary, (Modifier) null, ink, TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(11), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3078, 121778);
            $composer2.startReplaceGroup(-303654639);
            ComposerKt.sourceInformation($composer2, "*444@22349L28,445@22390L226");
            if (clock != null) {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                TextKt.m3225Text4IGK_g(clock, (Modifier) null, ink, TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(11), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3078, 121778);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAssistantMessageUIKt.UsageCapsule$lambda$15(usage, completedAt, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String formatTokenCount(int count) {
        if (count < 1000) {
            return String.valueOf(count);
        }
        double k = ((double) count) / 1000.0d;
        if (k % 1.0d == 0.0d) {
            return ((int) k) + "k";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.1fk", Arrays.copyOf(new Object[]{Double.valueOf(k)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final void AssistantMessageView(final ChatMessage message, Function0<Unit> function0, boolean revealed, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function1;
        boolean revealed2;
        Function0<ComposeUiNode> function2;
        String str;
        Object element$iv;
        boolean hasAnyTextBlock;
        int lastTextBlockIndex;
        Composer $composer2;
        boolean hasRealBlocks;
        boolean z;
        Function0<Unit> function3;
        Intrinsics.checkNotNullParameter(message, "message");
        Composer $composer3 = $composer.startRestartGroup(1606917490);
        ComposerKt.sourceInformation($composer3, "C(AssistantMessageView)476@23397L5953:ChatAssistantMessageUI.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(message) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function1 = function0;
        } else if (($changed & 48) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            revealed2 = revealed;
        } else if (($changed & 384) == 0) {
            revealed2 = revealed;
            $dirty |= $composer3.changed(revealed2) ? 256 : 128;
        } else {
            revealed2 = revealed;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function3 = function1;
            $composer2 = $composer3;
        } else {
            Function0<Unit> function4 = i2 != 0 ? null : function1;
            boolean revealed3 = i3 != 0 ? false : revealed2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1606917490, $dirty2, -1, "com.openminis.app.ui.chat.AssistantMessageView (ChatAssistantMessageUI.kt:475)");
            }
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(2), 1, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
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
                function2 = constructor;
                $composer3.createNode(function2);
            } else {
                function2 = constructor;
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
            Composer $composer$iv = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changed2 = ((6 >> 6) & 112) | 6;
            ColumnScope $this$AssistantMessageView_u24lambda_u2422 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1518690752, "C481@23516L17,591@29267L77,587@29121L223:ChatAssistantMessageUI.kt#6dln9g");
            AssistantHeader(false, $composer$iv, 0, 1);
            Iterable $this$filter$iv = message.getToolBlocks();
            int $i$f$filter = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Iterable $this$filter$iv2 = $this$filter$iv;
                AssistantBlock it = (AssistantBlock) element$iv$iv;
                int $i$f$filter2 = $i$f$filter;
                int compositeKeyHash$iv$iv2 = compositeKeyHash$iv$iv;
                if (Intrinsics.areEqual(it.getKind(), ScriptedToolTurn.STOP_REASON)) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter = $i$f$filter2;
                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv2;
            }
            List toolPillBlocks = (List) destination$iv$iv;
            List<AssistantBlock> toolBlocks = message.getToolBlocks();
            int $i$f$lastOrNull = 0;
            ListIterator<AssistantBlock> listIterator = toolBlocks.listIterator(toolBlocks.size());
            while (true) {
                List<AssistantBlock> list = toolBlocks;
                str = "thinking";
                if (!listIterator.hasPrevious()) {
                    element$iv = null;
                    break;
                }
                element$iv = listIterator.previous();
                AssistantBlock it2 = (AssistantBlock) element$iv;
                int $i$f$lastOrNull2 = $i$f$lastOrNull;
                if (Intrinsics.areEqual(it2.getKind(), "thinking")) {
                    break;
                }
                toolBlocks = list;
                $i$f$lastOrNull = $i$f$lastOrNull2;
            }
            AssistantBlock assistantBlock = (AssistantBlock) element$iv;
            String lastThinkingId = assistantBlock != null ? assistantBlock.getId() : null;
            AssistantBlock assistantBlock2 = (AssistantBlock) CollectionsKt.lastOrNull((List) message.getToolBlocks());
            String lastBlockIdOverall = assistantBlock2 != null ? assistantBlock2.getId() : null;
            Iterable $this$any$iv = message.getToolBlocks();
            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                hasAnyTextBlock = false;
            } else {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        hasAnyTextBlock = false;
                        break;
                    }
                    Object element$iv2 = it3.next();
                    AssistantBlock it4 = (AssistantBlock) element$iv2;
                    Iterable $this$any$iv2 = $this$any$iv;
                    if (Intrinsics.areEqual(it4.getKind(), "text")) {
                        hasAnyTextBlock = true;
                        break;
                    }
                    $this$any$iv = $this$any$iv2;
                }
            }
            List<AssistantBlock> toolBlocks2 = message.getToolBlocks();
            ListIterator<AssistantBlock> listIterator2 = toolBlocks2.listIterator(toolBlocks2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    lastTextBlockIndex = -1;
                    break;
                }
                AssistantBlock it5 = listIterator2.previous();
                List<AssistantBlock> list2 = toolBlocks2;
                if (Intrinsics.areEqual(it5.getKind(), "text")) {
                    lastTextBlockIndex = listIterator2.nextIndex();
                    break;
                }
                toolBlocks2 = list2;
            }
            $composer$iv.startReplaceGroup(-1197899204);
            ComposerKt.sourceInformation($composer$iv, "");
            Iterable $this$forEachIndexed$iv = message.getToolBlocks();
            int index$iv = 0;
            Iterator it6 = $this$forEachIndexed$iv.iterator();
            while (true) {
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                $composer2 = $composer3;
                if (it6.hasNext()) {
                    Object item$iv = it6.next();
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final AssistantBlock block = (AssistantBlock) item$iv;
                    int index = index$iv;
                    Composer $composer$iv2 = $composer$iv;
                    String kind = block.getKind();
                    switch (kind.hashCode()) {
                        case 3237038:
                            str = str;
                            lastThinkingId = lastThinkingId;
                            lastBlockIdOverall = lastBlockIdOverall;
                            if (kind.equals("info")) {
                                $composer$iv.startReplaceGroup(-1438204060);
                                ComposerKt.sourceInformation($composer$iv, "522@26136L24");
                                ChatMiscViewsKt.FallbackInfoBlock(block, null, $composer$iv, 0, 2);
                                $composer$iv.endReplaceGroup();
                                Unit unit = Unit.INSTANCE;
                            } else {
                                $composer$iv.startReplaceGroup(-1437055479);
                                ComposerKt.sourceInformation($composer$iv, "546@27324L51");
                                ToolCallPill(block, toolPillBlocks, null, null, null, null, null, null, null, 0, $composer$iv, 0, PointerIconCompat.TYPE_GRAB);
                                $composer$iv.endReplaceGroup();
                                Unit unit2 = Unit.INSTANCE;
                            }
                            break;
                        case 3556653:
                            str = str;
                            if (kind.equals("text")) {
                                $composer$iv.startReplaceGroup(-1438083532);
                                ComposerKt.sourceInformation($composer$iv, "534@26809L396,530@26577L628");
                                if (block.getContent().length() > 0) {
                                    boolean isLastTextBlock = index == lastTextBlockIndex;
                                    final boolean streaming = message.isStreaming() && isLastTextBlock;
                                    LargeContentGuardKt.LargeContentGuard(block.getContent(), streaming, "legacy-text:" + message.getId() + ":" + block.getId(), ComposableLambdaKt.rememberComposableLambda(-1134481472, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$AssistantMessageView$1$1$1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer4, int $changed3) {
                                            ComposerKt.sourceInformation($composer4, "C535@26839L340:ChatAssistantMessageUI.kt#6dln9g");
                                            if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-1134481472, $changed3, -1, "com.openminis.app.ui.chat.AssistantMessageView.<anonymous>.<anonymous>.<anonymous> (ChatAssistantMessageUI.kt:535)");
                                                }
                                                StreamingMarkdownTextKt.StreamingMarkdownText(block.getContent(), streaming, null, null, $composer4, 0, 12);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer4.skipToGroupEnd();
                                        }
                                    }, $composer$iv, 54), $composer$iv, 3072);
                                }
                                $composer$iv.endReplaceGroup();
                                Unit unit3 = Unit.INSTANCE;
                            } else {
                                lastThinkingId = lastThinkingId;
                                lastBlockIdOverall = lastBlockIdOverall;
                                $composer$iv.startReplaceGroup(-1437055479);
                                ComposerKt.sourceInformation($composer$iv, "546@27324L51");
                                ToolCallPill(block, toolPillBlocks, null, null, null, null, null, null, null, 0, $composer$iv, 0, PointerIconCompat.TYPE_GRAB);
                                $composer$iv.endReplaceGroup();
                                Unit unit4 = Unit.INSTANCE;
                            }
                            break;
                        case 1224578480:
                            if (kind.equals(str)) {
                                $composer$iv.startReplaceGroup(-1439412936);
                                ComposerKt.sourceInformation($composer$iv, "514@25822L225");
                                ThinkingLevel effectiveLevel = message.getThinkingLevel();
                                if (effectiveLevel == null) {
                                    effectiveLevel = ThinkingLevel.MEDIUM;
                                }
                                if (effectiveLevel.isEnabled()) {
                                    boolean isTrailingThinking = Intrinsics.areEqual(block.getId(), lastBlockIdOverall);
                                    ThinkingBlock(block, isTrailingThinking && message.isStreaming(), Intrinsics.areEqual(block.getId(), lastThinkingId), $composer$iv, 0, 0);
                                }
                                $composer$iv.endReplaceGroup();
                                Unit unit5 = Unit.INSTANCE;
                                lastThinkingId = lastThinkingId;
                                lastBlockIdOverall = lastBlockIdOverall;
                            } else {
                                str = str;
                                lastThinkingId = lastThinkingId;
                                lastBlockIdOverall = lastBlockIdOverall;
                                $composer$iv.startReplaceGroup(-1437055479);
                                ComposerKt.sourceInformation($composer$iv, "546@27324L51");
                                ToolCallPill(block, toolPillBlocks, null, null, null, null, null, null, null, 0, $composer$iv, 0, PointerIconCompat.TYPE_GRAB);
                                $composer$iv.endReplaceGroup();
                                Unit unit6 = Unit.INSTANCE;
                            }
                            break;
                        default:
                            str = str;
                            lastThinkingId = lastThinkingId;
                            lastBlockIdOverall = lastBlockIdOverall;
                            $composer$iv.startReplaceGroup(-1437055479);
                            ComposerKt.sourceInformation($composer$iv, "546@27324L51");
                            ToolCallPill(block, toolPillBlocks, null, null, null, null, null, null, null, 0, $composer$iv, 0, PointerIconCompat.TYPE_GRAB);
                            $composer$iv.endReplaceGroup();
                            Unit unit7 = Unit.INSTANCE;
                            break;
                    }
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    index$iv = index$iv2;
                    $composer3 = $composer2;
                    $composer$iv = $composer$iv2;
                    str = str;
                    lastThinkingId = lastThinkingId;
                    lastBlockIdOverall = lastBlockIdOverall;
                } else {
                    Composer $composer$iv3 = $composer$iv;
                    $composer$iv.endReplaceGroup();
                    Iterable $this$any$iv3 = message.getToolBlocks();
                    if (($this$any$iv3 instanceof Collection) && ((Collection) $this$any$iv3).isEmpty()) {
                        hasRealBlocks = false;
                    } else {
                        Iterator it7 = $this$any$iv3.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                Object element$iv3 = it7.next();
                                AssistantBlock it8 = (AssistantBlock) element$iv3;
                                Iterable $this$any$iv4 = $this$any$iv3;
                                if (Intrinsics.areEqual(it8.getKind(), "info")) {
                                    $this$any$iv3 = $this$any$iv4;
                                } else {
                                    hasRealBlocks = true;
                                }
                            } else {
                                hasRealBlocks = false;
                            }
                        }
                    }
                    $composer$iv.startReplaceGroup(-1197811184);
                    ComposerKt.sourceInformation($composer$iv, "554@27680L17");
                    if (message.isStreaming()) {
                        if ((message.getContent().length() == 0) && !hasRealBlocks) {
                            ChatIndicatorsKt.TypingIndicator(0, 0, null, $composer$iv, 0, 7);
                        }
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(-1197803945);
                    ComposerKt.sourceInformation($composer$iv, "563@28066L174,559@27878L362");
                    if (!hasAnyTextBlock) {
                        if (message.getContent().length() > 0) {
                            LargeContentGuardKt.LargeContentGuard(message.getContent(), message.isStreaming(), "legacy-fallback:" + message.getId(), ComposableLambdaKt.rememberComposableLambda(1999259729, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$AssistantMessageView$1$2
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed3) {
                                    ComposerKt.sourceInformation($composer4, "C564@28084L142:ChatAssistantMessageUI.kt#6dln9g");
                                    if (($changed3 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1999259729, $changed3, -1, "com.openminis.app.ui.chat.AssistantMessageView.<anonymous>.<anonymous> (ChatAssistantMessageUI.kt:564)");
                                        }
                                        StreamingMarkdownTextKt.StreamingMarkdownText(message.getContent(), message.isStreaming(), null, null, $composer4, 0, 12);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }, $composer$iv, 54), $composer$iv, 3072);
                        }
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(-1197787251);
                    ComposerKt.sourceInformation($composer$iv, "573@28383L59");
                    if (message.getError() != null) {
                        z = false;
                        InlineErrorBanner(message.getError(), function4, $composer$iv, $dirty2 & 112, 0);
                    } else {
                        z = false;
                    }
                    $composer$iv.endReplaceGroup();
                    AnimatedVisibilityKt.AnimatedVisibility($this$AssistantMessageView_u24lambda_u2422, (message.isStreaming() || !revealed3) ? z : true, (Modifier) null, EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-246175388, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$AssistantMessageView$1$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
                            invoke(animatedVisibilityScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer4, int $changed3) {
                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                            ComposerKt.sourceInformation($composer4, "C592@29281L53:ChatAssistantMessageUI.kt#6dln9g");
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-246175388, $changed3, -1, "com.openminis.app.ui.chat.AssistantMessageView.<anonymous>.<anonymous> (ChatAssistantMessageUI.kt:592)");
                            }
                            ChatAssistantMessageUIKt.UsageCapsule(message.getTokenUsage(), message.getCompletedAt(), $composer4, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer$iv, 54), $composer$iv, ($changed2 & 14) | 1600512, 18);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function3 = function4;
                    revealed2 = revealed3;
                }
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function5 = function3;
            final boolean z2 = revealed2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAssistantMessageUIKt.AssistantMessageView$lambda$23(message, function5, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void BoundsTrackedBlock(final String messageId, final String slotKey, final String markdown, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(slotKey, "slotKey");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-163379399);
        ComposerKt.sourceInformation($composer2, "C(BoundsTrackedBlock)P(2,3,1)611@29891L7,613@29957L102,612@29903L189,619@30159L66,619@30122L103:ChatAssistantMessageUI.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(messageId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(slotKey) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(markdown) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-163379399, $dirty2, -1, "com.openminis.app.ui.chat.BoundsTrackedBlock (ChatAssistantMessageUI.kt:610)");
            }
            ProvidableCompositionLocal<MessageBoundsRegistry> localMessageBoundsRegistry = MessageBoundsRegistryKt.getLocalMessageBoundsRegistry();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localMessageBoundsRegistry);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final MessageBoundsRegistry registry = (MessageBoundsRegistry) objConsume;
            Modifier.Companion companion = Modifier.INSTANCE;
            $composer2.startReplaceGroup(-1794692432);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 896) == 256) | $composer2.changedInstance(registry) | (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatAssistantMessageUIKt.BoundsTrackedBlock$lambda$25$lambda$24(registry, messageId, slotKey, markdown, (LayoutCoordinates) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = OnGloballyPositionedModifierKt.onGloballyPositioned(companion, (Function1) it$iv);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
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
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1161575921, "C617@30077L9:ChatAssistantMessageUI.kt#6dln9g");
            content.invoke($composer2, Integer.valueOf(($dirty2 >> 9) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-1794686004);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(registry) | (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatAssistantMessageUIKt.BoundsTrackedBlock$lambda$29$lambda$28(registry, messageId, slotKey, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(messageId, slotKey, (Function1) it$iv2, $composer2, ($dirty2 & 14) | ($dirty2 & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAssistantMessageUIKt.BoundsTrackedBlock$lambda$30(messageId, slotKey, markdown, content, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BoundsTrackedBlock$lambda$25$lambda$24(MessageBoundsRegistry $registry, String $messageId, String $slotKey, String $markdown, LayoutCoordinates coords) {
        Intrinsics.checkNotNullParameter(coords, "coords");
        if ($registry != null) {
            $registry.put($messageId, $slotKey, LayoutCoordinatesKt.boundsInWindow(coords), $markdown);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult BoundsTrackedBlock$lambda$29$lambda$28(final MessageBoundsRegistry $registry, final String $messageId, final String $slotKey, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$BoundsTrackedBlock$lambda$29$lambda$28$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                if ($registry != null) {
                    $registry.remove($messageId, $slotKey);
                }
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:67:0x035d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0448  */
    /* JADX WARN: Code duplicated, block: B:72:0x0454  */
    /* JADX WARN: Code duplicated, block: B:73:0x045a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0591  */
    /* JADX WARN: Code duplicated, block: B:86:0x05bb  */
    public static final void InlineErrorBanner(final String error, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        final Function0<Unit> function1;
        Function0<ComposeUiNode> function2;
        String str;
        Function0<ComposeUiNode> function3;
        String str2;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Intrinsics.checkNotNullParameter(error, "error");
        Composer $composer2 = $composer.startRestartGroup(1385920447);
        ComposerKt.sourceInformation($composer2, "C(InlineErrorBanner)627@30403L7,636@30751L106,635@30717L2,628@30415L2267:ChatAssistantMessageUI.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(error) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function1 = function0;
        } else if (($changed & 48) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            Function0<Unit> function5 = i2 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1385920447, $dirty2, -1, "com.openminis.app.ui.chat.InlineErrorBanner (ChatAssistantMessageUI.kt:626)");
            }
            ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localClipboardManager);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final ClipboardManager clipboard = (ClipboardManager) objConsume;
            Modifier modifierClip = ClipKt.clip(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()));
            long jM9411getBad0d7_KjU = OmegaTokens.INSTANCE.m9411getBad0d7_KjU();
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9411getBad0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9411getBad0d7_KjU) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9411getBad0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9411getBad0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9411getBad0d7_KjU) : 0.0f), null, 2, null);
            $composer2.startReplaceGroup(-542937741);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(clipboard) | (($dirty2 & 14) == 4);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatAssistantMessageUIKt.InlineErrorBanner$lambda$32$lambda$31(clipboard, error);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function0 function6 = (Function0) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-542938933);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m310combinedClickablehoGz1lA(modifierM260backgroundbw27NRU$default, (239 & 1) != 0, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : function6, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(6));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor2;
                $composer2.createNode(function2);
            } else {
                function2 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                function3 = function2;
            } else {
                str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                function3 = function2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$InlineErrorBanner_u24lambda_u2436 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1908894125, "C643@31004L198,649@31211L39,652@31376L92,650@31259L451:ChatAssistantMessageUI.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(ErrorKt.getError(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                str2 = str;
                TextKt.m3226TextIbK3jfQ(ChatSearchHighlightsKt.rememberChatSearchHighlighted(error, "error", 0, $composer2, ($dirty2 & 14) | 48, 4), RowScope.weight$default($this$InlineErrorBanner_u24lambda_u2436, Modifier.INSTANCE, 1.0f, false, 2, null), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), TextUnitKt.getSp(12), null, null, null, 0L, null, null, TextUnitKt.getSp(16), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, null, null, null, $composer2, 3072, 3126, 250864);
                $composer2.startReplaceGroup(2016654917);
                ComposerKt.sourceInformation($composer2, "661@31754L39,662@31806L860");
                if (function5 != null) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                    Modifier modifierClip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM9411getBad0d7_KjU2 = OmegaTokens.INSTANCE.m9411getBad0d7_KjU();
                    Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(jM9411getBad0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9411getBad0d7_KjU2) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9411getBad0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9411getBad0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9411getBad0d7_KjU2) : 0.0f), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function5), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3));
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv2 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function4 = constructor;
                        $composer2.createNode(function4);
                    } else {
                        function4 = constructor;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i6 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1607255091, "C670@32195L240,676@32452L39,677@32513L45,677@32508L144:ChatAssistantMessageUI.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), $composer2, 432, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_longpress_retry, $composer2, 0), (Modifier) null, OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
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
                function1 = function5;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i8 = ((384 >> 6) & 112) | 6;
            RowScope $this$InlineErrorBanner_u24lambda_u2437 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1908894125, "C643@31004L198,649@31211L39,652@31376L92,650@31259L451:ChatAssistantMessageUI.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(ErrorKt.getError(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            str2 = str;
            TextKt.m3226TextIbK3jfQ(ChatSearchHighlightsKt.rememberChatSearchHighlighted(error, "error", 0, $composer2, ($dirty2 & 14) | 48, 4), RowScope.weight$default($this$InlineErrorBanner_u24lambda_u2437, Modifier.INSTANCE, 1.0f, false, 2, null), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), TextUnitKt.getSp(12), null, null, null, 0L, null, null, TextUnitKt.getSp(16), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 3, 0, null, null, null, $composer2, 3072, 3126, 250864);
            $composer2.startReplaceGroup(2016654917);
            ComposerKt.sourceInformation($composer2, "661@31754L39,662@31806L860");
            if (function5 != null) {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
                Modifier modifierClip3 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long jM9411getBad0d7_KjU3 = OmegaTokens.INSTANCE.m9411getBad0d7_KjU();
                Modifier modifier$iv$iv2 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierClip3, Color.m5201copywmQWz5c(jM9411getBad0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9411getBad0d7_KjU3) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9411getBad0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9411getBad0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9411getBad0d7_KjU3) : 0.0f), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function5), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3));
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function4 = constructor;
                    $composer2.createNode(function4);
                } else {
                    function4 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i10 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1607255091, "C670@32195L240,676@32452L39,677@32513L45,677@32508L144:ChatAssistantMessageUI.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), $composer2, 432, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_longpress_retry, $composer2, 0), (Modifier) null, OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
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
            function1 = function5;
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAssistantMessageUIKt.InlineErrorBanner$lambda$37(error, function1, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineErrorBanner$lambda$32$lambda$31(ClipboardManager $clipboard, String $error) {
        $clipboard.setText(new AnnotatedString($error, null, 2, null));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0253  */
    /* JADX WARN: Code duplicated, block: B:55:0x025f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0265  */
    /* JADX WARN: Code duplicated, block: B:67:0x036a  */
    private static final void ToolStopButton(final Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Function0<ComposeUiNode> function1;
        Modifier modifier$iv$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(465139040);
        ComposerKt.sourceInformation($composer2, "C(ToolStopButton)P(1)699@33360L34,704@33724L650:ChatAssistantMessageUI.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(465139040, $dirty2, -1, "com.openminis.app.ui.chat.ToolStopButton (ChatAssistantMessageUI.kt:698)");
            }
            String label = StringResources_androidKt.stringResource(R.string.stop_tool, $composer2, 0);
            Modifier modifier$iv = SizeKt.m887size3ABfNKs(modifier3, Dp.m7946constructorimpl(18));
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                modifier$iv$iv = modifier$iv;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                modifier$iv$iv = modifier$iv;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1538525805, "C708@33831L537:ChatAssistantMessageUI.kt#6dln9g");
                Modifier modifier$iv2 = ClickableKt.m300clickableoSLSa3U(ClipKt.clip(SizeKt.m879requiredSize3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), (15 & 1) != 0, (15 & 2) != 0 ? null : label, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1162310490, "C718@34153L205:ChatAssistantMessageUI.kt#6dln9g");
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(2))), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), null, 2, null), $composer2, 0);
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
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1538525805, "C708@33831L537:ChatAssistantMessageUI.kt#6dln9g");
            Modifier modifier$iv3 = ClickableKt.m300clickableoSLSa3U(ClipKt.clip(SizeKt.m879requiredSize3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6))), (15 & 1) != 0, (15 & 2) != 0 ? null : label, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
            Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1162310490, "C718@34153L205:ChatAssistantMessageUI.kt#6dln9g");
            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(2))), OmegaTokens.INSTANCE.m9411getBad0d7_KjU(), null, 2, null), $composer2, 0);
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAssistantMessageUIKt.ToolStopButton$lambda$40(function0, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String formatToolDetailsForClipboard(AssistantBlock block) {
        String string;
        String statusLabel;
        Intrinsics.checkNotNullParameter(block, "block");
        String raw = block.getToolArgs();
        if (StringsKt.isBlank(raw)) {
            string = "(none)";
        } else {
            try {
                Character chFirstOrNull = StringsKt.firstOrNull(StringsKt.trimStart((CharSequence) raw).toString());
                if (chFirstOrNull != null && chFirstOrNull.charValue() == '{') {
                    string = new JSONObject(raw).toString(2);
                } else {
                    string = (chFirstOrNull != null && chFirstOrNull.charValue() == '[') ? new JSONArray(raw).toString(2) : raw;
                }
            } catch (Exception e) {
                string = raw;
            }
        }
        String prettyInput = string;
        ToolBlockStatus toolStatus = block.getToolStatus();
        switch (toolStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$0[toolStatus.ordinal()]) {
            case -1:
                statusLabel = "unknown";
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                statusLabel = "success";
                break;
            case 2:
                statusLabel = "error";
                break;
            case 3:
                statusLabel = "timeout";
                break;
            case 4:
                statusLabel = RemoteStatus.CANCELLED;
                break;
            case 5:
            case 6:
            case 7:
                statusLabel = "running";
                break;
        }
        String resultText = block.getContent();
        StringBuilder $this$formatToolDetailsForClipboard_u24lambda_u2442 = new StringBuilder();
        $this$formatToolDetailsForClipboard_u24lambda_u2442.append("## Tool Call\n");
        $this$formatToolDetailsForClipboard_u24lambda_u2442.append("name: ").append(block.getToolName()).append('\n');
        $this$formatToolDetailsForClipboard_u24lambda_u2442.append("id: ").append(block.getId()).append('\n');
        $this$formatToolDetailsForClipboard_u24lambda_u2442.append("input:\n").append(prettyInput).append('\n');
        $this$formatToolDetailsForClipboard_u24lambda_u2442.append('\n');
        $this$formatToolDetailsForClipboard_u24lambda_u2442.append("## Tool Result\n");
        $this$formatToolDetailsForClipboard_u24lambda_u2442.append("(").append(resultText.length()).append(" chars, ").append(statusLabel).append(")\n");
        if (resultText.length() > 0) {
            $this$formatToolDetailsForClipboard_u24lambda_u2442.append(resultText);
        }
        return $this$formatToolDetailsForClipboard_u24lambda_u2442.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolCallPill$lambda$44$lambda$43(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolCallPill$lambda$46$lambda$45(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final void ToolCallPill(final AssistantBlock block, List<AssistantBlock> list, Function0<Unit> function0, Function0<Unit> function1, Function1<? super String, Unit> function2, Function1<? super String, Unit> function3, Function0<Unit> function4, Function0<Unit> function5, Function0<Unit> function6, int repeatCount, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function7;
        Function0<Unit> function8;
        Function0<Unit> function9;
        List<AssistantBlock> listListOf;
        Function0<Unit> function10;
        Function1<? super String, Unit> function11;
        int $dirty;
        int repeatCount2;
        Function0<Unit> function12;
        Function0<Unit> function13;
        Function1<? super String, Unit> function14;
        Object it$iv;
        String controlSummary;
        long iconTint;
        Composer $composer2;
        String durationText;
        Function0<ComposeUiNode> function15;
        Composer $composer3;
        Function0<ComposeUiNode> function16;
        Function0 function17;
        Object value$iv;
        final AssistantBlock assistantBlock;
        final Function1<? super String, Unit> function18;
        Function1<? super String, Unit> function19;
        Function0<ComposeUiNode> function20;
        Function0<ComposeUiNode> function21;
        Function0<Unit> function22;
        final State<Long> state;
        int repeatCount3;
        final MutableState showToolMenu$delegate;
        Function1<? super String, Unit> function23;
        List<AssistantBlock> list2;
        Function0<Unit> function24;
        Function0<Unit> function25;
        Function0<Unit> function26;
        Function0<Unit> function27;
        Intrinsics.checkNotNullParameter(block, "block");
        Composer $composer4 = $composer.startRestartGroup(-1102297648);
        ComposerKt.sourceInformation($composer4, "C(ToolCallPill)P(1!1,6,8,4,3,5)*836@39790L27,877@41893L34,882@42158L9422:ChatAssistantMessageUI.kt#6dln9g");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer4.changed(block) ? 4 : 2;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer4.changedInstance(function1) ? 2048 : 1024;
        }
        int i3 = i & 32;
        if (i3 != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function7 = function3;
        } else if ((196608 & $changed) == 0) {
            function7 = function3;
            $dirty2 |= $composer4.changedInstance(function7) ? 131072 : 65536;
        } else {
            function7 = function3;
        }
        int i4 = i & 64;
        if (i4 != 0) {
            $dirty2 |= 1572864;
            function8 = function4;
        } else if ((1572864 & $changed) == 0) {
            function8 = function4;
            $dirty2 |= $composer4.changedInstance(function8) ? 1048576 : 524288;
        } else {
            function8 = function4;
        }
        int i5 = i & 128;
        if (i5 != 0) {
            $dirty2 |= 12582912;
            function9 = function5;
        } else if ((12582912 & $changed) == 0) {
            function9 = function5;
            $dirty2 |= $composer4.changedInstance(function9) ? 8388608 : 4194304;
        } else {
            function9 = function5;
        }
        int i6 = i & 256;
        if (i6 != 0) {
            $dirty2 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty2 |= $composer4.changedInstance(function6) ? 67108864 : 33554432;
        }
        int i7 = i & 512;
        if (i7 != 0) {
            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty2 |= $composer4.changed(repeatCount) ? 536870912 : 268435456;
        }
        if (($dirty2 & 306775043) == 306775042 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            list2 = list;
            function10 = function0;
            function23 = function2;
            function25 = function6;
            repeatCount3 = repeatCount;
            function19 = function7;
            function24 = function8;
            function27 = function9;
            $composer3 = $composer4;
            function26 = function1;
        } else {
            $composer4.startDefaults();
            ComposerKt.sourceInformation($composer4, "788@36801L2,792@37041L2");
            if (($changed & 1) == 0 || $composer4.getDefaultsInvalid()) {
                if ((i & 2) != 0) {
                    listListOf = CollectionsKt.listOf(block);
                    $dirty2 &= -113;
                } else {
                    listListOf = list;
                }
                function10 = (i & 4) != 0 ? null : function0;
                Function0<Unit> function28 = i2 != 0 ? null : function1;
                if ((i & 16) != 0) {
                    $composer4.startReplaceGroup(-566593245);
                    ComposerKt.sourceInformation($composer4, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                    Object it$iv2 = $composer4.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatAssistantMessageUIKt.ToolCallPill$lambda$44$lambda$43((String) obj);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                    } else {
                        it$iv = it$iv2;
                    }
                    function11 = (Function1) it$iv;
                    $composer4.endReplaceGroup();
                } else {
                    function11 = function2;
                }
                if (i3 != 0) {
                    $composer4.startReplaceGroup(-566585565);
                    ComposerKt.sourceInformation($composer4, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                    Object it$iv3 = $composer4.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatAssistantMessageUIKt.ToolCallPill$lambda$46$lambda$45((String) obj);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer4.endReplaceGroup();
                    function7 = (Function1) it$iv3;
                }
                if (i4 != 0) {
                    function8 = null;
                }
                if (i5 != 0) {
                    function9 = null;
                }
                Function0<Unit> function29 = i6 != 0 ? null : function6;
                if (i7 != 0) {
                    $dirty = $dirty2;
                    repeatCount2 = 1;
                    function12 = function29;
                    function13 = function28;
                    function14 = function11;
                } else {
                    $dirty = $dirty2;
                    repeatCount2 = repeatCount;
                    function12 = function29;
                    function13 = function28;
                    function14 = function11;
                }
            } else {
                $composer4.skipToGroupEnd();
                if ((i & 2) != 0) {
                    $dirty2 &= -113;
                }
                listListOf = list;
                function10 = function0;
                function13 = function1;
                function12 = function6;
                repeatCount2 = repeatCount;
                $dirty = $dirty2;
                function14 = function2;
            }
            $composer4.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1102297648, $dirty, -1, "com.openminis.app.ui.chat.ToolCallPill (ChatAssistantMessageUI.kt:802)");
            }
            boolean z = BuildConfig.DEBUG;
            boolean isRunning = block.getToolStatus() == ToolBlockStatus.RUNNING || block.getToolStatus() == ToolBlockStatus.STREAMING || block.getToolStatus() == ToolBlockStatus.PENDING;
            boolean isDone = block.getToolStatus() == ToolBlockStatus.SUCCESS;
            List<AssistantBlock> list3 = listListOf;
            boolean isFailed = block.getToolStatus() == ToolBlockStatus.FAILED || block.getToolStatus() == ToolBlockStatus.TIMEOUT;
            boolean isCancelled = block.getToolStatus() == ToolBlockStatus.CANCELLED;
            long toolAccent = ChatToolFormattingKt.toolAccentColor(block.getToolName());
            String strHelperControlSummary = HelperUiKt.helperControlSummary(block, $composer4, $dirty & 14);
            if (!HelperRunner.INSTANCE.isSubAgentToolName(block.getToolName())) {
                controlSummary = null;
            }
            ImageVector toolIcon = controlSummary != null ? TuneKt.getTune(Icons.INSTANCE.getDefault()) : ChatToolFormattingKt.toolIconFor(block.getToolName());
            if (isFailed) {
                controlSummary = strHelperControlSummary;
                controlSummary = strHelperControlSummary;
                iconTint = ChatScreenKt.getToolErrorColor();
            } else if (isCancelled) {
                iconTint = ChatScreenKt.getToolCancelColor();
            } else {
                iconTint = isDone ? ChatScreenKt.getToolCheckColor() : toolAccent;
            }
            ImageVector displayIcon = toolIcon;
            if (block.getDurationMs() <= 0 || isRunning) {
                $composer2 = $composer4;
                durationText = null;
            } else {
                $composer2 = $composer4;
                double seconds = block.getDurationMs() / 1000.0d;
                if (seconds < 10.0d) {
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    durationText = String.format("%.1fs", Arrays.copyOf(new Object[]{Double.valueOf(seconds)}, 1));
                    Intrinsics.checkNotNullExpressionValue(durationText, "format(...)");
                } else {
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    durationText = String.format("%.0fs", Arrays.copyOf(new Object[]{Double.valueOf(seconds)}, 1));
                    Intrinsics.checkNotNullExpressionValue(durationText, "format(...)");
                }
            }
            Composer $composer5 = $composer2;
            $composer5.startReplaceGroup(-566439374);
            ComposerKt.sourceInformation($composer5, "872@41623L24");
            State<Long> stateRememberDecorativeTick = isRunning ? DecorativeAnimationKt.rememberDecorativeTick($composer5, 0) : null;
            $composer5.endReplaceGroup();
            State<Long> state2 = stateRememberDecorativeTick;
            $composer5.startReplaceGroup(-566430269);
            ComposerKt.sourceInformation($composer5, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            Object it$iv4 = $composer5.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer5.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState showToolMenu$delegate2 = (MutableState) it$iv4;
            $composer5.endReplaceGroup();
            String durationText2 = durationText;
            int repeatCount4 = repeatCount2;
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(3), 1, null);
            ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            boolean isRunning2 = isRunning;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer5, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
            String controlSummary2 = controlSummary;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function1<? super String, Unit> function30 = function7;
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                function15 = constructor;
                $composer5.createNode(function15);
            } else {
                function15 = constructor;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
            int $dirty3 = $dirty;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i9 = ((6 >> 6) & 112) | 6;
            RowScope $this$ToolCallPill_u24lambda_u2465 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer5, 1628540676, "C883@42231L8733:ChatAssistantMessageUI.kt#6dln9g");
            Modifier modifier$iv2 = $this$ToolCallPill_u24lambda_u2465.weight(Modifier.INSTANCE, 1.0f, false);
            ComposerKt.sourceInformationMarkerStart($composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer5.getCurrentCompositionLocalMap();
            $composer3 = $composer5;
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer5, modifier$iv2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                function16 = constructor2;
                $composer5.createNode(function16);
            } else {
                function16 = constructor2;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i11 = ((0 >> 6) & 112) | 6;
            BoxScope $this$ToolCallPill_u24lambda_u2465_u24lambda_u2464 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer5, 1177248587, "C887@42377L10,890@42486L10,893@42623L26,884@42291L4799,*1026@49426L7,1029@49539L24,1033@49747L1209,1027@49460L1496:ChatAssistantMessageUI.kt#6dln9g");
            Modifier modifierClip = ClipKt.clip(BorderKt.m272borderxT4_qwU(BackgroundKt.m259backgroundbw27NRU(Modifier.INSTANCE, ChatColorsKt.getChatColors($composer5, 0).m12754getToolCapsuleBg0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), Dp.m7946constructorimpl((float) 0.5d), ChatColorsKt.getChatColors($composer5, 0).m12753getToolBorder0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
            $composer5.startReplaceGroup(-793304128);
            ComposerKt.sourceInformation($composer5, "895@42791L23");
            if (function8 == null && function9 == null && function12 == null) {
                function17 = null;
            } else {
                $composer5.startReplaceGroup(-793300874);
                ComposerKt.sourceInformation($composer5, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                Object it$iv5 = $composer5.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ToolCallPill$lambda$65$lambda$64$lambda$52$lambda$51(showToolMenu$delegate2);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                $composer5.endReplaceGroup();
                function17 = (Function0) it$iv5;
            }
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-793306247);
            ComposerKt.sourceInformation($composer5, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            boolean invalid$iv = (($dirty3 & 458752) == 131072) | (($dirty3 & 14) == 4);
            Object it$iv6 = $composer5.rememberedValue();
            if (invalid$iv || it$iv6 == Composer.INSTANCE.getEmpty()) {
                assistantBlock = block;
                function18 = function30;
                value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatAssistantMessageUIKt.ToolCallPill$lambda$65$lambda$64$lambda$54$lambda$53(function18, assistantBlock);
                    }
                };
                $composer5.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv6;
                function18 = function30;
                assistantBlock = block;
            }
            $composer5.endReplaceGroup();
            function19 = function18;
            Modifier modifier$iv3 = SizeKt.m873height3ABfNKs(PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m310combinedClickablehoGz1lA(modifierClip, (239 & 1) != 0, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : function17, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, (Function0) value$iv), Dp.m7946constructorimpl(12), 0.0f, 2, null), Dp.m7946constructorimpl(36));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            Function0<Unit> function31 = function12;
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer5.getCurrentCompositionLocalMap();
            Function0<Unit> function32 = function8;
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer5, modifier$iv3);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            Function0<Unit> function33 = function9;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, r26);
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                function20 = constructor3;
                $composer5.createNode(function20);
            } else {
                function20 = constructor3;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i12 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i13 = ((384 >> 6) & 112) | 6;
            RowScope $this$ToolCallPill_u24lambda_u2465_u24lambda_u2464_u24lambda_u2456 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer5, 663150790, "C906@43305L173,913@43492L39,924@44137L1272:ChatAssistantMessageUI.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(displayIcon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint, $composer5, 432, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
            Modifier modifier$iv4 = $this$ToolCallPill_u24lambda_u2465_u24lambda_u2464_u24lambda_u2456.weight(Modifier.INSTANCE, 1.0f, false);
            Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer5, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer5, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv4 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer5, modifier$iv4);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                function21 = constructor4;
                $composer5.createNode(function21);
            } else {
                function21 = constructor4;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i15 = ((384 >> 6) & 112) | 6;
            RowScope $this$ToolCallPill_u24lambda_u2465_u24lambda_u2464_u24lambda_u2456_u24lambda_u2455 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer5, 1115330239, "C935@44774L127,938@45035L11,928@44300L929:ChatAssistantMessageUI.kt#6dln9g");
            $composer5.startReplaceGroup(1421466790);
            ComposerKt.sourceInformation($composer5, "935@44822L23");
            String strDisplayToolTitle = controlSummary2 == null ? UserAskCardKt.displayToolTitle(assistantBlock, $composer5, $dirty3 & 14) : controlSummary2;
            $composer5.endReplaceGroup();
            TextKt.m3226TextIbK3jfQ(ChatSearchHighlightsKt.rememberChatSearchHighlighted(strDisplayToolTitle, ChatSearchUnits.BODY, 0, $composer5, 48, 4), $this$ToolCallPill_u24lambda_u2465_u24lambda_u2464_u24lambda_u2456_u24lambda_u2455.weight(Modifier.INSTANCE, 1.0f, false), MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurface(), TextUnitKt.getSp(13), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, null, $composer5, 199680, 3120, 251856);
            $composer5.startReplaceGroup(1421481042);
            ComposerKt.sourceInformation($composer5, "945@45358L19");
            if (isRunning2) {
                ChatIndicatorsKt.StreamingDotsText($composer5, 0);
            }
            $composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer5.startReplaceGroup(160003748);
            ComposerKt.sourceInformation($composer5, "950@45462L39,956@45753L11,951@45518L345");
            if (repeatCount4 > 1) {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer5, 6);
                TextKt.m3225Text4IGK_g("×" + repeatCount4, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getPrimary(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199680, 3456, 118674);
            }
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(160028208);
            ComposerKt.sourceInformation($composer5, "966@46232L39,971@46470L11,967@46288L320");
            if (durationText2 != null) {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                long sp = TextUnitKt.getSp(11);
                GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer5, MaterialTheme.$stable).getOnSurfaceVariant();
                TextKt.m3225Text4IGK_g(durationText2, (Modifier) null, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), sp, (FontStyle) null, (FontWeight) null, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 3456, 118706);
            }
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(160051606);
            ComposerKt.sourceInformation($composer5, "981@46979L39,982@47035L31");
            if (!isRunning2 || function13 == 0) {
                function22 = function13;
            } else {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer5, 6);
                function22 = function13;
                ToolStopButton(function22, null, $composer5, ($dirty3 >> 9) & 14, 2);
            }
            $composer5.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer5.startReplaceGroup(-793151793);
            ComposerKt.sourceInformation($composer5, "994@47605L271,999@47912L707,990@47451L1183");
            if (state2 != null) {
                Modifier modifierClip2 = ClipKt.clip($this$ToolCallPill_u24lambda_u2465_u24lambda_u2464.matchParentSize(Modifier.INSTANCE), RoundedCornerShapeKt.getCircleShape());
                $composer5.startReplaceGroup(-793146578);
                ComposerKt.sourceInformation($composer5, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                state = state2;
                boolean invalid$iv2 = $composer5.changed(state);
                Object it$iv7 = $composer5.rememberedValue();
                if (invalid$iv2 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda23
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatAssistantMessageUIKt.ToolCallPill$lambda$65$lambda$64$lambda$58$lambda$57(state, (GraphicsLayerScope) obj);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv6);
                    it$iv7 = value$iv6;
                }
                $composer5.endReplaceGroup();
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierClip2, (Function1) it$iv7);
                $composer5.startReplaceGroup(-793136318);
                ComposerKt.sourceInformation($composer5, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                Object it$iv8 = $composer5.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatAssistantMessageUIKt.ToolCallPill$lambda$65$lambda$64$lambda$61$lambda$60((CacheDrawScope) obj);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv7);
                    it$iv8 = value$iv7;
                }
                $composer5.endReplaceGroup();
                BoxKt.Box(DrawModifierKt.drawWithCache(modifierGraphicsLayer, (Function1) it$iv8), $composer5, 0);
            } else {
                state = state2;
            }
            $composer5.endReplaceGroup();
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer5.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            int $this$dp$iv = Math.min(220, ((Configuration) objConsume).screenWidthDp);
            float toolMenuWidthDp = Dp.m7946constructorimpl($this$dp$iv);
            boolean zToolCallPill$lambda$49 = ToolCallPill$lambda$49(showToolMenu$delegate2);
            float x$iv = Dp.m7946constructorimpl(0);
            float y$iv = Dp.m7946constructorimpl(6);
            long v1$iv$iv = Float.floatToRawIntBits(x$iv);
            repeatCount3 = repeatCount4;
            long v2$iv$iv = Float.floatToRawIntBits(y$iv);
            long jM8002constructorimpl = DpOffset.m8002constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            Modifier modifierM894widthInVpY3zN4$default = SizeKt.m894widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, toolMenuWidthDp, 1, null);
            $composer5.startReplaceGroup(-793084937);
            ComposerKt.sourceInformation($composer5, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            Object it$iv9 = $composer5.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                showToolMenu$delegate = showToolMenu$delegate2;
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatAssistantMessageUIKt.ToolCallPill$lambda$65$lambda$64$lambda$63$lambda$62(showToolMenu$delegate);
                    }
                };
                $composer5.updateRememberedValue(value$iv8);
                it$iv9 = value$iv8;
            } else {
                showToolMenu$delegate = showToolMenu$delegate2;
            }
            $composer5.endReplaceGroup();
            MinisMenuKt.m11118MinisMenuPrWQFw(zToolCallPill$lambda$49, (Function0) it$iv9, modifierM894widthInVpY3zN4$default, jM8002constructorimpl, null, null, null, 0L, 0.0f, 0.0f, null, toolMenuWidthDp, false, ComposableLambdaKt.rememberComposableLambda(-783327456, true, new ChatAssistantMessageUIKt$ToolCallPill$3$1$7(function32, function33, function31, showToolMenu$delegate), $composer5, 54), $composer5, 3120, 3072, 6128);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer5.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function23 = function14;
            list2 = list3;
            function24 = function32;
            function25 = function31;
            function26 = function22;
            function27 = function33;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final List<AssistantBlock> list4 = list2;
            final Function0<Unit> function34 = function10;
            final Function0<Unit> function35 = function26;
            final Function1<? super String, Unit> function36 = function23;
            final Function1<? super String, Unit> function37 = function19;
            final Function0<Unit> function38 = function24;
            final Function0<Unit> function39 = function27;
            final Function0<Unit> function40 = function25;
            final int i16 = repeatCount3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAssistantMessageUIKt.ToolCallPill$lambda$66(block, list4, function34, function35, function36, function37, function38, function39, function40, i16, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ToolCallPill$lambda$49(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ToolCallPill$lambda$50(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolCallPill$lambda$65$lambda$64$lambda$54$lambda$53(Function1 $onOpenDetail, AssistantBlock $block) {
        $onOpenDetail.invoke($block.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolCallPill$lambda$65$lambda$64$lambda$52$lambda$51(MutableState $showToolMenu$delegate) {
        ToolCallPill$lambda$50($showToolMenu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolCallPill$lambda$65$lambda$64$lambda$58$lambda$57(State $shimmerTick, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        float phase = DecorativeAnimationKt.decorativePhase$default(((Number) $shimmerTick.getValue()).longValue(), SHIMMER_PERIOD_MS, 0, 4, null);
        long arg0$iv = graphicsLayer.getSize();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        graphicsLayer.setTranslationX(((3.0f * phase) - 1.0f) * Float.intBitsToFloat(bits$iv$iv$iv));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DrawResult ToolCallPill$lambda$65$lambda$64$lambda$61$lambda$60(CacheDrawScope drawWithCache) {
        Intrinsics.checkNotNullParameter(drawWithCache, "$this$drawWithCache");
        long arg0$iv = drawWithCache.m4743getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        final float band = Float.intBitsToFloat(bits$iv$iv$iv) * 0.6f;
        Brush.Companion companion = Brush.INSTANCE;
        long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
        long jM5240getWhite0d7_KjU2 = Color.INSTANCE.m5240getWhite0d7_KjU();
        long jM5240getWhite0d7_KjU3 = Color.INSTANCE.m5240getWhite0d7_KjU();
        List listListOf = CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f)), Color.m5193boximpl(Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU2) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU2) : 0.0f)), Color.m5193boximpl(Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU3) : 0.0f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU3) : 0.0f))});
        long v1$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv = Float.floatToRawIntBits(0.0f);
        long v2$iv$iv2 = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        long v1$iv$iv2 = Float.floatToRawIntBits(band);
        long v2$iv$iv3 = Float.floatToRawIntBits(0.0f);
        final Brush brush = companion.m5164linearGradientmHitzGk((List<Color>) listListOf, (14 & 2) != 0 ? Offset.INSTANCE.m4975getZeroF1C5BW0() : v2$iv$iv2, (14 & 4) != 0 ? Offset.INSTANCE.m4973getInfiniteF1C5BW0() : Offset.m4951constructorimpl((v1$iv$iv2 << 32) | (4294967295L & v2$iv$iv3)), (14 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0);
        return drawWithCache.onDrawBehind(new Function1() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatAssistantMessageUIKt.ToolCallPill$lambda$65$lambda$64$lambda$61$lambda$60$lambda$59(brush, band, (DrawScope) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolCallPill$lambda$65$lambda$64$lambda$61$lambda$60$lambda$59(Brush $brush, float $band, DrawScope onDrawBehind) {
        Intrinsics.checkNotNullParameter(onDrawBehind, "$this$onDrawBehind");
        long arg0$iv = onDrawBehind.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv & 4294967295L);
        float height$iv = Float.intBitsToFloat(bits$iv$iv$iv);
        long v1$iv$iv = Float.floatToRawIntBits($band);
        long v2$iv$iv = Float.floatToRawIntBits(height$iv);
        DrawScope.m5775drawRectAsUm42w$default(onDrawBehind, $brush, 0L, Size.m5019constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0.0f, null, null, 0, 122, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ToolCallPill$lambda$65$lambda$64$lambda$63$lambda$62(MutableState $showToolMenu$delegate) {
        ToolCallPill$lambda$50($showToolMenu$delegate, false);
        return Unit.INSTANCE;
    }

    public static final boolean shouldAutoCollapseThinking(boolean isStreaming, Boolean userIntent) {
        if (isStreaming) {
            return false;
        }
        return !Intrinsics.areEqual((Object) userIntent, (Object) false);
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0493  */
    /* JADX WARN: Code duplicated, block: B:121:0x049f  */
    /* JADX WARN: Code duplicated, block: B:122:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:125:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:128:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:129:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:133:0x055c  */
    /* JADX WARN: Code duplicated, block: B:134:0x056a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0636  */
    /* JADX WARN: Code duplicated, block: B:138:0x0644  */
    /* JADX WARN: Code duplicated, block: B:141:0x067f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0689  */
    /* JADX WARN: Code duplicated, block: B:148:0x071c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0728  */
    /* JADX WARN: Code duplicated, block: B:152:0x072e  */
    /* JADX WARN: Code duplicated, block: B:155:0x075f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0775 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:163:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:166:0x0821  */
    /* JADX WARN: Code duplicated, block: B:169:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:172:0x0942  */
    /* JADX WARN: Code duplicated, block: B:174:0x094f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0997  */
    /* JADX WARN: Code duplicated, block: B:178:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:179:0x09b3  */
    /* JADX WARN: Code duplicated, block: B:182:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:183:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:187:0x0a20 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:189:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:192:0x0a77 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x0a96  */
    /* JADX WARN: Code duplicated, block: B:199:0x0aa0  */
    /* JADX WARN: Code duplicated, block: B:203:0x0ad5  */
    public static final void ThinkingBlock(final AssistantBlock block, final boolean isStreaming, boolean isLast, Composer $composer, final int $changed, final int i) {
        boolean z;
        String charLabel;
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        Arrangement.Vertical verticalArrangement$iv;
        int compositeKeyHash$iv$iv;
        Composer $composer2;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer$iv;
        String str;
        Object value$iv;
        boolean isLast2;
        Object it$iv;
        boolean invalid$iv;
        Object it$iv2;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        ImageVector keyboardArrowDown;
        String str2;
        boolean z2;
        boolean invalid$iv2;
        Object it$iv3;
        Intrinsics.checkNotNullParameter(block, "block");
        Composer $composer3 = $composer.startRestartGroup(1590023975);
        ComposerKt.sourceInformation($composer3, "C(ThinkingBlock)P(!1,2)1110@53940L7,1111@53977L47,1112@54045L82,1131@55295L53,1134@55527L34,1135@55604L159,1135@55566L197,1161@57005L44,1163@57055L12605:ChatAssistantMessageUI.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(block) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(isStreaming) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            z = isLast;
        } else if (($changed & 384) == 0) {
            z = isLast;
            $dirty |= $composer3.changed(z) ? 256 : 128;
        } else {
            z = isLast;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            isLast2 = z;
            $composer2 = $composer3;
        } else {
            boolean isLast3 = i2 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1590023975, $dirty2, -1, "com.openminis.app.ui.chat.ThinkingBlock (ChatAssistantMessageUI.kt:1096)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            $composer3.startReplaceGroup(1511791802);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = Boolean.valueOf(AppearanceScreenKt.autoExpandThinkingEnabled(context));
                $composer3.updateRememberedValue(value$iv2);
                it$iv4 = value$iv2;
            }
            boolean autoExpandThinking = ((Boolean) it$iv4).booleanValue();
            $composer3.endReplaceGroup();
            String id = block.getId();
            $composer3.startReplaceGroup(1511794013);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(id);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(autoExpandThinking && isLast3 && isStreaming), null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            final MutableState expanded$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            String id2 = block.getId();
            $composer3.startReplaceGroup(1511833984);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(id2);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv6 = mutableStateMutableStateOf$default;
            }
            final MutableState userIntent$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1511841389);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv7 = value$iv4;
            }
            final MutableState showThinkingMenu$delegate = (MutableState) it$iv7;
            $composer3.endReplaceGroup();
            String id3 = block.getId();
            Boolean boolValueOf = Boolean.valueOf(isStreaming);
            $composer3.startReplaceGroup(1511843978);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            boolean invalid$iv5 = (($dirty2 & 112) == 32) | $composer3.changed(userIntent$delegate) | $composer3.changed(expanded$delegate);
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new ChatAssistantMessageUIKt$ThinkingBlock$1$1(isStreaming, userIntent$delegate, expanded$delegate, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv8 = value$iv5;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(id3, boolValueOf, (Function2) it$iv8, $composer3, $dirty2 & 112);
            long thinkingBlue = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
            int charCount = block.getContent().length();
            if (charCount >= 1000) {
                charLabel = (charCount / 1000) + "K";
            } else {
                charLabel = String.valueOf(charCount);
            }
            final boolean overHardCap = charCount > 100000;
            final boolean canOpenFull = !isStreaming;
            String id4 = block.getId();
            $composer3.startReplaceGroup(1511888695);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            boolean invalid$iv6 = $composer3.changed(id4);
            Object it$iv9 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv9 = value$iv6;
            }
            final MutableState showFullContent$delegate = (MutableState) it$iv9;
            $composer3.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClipKt.clip(BorderKt.m272borderxT4_qwU(BackgroundKt.m259backgroundbw27NRU(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), Color.m5201copywmQWz5c(thinkingBlue, (14 & 1) != 0 ? Color.m5205getAlphaimpl(thinkingBlue) : 0.06f, (14 & 2) != 0 ? Color.m5209getRedimpl(thinkingBlue) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(thinkingBlue) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(thinkingBlue) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), Dp.m7946constructorimpl((float) 0.5d), Color.m5201copywmQWz5c(thinkingBlue, (14 & 1) != 0 ? Color.m5205getAlphaimpl(thinkingBlue) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(thinkingBlue) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(thinkingBlue) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(thinkingBlue) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor3;
                $composer3.createNode(function0);
            } else {
                function0 = constructor3;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                verticalArrangement$iv = verticalArrangement$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                verticalArrangement$iv = verticalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int $changed2 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$ThinkingBlock_u24lambda_u2491 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1493253630, "C1172@57535L1123,1200@59226L27,1200@59255L884,1196@59044L3509,1277@62979L6329,1277@62924L6384:ChatAssistantMessageUI.kt#6dln9g");
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (0 << 3) & 112;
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
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    $composer$iv = $composer3;
                    str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                } else {
                    $composer$iv = $composer3;
                    str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i5 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1172701773, "C1173@57614L28,1173@57644L1004,1173@57553L1095:ChatAssistantMessageUI.kt#6dln9g");
                    boolean zThinkingBlock$lambda$75 = ThinkingBlock$lambda$75(showThinkingMenu$delegate);
                    $composer3.startReplaceGroup(1624739781);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                    value$iv = $composer3.rememberedValue();
                    if (value$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$83$lambda$82$lambda$81(showThinkingMenu$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    }
                    $composer3.endReplaceGroup();
                    Composer $composer$iv2 = $composer$iv;
                    isLast2 = isLast3;
                    String str3 = str;
                    AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zThinkingBlock$lambda$75, (Function0) value$iv, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1999972582, true, new ChatAssistantMessageUIKt$ThinkingBlock$2$1$2(context, isStreaming, isLast3, userIntent$delegate, overHardCap, expanded$delegate, showThinkingMenu$delegate), $composer3, 54), $composer3, 48, 48, 2044);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer3.startReplaceGroup(1060251205);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$85$lambda$84(showThinkingMenu$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv7);
                        it$iv = value$iv7;
                    }
                    Function0 function3 = (Function0) it$iv;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1060252990);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                    invalid$iv = $composer3.changed(overHardCap) | $composer3.changed(userIntent$delegate) | $composer3.changed(expanded$delegate) | $composer3.changed(canOpenFull) | $composer3.changed(showFullContent$delegate);
                    it$iv2 = $composer3.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$87$lambda$86(overHardCap, canOpenFull, expanded$delegate, userIntent$delegate, showFullContent$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv8);
                        it$iv2 = value$iv8;
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv$iv = ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(modifierFillMaxWidth$default, (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : null, (7 & 8) != 0 ? null : function3, (Function0) it$iv2);
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv3 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str3);
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor2;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor2;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i7 = ((384 >> 6) & 112) | 6;
                    RowScope $this$ThinkingBlock_u24lambda_u2491_u24lambda_u2488 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1170070896, "C1236@61004L50,1235@60975L216,1241@61204L38:ChatAssistantMessageUI.kt#6dln9g");
                    if (isStreaming || block.getToolStatus() == ToolBlockStatus.SUCCESS) {
                        $composer3.startReplaceGroup(-1169653823);
                        ComposerKt.sourceInformation($composer3, "1227@60668L224,1233@60909L39");
                        IconKt.m2682Iconww6aTOc(PsychologyKt.getPsychology(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), thinkingBlue, $composer3, 432, 0);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-1170068262);
                        ComposerKt.sourceInformation($composer3, "1220@60401L173,1225@60591L39");
                        DecorativeAnimationKt.m11092DecorativeSpinnereYu_1M(thinkingBlue, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(13)), Dp.m7946constructorimpl((float) 1.5d), 0.0f, 0, $composer3, 432, 24);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                        $composer3.endReplaceGroup();
                    }
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_thinking_block_title, $composer3, 0), (Modifier) null, thinkingBlue, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                    SpacerKt.Spacer(RowScope.weight$default($this$ThinkingBlock_u24lambda_u2491_u24lambda_u2488, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                    $composer3.startReplaceGroup(1624856639);
                    ComposerKt.sourceInformation($composer3, "1243@61292L267,1250@61576L39");
                    if (charCount > 0) {
                        TextKt.m3225Text4IGK_g(charLabel, (Modifier) null, Color.m5201copywmQWz5c(thinkingBlue, (14 & 1) != 0 ? Color.m5205getAlphaimpl(thinkingBlue) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(thinkingBlue) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(thinkingBlue) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(thinkingBlue) : 0.0f), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                    }
                    $composer3.endReplaceGroup();
                    if (overHardCap) {
                        $composer3.startReplaceGroup(-1168646664);
                        ComposerKt.sourceInformation($composer3, "1257@61964L43,1256@61931L227");
                        if (canOpenFull) {
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_view_full, $composer3, 0), (Modifier) null, thinkingBlue, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                        }
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-1168136404);
                        ComposerKt.sourceInformation($composer3, "1263@62196L333");
                        if (ThinkingBlock$lambda$69(expanded$delegate)) {
                            keyboardArrowDown = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault());
                        } else {
                            keyboardArrowDown = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault());
                        }
                        if (ThinkingBlock$lambda$69(expanded$delegate)) {
                            str2 = "Collapse";
                        } else {
                            str2 = "Expand";
                        }
                        IconKt.m2682Iconww6aTOc(keyboardArrowDown, str2, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), Color.m5201copywmQWz5c(thinkingBlue, (14 & 1) != 0 ? Color.m5205getAlphaimpl(thinkingBlue) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(thinkingBlue) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(thinkingBlue) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(thinkingBlue) : 0.0f), $composer3, 384, 0);
                        $composer3.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ThinkingBlock$lambda$69(expanded$delegate) || overHardCap) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    AnimatedVisibilityKt.AnimatedVisibility($this$ThinkingBlock_u24lambda_u2491, z2, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-578928487, true, new ChatAssistantMessageUIKt$ThinkingBlock$2$5(charCount, 8000, block, isStreaming, canOpenFull, showFullContent$delegate, thinkingBlue), $composer3, 54), $composer3, ($changed2 & 14) | 1572864, 30);
                    $composer3.startReplaceGroup(1060578953);
                    ComposerKt.sourceInformation($composer3, "1400@69602L27,1398@69513L131");
                    if (ThinkingBlock$lambda$79(showFullContent$delegate) && canOpenFull) {
                        String content = block.getContent();
                        $composer3.startReplaceGroup(1060583237);
                        ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                        invalid$iv2 = $composer3.changed(showFullContent$delegate);
                        it$iv3 = $composer3.rememberedValue();
                        if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$90$lambda$89(showFullContent$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv9);
                            it$iv3 = value$iv9;
                        }
                        $composer3.endReplaceGroup();
                        ThinkingFullDialogKt.ThinkingFullDialog(content, (Function0) it$iv3, $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i9 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1172701773, "C1173@57614L28,1173@57644L1004,1173@57553L1095:ChatAssistantMessageUI.kt#6dln9g");
                boolean zThinkingBlock$lambda$76 = ThinkingBlock$lambda$75(showThinkingMenu$delegate);
                $composer3.startReplaceGroup(1624739781);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                value$iv = $composer3.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$83$lambda$82$lambda$81(showThinkingMenu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                Composer $composer$iv3 = $composer$iv;
                isLast2 = isLast3;
                String str4 = str;
                AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zThinkingBlock$lambda$76, (Function0) value$iv, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1999972582, true, new ChatAssistantMessageUIKt$ThinkingBlock$2$1$2(context, isStreaming, isLast3, userIntent$delegate, overHardCap, expanded$delegate, showThinkingMenu$delegate), $composer3, 54), $composer3, 48, 48, 2044);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer3.startReplaceGroup(1060251205);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$85$lambda$84(showThinkingMenu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv10);
                    it$iv = value$iv10;
                }
                Function0 function4 = (Function0) it$iv;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1060252990);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                invalid$iv = $composer3.changed(overHardCap) | $composer3.changed(userIntent$delegate) | $composer3.changed(expanded$delegate) | $composer3.changed(canOpenFull) | $composer3.changed(showFullContent$delegate);
                it$iv2 = $composer3.rememberedValue();
                if (invalid$iv) {
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$87$lambda$86(overHardCap, canOpenFull, expanded$delegate, userIntent$delegate, showFullContent$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11);
                    it$iv2 = value$iv11;
                } else {
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$87$lambda$86(overHardCap, canOpenFull, expanded$delegate, userIntent$delegate, showFullContent$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv12);
                    it$iv2 = value$iv12;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv$iv2 = ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(modifierFillMaxWidth$default2, (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : null, (7 & 8) != 0 ? null : function4, (Function0) it$iv2);
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str4);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor2;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11 = ((384 >> 6) & 112) | 6;
                RowScope $this$ThinkingBlock_u24lambda_u2491_u24lambda_u2489 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1170070896, "C1236@61004L50,1235@60975L216,1241@61204L38:ChatAssistantMessageUI.kt#6dln9g");
                if (isStreaming) {
                    $composer3.startReplaceGroup(-1169653823);
                    ComposerKt.sourceInformation($composer3, "1227@60668L224,1233@60909L39");
                    IconKt.m2682Iconww6aTOc(PsychologyKt.getPsychology(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), thinkingBlue, $composer3, 432, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-1169653823);
                    ComposerKt.sourceInformation($composer3, "1227@60668L224,1233@60909L39");
                    IconKt.m2682Iconww6aTOc(PsychologyKt.getPsychology(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), thinkingBlue, $composer3, 432, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                    $composer3.endReplaceGroup();
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_thinking_block_title, $composer3, 0), (Modifier) null, thinkingBlue, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                SpacerKt.Spacer(RowScope.weight$default($this$ThinkingBlock_u24lambda_u2491_u24lambda_u2489, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                $composer3.startReplaceGroup(1624856639);
                ComposerKt.sourceInformation($composer3, "1243@61292L267,1250@61576L39");
                if (charCount > 0) {
                    TextKt.m3225Text4IGK_g(charLabel, (Modifier) null, Color.m5201copywmQWz5c(thinkingBlue, (14 & 1) != 0 ? Color.m5205getAlphaimpl(thinkingBlue) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(thinkingBlue) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(thinkingBlue) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(thinkingBlue) : 0.0f), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                if (overHardCap) {
                    $composer3.startReplaceGroup(-1168646664);
                    ComposerKt.sourceInformation($composer3, "1257@61964L43,1256@61931L227");
                    if (canOpenFull) {
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_view_full, $composer3, 0), (Modifier) null, thinkingBlue, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                    }
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-1168136404);
                    ComposerKt.sourceInformation($composer3, "1263@62196L333");
                    if (ThinkingBlock$lambda$69(expanded$delegate)) {
                        keyboardArrowDown = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault());
                    } else {
                        keyboardArrowDown = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault());
                    }
                    if (ThinkingBlock$lambda$69(expanded$delegate)) {
                        str2 = "Collapse";
                    } else {
                        str2 = "Expand";
                    }
                    IconKt.m2682Iconww6aTOc(keyboardArrowDown, str2, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), Color.m5201copywmQWz5c(thinkingBlue, (14 & 1) != 0 ? Color.m5205getAlphaimpl(thinkingBlue) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(thinkingBlue) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(thinkingBlue) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(thinkingBlue) : 0.0f), $composer3, 384, 0);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ThinkingBlock$lambda$69(expanded$delegate)) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                AnimatedVisibilityKt.AnimatedVisibility($this$ThinkingBlock_u24lambda_u2491, z2, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-578928487, true, new ChatAssistantMessageUIKt$ThinkingBlock$2$5(charCount, 8000, block, isStreaming, canOpenFull, showFullContent$delegate, thinkingBlue), $composer3, 54), $composer3, ($changed2 & 14) | 1572864, 30);
                $composer3.startReplaceGroup(1060578953);
                ComposerKt.sourceInformation($composer3, "1400@69602L27,1398@69513L131");
                if (ThinkingBlock$lambda$79(showFullContent$delegate)) {
                    String content2 = block.getContent();
                    $composer3.startReplaceGroup(1060583237);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                    invalid$iv2 = $composer3.changed(showFullContent$delegate);
                    it$iv3 = $composer3.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$90$lambda$89(showFullContent$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv13);
                        it$iv3 = value$iv13;
                    } else {
                        Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$90$lambda$89(showFullContent$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv14);
                        it$iv3 = value$iv14;
                    }
                    $composer3.endReplaceGroup();
                    ThinkingFullDialogKt.ThinkingFullDialog(content2, (Function0) it$iv3, $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i12 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changed3 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$ThinkingBlock_u24lambda_u2492 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1493253630, "C1172@57535L1123,1200@59226L27,1200@59255L884,1196@59044L3509,1277@62979L6329,1277@62924L6384:ChatAssistantMessageUI.kt#6dln9g");
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.INSTANCE;
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv5 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            $composer2 = $composer3;
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                $composer$iv = $composer3;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                int i14 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1172701773, "C1173@57614L28,1173@57644L1004,1173@57553L1095:ChatAssistantMessageUI.kt#6dln9g");
                boolean zThinkingBlock$lambda$77 = ThinkingBlock$lambda$75(showThinkingMenu$delegate);
                $composer3.startReplaceGroup(1624739781);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                value$iv = $composer3.rememberedValue();
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$83$lambda$82$lambda$81(showThinkingMenu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                }
                $composer3.endReplaceGroup();
                Composer $composer$iv4 = $composer$iv;
                isLast2 = isLast3;
                String str5 = str;
                AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zThinkingBlock$lambda$77, (Function0) value$iv, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1999972582, true, new ChatAssistantMessageUIKt$ThinkingBlock$2$1$2(context, isStreaming, isLast3, userIntent$delegate, overHardCap, expanded$delegate, showThinkingMenu$delegate), $composer3, 54), $composer3, 48, 48, 2044);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer3.startReplaceGroup(1060251205);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$85$lambda$84(showThinkingMenu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv15);
                    it$iv = value$iv15;
                }
                Function0 function5 = (Function0) it$iv;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(1060252990);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                invalid$iv = $composer3.changed(overHardCap) | $composer3.changed(userIntent$delegate) | $composer3.changed(expanded$delegate) | $composer3.changed(canOpenFull) | $composer3.changed(showFullContent$delegate);
                it$iv2 = $composer3.rememberedValue();
                if (invalid$iv) {
                    Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$87$lambda$86(overHardCap, canOpenFull, expanded$delegate, userIntent$delegate, showFullContent$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv16);
                    it$iv2 = value$iv16;
                } else {
                    Object value$iv17 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$87$lambda$86(overHardCap, canOpenFull, expanded$delegate, userIntent$delegate, showFullContent$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv17);
                    it$iv2 = value$iv17;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv$iv3 = ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(modifierFillMaxWidth$default3, (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : null, (7 & 8) != 0 ? null : function5, (Function0) it$iv2);
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, centerVertically3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv6 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str5);
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor2;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i16 = ((384 >> 6) & 112) | 6;
                RowScope $this$ThinkingBlock_u24lambda_u2491_u24lambda_u24810 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1170070896, "C1236@61004L50,1235@60975L216,1241@61204L38:ChatAssistantMessageUI.kt#6dln9g");
                if (isStreaming) {
                    $composer3.startReplaceGroup(-1169653823);
                    ComposerKt.sourceInformation($composer3, "1227@60668L224,1233@60909L39");
                    IconKt.m2682Iconww6aTOc(PsychologyKt.getPsychology(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), thinkingBlue, $composer3, 432, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-1169653823);
                    ComposerKt.sourceInformation($composer3, "1227@60668L224,1233@60909L39");
                    IconKt.m2682Iconww6aTOc(PsychologyKt.getPsychology(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), thinkingBlue, $composer3, 432, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                    $composer3.endReplaceGroup();
                }
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_thinking_block_title, $composer3, 0), (Modifier) null, thinkingBlue, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                SpacerKt.Spacer(RowScope.weight$default($this$ThinkingBlock_u24lambda_u2491_u24lambda_u24810, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                $composer3.startReplaceGroup(1624856639);
                ComposerKt.sourceInformation($composer3, "1243@61292L267,1250@61576L39");
                if (charCount > 0) {
                    TextKt.m3225Text4IGK_g(charLabel, (Modifier) null, Color.m5201copywmQWz5c(thinkingBlue, (14 & 1) != 0 ? Color.m5205getAlphaimpl(thinkingBlue) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(thinkingBlue) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(thinkingBlue) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(thinkingBlue) : 0.0f), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                if (overHardCap) {
                    $composer3.startReplaceGroup(-1168646664);
                    ComposerKt.sourceInformation($composer3, "1257@61964L43,1256@61931L227");
                    if (canOpenFull) {
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_view_full, $composer3, 0), (Modifier) null, thinkingBlue, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                    }
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(-1168136404);
                    ComposerKt.sourceInformation($composer3, "1263@62196L333");
                    if (ThinkingBlock$lambda$69(expanded$delegate)) {
                        keyboardArrowDown = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault());
                    } else {
                        keyboardArrowDown = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault());
                    }
                    if (ThinkingBlock$lambda$69(expanded$delegate)) {
                        str2 = "Collapse";
                    } else {
                        str2 = "Expand";
                    }
                    IconKt.m2682Iconww6aTOc(keyboardArrowDown, str2, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), Color.m5201copywmQWz5c(thinkingBlue, (14 & 1) != 0 ? Color.m5205getAlphaimpl(thinkingBlue) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(thinkingBlue) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(thinkingBlue) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(thinkingBlue) : 0.0f), $composer3, 384, 0);
                    $composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ThinkingBlock$lambda$69(expanded$delegate)) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                AnimatedVisibilityKt.AnimatedVisibility($this$ThinkingBlock_u24lambda_u2492, z2, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-578928487, true, new ChatAssistantMessageUIKt$ThinkingBlock$2$5(charCount, 8000, block, isStreaming, canOpenFull, showFullContent$delegate, thinkingBlue), $composer3, 54), $composer3, ($changed3 & 14) | 1572864, 30);
                $composer3.startReplaceGroup(1060578953);
                ComposerKt.sourceInformation($composer3, "1400@69602L27,1398@69513L131");
                if (ThinkingBlock$lambda$79(showFullContent$delegate)) {
                    String content3 = block.getContent();
                    $composer3.startReplaceGroup(1060583237);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                    invalid$iv2 = $composer3.changed(showFullContent$delegate);
                    it$iv3 = $composer3.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$90$lambda$89(showFullContent$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv18);
                        it$iv3 = value$iv18;
                    } else {
                        Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$90$lambda$89(showFullContent$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv19);
                        it$iv3 = value$iv19;
                    }
                    $composer3.endReplaceGroup();
                    ThinkingFullDialogKt.ThinkingFullDialog(content3, (Function0) it$iv3, $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv4);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                $composer$iv = $composer3;
                str = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i17 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i18 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1172701773, "C1173@57614L28,1173@57644L1004,1173@57553L1095:ChatAssistantMessageUI.kt#6dln9g");
            boolean zThinkingBlock$lambda$78 = ThinkingBlock$lambda$75(showThinkingMenu$delegate);
            $composer3.startReplaceGroup(1624739781);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            value$iv = $composer3.rememberedValue();
            if (value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$83$lambda$82$lambda$81(showThinkingMenu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            }
            $composer3.endReplaceGroup();
            Composer $composer$iv5 = $composer$iv;
            isLast2 = isLast3;
            String str6 = str;
            AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zThinkingBlock$lambda$78, (Function0) value$iv, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1999972582, true, new ChatAssistantMessageUIKt$ThinkingBlock$2$1$2(context, isStreaming, isLast3, userIntent$delegate, overHardCap, expanded$delegate, showThinkingMenu$delegate), $composer3, 54), $composer3, 48, 48, 2044);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer3.startReplaceGroup(1060251205);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv110 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$85$lambda$84(showThinkingMenu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv110);
                it$iv = value$iv110;
            }
            Function0 function6 = (Function0) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1060252990);
            ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
            invalid$iv = $composer3.changed(overHardCap) | $composer3.changed(userIntent$delegate) | $composer3.changed(expanded$delegate) | $composer3.changed(canOpenFull) | $composer3.changed(showFullContent$delegate);
            it$iv2 = $composer3.rememberedValue();
            if (invalid$iv) {
                Object value$iv111 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$87$lambda$86(overHardCap, canOpenFull, expanded$delegate, userIntent$delegate, showFullContent$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv111);
                it$iv2 = value$iv111;
            } else {
                Object value$iv112 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$87$lambda$86(overHardCap, canOpenFull, expanded$delegate, userIntent$delegate, showFullContent$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv112);
                it$iv2 = value$iv112;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv$iv4 = ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(modifierFillMaxWidth$default4, (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : null, (7 & 8) != 0 ? null : function6, (Function0) it$iv2);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, centerVertically4, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv4);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, str6);
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor2;
                $composer3.createNode(function2);
            } else {
                function2 = constructor2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i19 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i110 = ((384 >> 6) & 112) | 6;
            RowScope $this$ThinkingBlock_u24lambda_u2491_u24lambda_u24811 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1170070896, "C1236@61004L50,1235@60975L216,1241@61204L38:ChatAssistantMessageUI.kt#6dln9g");
            if (isStreaming) {
                $composer3.startReplaceGroup(-1169653823);
                ComposerKt.sourceInformation($composer3, "1227@60668L224,1233@60909L39");
                IconKt.m2682Iconww6aTOc(PsychologyKt.getPsychology(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), thinkingBlue, $composer3, 432, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-1169653823);
                ComposerKt.sourceInformation($composer3, "1227@60668L224,1233@60909L39");
                IconKt.m2682Iconww6aTOc(PsychologyKt.getPsychology(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), thinkingBlue, $composer3, 432, 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                $composer3.endReplaceGroup();
            }
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.chat_thinking_block_title, $composer3, 0), (Modifier) null, thinkingBlue, TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
            SpacerKt.Spacer(RowScope.weight$default($this$ThinkingBlock_u24lambda_u2491_u24lambda_u24811, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
            $composer3.startReplaceGroup(1624856639);
            ComposerKt.sourceInformation($composer3, "1243@61292L267,1250@61576L39");
            if (charCount > 0) {
                TextKt.m3225Text4IGK_g(charLabel, (Modifier) null, Color.m5201copywmQWz5c(thinkingBlue, (14 & 1) != 0 ? Color.m5205getAlphaimpl(thinkingBlue) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(thinkingBlue) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(thinkingBlue) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(thinkingBlue) : 0.0f), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 130962);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
            }
            $composer3.endReplaceGroup();
            if (overHardCap) {
                $composer3.startReplaceGroup(-1168646664);
                ComposerKt.sourceInformation($composer3, "1257@61964L43,1256@61931L227");
                if (canOpenFull) {
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.thinking_view_full, $composer3, 0), (Modifier) null, thinkingBlue, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                }
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-1168136404);
                ComposerKt.sourceInformation($composer3, "1263@62196L333");
                if (ThinkingBlock$lambda$69(expanded$delegate)) {
                    keyboardArrowDown = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault());
                } else {
                    keyboardArrowDown = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault());
                }
                if (ThinkingBlock$lambda$69(expanded$delegate)) {
                    str2 = "Collapse";
                } else {
                    str2 = "Expand";
                }
                IconKt.m2682Iconww6aTOc(keyboardArrowDown, str2, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), Color.m5201copywmQWz5c(thinkingBlue, (14 & 1) != 0 ? Color.m5205getAlphaimpl(thinkingBlue) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(thinkingBlue) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(thinkingBlue) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(thinkingBlue) : 0.0f), $composer3, 384, 0);
                $composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ThinkingBlock$lambda$69(expanded$delegate)) {
                z2 = false;
            } else {
                z2 = false;
            }
            AnimatedVisibilityKt.AnimatedVisibility($this$ThinkingBlock_u24lambda_u2492, z2, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-578928487, true, new ChatAssistantMessageUIKt$ThinkingBlock$2$5(charCount, 8000, block, isStreaming, canOpenFull, showFullContent$delegate, thinkingBlue), $composer3, 54), $composer3, ($changed3 & 14) | 1572864, 30);
            $composer3.startReplaceGroup(1060578953);
            ComposerKt.sourceInformation($composer3, "1400@69602L27,1398@69513L131");
            if (ThinkingBlock$lambda$79(showFullContent$delegate)) {
                String content4 = block.getContent();
                $composer3.startReplaceGroup(1060583237);
                ComposerKt.sourceInformation($composer3, "CC(remember):ChatAssistantMessageUI.kt#9igjgp");
                invalid$iv2 = $composer3.changed(showFullContent$delegate);
                it$iv3 = $composer3.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv113 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$90$lambda$89(showFullContent$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv113);
                    it$iv3 = value$iv113;
                } else {
                    Object value$iv114 = new Function0() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatAssistantMessageUIKt.ThinkingBlock$lambda$91$lambda$90$lambda$89(showFullContent$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv114);
                    it$iv3 = value$iv114;
                }
                $composer3.endReplaceGroup();
                ThinkingFullDialogKt.ThinkingFullDialog(content4, (Function0) it$iv3, $composer3, 0);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer$iv5);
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
            final boolean z3 = isLast2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ChatAssistantMessageUIKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatAssistantMessageUIKt.ThinkingBlock$lambda$92(block, isStreaming, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ThinkingBlock$lambda$69(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingBlock$lambda$70(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean ThinkingBlock$lambda$72(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean ThinkingBlock$lambda$75(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingBlock$lambda$76(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ThinkingBlock$lambda$79(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingBlock$lambda$80(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingBlock$lambda$91$lambda$83$lambda$82$lambda$81(MutableState $showThinkingMenu$delegate) {
        ThinkingBlock$lambda$76($showThinkingMenu$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingBlock$lambda$91$lambda$85$lambda$84(MutableState $showThinkingMenu$delegate) {
        ThinkingBlock$lambda$76($showThinkingMenu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingBlock$lambda$91$lambda$87$lambda$86(boolean $overHardCap, boolean $canOpenFull, MutableState $expanded$delegate, MutableState $userIntent$delegate, MutableState $showFullContent$delegate) {
        if (!$overHardCap) {
            $userIntent$delegate.setValue(Boolean.valueOf(!ThinkingBlock$lambda$69($expanded$delegate)));
        }
        if (!$overHardCap) {
            ThinkingBlock$lambda$70($expanded$delegate, true ^ ThinkingBlock$lambda$69($expanded$delegate));
        } else if ($canOpenFull) {
            ThinkingBlock$lambda$80($showFullContent$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingBlock$lambda$91$lambda$90$lambda$89(MutableState $showFullContent$delegate) {
        ThinkingBlock$lambda$80($showFullContent$delegate, false);
        return Unit.INSTANCE;
    }
}
