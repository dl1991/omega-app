package com.omegabot.ui;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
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
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.colorspace.ColorSpace;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.DrawTransform;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.PopupProperties;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.omegabot.core.OmegaEngine;
import com.omegabot.core.OmegaPlanner;
import com.omegabot.core.Plan;
import com.openminis.app.MinisApp;
import com.openminis.app.agent.SoulMetadata;
import com.openminis.app.agent.SoulStore;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.service.SessionUnreadStore;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.CRC32;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.random.RandomKt;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: OmegaOpenBot.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes30.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001aO\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010$\u001a5\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010,H\u0007¢\u0006\u0002\u0010-\u001aC\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010,2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010,H\u0003¢\u0006\u0002\u00104\u001a \u00105\u001a\u00020\u001b2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000209H\u0000\u001av\u0010;\u001a\u00020\u00012\u0011\u0010<\u001a\r\u0012\u0004\u0012\u00020\u00010,¢\u0006\u0002\b=2\u0006\u0010/\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u001b2\b\u0010?\u001a\u0004\u0018\u00010\u001b2\b\u0010@\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u00132\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00010,2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010,H\u0003¢\u0006\u0002\u0010B\u001aO\u0010C\u001a\u00020\u00012\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\r2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00010,2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00010,2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010JH\u0007¢\u0006\u0004\bK\u0010L\u001a%\u0010M\u001a\u00020\u00012\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00010,2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010O\u001a\u001f\u0010P\u001a\u00020\u00012\u0006\u0010(\u001a\u00020)2\u0006\u0010Q\u001a\u00020\u000bH\u0003¢\u0006\u0004\bR\u0010S\u001aM\u0010T\u001a\u00020\u00012\u0006\u0010U\u001a\u00020V2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00010,2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00010,2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00010,2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00010,H\u0007¢\u0006\u0002\u0010Y\u001a*\u0010Z\u001a\u00020\u00012\b\u0010[\u001a\u0004\u0018\u00010\u00112\u0011\u0010\\\u001a\r\u0012\u0004\u0012\u00020\u00010,¢\u0006\u0002\b=H\u0007¢\u0006\u0002\u0010]\u001aA\u0010^\u001a\u00020\u00012\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00010,2$\u0010`\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010,0a0\u0018H\u0001¢\u0006\u0002\u0010b\"\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006c²\u0006\n\u0010d\u001a\u00020eX\u008a\u0084\u0002²\u0006\u0012\u0010f\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010\u0018X\u008a\u0084\u0002²\u0006\u0010\u0010h\u001a\b\u0012\u0004\u0012\u00020\u001b0iX\u008a\u008e\u0002²\u0006\n\u0010j\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\u0010\u0010k\u001a\b\u0012\u0004\u0012\u00020\u001b0iX\u008a\u0084\u0002²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0iX\u008a\u0084\u0002²\u0006\u0010\u0010l\u001a\b\u0012\u0004\u0012\u00020m0\u0018X\u008a\u0084\u0002²\u0006\n\u0010n\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010o\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010p\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010q\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010r\u001a\u00020sX\u008a\u0084\u0002²\u0006\f\u0010t\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\n\u0010d\u001a\u00020eX\u008a\u0084\u0002²\u0006\n\u0010r\u001a\u00020sX\u008a\u0084\u0002²\u0006\n\u0010q\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"drawOmegaScene", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "scene", "Lcom/omegabot/ui/OmegaScene;", "s", "Lcom/omegabot/ui/OmegaSkin;", "OmegaBlobFace", "shape", "Lcom/omegabot/ui/OmegaBlobShape;", "color", "Landroidx/compose/ui/graphics/Color;", "size", "Landroidx/compose/ui/unit/Dp;", "modifier", "Landroidx/compose/ui/Modifier;", "badge", "", "plush", "", "dot", "OmegaBlobFace-_YvCF4I", "(Lcom/omegabot/ui/OmegaBlobShape;JFLandroidx/compose/ui/Modifier;IZZLandroidx/compose/runtime/Composer;II)V", "threadPalette", "", "OmegaThreadFace", "id", "", "unread", "OmegaThreadFace-uFdPcIQ", "(Ljava/lang/String;FZLandroidx/compose/runtime/Composer;II)V", "lighten", "c", "f", "", "lighten-DxMtmZc", "(JF)J", "darken", "darken-DxMtmZc", "OmegaRoundButton", "glyph", "Lcom/omegabot/ui/OmegaGlyphDef;", "contentDescription", "onClick", "Lkotlin/Function0;", "(Lcom/omegabot/ui/OmegaGlyphDef;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SectionHeader", "title", "count", "open", "onToggle", "onMore", "(Ljava/lang/String;IZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "shortTime", "ts", "", "hm", "Ljava/text/SimpleDateFormat;", "md", "ListRowOB", "avatar", "Landroidx/compose/runtime/Composable;", "time", "line1", "line2", "onLongClick", "(Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OmegaAgentHome", "nav", "Landroidx/navigation/NavController;", "bottomInset", "onOpenDrawer", "onOpenEngine", "onTab", "Lkotlin/Function1;", "OmegaAgentHome-DzVHIIc", "(Landroidx/navigation/NavController;FLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "OmegaModelNotice", "onConfigure", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "TaskTile", "tint", "TaskTile-RPmYEkk", "(Lcom/omegabot/ui/OmegaGlyphDef;JLandroidx/compose/runtime/Composer;I)V", "OmegaChatTopBarOB", "info", "Lcom/omegabot/ui/OmegaChatModelInfo;", "onBack", "onNewChat", "(Lcom/omegabot/ui/OmegaChatModelInfo;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OmegaReplyBubble", "seg", "content", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "OmegaActionSheet", "onDismiss", "items", "Lkotlin/Triple;", "(Lkotlin/jvm/functions/Function0;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "engine", "Lcom/omegabot/core/OmegaEngine$Snapshot;", "allN", "Lcom/openminis/app/data/db/ChatSessionEntity;", "pendingDelete", "", "refreshing", "archived", "plans", "Lcom/omegabot/core/Plan;", "query", "chatsOpen", "tasksOpen", "menu", "soul", "Lcom/openminis/app/agent/SoulMetadata;", "rowMenu"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaOpenBotKt {
    private static final List<Color> threadPalette = CollectionsKt.listOf(new Color[]{Color.box-impl(ColorKt.Color(4285365493L)), Color.box-impl(ColorKt.Color(4281316988L)), Color.box-impl(ColorKt.Color(4292431808L)), Color.box-impl(ColorKt.Color(4294096438L)), Color.box-impl(ColorKt.Color(4293954092L)), Color.box-impl(ColorKt.Color(4282093040L)), Color.box-impl(ColorKt.Color(4281255094L)), Color.box-impl(ColorKt.Color(4293220171L))});

    /* JADX INFO: compiled from: OmegaOpenBot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OmegaScene.values().length];
            try {
                iArr[OmegaScene.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OmegaScene.DUNES.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OmegaScene.NIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[OmegaScene.AURORA.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OmegaBlobShape.values().length];
            try {
                iArr2[OmegaBlobShape.SQUIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[OmegaBlobShape.TRIANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[OmegaBlobShape.CLOUD.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[OmegaBlobShape.PEBBLE.ordinal()] = 4;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[OmegaBlobShape.PILL.ordinal()] = 5;
            } catch (NoSuchFieldError e9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ListRowOB$lambda$26(Function2 function2, String str, String str2, String str3, String str4, boolean z, Function0 function0, Modifier modifier, Function0 function1, int i, int i2, Composer composer, int i3) {
        ListRowOB(function2, str, str2, str3, str4, z, function0, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaActionSheet$lambda$131(Function0 function0, List list, int i, Composer composer, int i2) {
        OmegaActionSheet(function0, list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$102(NavController navController, float f, Function0 function0, Function0 function1, Function1 function2, int i, Composer composer, int i2) {
        m232OmegaAgentHomeDzVHIIc(navController, f, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaBlobFace__YvCF4I$lambda$11(OmegaBlobShape omegaBlobShape, long j, float f, Modifier modifier, int i, boolean z, boolean z2, int i2, int i3, Composer composer, int i4) {
        m233OmegaBlobFace_YvCF4I(omegaBlobShape, j, f, modifier, i, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatTopBarOB$lambda$124(OmegaChatModelInfo omegaChatModelInfo, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, Composer composer, int i2) {
        OmegaChatTopBarOB(omegaChatModelInfo, function0, function1, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaModelNotice$lambda$104(Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        OmegaModelNotice(function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaReplyBubble$lambda$125(Integer num, Function2 function2, int i, Composer composer, int i2) {
        OmegaReplyBubble(num, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaReplyBubble$lambda$130(Integer num, Function2 function2, int i, Composer composer, int i2) {
        OmegaReplyBubble(num, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaRoundButton$lambda$16(OmegaGlyphDef omegaGlyphDef, String str, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        OmegaRoundButton(omegaGlyphDef, str, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaThreadFace_uFdPcIQ$lambda$14(String str, float f, boolean z, int i, int i2, Composer composer, int i3) {
        m234OmegaThreadFaceuFdPcIQ(str, f, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionHeader$lambda$21(String str, int i, boolean z, Function0 function0, Function0 function1, int i2, Composer composer, int i3) {
        SectionHeader(str, i, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaskTile_RPmYEkk$lambda$106(OmegaGlyphDef omegaGlyphDef, long j, int i, Composer composer, int i2) {
        m235TaskTileRPmYEkk(omegaGlyphDef, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void drawOmegaScene(DrawScope $this$drawOmegaScene, OmegaScene scene, OmegaSkin s) throws NoWhenBranchMatchedException {
        float w;
        int i;
        Intrinsics.checkNotNullParameter($this$drawOmegaScene, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(s, "s");
        long arg0$iv = $this$drawOmegaScene.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float w2 = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = $this$drawOmegaScene.getSize-NH-jbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float h = Float.intBitsToFloat(bits$iv$iv$iv2);
        float f = 0.55f;
        switch (WhenMappings.$EnumSwitchMapping$0[scene.ordinal()]) {
            case 1:
                return;
            case 2:
                int i2 = 2;
                float base = s.getDark() ? 0.22f : 0.42f;
                int i3 = 0;
                Iterable layers = CollectionsKt.listOf(new Triple[]{new Triple(Float.valueOf(0.62f), Color.box-impl(ColorKt.Color(4290350970L)), Float.valueOf(0.75f)), new Triple(Float.valueOf(0.72f), Color.box-impl(ColorKt.Color(4288443490L)), Float.valueOf(0.85f)), new Triple(Float.valueOf(0.83f), Color.box-impl(ColorKt.Color(4286207815L)), Float.valueOf(0.95f))});
                Random rnd = RandomKt.Random(7);
                Iterable $this$forEachIndexed$iv = layers;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Triple triple = (Triple) item$iv;
                    int li = index$iv;
                    float top = ((Number) triple.component1()).floatValue();
                    long col = ((Color) triple.component2()).unbox-impl();
                    float a = ((Number) triple.component3()).floatValue();
                    Path p = AndroidPath_androidKt.Path();
                    p.moveTo(0.0f, h);
                    int n = (li * 2) + 7;
                    int i4 = 0;
                    if (0 <= n) {
                        while (true) {
                            float x = (i4 * w2) / n;
                            float y = (h * top) + ((rnd.nextFloat() - 0.5f) * h * 0.07f);
                            p.lineTo(x, y);
                            if (i4 != n) {
                                i4++;
                            }
                        }
                    }
                    p.lineTo(w2, h);
                    p.close();
                    Brush.Companion companion = Brush.Companion;
                    Color[] colorArr = new Color[i2];
                    colorArr[i3] = Color.box-impl(Color.copy-wmQWz5c$default(col, base * a, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                    colorArr[1] = Color.box-impl(Color.copy-wmQWz5c$default(col, base * a * f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                    DrawScope.drawPath-GBMwjPU$default($this$drawOmegaScene, p, Brush.Companion.verticalGradient-8A-3gB4$default(companion, CollectionsKt.listOf(colorArr), (h * top) - (0.05f * h), h, 0, 8, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                    IntProgression intProgressionStep = RangesKt.step(RangesKt.until(i3, n), i2);
                    int i5 = intProgressionStep.getFirst();
                    int last = intProgressionStep.getLast();
                    int step = intProgressionStep.getStep();
                    if ((step <= 0 || i5 > last) && (step >= 0 || last > i5)) {
                        w = w2;
                        i = i2;
                    } else {
                        int i6 = i5;
                        while (true) {
                            float x0 = (i6 * w2) / n;
                            float x1 = ((i6 + 1) * w2) / n;
                            Path t = AndroidPath_androidKt.Path();
                            t.moveTo(x0, (top + 0.03f) * h);
                            t.lineTo(x1, (top - 0.01f) * h);
                            t.lineTo((x0 + x1) / 2.0f, (top + 0.09f) * h);
                            t.close();
                            int i7 = i6;
                            int i8 = last;
                            w = w2;
                            i = i2;
                            DrawScope.drawPath-LG529CI$default($this$drawOmegaScene, t, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), base * 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
                            if (i7 != i8) {
                                i6 = i7 + step;
                                i2 = i;
                                last = i8;
                                w2 = w;
                            }
                        }
                    }
                    i2 = i;
                    index$iv = index$iv2;
                    w2 = w;
                    f = 0.55f;
                    i3 = 0;
                }
                Brush.Companion companion2 = Brush.Companion;
                Color[] colorArr2 = new Color[i2];
                colorArr2[0] = Color.box-impl(Color.Companion.getTransparent-0d7_KjU());
                colorArr2[1] = Color.box-impl(Color.copy-wmQWz5c$default(OmegaComponentsKt.omegaCanvasColor(s), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                DrawScope.drawRect-AsUm42w$default($this$drawOmegaScene, Brush.Companion.verticalGradient-8A-3gB4$default(companion2, CollectionsKt.listOf(colorArr2), h * 0.85f, h, 0, 8, (Object) null), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
                return;
            case 3:
                Brush.Companion companion3 = Brush.Companion;
                Color[] colorArr3 = new Color[2];
                colorArr3[0] = Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4279967290L), s.getDark() ? 0.55f : 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                colorArr3[1] = Color.box-impl(Color.Companion.getTransparent-0d7_KjU());
                DrawScope.drawRect-AsUm42w$default($this$drawOmegaScene, Brush.Companion.verticalGradient-8A-3gB4$default(companion3, CollectionsKt.listOf(colorArr3), 0.0f, h * 0.7f, 0, 8, (Object) null), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
                Random rnd2 = RandomKt.Random(11);
                for (int i9 = 0; i9 < 90; i9++) {
                    float x2 = rnd2.nextFloat() * w2;
                    float y2 = rnd2.nextFloat() * h * 0.75f;
                    float r = ((rnd2.nextFloat() * 1.6f) + 0.6f) * $this$drawOmegaScene.getDensity();
                    long j = Color.copy-wmQWz5c$default(s.getDark() ? Color.Companion.getWhite-0d7_KjU() : ColorKt.Color(4282007403L), (rnd2.nextFloat() * 0.45f) + 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    long v1$iv$iv = Float.floatToRawIntBits(x2);
                    long v2$iv$iv = Float.floatToRawIntBits(y2);
                    DrawScope.drawCircle-VaOC9Bg$default($this$drawOmegaScene, j, r, Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                }
                return;
            case OLayer.INNER /* 4 */:
                Brush.Companion companion4 = Brush.Companion;
                List listListOf = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(s.m382getAccent0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
                float x$iv = w2 * 0.25f;
                float y$iv = h * 0.08f;
                long v1$iv$iv2 = Float.floatToRawIntBits(x$iv);
                long v2$iv$iv2 = Float.floatToRawIntBits(y$iv);
                float x$iv2 = 0.25f * w2;
                float y$iv2 = 0.08f * h;
                long v1$iv$iv3 = Float.floatToRawIntBits(x$iv2);
                long v2$iv$iv3 = Float.floatToRawIntBits(y$iv2);
                DrawScope.drawCircle-V9BoPsw$default($this$drawOmegaScene, Brush.Companion.radialGradient-P_Vx-Ks$default(companion4, listListOf, Offset.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), w2 * 0.75f, 0, 8, (Object) null), w2 * 0.75f, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                Brush.Companion companion5 = Brush.Companion;
                List listListOf2 = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.Color(4281193663L), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
                float x$iv3 = w2 * 0.85f;
                float y$iv3 = h * 0.18f;
                long v1$iv$iv4 = Float.floatToRawIntBits(x$iv3);
                long v2$iv$iv4 = Float.floatToRawIntBits(y$iv3);
                float x$iv4 = 0.85f * w2;
                float y$iv4 = 0.18f * h;
                long v1$iv$iv5 = Float.floatToRawIntBits(x$iv4);
                long v2$iv$iv5 = Float.floatToRawIntBits(y$iv4);
                DrawScope.drawCircle-V9BoPsw$default($this$drawOmegaScene, Brush.Companion.radialGradient-P_Vx-Ks$default(companion5, listListOf2, Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L)), w2 * 0.6f, 0, 8, (Object) null), w2 * 0.6f, Offset.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: OmegaBlobFace-_YvCF4I, reason: not valid java name */
    public static final void m233OmegaBlobFace_YvCF4I(final OmegaBlobShape shape, final long color, final float size, Modifier modifier, int badge, boolean plush, boolean dot, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        int badge2;
        boolean z;
        boolean dot2;
        final boolean plush2;
        Modifier modifier3;
        Function0 factory$iv$iv$iv;
        int badge3;
        Function0 factory$iv$iv$iv2;
        Intrinsics.checkNotNullParameter(shape, "shape");
        Composer $composer2 = $composer.startRestartGroup(2031130728);
        ComposerKt.sourceInformation($composer2, "C(OmegaBlobFace)P(5,1:c#ui.graphics.Color,6:c#ui.unit.Dp,3!1,4)210@9666L7,211@9678L5603:OmegaOpenBot.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(shape) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(size) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            badge2 = badge;
        } else if (($changed & 24576) == 0) {
            badge2 = badge;
            $dirty |= $composer2.changed(badge2) ? 16384 : 8192;
        } else {
            badge2 = badge;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty |= 196608;
            z = plush;
        } else if (($changed & 196608) == 0) {
            z = plush;
            $dirty |= $composer2.changed(z) ? 131072 : 65536;
        } else {
            z = plush;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty |= 1572864;
            dot2 = dot;
        } else if (($changed & 1572864) == 0) {
            dot2 = dot;
            $dirty |= $composer2.changed(dot2) ? 1048576 : 524288;
        } else {
            dot2 = dot;
        }
        if (($dirty & 599187) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            plush2 = z;
            modifier3 = modifier2;
            badge3 = badge2;
            dot2 = dot2;
        } else {
            if (i2 != 0) {
                modifier2 = (Modifier) Modifier.Companion;
            }
            if (i3 != 0) {
                badge2 = 0;
            }
            plush2 = i4 != 0 ? true : z;
            if (i5 != 0) {
                dot2 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2031130728, $dirty, -1, "com.omegabot.ui.OmegaBlobFace (OmegaOpenBot.kt:209)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = SizeKt.size-3ABfNKs(modifier2, size);
            modifier3 = modifier2;
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv3;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv3;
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
            int i6 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i7 = ((0 >> 6) & 112) | 6;
            BoxScope $this$OmegaBlobFace__YvCF4I_u24lambda_u2410 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -351097426, "C212@9744L4711,212@9713L4742:OmegaOpenBot.kt#ekthvz");
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer2.startReplaceGroup(542863746);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | ((458752 & $dirty) == 131072) | (($dirty & 112) == 32);
            Object value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function1() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda26
                    public final Object invoke(Object obj) {
                        return OmegaOpenBotKt.OmegaBlobFace__YvCF4I$lambda$10$lambda$6$lambda$5(shape, plush2, color, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierFillMaxSize$default, (Function1) value$iv, $composer2, 6);
            $composer2.startReplaceGroup(543010356);
            ComposerKt.sourceInformation($composer2, "284@14487L248");
            if (dot2) {
                Modifier modifierClip = ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$OmegaBlobFace__YvCF4I_u24lambda_u2410.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(1), Dp.constructor-impl(1)), Dp.constructor-impl(15)), RoundedCornerShapeKt.getCircleShape());
                long it = OmegaComponentsKt.omegaCanvasColor(s);
                if (Color.equals-impl0(it, Color.Companion.getBlack-0d7_KjU())) {
                    it = ColorKt.Color(4279374356L);
                }
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(modifierClip, Color.box-impl(it).unbox-impl(), (Shape) null, 2, (Object) null), Dp.constructor-impl(3)), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4280187890L), (Shape) null, 2, (Object) null), $composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(543019876);
            ComposerKt.sourceInformation($composer2, "287@14783L482");
            if (badge2 > 0) {
                Modifier modifierClip2 = ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$OmegaBlobFace__YvCF4I_u24lambda_u2410.align(Modifier.Companion, Alignment.Companion.getBottomEnd()), Dp.constructor-impl(3), Dp.constructor-impl(3)), Dp.constructor-impl(20)), RoundedCornerShapeKt.getCircleShape());
                long it2 = OmegaComponentsKt.omegaCanvasColor(s);
                if (Color.equals-impl0(it2, Color.Companion.getBlack-0d7_KjU())) {
                    it2 = ColorKt.Color(4279374356L);
                }
                Modifier modifier$iv2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(modifierClip2, Color.box-impl(it2).unbox-impl(), (Shape) null, 2, (Object) null), Dp.constructor-impl(2)), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(4283050595L), (Shape) null, 2, (Object) null);
                Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer2.createNode(factory$iv$iv$iv2);
                } else {
                    factory$iv$iv$iv2 = factory$iv$iv$iv4;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i9 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -895943859, "C291@15139L124:OmegaOpenBot.kt#ekthvz");
                TextKt.Text--4IGK_g(OmegaNavBarsKt.badgeText(badge2), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(9), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(10), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 200064, 3078, 121810);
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
            badge3 = badge2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final int i10 = badge3;
            final boolean z2 = plush2;
            final boolean z3 = dot2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda27
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt.OmegaBlobFace__YvCF4I$lambda$11(shape, color, size, modifier4, i10, z2, z3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit OmegaBlobFace__YvCF4I$lambda$10$lambda$6$lambda$5(OmegaBlobShape $shape, boolean $plush, long $color, DrawScope $this$Canvas) throws Throwable {
        int i;
        float f;
        float eyeY;
        float f2;
        int i2;
        Path body;
        float eyeY2;
        Path body2;
        long jM237darkenDxMtmZc;
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        long arg0$iv = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float w = Float.intBitsToFloat(bits$iv$iv$iv);
        long arg0$iv2 = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float h = Float.intBitsToFloat(bits$iv$iv$iv2);
        Path body3 = AndroidPath_androidKt.Path();
        float eyeY3 = h * 0.42f;
        switch (WhenMappings.$EnumSwitchMapping$1[$shape.ordinal()]) {
            case 1:
                i = 2;
                f = 0.16f;
                float r = w * 0.3f;
                long v1$iv$iv = Float.floatToRawIntBits(r);
                long v2$iv$iv = Float.floatToRawIntBits(r);
                Path.addRoundRect$default(body3, RoundRectKt.RoundRect-gG7oq9Y(w * 0.04f, h * 0.08f, w * 0.96f, h * 0.92f, CornerRadius.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L))), (Path.Direction) null, 2, (Object) null);
                Unit unit = Unit.INSTANCE;
                eyeY = eyeY3;
                break;
            case 2:
                i = 2;
                body3.moveTo(w * 0.5f, h * 0.06f);
                body3.cubicTo(w * 0.58f, h * 0.06f, w * 0.98f, h * 0.7f, w * 0.97f, h * 0.82f);
                body3.cubicTo(w * 0.96f, h * 0.94f, w * 0.04f, h * 0.94f, w * 0.03f, h * 0.82f);
                body3.cubicTo(w * 0.02f, h * 0.7f, w * 0.42f, h * 0.06f, w * 0.5f, h * 0.06f);
                body3.close();
                float eyeY4 = 0.56f * h;
                Unit unit2 = Unit.INSTANCE;
                eyeY = eyeY4;
                f = 0.16f;
                break;
            case 3:
                body3.moveTo(w * 0.16f, h * 0.8f);
                i = 2;
                body3.cubicTo(w * 0.0f, h * 0.8f, w * 0.0f, h * 0.52f, w * 0.17f, h * 0.5f);
                body3.cubicTo(w * 0.14f, h * 0.26f, w * 0.4f, h * 0.14f, w * 0.52f, h * 0.3f);
                body3.cubicTo(w * 0.62f, h * 0.12f, w * 0.92f, h * 0.2f, w * 0.86f, h * 0.46f);
                body3.cubicTo(w * 1.02f, h * 0.5f, w * 1.0f, h * 0.8f, w * 0.84f, h * 0.8f);
                body3.close();
                float eyeY5 = 0.46f * h;
                Unit unit3 = Unit.INSTANCE;
                f = 0.16f;
                eyeY = eyeY5;
                break;
            case OLayer.INNER /* 4 */:
                Path.addOval$default(body3, new Rect(w * 0.03f, 0.1f * h, 0.97f * w, 0.9f * h), (Path.Direction) null, 2, (Object) null);
                float eyeY6 = h * 0.38f;
                Unit unit4 = Unit.INSTANCE;
                eyeY = eyeY6;
                i = 2;
                f = 0.16f;
                break;
            case OLayer.ACCENT /* 5 */:
                float x$iv = h * 0.28f;
                float y$iv = h * 0.28f;
                long v1$iv$iv2 = Float.floatToRawIntBits(x$iv);
                long v2$iv$iv2 = Float.floatToRawIntBits(y$iv);
                Path.addRoundRect$default(body3, RoundRectKt.RoundRect-gG7oq9Y(w * 0.02f, h * 0.22f, w * 0.98f, h * 0.78f, CornerRadius.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L))), (Path.Direction) null, 2, (Object) null);
                float eyeY7 = h * 0.4f;
                Unit unit5 = Unit.INSTANCE;
                eyeY = eyeY7;
                i = 2;
                f = 0.16f;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if ($plush) {
            Brush.Companion companion = Brush.Companion;
            Color[] colorArr = new Color[i];
            colorArr[0] = Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            colorArr[1] = Color.box-impl(Color.Companion.getTransparent-0d7_KjU());
            List listListOf = CollectionsKt.listOf(colorArr);
            float x$iv2 = w * 0.5f;
            float y$iv2 = 0.95f * h;
            long v1$iv$iv3 = Float.floatToRawIntBits(x$iv2);
            long v2$iv$iv3 = Float.floatToRawIntBits(y$iv2);
            Brush brush = Brush.Companion.radialGradient-P_Vx-Ks$default(companion, listListOf, Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L)), w * 0.42f, 0, 8, (Object) null);
            float x$iv3 = 0.12f * w;
            float y$iv3 = 0.86f * h;
            long v1$iv$iv4 = Float.floatToRawIntBits(x$iv3);
            long v2$iv$iv4 = Float.floatToRawIntBits(y$iv3);
            long j = Offset.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv4 & 4294967295L));
            float width$iv = 0.76f * w;
            float height$iv = h * f;
            long v1$iv$iv5 = Float.floatToRawIntBits(width$iv);
            long v2$iv$iv5 = Float.floatToRawIntBits(height$iv);
            f2 = 0.16f;
            i2 = 2;
            body = body3;
            DrawScope.drawOval-AsUm42w$default($this$Canvas, brush, j, Size.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv5 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        } else {
            f2 = f;
            i2 = i;
            body = body3;
        }
        Brush.Companion companion2 = Brush.Companion;
        Color[] colorArr2 = new Color[3];
        colorArr2[0] = Color.box-impl(m238lightenDxMtmZc($color, f2));
        colorArr2[1] = Color.box-impl($color);
        colorArr2[i2] = Color.box-impl(m237darkenDxMtmZc($color, 0.74f));
        DrawScope.drawPath-GBMwjPU$default($this$Canvas, body, Brush.Companion.verticalGradient-8A-3gB4$default(companion2, CollectionsKt.listOf(colorArr2), 0.0f, h, 0, 8, (Object) null), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
        if ($plush) {
            Random rnd = RandomKt.Random(Color.hashCode-impl($color) ^ $shape.ordinal());
            DrawScope $this$clipPath_u2dKD09W0M_u24default$iv = $this$Canvas;
            int clipOp$iv = ClipOp.Companion.getIntersect-rtfAjoo();
            int i3 = 0;
            DrawScope $this$withTransform$iv$iv = $this$clipPath_u2dKD09W0M_u24default$iv;
            int $i$f$withTransform = 0;
            DrawContext $this$withTransform_u24lambda_u246$iv$iv = $this$withTransform$iv$iv.getDrawContext();
            long previousSize$iv$iv = $this$withTransform_u24lambda_u246$iv$iv.getSize-NH-jbRc();
            $this$withTransform_u24lambda_u246$iv$iv.getCanvas().save();
            try {
                DrawTransform $this$clipPath_KD09W0M_u24lambda_u245$iv = $this$withTransform_u24lambda_u246$iv$iv.getTransform();
                body2 = body;
                try {
                    $this$clipPath_KD09W0M_u24lambda_u245$iv.clipPath-mtrdD-E(body2, clipOp$iv);
                    int i4 = 0;
                    while (true) {
                        DrawScope $this$clipPath_u2dKD09W0M_u24default$iv2 = $this$clipPath_u2dKD09W0M_u24default$iv;
                        if (i4 < 150) {
                            try {
                                float x = rnd.nextFloat() * w;
                                float y = rnd.nextFloat() * h;
                                float a = rnd.nextFloat() * 6.283f;
                                float l = ((rnd.nextFloat() * 0.03f) + 0.025f) * w;
                                boolean light = rnd.nextBoolean();
                                if (light) {
                                    try {
                                        jM237darkenDxMtmZc = m238lightenDxMtmZc($color, 0.45f);
                                    } catch (Throwable th) {
                                        th = th;
                                    }
                                } else {
                                    jM237darkenDxMtmZc = m237darkenDxMtmZc($color, 0.55f);
                                }
                                try {
                                    long j2 = Color.copy-wmQWz5c$default(jM237darkenDxMtmZc, 0.22f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                                    int $i$f$Offset = Float.floatToRawIntBits(x);
                                    int clipOp$iv2 = clipOp$iv;
                                    int i5 = i3;
                                    long v1$iv$iv6 = $i$f$Offset;
                                    try {
                                        DrawScope $this$withTransform$iv$iv2 = $this$withTransform$iv$iv;
                                        int $i$f$withTransform2 = $i$f$withTransform;
                                        long v2$iv$iv6 = Float.floatToRawIntBits(y);
                                        try {
                                            long v1$iv$iv7 = Offset.constructor-impl((v1$iv$iv6 << 32) | (v2$iv$iv6 & 4294967295L));
                                            float x$iv4 = x + (((float) Math.cos(a)) * l);
                                            float y$iv4 = y + (((float) Math.sin(a)) * l);
                                            float eyeY8 = eyeY;
                                            long v1$iv$iv8 = Float.floatToRawIntBits(x$iv4);
                                            try {
                                                long v2$iv$iv7 = Float.floatToRawIntBits(y$iv4);
                                                DrawScope.drawLine-NGM6Ib0$default($this$withTransform$iv$iv, j2, v1$iv$iv7, Offset.constructor-impl((v1$iv$iv8 << 32) | (v2$iv$iv7 & 4294967295L)), w * 0.012f, StrokeCap.Companion.getRound-KaPHkGw(), (PathEffect) null, 0.0f, (ColorFilter) null, 0, 480, (Object) null);
                                                i4++;
                                                $this$clipPath_u2dKD09W0M_u24default$iv = $this$clipPath_u2dKD09W0M_u24default$iv2;
                                                rnd = rnd;
                                                clipOp$iv = clipOp$iv2;
                                                i3 = i5;
                                                $this$withTransform$iv$iv = $this$withTransform$iv$iv2;
                                                $i$f$withTransform = $i$f$withTransform2;
                                                eyeY = eyeY8;
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } else {
                            eyeY2 = eyeY;
                            Brush.Companion companion3 = Brush.Companion;
                            List listListOf2 = CollectionsKt.listOf(new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.26f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())});
                            float x$iv5 = 0.32f * w;
                            float y$iv5 = h * 0.26f;
                            long v1$iv$iv9 = Float.floatToRawIntBits(x$iv5);
                            long v2$iv$iv8 = Float.floatToRawIntBits(y$iv5);
                            float x$iv6 = 0.32f * w;
                            float y$iv6 = 0.26f * h;
                            long v1$iv$iv10 = Float.floatToRawIntBits(x$iv6);
                            long v2$iv$iv9 = Float.floatToRawIntBits(y$iv6);
                            DrawScope.drawCircle-V9BoPsw$default($this$withTransform$iv$iv, Brush.Companion.radialGradient-P_Vx-Ks$default(companion3, listListOf2, Offset.constructor-impl((v1$iv$iv9 << 32) | (v2$iv$iv8 & 4294967295L)), w * 0.45f, 0, 8, (Object) null), w * 0.45f, Offset.constructor-impl((v1$iv$iv10 << 32) | (v2$iv$iv9 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
                            DrawScope.drawRect-AsUm42w$default($this$withTransform$iv$iv, Brush.Companion.verticalGradient-8A-3gB4$default(Brush.Companion, CollectionsKt.listOf(new Color[]{Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.18f, 0.0f, 0.0f, 0.0f, 14, (Object) null))}), h * 0.55f, h, 0, 8, (Object) null), 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
                            $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                            $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                            DrawScope.drawPath-LG529CI$default($this$Canvas, body2, Color.copy-wmQWz5c$default(m238lightenDxMtmZc($color, 0.3f), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0.0f, new Stroke(w * 0.045f, 0.0f, StrokeCap.Companion.getRound-KaPHkGw(), 0, PathEffect.Companion.dashPathEffect$default(PathEffect.Companion, new float[]{0.006f * w, 0.03f * w}, 0.0f, 2, (Object) null), 10, (DefaultConstructorMarker) null), (ColorFilter) null, 0, 52, (Object) null);
                        }
                        th = th2;
                        $this$withTransform_u24lambda_u246$iv$iv.getCanvas().restore();
                        $this$withTransform_u24lambda_u246$iv$iv.setSize-uvyYCjk(previousSize$iv$iv);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } else {
            eyeY2 = eyeY;
            body2 = body;
        }
        float ew = 0.1f * w;
        float eh = 0.15f * h;
        float gap = 0.06f * w;
        long eye = Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.66f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
        float x$iv7 = ((w * 0.5f) - gap) - ew;
        long v1$iv$iv11 = Float.floatToRawIntBits(x$iv7);
        long v2$iv$iv10 = Float.floatToRawIntBits(eyeY2);
        long j3 = Offset.constructor-impl((v1$iv$iv11 << 32) | (v2$iv$iv10 & 4294967295L));
        long v1$iv$iv12 = Float.floatToRawIntBits(ew);
        long v2$iv$iv11 = Float.floatToRawIntBits(eh);
        DrawScope.drawOval-n-J9OG0$default($this$Canvas, eye, j3, Size.constructor-impl((v1$iv$iv12 << 32) | (v2$iv$iv11 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        float x$iv8 = (w * 0.5f) + gap;
        long v1$iv$iv13 = Float.floatToRawIntBits(x$iv8);
        long v2$iv$iv12 = Float.floatToRawIntBits(eyeY2);
        long v1$iv$iv14 = Offset.constructor-impl((v1$iv$iv13 << 32) | (v2$iv$iv12 & 4294967295L));
        long v1$iv$iv15 = Float.floatToRawIntBits(ew);
        long v2$iv$iv13 = Float.floatToRawIntBits(eh);
        DrawScope.drawOval-n-J9OG0$default($this$Canvas, eye, v1$iv$iv14, Size.constructor-impl((v1$iv$iv15 << 32) | (v2$iv$iv13 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        float x$iv9 = ((w * 0.5f) - gap) - (0.38f * ew);
        float y$iv7 = eyeY2 + (eh * 0.28f);
        long v1$iv$iv16 = Float.floatToRawIntBits(x$iv9);
        long v2$iv$iv14 = Float.floatToRawIntBits(y$iv7);
        DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), ew * 0.18f, Offset.constructor-impl((v1$iv$iv16 << 32) | (v2$iv$iv14 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        float x$iv10 = (0.5f * w) + gap + (0.62f * ew);
        float y$iv8 = eyeY2 + (0.28f * eh);
        long v1$iv$iv17 = Float.floatToRawIntBits(x$iv10);
        long v2$iv$iv15 = Float.floatToRawIntBits(y$iv8);
        DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.55f, 0.0f, 0.0f, 0.0f, 14, (Object) null), ew * 0.18f, Offset.constructor-impl((v1$iv$iv17 << 32) | (v2$iv$iv15 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: OmegaThreadFace-uFdPcIQ, reason: not valid java name */
    public static final void m234OmegaThreadFaceuFdPcIQ(final String id, final float size, boolean unread, Composer $composer, final int $changed, final int i) {
        boolean z;
        boolean unread2;
        Intrinsics.checkNotNullParameter(id, "id");
        Composer $composer2 = $composer.startRestartGroup(1424148514);
        ComposerKt.sourceInformation($composer2, "C(OmegaThreadFace)P(!1,1:c#ui.unit.Dp)304@15702L102,307@15989L79:OmegaOpenBot.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(id) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(size) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            z = unread;
        } else if (($changed & 384) == 0) {
            z = unread;
            $dirty |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = unread;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            unread2 = z;
        } else {
            unread2 = i2 != 0 ? false : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1424148514, $dirty, -1, "com.omegabot.ui.OmegaThreadFace (OmegaOpenBot.kt:303)");
            }
            $composer2.startReplaceGroup(2033938543);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                CRC32 $this$OmegaThreadFace_uFdPcIQ_u24lambda_u2413_u24lambda_u2412 = new CRC32();
                byte[] bytes = id.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                $this$OmegaThreadFace_uFdPcIQ_u24lambda_u2413_u24lambda_u2412.update(bytes);
                Object value$iv = Integer.valueOf(((int) $this$OmegaThreadFace_uFdPcIQ_u24lambda_u2413_u24lambda_u2412.getValue()) & Integer.MAX_VALUE);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            int h = ((Number) it$iv).intValue();
            $composer2.endReplaceGroup();
            List shapes = CollectionsKt.listOf(new OmegaBlobShape[]{OmegaBlobShape.CLOUD, OmegaBlobShape.SQUIRCLE, OmegaBlobShape.TRIANGLE, OmegaBlobShape.PILL});
            OmegaBlobShape shape = (OmegaBlobShape) shapes.get((h / threadPalette.size()) % shapes.size());
            m233OmegaBlobFace_YvCF4I(shape, threadPalette.get(h % threadPalette.size()).unbox-impl(), size, null, 0, false, unread2, $composer2, (($dirty << 3) & 896) | (($dirty << 12) & 3670016), 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = unread2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt.OmegaThreadFace_uFdPcIQ$lambda$14(id, size, z2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: lighten-DxMtmZc, reason: not valid java name */
    private static final long m238lightenDxMtmZc(long c, float f) {
        float f2 = 1;
        return ColorKt.Color$default(Color.getRed-impl(c) + ((f2 - Color.getRed-impl(c)) * f), Color.getGreen-impl(c) + ((f2 - Color.getGreen-impl(c)) * f), Color.getBlue-impl(c) + ((f2 - Color.getBlue-impl(c)) * f), Color.getAlpha-impl(c), (ColorSpace) null, 16, (Object) null);
    }

    /* JADX INFO: renamed from: darken-DxMtmZc, reason: not valid java name */
    private static final long m237darkenDxMtmZc(long c, float f) {
        return ColorKt.Color$default(Color.getRed-impl(c) * f, Color.getGreen-impl(c) * f, Color.getBlue-impl(c) * f, Color.getAlpha-impl(c), (ColorSpace) null, 16, (Object) null);
    }

    public static final void OmegaRoundButton(final OmegaGlyphDef glyph, final String contentDescription, Modifier modifier, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(glyph, "glyph");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer $composer3 = $composer.startRestartGroup(312309086);
        ComposerKt.sourceInformation($composer3, "C(OmegaRoundButton)P(1)318@16621L7,319@16633L253:OmegaOpenBot.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(glyph) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(contentDescription) ? 32 : 16;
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
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            Modifier modifier4 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(312309086, $dirty2, -1, "com.omegabot.ui.OmegaRoundButton (OmegaOpenBot.kt:317)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifierClip = ClipKt.clip(SizeKt.size-3ABfNKs(modifier4, Dp.constructor-impl(44)), RoundedCornerShapeKt.getCircleShape());
            s.getDark();
            Modifier modifier$iv = OmegaMotionKt.pressable$default(BackgroundKt.background-bw27NRU$default(modifierClip, s.m395getSurface20d7_KjU(), (Shape) null, 2, (Object) null), false, false, function0, 3, null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1333483259, "C322@16819L65:OmegaOpenBot.kt#ekthvz");
            int $this$dp$iv = $dirty2 & 14;
            modifier3 = modifier4;
            $composer2 = $composer3;
            OmegaIconsKt.m173OmegaGlyphvibLBgY(glyph, contentDescription, null, Dp.constructor-impl(21), s.m389getInk0d7_KjU(), false, 0L, null, false, $composer3, $this$dp$iv | 3072 | ($dirty2 & 112), 484);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda28
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt.OmegaRoundButton$lambda$16(glyph, contentDescription, modifier5, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x054a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:107:0x0639  */
    /* JADX WARN: Code duplicated, block: B:109:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:112:0x06da  */
    /* JADX WARN: Code duplicated, block: B:113:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:116:0x0711  */
    /* JADX WARN: Code duplicated, block: B:120:0x0727 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:126:0x07da  */
    /* JADX WARN: Code duplicated, block: B:65:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:68:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:69:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:75:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:80:0x03db  */
    /* JADX WARN: Code duplicated, block: B:81:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:88:0x0421  */
    /* JADX WARN: Code duplicated, block: B:90:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:93:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0501  */
    /* JADX WARN: Code duplicated, block: B:97:0x0534  */
    public static final void SectionHeader(final String title, final int count, final boolean open, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        CompositionLocalMap localMap$iv$iv3;
        OmegaIcons omegaIcons;
        OmegaGlyphDef chevRight;
        String str;
        char c;
        Composer $composer2;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Composer $composer3 = $composer.startRestartGroup(313896665);
        ComposerKt.sourceInformation($composer3, "C(SectionHeader)P(4!1,3,2)327@17044L7,328@17056L1401:OmegaOpenBot.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(count) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(open) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(313896665, $dirty2, -1, "com.omegabot.ui.SectionHeader (OmegaOpenBot.kt:326)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(18), Dp.constructor-impl(14), Dp.constructor-impl(10), Dp.constructor-impl(4));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv7);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                localMap$iv$iv = localMap$iv$iv4;
            } else {
                localMap$iv$iv = localMap$iv$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i2 = ((384 >> 6) & 112) | 6;
                RowScope $this$SectionHeader_u24lambda_u2420 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1859181429, "C329@17207L982,342@18198L27:OmegaOpenBot.kt#ekthvz");
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(OmegaMotionKt.pressable$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), false, false, function0, 3, null), Dp.constructor-impl(4), Dp.constructor-impl(4));
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                    localMap$iv$iv3 = localMap$iv$iv2;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    localMap$iv$iv3 = localMap$iv$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    int i4 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2095206044, "C330@17389L64,331@17466L28,332@17507L51,333@17571L28,334@17612L122:OmegaOpenBot.kt#ekthvz");
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getFolder(), null, null, Dp.constructor-impl(17), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                    TextKt.Text--4IGK_g(title, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getBody(), $composer3, $dirty2 & 14, 0, 65530);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                    omegaIcons = OmegaIcons.INSTANCE;
                    if (open) {
                        chevRight = omegaIcons.getChevDown();
                    } else {
                        chevRight = omegaIcons.getChevRight();
                    }
                    OmegaGlyphDef omegaGlyphDef = chevRight;
                    if (open) {
                        str = "收起";
                    } else {
                        str = "展开";
                    }
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(omegaGlyphDef, str, null, Dp.constructor-impl(15), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3072, 484);
                    $composer3.startReplaceGroup(-625138271);
                    ComposerKt.sourceInformation($composer3, "336@17780L28,337@17825L340");
                    if (count > 0) {
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                        Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(20), 0.0f, 2, (Object) null), Dp.constructor-impl(20)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), ColorKt.Color(4280187890L), (Shape) null, 2, (Object) null), Dp.constructor-impl(5), 0.0f, 2, (Object) null);
                        Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv3 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                        factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv6 = factory$iv$iv$iv5;
                            $composer3.createNode(factory$iv$iv$iv6);
                        } else {
                            factory$iv$iv$iv6 = factory$iv$iv$iv5;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        c = 6;
                        int i6 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1158099542, "C338@18022L125:OmegaOpenBot.kt#ekthvz");
                        TextKt.Text--4IGK_g(OmegaNavBarsKt.badgeText(count), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 200064, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    } else {
                        c = 6;
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    SpacerKt.Spacer(RowScope.weight$default($this$SectionHeader_u24lambda_u2420, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                    $composer3.startReplaceGroup(-355636565);
                    ComposerKt.sourceInformation($composer3, "343@18254L197");
                    if (function1 != null) {
                        $composer2 = $composer3;
                        Modifier modifier$iv4 = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), RoundedCornerShapeKt.getCircleShape()), false, false, function1, 3, null);
                        Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv4 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                        factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            factory$iv$iv$iv4 = factory$iv$iv$iv3;
                            $composer2.createNode(factory$iv$iv$iv4);
                        } else {
                            factory$iv$iv$iv4 = factory$iv$iv$iv3;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        int i8 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 2096163634, "C344@18377L64:OmegaOpenBot.kt#ekthvz");
                        OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getMore(), "查看全部", null, Dp.constructor-impl(18), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                    } else {
                        $composer2 = $composer3;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i10 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2095206044, "C330@17389L64,331@17466L28,332@17507L51,333@17571L28,334@17612L122:OmegaOpenBot.kt#ekthvz");
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getFolder(), null, null, Dp.constructor-impl(17), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                TextKt.Text--4IGK_g(title, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getBody(), $composer3, $dirty2 & 14, 0, 65530);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                omegaIcons = OmegaIcons.INSTANCE;
                if (open) {
                    chevRight = omegaIcons.getChevDown();
                } else {
                    chevRight = omegaIcons.getChevRight();
                }
                OmegaGlyphDef omegaGlyphDef2 = chevRight;
                if (open) {
                    str = "收起";
                } else {
                    str = "展开";
                }
                OmegaIconsKt.m173OmegaGlyphvibLBgY(omegaGlyphDef2, str, null, Dp.constructor-impl(15), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3072, 484);
                $composer3.startReplaceGroup(-625138271);
                ComposerKt.sourceInformation($composer3, "336@17780L28,337@17825L340");
                if (count > 0) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                    Modifier modifier$iv5 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(20), 0.0f, 2, (Object) null), Dp.constructor-impl(20)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), ColorKt.Color(4280187890L), (Shape) null, 2, (Object) null), Dp.constructor-impl(5), 0.0f, 2, (Object) null);
                    Alignment contentAlignment$iv3 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv5 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer3.createNode(factory$iv$iv$iv6);
                    } else {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv5);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                    int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                    c = 6;
                    int i12 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1158099542, "C338@18022L125:OmegaOpenBot.kt#ekthvz");
                    TextKt.Text--4IGK_g(OmegaNavBarsKt.badgeText(count), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 200064, 3078, 121810);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    c = 6;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(RowScope.weight$default($this$SectionHeader_u24lambda_u2420, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                $composer3.startReplaceGroup(-355636565);
                ComposerKt.sourceInformation($composer3, "343@18254L197");
                if (function1 != null) {
                    $composer2 = $composer3;
                    Modifier modifier$iv6 = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), RoundedCornerShapeKt.getCircleShape()), false, false, function1, 3, null);
                    Alignment contentAlignment$iv4 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                    int $changed$iv$iv6 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv6);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    int i14 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2096163634, "C344@18377L64:OmegaOpenBot.kt#ekthvz");
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getMore(), "查看全部", null, Dp.constructor-impl(18), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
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
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i15 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i16 = ((384 >> 6) & 112) | 6;
            RowScope $this$SectionHeader_u24lambda_u2421 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1859181429, "C329@17207L982,342@18198L27:OmegaOpenBot.kt#ekthvz");
            Modifier modifier$iv7 = PaddingKt.padding-VpY3zN4(OmegaMotionKt.pressable$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), false, false, function0, 3, null), Dp.constructor-impl(4), Dp.constructor-impl(4));
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                localMap$iv$iv3 = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                int i17 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                int i18 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2095206044, "C330@17389L64,331@17466L28,332@17507L51,333@17571L28,334@17612L122:OmegaOpenBot.kt#ekthvz");
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getFolder(), null, null, Dp.constructor-impl(17), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                TextKt.Text--4IGK_g(title, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getBody(), $composer3, $dirty2 & 14, 0, 65530);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
                omegaIcons = OmegaIcons.INSTANCE;
                if (open) {
                    chevRight = omegaIcons.getChevDown();
                } else {
                    chevRight = omegaIcons.getChevRight();
                }
                OmegaGlyphDef omegaGlyphDef3 = chevRight;
                if (open) {
                    str = "收起";
                } else {
                    str = "展开";
                }
                OmegaIconsKt.m173OmegaGlyphvibLBgY(omegaGlyphDef3, str, null, Dp.constructor-impl(15), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3072, 484);
                $composer3.startReplaceGroup(-625138271);
                ComposerKt.sourceInformation($composer3, "336@17780L28,337@17825L340");
                if (count > 0) {
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                    Modifier modifier$iv8 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(20), 0.0f, 2, (Object) null), Dp.constructor-impl(20)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), ColorKt.Color(4280187890L), (Shape) null, 2, (Object) null), Dp.constructor-impl(5), 0.0f, 2, (Object) null);
                    Alignment contentAlignment$iv5 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                    int $changed$iv$iv8 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                    factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer3.createNode(factory$iv$iv$iv6);
                    } else {
                        factory$iv$iv$iv6 = factory$iv$iv$iv5;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv8);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                    int i19 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                    c = 6;
                    int i110 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1158099542, "C338@18022L125:OmegaOpenBot.kt#ekthvz");
                    TextKt.Text--4IGK_g(OmegaNavBarsKt.badgeText(count), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 200064, 3078, 121810);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    c = 6;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(RowScope.weight$default($this$SectionHeader_u24lambda_u2421, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                $composer3.startReplaceGroup(-355636565);
                ComposerKt.sourceInformation($composer3, "343@18254L197");
                if (function1 != null) {
                    $composer2 = $composer3;
                    Modifier modifier$iv9 = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), RoundedCornerShapeKt.getCircleShape()), false, false, function1, 3, null);
                    Alignment contentAlignment$iv6 = Alignment.Companion.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                    int $changed$iv$iv9 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                    factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer2.createNode(factory$iv$iv$iv4);
                    } else {
                        factory$iv$iv$iv4 = factory$iv$iv$iv3;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv9);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    int i111 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    int i112 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 2096163634, "C344@18377L64:OmegaOpenBot.kt#ekthvz");
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getMore(), "查看全部", null, Dp.constructor-impl(18), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
                localMap$iv$iv3 = localMap$iv$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i113 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope4 = RowScopeInstance.INSTANCE;
            int i114 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 2095206044, "C330@17389L64,331@17466L28,332@17507L51,333@17571L28,334@17612L122:OmegaOpenBot.kt#ekthvz");
            OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getFolder(), null, null, Dp.constructor-impl(17), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
            TextKt.Text--4IGK_g(title, (Modifier) null, s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getBody(), $composer3, $dirty2 & 14, 0, 65530);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
            omegaIcons = OmegaIcons.INSTANCE;
            if (open) {
                chevRight = omegaIcons.getChevDown();
            } else {
                chevRight = omegaIcons.getChevRight();
            }
            OmegaGlyphDef omegaGlyphDef4 = chevRight;
            if (open) {
                str = "收起";
            } else {
                str = "展开";
            }
            OmegaIconsKt.m173OmegaGlyphvibLBgY(omegaGlyphDef4, str, null, Dp.constructor-impl(15), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3072, 484);
            $composer3.startReplaceGroup(-625138271);
            ComposerKt.sourceInformation($composer3, "336@17780L28,337@17825L340");
            if (count > 0) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                Modifier modifier$iv10 = PaddingKt.padding-VpY3zN4$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.widthIn-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(20), 0.0f, 2, (Object) null), Dp.constructor-impl(20)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10))), ColorKt.Color(4280187890L), (Shape) null, 2, (Object) null), Dp.constructor-impl(5), 0.0f, 2, (Object) null);
                Alignment contentAlignment$iv7 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                int $changed$iv$iv10 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer3.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv10);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                int i115 = ($changed$iv$iv$iv10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                c = 6;
                int i116 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1158099542, "C338@18022L125:OmegaOpenBot.kt#ekthvz");
                TextKt.Text--4IGK_g(OmegaNavBarsKt.badgeText(count), (Modifier) null, Color.Companion.getWhite-0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer3, 200064, 3078, 121810);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                c = 6;
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(RowScope.weight$default($this$SectionHeader_u24lambda_u2421, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
            $composer3.startReplaceGroup(-355636565);
            ComposerKt.sourceInformation($composer3, "343@18254L197");
            if (function1 != null) {
                $composer2 = $composer3;
                Modifier modifier$iv11 = OmegaMotionKt.pressable$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(36)), RoundedCornerShapeKt.getCircleShape()), false, false, function1, 3, null);
                Alignment contentAlignment$iv8 = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                int $changed$iv$iv11 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer2.createNode(factory$iv$iv$iv4);
                } else {
                    factory$iv$iv$iv4 = factory$iv$iv$iv3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv11);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                int i117 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                int i118 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 2096163634, "C344@18377L64:OmegaOpenBot.kt#ekthvz");
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getMore(), "查看全部", null, Dp.constructor-impl(18), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt.SectionHeader$lambda$21(title, count, open, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String shortTime(long ts, SimpleDateFormat hm, SimpleDateFormat md) {
        Intrinsics.checkNotNullParameter(hm, "hm");
        Intrinsics.checkNotNullParameter(md, "md");
        Calendar c = Calendar.getInstance();
        c.set(11, 0);
        c.set(12, 0);
        c.set(13, 0);
        c.set(14, 0);
        String str = ts >= c.getTimeInMillis() ? hm.format(new Date(ts)) : md.format(new Date(ts));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not found block with instruction: 0x033f: MOVE (r13v0 ?? I:??[OBJECT, ARRAY] A[D('$composer' androidx.compose.runtime.Composer)]) A[DONT_GENERATE, REMOVE] */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v31 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void ListRowOB(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r135, java.lang.String r136, java.lang.String r137, java.lang.String r138, java.lang.String r139, boolean r140, kotlin.jvm.functions.Function0<kotlin.Unit> r141, androidx.compose.ui.Modifier r142, kotlin.jvm.functions.Function0<kotlin.Unit> r143, androidx.compose.runtime.Composer r144, int r145, int r146) {
        /*
            Method dump skipped, instruction units count: 2447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.ui.OmegaOpenBotKt.ListRowOB(kotlin.jvm.functions.Function2, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:132:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:154:0x0538  */
    /* JADX WARN: Code duplicated, block: B:169:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:186:0x062e  */
    /* JADX WARN: Code duplicated, block: B:245:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:248:0x09bd  */
    /* JADX WARN: Code duplicated, block: B:249:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:260:0x0b0f  */
    /* JADX WARN: Code duplicated, block: B:264:0x0b42  */
    /* JADX WARN: Code duplicated, block: B:266:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:270:0x0b9d  */
    /* JADX WARN: Code duplicated, block: B:271:0x0bae  */
    /* JADX WARN: Code duplicated, block: B:282:0x0c25  */
    /* JADX WARN: Code duplicated, block: B:283:0x0c27  */
    /* JADX WARN: Code duplicated, block: B:293:0x0c69  */
    /* JADX WARN: Code duplicated, block: B:300:0x0cb7  */
    /* JADX WARN: Code duplicated, block: B:307:0x0d9e  */
    /* JADX WARN: Code duplicated, block: B:318:0x0e9f  */
    /* JADX WARN: Code duplicated, block: B:321:0x0eab  */
    /* JADX WARN: Code duplicated, block: B:322:0x0eb1  */
    /* JADX WARN: Code duplicated, block: B:333:0x1020  */
    /* JADX WARN: Code duplicated, block: B:336:0x102c  */
    /* JADX WARN: Code duplicated, block: B:337:0x1032  */
    /* JADX WARN: Code duplicated, block: B:364:0x1316  */
    /* JADX WARN: Code duplicated, block: B:368:0x1399  */
    /* JADX WARN: Code duplicated, block: B:371:0x13a5  */
    /* JADX WARN: Code duplicated, block: B:372:0x13ab  */
    /* JADX WARN: Code duplicated, block: B:383:0x14b8  */
    /* JADX WARN: Code duplicated, block: B:390:0x04ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x053b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x05be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:399:0x0631 A[SYNTHETIC] */
    /* JADX INFO: renamed from: OmegaAgentHome-DzVHIIc, reason: not valid java name */
    public static final void m232OmegaAgentHomeDzVHIIc(final NavController nav, final float bottomInset, final Function0<Unit> function0, final Function0<Unit> function1, final Function1<? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Object it$iv;
        boolean invalid$iv;
        Object it$iv2;
        Composer $composer2;
        boolean invalid$iv2;
        Object it$iv3;
        boolean imeOpen;
        float f;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        boolean invalid$iv3;
        Object it$iv4;
        boolean invalid$iv4;
        Object it$iv5;
        Object it$iv6;
        int compositeKeyHash$iv$iv4;
        Function0 factory$iv$iv$iv8;
        Function0 factory$iv$iv$iv9;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        Object it$iv7;
        Object it$iv8;
        Object value$iv;
        boolean invalid$iv5;
        Object it$iv9;
        boolean invalid$iv6;
        Object value$iv2;
        int $i$f$filter;
        List chats;
        Iterable $this$filterTo$iv$iv;
        int $i$f$filter2;
        int $i$f$filter3;
        Iterable $this$filterTo$iv$iv2;
        int $i$f$filter4;
        int $i$f$filter5;
        Iterable $this$filterTo$iv$iv3;
        MutableState query$delegate;
        int $i$f$filter6;
        int $i$f$filter7;
        int $i$f$filter8;
        Object objFlowOf;
        ChatRepository chatRepositoryOrNull;
        ChatDao dao$app_githubDebug;
        Intrinsics.checkNotNullParameter(nav, "nav");
        Intrinsics.checkNotNullParameter(function0, "onOpenDrawer");
        Intrinsics.checkNotNullParameter(function1, "onOpenEngine");
        Intrinsics.checkNotNullParameter(function2, "onTab");
        Composer $composer3 = $composer.startRestartGroup(1151181090);
        ComposerKt.sourceInformation($composer3, "C(OmegaAgentHome)P(1,0:c#ui.unit.Dp)407@21745L7,408@21780L7,409@21824L16,411@21906L115,413@22139L30,416@22255L44,417@22322L34,418@22398L24,419@22489L7,420@22501L47,421@22595L16,422@22679L16,423@22732L16,424@22783L22,424@22766L39,425@22844L24,425@22827L41,426@22907L24,426@22890L41,427@22948L34,428@22996L52,429@23062L51,430@23179L16,442@23970L27,443@24102L36,444@24246L28,445@24382L58,447@24464L38,448@24522L42,450@24570L13239:OmegaOpenBot.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(nav) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(bottomInset) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1151181090, $dirty, -1, "com.omegabot.ui.OmegaAgentHome (OmegaOpenBot.kt:406)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            CompositionLocal this_$iv2 = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final OmegaSkin s = (OmegaSkin) objConsume2;
            State engine$delegate = SnapshotStateKt.collectAsState(OmegaEngine.INSTANCE.getState(), (CoroutineContext) null, $composer3, 0, 1);
            MinisApp applicationContext = ctx.getApplicationContext();
            MinisApp app = applicationContext instanceof MinisApp ? applicationContext : null;
            $composer3.startReplaceGroup(1708704629);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                if (app == null || (chatRepositoryOrNull = app.getChatRepositoryOrNull()) == null || (dao$app_githubDebug = chatRepositoryOrNull.getDao$app_githubDebug()) == null || (objFlowOf = dao$app_githubDebug.observeSessionsSorted()) == null) {
                    objFlowOf = FlowKt.flowOf(CollectionsKt.emptyList());
                }
                Object value$iv3 = objFlowOf;
                $composer3.updateRememberedValue(value$iv3);
                it$iv10 = value$iv3;
            }
            Flow flow = (Flow) it$iv10;
            $composer3.endReplaceGroup();
            State allN$delegate = SnapshotStateKt.collectAsState(flow, (Object) null, (CoroutineContext) null, $composer3, 48, 2);
            Iterable iterableOmegaAgentHome_DzVHIIc$lambda$29 = OmegaAgentHome_DzVHIIc$lambda$29(allN$delegate);
            if (iterableOmegaAgentHome_DzVHIIc$lambda$29 == null) {
                iterableOmegaAgentHome_DzVHIIc$lambda$29 = CollectionsKt.emptyList();
            }
            Iterable iterable = iterableOmegaAgentHome_DzVHIIc$lambda$29;
            boolean z = OmegaAgentHome_DzVHIIc$lambda$29(allN$delegate) == null;
            $composer3.startReplaceGroup(1708715726);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv11 = $composer3.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv11 = value$iv4;
            }
            MutableState pendingDelete$delegate = (MutableState) it$iv11;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1708717860);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv12 = $composer3.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv12 = value$iv5;
            }
            final MutableState refreshing$delegate = (MutableState) it$iv12;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer3.rememberedValue();
            if (value$iv$iv == Composer.Companion.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
            }
            final CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            CompositionLocal this_$iv3 = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer3.consume(this_$iv3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final HapticFeedback haptic = (HapticFeedback) objConsume3;
            $composer3.startReplaceGroup(1708723601);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            boolean invalid$iv7 = $composer3.changed(ctx);
            Object it$iv13 = $composer3.rememberedValue();
            if (invalid$iv7 || it$iv13 == Composer.Companion.getEmpty()) {
                OmegaSessionMeta.INSTANCE.init(ctx);
                $composer3.updateRememberedValue(0);
                it$iv13 = 0;
            }
            ((Number) it$iv13).intValue();
            $composer3.endReplaceGroup();
            State archived$delegate = SnapshotStateKt.collectAsState(OmegaSessionMeta.INSTANCE.getArchived(), (CoroutineContext) null, $composer3, 0, 1);
            State unread$delegate = SnapshotStateKt.collectAsState(SessionUnreadStore.INSTANCE.getIds(), (CoroutineContext) null, $composer3, 0, 1);
            State plans$delegate = SnapshotStateKt.collectAsState(OmegaPlanner.INSTANCE.getPlans(), (CoroutineContext) null, $composer3, 0, 1);
            Object[] objArr = new Object[0];
            $composer3.startReplaceGroup(1708732600);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv14 = $composer3.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda32
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$41$lambda$40();
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv14 = value$iv6;
            }
            $composer3.endReplaceGroup();
            MutableState query$delegate2 = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv14, $composer3, 48);
            Object[] objArr2 = new Object[0];
            $composer3.startReplaceGroup(1708734554);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv15 = $composer3.rememberedValue();
            if (it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda9
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$45$lambda$44();
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                it$iv15 = value$iv7;
            }
            $composer3.endReplaceGroup();
            MutableState chatsOpen$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) it$iv15, $composer3, 48);
            Object[] objArr3 = new Object[0];
            $composer3.startReplaceGroup(1708736570);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv16 = $composer3.rememberedValue();
            if (it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv8 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda10
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$49$lambda$48();
                    }
                };
                $composer3.updateRememberedValue(value$iv8);
                it$iv16 = value$iv8;
            }
            $composer3.endReplaceGroup();
            MutableState tasksOpen$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) it$iv16, $composer3, 48);
            $composer3.startReplaceGroup(1708737892);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv17 = $composer3.rememberedValue();
            if (it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv9);
                it$iv17 = value$iv9;
            }
            final MutableState menu$delegate = (MutableState) it$iv17;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1708739446);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object value$iv10 = $composer3.rememberedValue();
            if (value$iv10 == Composer.Companion.getEmpty()) {
                value$iv10 = new SimpleDateFormat("HH:mm", Locale.CHINA);
                $composer3.updateRememberedValue(value$iv10);
            }
            SimpleDateFormat hm = (SimpleDateFormat) value$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1708741557);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv18 = $composer3.rememberedValue();
            if (it$iv18 == Composer.Companion.getEmpty()) {
                Object value$iv11 = new SimpleDateFormat("M月d日", Locale.CHINA);
                $composer3.updateRememberedValue(value$iv11);
                it$iv18 = value$iv11;
            }
            SimpleDateFormat md = (SimpleDateFormat) it$iv18;
            $composer3.endReplaceGroup();
            State soul$delegate = SnapshotStateKt.collectAsState(SoulStore.INSTANCE.getCachedMetadata(), (CoroutineContext) null, $composer3, 0, 1);
            String name = OmegaAgentHome_DzVHIIc$lambda$57(soul$delegate).getName();
            if (StringsKt.isBlank(name)) {
                name = "Omega";
            }
            final String omegaName = name;
            String q = StringsKt.trim(OmegaAgentHome_DzVHIIc$lambda$42(query$delegate2)).toString();
            Iterable $this$filter$iv = iterable;
            int $i$f$filter9 = 0;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Iterable $this$filter$iv2 = $this$filter$iv;
                ChatSessionEntity it = (ChatSessionEntity) element$iv$iv;
                if (it.isChild()) {
                    $i$f$filter7 = $i$f$filter9;
                } else {
                    $i$f$filter7 = $i$f$filter9;
                    if (!OmegaAgentHome_DzVHIIc$lambda$37(archived$delegate).contains(it.getId()) && !OmegaAgentHome_DzVHIIc$lambda$31(pendingDelete$delegate).contains(it.getId()) && OmegaDrawerKt.sessionKind(it) == SessionKind.CHAT) {
                        $i$f$filter8 = 1;
                    }
                    if ($i$f$filter8 != 0) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$filter$iv = $this$filter$iv2;
                    $i$f$filter9 = $i$f$filter7;
                }
                $i$f$filter8 = 0;
                if ($i$f$filter8 != 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter9 = $i$f$filter7;
            }
            Iterable $this$filter$iv3 = (List) destination$iv$iv;
            int $i$f$filter10 = 0;
            Collection destination$iv$iv2 = new ArrayList();
            Iterable $this$filterTo$iv$iv4 = $this$filter$iv3;
            for (Object element$iv$iv2 : $this$filterTo$iv$iv4) {
                Iterable $this$filter$iv4 = $this$filter$iv3;
                ChatSessionEntity it2 = (ChatSessionEntity) element$iv$iv2;
                if (q.length() == 0) {
                    $i$f$filter5 = $i$f$filter10;
                    $this$filterTo$iv$iv3 = $this$filterTo$iv$iv4;
                    query$delegate = query$delegate2;
                } else {
                    $i$f$filter5 = $i$f$filter10;
                    $this$filterTo$iv$iv3 = $this$filterTo$iv$iv4;
                    query$delegate = query$delegate2;
                    if (!StringsKt.contains(OmegaDrawerKt.displayTitle(it2), q, true)) {
                        String lastMessage = it2.getLastMessage();
                        if (lastMessage == null) {
                            lastMessage = "";
                        }
                        if (!StringsKt.contains(lastMessage, q, true)) {
                            $i$f$filter6 = 0;
                        }
                    }
                    if ($i$f$filter6 != 0) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                    $this$filter$iv3 = $this$filter$iv4;
                    $this$filterTo$iv$iv4 = $this$filterTo$iv$iv3;
                    $i$f$filter10 = $i$f$filter5;
                    query$delegate2 = query$delegate;
                }
                $i$f$filter6 = 1;
                if ($i$f$filter6 != 0) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                $this$filter$iv3 = $this$filter$iv4;
                $this$filterTo$iv$iv4 = $this$filterTo$iv$iv3;
                $i$f$filter10 = $i$f$filter5;
                query$delegate2 = query$delegate;
            }
            final MutableState query$delegate3 = query$delegate2;
            final Comparator comparator = new Comparator() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome-DzVHIIc$$inlined$compareByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    ChatSessionEntity it3 = (ChatSessionEntity) t2;
                    Long pinnedAt = it3.getPinnedAt();
                    Long l = pinnedAt != null ? pinnedAt : (Comparable) 0L;
                    ChatSessionEntity it4 = (ChatSessionEntity) t;
                    Long pinnedAt2 = it4.getPinnedAt();
                    return ComparisonsKt.compareValues(l, pinnedAt2 != null ? pinnedAt2 : (Comparable) 0L);
                }
            };
            List chats2 = CollectionsKt.take(CollectionsKt.sortedWith((List) destination$iv$iv2, new Comparator() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome-DzVHIIc$$inlined$thenByDescending$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int previousCompare = comparator.compare(t, t2);
                    if (previousCompare != 0) {
                        return previousCompare;
                    }
                    ChatSessionEntity it3 = (ChatSessionEntity) t2;
                    Long lValueOf = Long.valueOf(it3.getUpdatedAt());
                    ChatSessionEntity it4 = (ChatSessionEntity) t;
                    return ComparisonsKt.compareValues(lValueOf, Long.valueOf(it4.getUpdatedAt()));
                }
            }), 60);
            Iterable $this$filter$iv5 = iterable;
            int $i$f$filter11 = 0;
            Collection destination$iv$iv3 = new ArrayList();
            Iterable $this$filterTo$iv$iv5 = $this$filter$iv5;
            for (Object element$iv$iv3 : $this$filterTo$iv$iv5) {
                Iterable $this$filter$iv6 = $this$filter$iv5;
                ChatSessionEntity it3 = (ChatSessionEntity) element$iv$iv3;
                if (it3.isChild()) {
                    $i$f$filter3 = $i$f$filter11;
                    $this$filterTo$iv$iv2 = $this$filterTo$iv$iv5;
                } else {
                    $i$f$filter3 = $i$f$filter11;
                    $this$filterTo$iv$iv2 = $this$filterTo$iv$iv5;
                    if (!OmegaAgentHome_DzVHIIc$lambda$37(archived$delegate).contains(it3.getId()) && OmegaDrawerKt.sessionKind(it3) != SessionKind.CHAT) {
                        $i$f$filter4 = 1;
                    }
                    if ($i$f$filter4 != 0) {
                        destination$iv$iv3.add(element$iv$iv3);
                    }
                    $this$filter$iv5 = $this$filter$iv6;
                    $i$f$filter11 = $i$f$filter3;
                    $this$filterTo$iv$iv5 = $this$filterTo$iv$iv2;
                }
                $i$f$filter4 = 0;
                if ($i$f$filter4 != 0) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
                $this$filter$iv5 = $this$filter$iv6;
                $i$f$filter11 = $i$f$filter3;
                $this$filterTo$iv$iv5 = $this$filterTo$iv$iv2;
            }
            List auto = (List) destination$iv$iv3;
            Iterable $this$filter$iv7 = OmegaAgentHome_DzVHIIc$lambda$39(plans$delegate);
            int $i$f$filter12 = 0;
            Collection destination$iv$iv4 = new ArrayList();
            Iterable $this$filterTo$iv$iv6 = $this$filter$iv7;
            for (Object element$iv$iv4 : $this$filterTo$iv$iv6) {
                Iterable $this$filter$iv8 = $this$filter$iv7;
                Plan it4 = (Plan) element$iv$iv4;
                if (q.length() == 0) {
                    $i$f$filter = $i$f$filter12;
                    chats = chats2;
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv6;
                } else {
                    $i$f$filter = $i$f$filter12;
                    $this$filterTo$iv$iv = $this$filterTo$iv$iv6;
                    chats = chats2;
                    if (!StringsKt.contains(it4.getGoal(), q, true)) {
                        $i$f$filter2 = 0;
                    }
                    if ($i$f$filter2 != 0) {
                        destination$iv$iv4.add(element$iv$iv4);
                    }
                    $this$filter$iv7 = $this$filter$iv8;
                    $this$filterTo$iv$iv6 = $this$filterTo$iv$iv;
                    $i$f$filter12 = $i$f$filter;
                    chats2 = chats;
                }
                $i$f$filter2 = 1;
                if ($i$f$filter2 != 0) {
                    destination$iv$iv4.add(element$iv$iv4);
                }
                $this$filter$iv7 = $this$filter$iv8;
                $this$filterTo$iv$iv6 = $this$filterTo$iv$iv;
                $i$f$filter12 = $i$f$filter;
                chats2 = chats;
            }
            List chats3 = chats2;
            List tasks = CollectionsKt.take((List) destination$iv$iv4, 6);
            PinnedAgent[] pinnedAgentArr = new PinnedAgent[4];
            Function2<Composer, Integer, Unit> function2M25getLambda1$app_githubDebug = ComposableSingletons$OmegaOpenBotKt.INSTANCE.m25getLambda1$app_githubDebug();
            $composer3.startReplaceGroup(1708770589);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv19 = $composer3.rememberedValue();
            if (it$iv19 == Composer.Companion.getEmpty()) {
                Object value$iv12 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$66$lambda$65();
                    }
                };
                $composer3.updateRememberedValue(value$iv12);
                it$iv19 = value$iv12;
            }
            $composer3.endReplaceGroup();
            pinnedAgentArr[0] = new PinnedAgent(omegaName, "陪你聊、帮你做", function2M25getLambda1$app_githubDebug, (Function0) it$iv19);
            Function2<Composer, Integer, Unit> function2M26getLambda2$app_githubDebug = ComposableSingletons$OmegaOpenBotKt.INSTANCE.m26getLambda2$app_githubDebug();
            $composer3.startReplaceGroup(1708774822);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            boolean invalid$iv8 = $composer3.changedInstance(nav);
            Object it$iv20 = $composer3.rememberedValue();
            if (invalid$iv8 || it$iv20 == Composer.Companion.getEmpty()) {
                Object value$iv13 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$68$lambda$67(nav);
                    }
                };
                $composer3.updateRememberedValue(value$iv13);
                it$iv20 = value$iv13;
            }
            $composer3.endReplaceGroup();
            pinnedAgentArr[1] = new PinnedAgent("规划", "拆步骤再执行", function2M26getLambda2$app_githubDebug, (Function0) it$iv20);
            Function2<Composer, Integer, Unit> function2M27getLambda3$app_githubDebug = ComposableSingletons$OmegaOpenBotKt.INSTANCE.m27getLambda3$app_githubDebug();
            $composer3.startReplaceGroup(1708779422);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            boolean invalid$iv9 = (57344 & $dirty) == 16384;
            Object it$iv21 = $composer3.rememberedValue();
            if (invalid$iv9 || it$iv21 == Composer.Companion.getEmpty()) {
                Object value$iv14 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$70$lambda$69(function2);
                    }
                };
                $composer3.updateRememberedValue(value$iv14);
                it$iv21 = value$iv14;
            }
            $composer3.endReplaceGroup();
            pinnedAgentArr[2] = new PinnedAgent("设备", "操控手机屏幕", function2M27getLambda3$app_githubDebug, (Function0) it$iv21);
            Function2<Composer, Integer, Unit> function2M28getLambda4$app_githubDebug = ComposableSingletons$OmegaOpenBotKt.INSTANCE.m28getLambda4$app_githubDebug();
            $composer3.startReplaceGroup(1708783804);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv22 = $composer3.rememberedValue();
            if (it$iv22 == Composer.Companion.getEmpty()) {
                Object value$iv15 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda15
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$72$lambda$71();
                    }
                };
                $composer3.updateRememberedValue(value$iv15);
                it$iv22 = value$iv15;
            }
            $composer3.endReplaceGroup();
            pinnedAgentArr[3] = new PinnedAgent("沙箱", "跑代码和脚本", function2M28getLambda4$app_githubDebug, (Function0) it$iv22);
            List pinned = CollectionsKt.listOf(pinnedAgentArr);
            $composer3.startReplaceGroup(1708786408);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv23 = $composer3.rememberedValue();
            if (it$iv23 == Composer.Companion.getEmpty()) {
                Object value$iv16 = app != null ? app.getChatRepositoryOrNull() : null;
                $composer3.updateRememberedValue(value$iv16);
                it$iv23 = value$iv16;
            }
            ChatRepository repoH = (ChatRepository) it$iv23;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1708788268);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv24 = $composer3.rememberedValue();
            if (it$iv24 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv24 = mutableStateMutableStateOf$default;
            }
            MutableState rowMenu$delegate = (MutableState) it$iv24;
            $composer3.endReplaceGroup();
            Modifier modifier$iv = TestTagKt.testTag(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), "omega_agent_home");
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv10;
                $composer3.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv10;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i2 = ((6 >> 6) & 112) | 6;
                ColumnScope $this$OmegaAgentHome_DzVHIIc_u24lambda_u24101 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1482332682, "C452@24755L1334,473@26310L265,479@26676L8206,471@26229L8653,599@35035L193,600@35299L12,601@35320L2483:OmegaOpenBot.kt#ekthvz");
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null)), Dp.constructor-impl(62)), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u2487 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -77482992, "C453@24908L107,454@25028L27,455@25068L125,456@25206L29,459@25560L15,459@25481L94:OmegaOpenBot.kt#ekthvz");
                OmegaRoundButton(OmegaIcons.INSTANCE.getSidebar(), "会话列表", TestTagKt.testTag(Modifier.Companion, "omega_open_drawer"), function0, $composer3, (($dirty << 3) & 7168) | 438, 0);
                SpacerKt.Spacer(RowScope.weight$default($this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u2487, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                int $this$dp$iv = $dirty >> 6;
                OmegaEngineUiKt.m153OmegaEngineOrbjt2gSs(OmegaAgentHome_DzVHIIc$lambda$27(engine$delegate), function1, BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape()), s.m395getSurface20d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(18), $composer3, ($this$dp$iv & 112) | 3072, 0);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                OmegaGlyphDef more = OmegaIcons.INSTANCE.getMore();
                Modifier modifierTestTag = TestTagKt.testTag(Modifier.Companion, "omega_home_more");
                $composer3.startReplaceGroup(-1665047729);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv17 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$78$lambda$77(menu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv17);
                    it$iv = value$iv17;
                }
                $composer3.endReplaceGroup();
                OmegaRoundButton(more, "更多选项", modifierTestTag, (Function0) it$iv, $composer3, 3510, 0);
                $composer3.startReplaceGroup(-1665046357);
                ComposerKt.sourceInformation($composer3, "461@25644L16,463@25783L27,464@25899L36,465@26027L18,460@25598L481");
                if (OmegaAgentHome_DzVHIIc$lambda$53(menu$delegate)) {
                    $composer3.startReplaceGroup(-1665045040);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    it$iv7 = $composer3.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv18 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda17
                            public final Object invoke() {
                                return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$80$lambda$79(menu$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv18);
                        it$iv7 = value$iv18;
                    }
                    Function0 function3 = (Function0) it$iv7;
                    $composer3.endReplaceGroup();
                    Triple[] tripleArr = new Triple[3];
                    OmegaGlyphDef newChat = OmegaIcons.INSTANCE.getNewChat();
                    $composer3.startReplaceGroup(-1665040581);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    it$iv8 = $composer3.rememberedValue();
                    if (it$iv8 == Composer.Companion.getEmpty()) {
                        value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda18
                            public final Object invoke() {
                                return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$82$lambda$81();
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv8;
                    }
                    $composer3.endReplaceGroup();
                    tripleArr[0] = new Triple(newChat, "新对话", (Function0) value$iv);
                    OmegaGlyphDef tasks2 = OmegaIcons.INSTANCE.getTasks();
                    $composer3.startReplaceGroup(-1665036860);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    invalid$iv5 = $composer3.changedInstance(nav);
                    it$iv9 = $composer3.rememberedValue();
                    if (!invalid$iv5 || it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv19 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$84$lambda$83(nav);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv19);
                        it$iv9 = value$iv19;
                    }
                    $composer3.endReplaceGroup();
                    tripleArr[1] = new Triple(tasks2, "新计划", (Function0) it$iv9);
                    OmegaGlyphDef zap = OmegaIcons.INSTANCE.getZap();
                    $composer3.startReplaceGroup(-1665032782);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    if (($dirty & 7168) == 2048) {
                        invalid$iv6 = true;
                    } else {
                        invalid$iv6 = false;
                    }
                    value$iv2 = $composer3.rememberedValue();
                    if (!invalid$iv6 || value$iv2 == Composer.Companion.getEmpty()) {
                        value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$86$lambda$85(function1);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                    }
                    $composer3.endReplaceGroup();
                    tripleArr[2] = new Triple(zap, "Omega 引擎", (Function0) value$iv2);
                    OmegaActionSheet(function3, CollectionsKt.listOf(tripleArr), $composer3, 6);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean zOmegaAgentHome_DzVHIIc$lambda$34 = OmegaAgentHome_DzVHIIc$lambda$34(refreshing$delegate);
                $composer3.startReplaceGroup(1987516810);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(haptic) | $composer3.changedInstance(scope);
                it$iv2 = $composer3.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv20 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$89$lambda$88(haptic, scope, refreshing$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv20);
                    it$iv2 = value$iv20;
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                boolean loading = z;
                PullToRefreshKt.PullToRefreshBox(zOmegaAgentHome_DzVHIIc$lambda$34, (Function0) it$iv2, TestTagKt.testTag(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$OmegaAgentHome_DzVHIIc_u24lambda_u24101, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), "omega_home_refresh"), (PullToRefreshState) null, (Alignment) null, (Function3) null, ComposableLambdaKt.rememberComposableLambda(-723038478, true, new OmegaOpenBotKt$OmegaAgentHome$2$3(pinned, s, engine$delegate, nav, chats3, unread$delegate, chatsOpen$delegate, function0, loading, q, omegaName, repoH, ctx, hm, md, tasks, tasksOpen$delegate, function2, auto, pendingDelete$delegate, rowMenu$delegate), $composer3, 54), $composer3, 1572864, 56);
                $composer3.startReplaceGroup(1987795938);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                invalid$iv2 = $composer3.changed(query$delegate3) | $composer3.changedInstance(haptic);
                it$iv3 = $composer3.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv21 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$91$lambda$90(haptic, query$delegate3);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv21);
                    it$iv3 = value$iv21;
                }
                final Function0 send = (Function0) it$iv3;
                $composer3.endReplaceGroup();
                imeOpen = WindowInsets_androidKt.isImeVisible(WindowInsets.Companion, $composer3, 6);
                Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.imePadding(Modifier.Companion));
                float f2 = Dp.constructor-impl(16);
                float f3 = Dp.constructor-impl(16);
                float f4 = Dp.constructor-impl(6);
                if (!imeOpen || Dp.equals-impl0(bottomInset, Dp.constructor-impl(0))) {
                    f = Dp.constructor-impl(0);
                } else {
                    float other$iv = Dp.constructor-impl(14);
                    f = Dp.constructor-impl(bottomInset - other$iv);
                }
                float other$iv2 = Dp.constructor-impl(10);
                float arg0$iv = f;
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0(modifierNavigationBarsPadding, f2, f4, f3, Dp.constructor-impl(arg0$iv + other$iv2)), 0.0f, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((384 >> 6) & 112) | 6;
                RowScope $this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u24100 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -66795835, "C607@35651L1825,633@37489L29,634@37607L27,634@37531L262:OmegaOpenBot.kt#ekthvz");
                Modifier modifier$iv4 = TestTagKt.testTag(PaddingKt.padding-qDBjuR0$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(RowScope.weight$default($this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u24100, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(52)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(26))), s.m395getSurface20d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(18), 0.0f, Dp.constructor-impl(6), 0.0f, 10, (Object) null), "omega_home_pill");
                Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv4 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv4);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i8 = ((384 >> 6) & 112) | 6;
                RowScope $this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u24100_u24lambda_u2496 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 2002140467, "C612@35941L64,613@36022L29,618@36438L10,615@36135L14,620@36539L155,614@36068L645,627@37182L280,623@36848L614:OmegaOpenBot.kt#ekthvz");
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getSearch(), null, null, Dp.constructor-impl(20), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                String strOmegaAgentHome_DzVHIIc$lambda$42 = OmegaAgentHome_DzVHIIc$lambda$42(query$delegate3);
                TextStyle textStyle = TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), s.m389getInk0d7_KjU(), TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (Object) null);
                Brush solidColor = new SolidColor(s.m382getAccent0d7_KjU(), (DefaultConstructorMarker) null);
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getSend-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
                $composer3.startReplaceGroup(-212495095);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                invalid$iv3 = $composer3.changed(send);
                it$iv4 = $composer3.rememberedValue();
                if (!invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv22 = new Function1() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj) {
                            return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$100$lambda$96$lambda$93$lambda$92(send, (KeyboardActionScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv22);
                    it$iv4 = value$iv22;
                }
                $composer3.endReplaceGroup();
                KeyboardActions keyboardActions = new KeyboardActions((Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) it$iv4, 31, (DefaultConstructorMarker) null);
                Modifier modifierWeight$default = RowScope.weight$default($this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u24100_u24lambda_u2496, Modifier.Companion, 1.0f, false, 2, (Object) null);
                $composer3.startReplaceGroup(-212504787);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                invalid$iv4 = $composer3.changed(query$delegate3);
                it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv4 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv23 = new Function1() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj) {
                            return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$100$lambda$96$lambda$95$lambda$94(query$delegate3, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv23);
                    it$iv5 = value$iv23;
                }
                $composer3.endReplaceGroup();
                BasicTextFieldKt.BasicTextField(strOmegaAgentHome_DzVHIIc$lambda$42, (Function1) it$iv5, modifierWeight$default, false, false, textStyle, keyboardOptions, keyboardActions, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor, ComposableLambdaKt.rememberComposableLambda(374940756, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$4$1$3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((Function2<? super Composer, ? super Integer, Unit>) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Function2<? super Composer, ? super Integer, Unit> function4, Composer $composer4, int $changed2) {
                        Function0 factory$iv$iv$iv11;
                        Intrinsics.checkNotNullParameter(function4, "inner");
                        ComposerKt.sourceInformation($composer4, "C620@36550L142:OmegaOpenBot.kt#ekthvz");
                        int $dirty2 = $changed2;
                        if (($changed2 & 6) == 0) {
                            $dirty2 |= $composer4.changedInstance(function4) ? 4 : 2;
                        }
                        if (($dirty2 & 19) == 18 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(374940756, $dirty2, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:620)");
                        }
                        String str = omegaName;
                        OmegaSkin omegaSkin = s;
                        MutableState<String> mutableState = query$delegate3;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Modifier modifier$iv5 = Modifier.Companion;
                        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer4, modifier$iv5);
                        Function0 factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            factory$iv$iv$iv11 = factory$iv$iv$iv12;
                            $composer4.createNode(factory$iv$iv$iv11);
                        } else {
                            factory$iv$iv$iv11 = factory$iv$iv$iv12;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer4);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv5);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i10 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, 7046048, "C620@36683L7:OmegaOpenBot.kt#ekthvz");
                        $composer4.startReplaceGroup(-831056710);
                        ComposerKt.sourceInformation($composer4, "620@36577L104");
                        if (OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$42(mutableState).length() == 0) {
                            TextKt.Text--4IGK_g("搜索，或发消息给 " + str, (Modifier) null, omegaSkin.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), 0L, TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer4, 0, 3072, 57338);
                        }
                        $composer4.endReplaceGroup();
                        function4.invoke($composer4, Integer.valueOf($dirty2 & 14));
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
                }, $composer3, 54), $composer3, 102236160, 196608, 15896);
                AnimatedVisibilityKt.AnimatedVisibility(!StringsKt.isBlank(OmegaAgentHome_DzVHIIc$lambda$42(query$delegate3)), (Modifier) null, EnterExitTransitionKt.scaleIn-L8ZKh-E$default((FiniteAnimationSpec) null, 0.6f, 0L, 5, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), EnterExitTransitionKt.scaleOut-L8ZKh-E$default((FiniteAnimationSpec) null, 0.6f, 0L, 5, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1845352273, true, new OmegaOpenBotKt$OmegaAgentHome$2$4$1$4(s, send), $composer3, 54), $composer3, 200064, 18);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(52)), RoundedCornerShapeKt.getCircleShape()), s.m395getSurface20d7_KjU(), (Shape) null, 2, (Object) null);
                $composer3.startReplaceGroup(-1664662213);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                it$iv6 = $composer3.rememberedValue();
                if (it$iv6 == Composer.Companion.getEmpty()) {
                    Object value$iv24 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$100$lambda$98$lambda$97();
                        }
                    };
                    $composer3.updateRememberedValue(value$iv24);
                    it$iv6 = value$iv24;
                }
                $composer3.endReplaceGroup();
                Modifier modifier$iv5 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifier, false, false, (Function0) it$iv6, 3, null), "omega_home_new");
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv5 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer3.createNode(factory$iv$iv$iv9);
                } else {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv5);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope = BoxScopeInstance.INSTANCE;
                int i10 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2003857030, "C635@37717L62:OmegaOpenBot.kt#ekthvz");
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPlus(), "新对话", null, Dp.constructor-impl(22), s.m389getInk0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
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
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i11 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i12 = ((6 >> 6) & 112) | 6;
            ColumnScope $this$OmegaAgentHome_DzVHIIc_u24lambda_u24102 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1482332682, "C452@24755L1334,473@26310L265,479@26676L8206,471@26229L8653,599@35035L193,600@35299L12,601@35320L2483:OmegaOpenBot.kt#ekthvz");
            Modifier modifier$iv6 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null)), Dp.constructor-impl(62)), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv6 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv6);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
            int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i14 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u2488 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -77482992, "C453@24908L107,454@25028L27,455@25068L125,456@25206L29,459@25560L15,459@25481L94:OmegaOpenBot.kt#ekthvz");
            OmegaRoundButton(OmegaIcons.INSTANCE.getSidebar(), "会话列表", TestTagKt.testTag(Modifier.Companion, "omega_open_drawer"), function0, $composer3, (($dirty << 3) & 7168) | 438, 0);
            SpacerKt.Spacer(RowScope.weight$default($this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u2488, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
            int $this$dp$iv2 = $dirty >> 6;
            OmegaEngineUiKt.m153OmegaEngineOrbjt2gSs(OmegaAgentHome_DzVHIIc$lambda$27(engine$delegate), function1, BackgroundKt.background-bw27NRU$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.getCircleShape()), s.m395getSurface20d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(18), $composer3, ($this$dp$iv2 & 112) | 3072, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            OmegaGlyphDef more2 = OmegaIcons.INSTANCE.getMore();
            Modifier modifierTestTag2 = TestTagKt.testTag(Modifier.Companion, "omega_home_more");
            $composer3.startReplaceGroup(-1665047729);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv110 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$78$lambda$77(menu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv110);
                it$iv = value$iv110;
            }
            $composer3.endReplaceGroup();
            OmegaRoundButton(more2, "更多选项", modifierTestTag2, (Function0) it$iv, $composer3, 3510, 0);
            $composer3.startReplaceGroup(-1665046357);
            ComposerKt.sourceInformation($composer3, "461@25644L16,463@25783L27,464@25899L36,465@26027L18,460@25598L481");
            if (OmegaAgentHome_DzVHIIc$lambda$53(menu$delegate)) {
                $composer3.startReplaceGroup(-1665045040);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                it$iv7 = $composer3.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    Object value$iv111 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda17
                        public final Object invoke() {
                            return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$80$lambda$79(menu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv111);
                    it$iv7 = value$iv111;
                }
                Function0 function4 = (Function0) it$iv7;
                $composer3.endReplaceGroup();
                Triple[] tripleArr2 = new Triple[3];
                OmegaGlyphDef newChat2 = OmegaIcons.INSTANCE.getNewChat();
                $composer3.startReplaceGroup(-1665040581);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                it$iv8 = $composer3.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda18
                        public final Object invoke() {
                            return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$82$lambda$81();
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv8;
                }
                $composer3.endReplaceGroup();
                tripleArr2[0] = new Triple(newChat2, "新对话", (Function0) value$iv);
                OmegaGlyphDef tasks3 = OmegaIcons.INSTANCE.getTasks();
                $composer3.startReplaceGroup(-1665036860);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                invalid$iv5 = $composer3.changedInstance(nav);
                it$iv9 = $composer3.rememberedValue();
                if (!invalid$iv5) {
                }
                Object value$iv112 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$84$lambda$83(nav);
                    }
                };
                $composer3.updateRememberedValue(value$iv112);
                it$iv9 = value$iv112;
                $composer3.endReplaceGroup();
                tripleArr2[1] = new Triple(tasks3, "新计划", (Function0) it$iv9);
                OmegaGlyphDef zap2 = OmegaIcons.INSTANCE.getZap();
                $composer3.startReplaceGroup(-1665032782);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                if (($dirty & 7168) == 2048) {
                    invalid$iv6 = true;
                } else {
                    invalid$iv6 = false;
                }
                value$iv2 = $composer3.rememberedValue();
                if (!invalid$iv6) {
                }
                value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$86$lambda$85(function1);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                $composer3.endReplaceGroup();
                tripleArr2[2] = new Triple(zap2, "Omega 引擎", (Function0) value$iv2);
                OmegaActionSheet(function4, CollectionsKt.listOf(tripleArr2), $composer3, 6);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean zOmegaAgentHome_DzVHIIc$lambda$35 = OmegaAgentHome_DzVHIIc$lambda$34(refreshing$delegate);
            $composer3.startReplaceGroup(1987516810);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(haptic) | $composer3.changedInstance(scope);
            it$iv2 = $composer3.rememberedValue();
            if (invalid$iv) {
                Object value$iv25 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$89$lambda$88(haptic, scope, refreshing$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv25);
                it$iv2 = value$iv25;
            } else {
                Object value$iv26 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$89$lambda$88(haptic, scope, refreshing$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv26);
                it$iv2 = value$iv26;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            boolean loading2 = z;
            PullToRefreshKt.PullToRefreshBox(zOmegaAgentHome_DzVHIIc$lambda$35, (Function0) it$iv2, TestTagKt.testTag(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$OmegaAgentHome_DzVHIIc_u24lambda_u24102, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, 1, (Object) null), "omega_home_refresh"), (PullToRefreshState) null, (Alignment) null, (Function3) null, ComposableLambdaKt.rememberComposableLambda(-723038478, true, new OmegaOpenBotKt$OmegaAgentHome$2$3(pinned, s, engine$delegate, nav, chats3, unread$delegate, chatsOpen$delegate, function0, loading2, q, omegaName, repoH, ctx, hm, md, tasks, tasksOpen$delegate, function2, auto, pendingDelete$delegate, rowMenu$delegate), $composer3, 54), $composer3, 1572864, 56);
            $composer3.startReplaceGroup(1987795938);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            invalid$iv2 = $composer3.changed(query$delegate3) | $composer3.changedInstance(haptic);
            it$iv3 = $composer3.rememberedValue();
            if (invalid$iv2) {
                Object value$iv27 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$91$lambda$90(haptic, query$delegate3);
                    }
                };
                $composer3.updateRememberedValue(value$iv27);
                it$iv3 = value$iv27;
            } else {
                Object value$iv28 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda4
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$91$lambda$90(haptic, query$delegate3);
                    }
                };
                $composer3.updateRememberedValue(value$iv28);
                it$iv3 = value$iv28;
            }
            final Function0 send2 = (Function0) it$iv3;
            $composer3.endReplaceGroup();
            imeOpen = WindowInsets_androidKt.isImeVisible(WindowInsets.Companion, $composer3, 6);
            Modifier modifierNavigationBarsPadding2 = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.imePadding(Modifier.Companion));
            float f5 = Dp.constructor-impl(16);
            float f6 = Dp.constructor-impl(16);
            float f7 = Dp.constructor-impl(6);
            if (imeOpen) {
            }
            f = Dp.constructor-impl(0);
            float other$iv3 = Dp.constructor-impl(10);
            float arg0$iv2 = f;
            Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0(modifierNavigationBarsPadding2, f5, f7, f6, Dp.constructor-impl(arg0$iv2 + other$iv3)), 0.0f, 1, (Object) null);
            Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv7 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
            factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.createNode(factory$iv$iv$iv5);
            } else {
                factory$iv$iv$iv5 = factory$iv$iv$iv4;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv7);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
            int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i16 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u24101 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -66795835, "C607@35651L1825,633@37489L29,634@37607L27,634@37531L262:OmegaOpenBot.kt#ekthvz");
            Modifier modifier$iv8 = TestTagKt.testTag(PaddingKt.padding-qDBjuR0$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(RowScope.weight$default($this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u24101, Modifier.Companion, 1.0f, false, 2, (Object) null), Dp.constructor-impl(52)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(26))), s.m395getSurface20d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(18), 0.0f, Dp.constructor-impl(6), 0.0f, 10, (Object) null), "omega_home_pill");
            Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv8 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
            factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer3.createNode(factory$iv$iv$iv7);
            } else {
                factory$iv$iv$iv7 = factory$iv$iv$iv6;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv8);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
            int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i18 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u24100_u24lambda_u2497 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 2002140467, "C612@35941L64,613@36022L29,618@36438L10,615@36135L14,620@36539L155,614@36068L645,627@37182L280,623@36848L614:OmegaOpenBot.kt#ekthvz");
            OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getSearch(), null, null, Dp.constructor-impl(20), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
            String strOmegaAgentHome_DzVHIIc$lambda$43 = OmegaAgentHome_DzVHIIc$lambda$42(query$delegate3);
            TextStyle textStyle2 = TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), s.m389getInk0d7_KjU(), TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777212, (Object) null);
            Brush solidColor2 = new SolidColor(s.m382getAccent0d7_KjU(), (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, 0, ImeAction.Companion.getSend-eUduSuo(), (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 119, (DefaultConstructorMarker) null);
            $composer3.startReplaceGroup(-212495095);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            invalid$iv3 = $composer3.changed(send2);
            it$iv4 = $composer3.rememberedValue();
            if (!invalid$iv3) {
            }
            Object value$iv29 = new Function1() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj) {
                    return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$100$lambda$96$lambda$93$lambda$92(send2, (KeyboardActionScope) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv29);
            it$iv4 = value$iv29;
            $composer3.endReplaceGroup();
            KeyboardActions keyboardActions2 = new KeyboardActions((Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) it$iv4, 31, (DefaultConstructorMarker) null);
            Modifier modifierWeight$default2 = RowScope.weight$default($this$OmegaAgentHome_DzVHIIc_u24lambda_u24101_u24lambda_u24100_u24lambda_u2497, Modifier.Companion, 1.0f, false, 2, (Object) null);
            $composer3.startReplaceGroup(-212504787);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            invalid$iv4 = $composer3.changed(query$delegate3);
            it$iv5 = $composer3.rememberedValue();
            if (!invalid$iv4) {
            }
            Object value$iv210 = new Function1() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj) {
                    return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$100$lambda$96$lambda$95$lambda$94(query$delegate3, (String) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv210);
            it$iv5 = value$iv210;
            $composer3.endReplaceGroup();
            BasicTextFieldKt.BasicTextField(strOmegaAgentHome_DzVHIIc$lambda$43, (Function1) it$iv5, modifierWeight$default2, false, false, textStyle2, keyboardOptions2, keyboardActions2, true, 0, 0, (VisualTransformation) null, (Function1) null, (MutableInteractionSource) null, solidColor2, ComposableLambdaKt.rememberComposableLambda(374940756, true, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaAgentHome$2$4$1$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((Function2<? super Composer, ? super Integer, Unit>) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Function2<? super Composer, ? super Integer, Unit> function5, Composer $composer4, int $changed2) {
                    Function0 factory$iv$iv$iv11;
                    Intrinsics.checkNotNullParameter(function5, "inner");
                    ComposerKt.sourceInformation($composer4, "C620@36550L142:OmegaOpenBot.kt#ekthvz");
                    int $dirty2 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty2 |= $composer4.changedInstance(function5) ? 4 : 2;
                    }
                    if (($dirty2 & 19) == 18 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(374940756, $dirty2, -1, "com.omegabot.ui.OmegaAgentHome.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OmegaOpenBot.kt:620)");
                    }
                    String str = omegaName;
                    OmegaSkin omegaSkin = s;
                    MutableState<String> mutableState = query$delegate3;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier modifier$iv9 = Modifier.Companion;
                    Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv9 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer4, modifier$iv9);
                    Function0 factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv11 = factory$iv$iv$iv12;
                        $composer4.createNode(factory$iv$iv$iv11);
                    } else {
                        factory$iv$iv$iv11 = factory$iv$iv$iv12;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv9);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                    int i19 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                    int i110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 7046048, "C620@36683L7:OmegaOpenBot.kt#ekthvz");
                    $composer4.startReplaceGroup(-831056710);
                    ComposerKt.sourceInformation($composer4, "620@36577L104");
                    if (OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$42(mutableState).length() == 0) {
                        TextKt.Text--4IGK_g("搜索，或发消息给 " + str, (Modifier) null, omegaSkin.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), 0L, TextUnitKt.getSp(16), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer4, 0, 3072, 57338);
                    }
                    $composer4.endReplaceGroup();
                    function5.invoke($composer4, Integer.valueOf($dirty2 & 14));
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
            }, $composer3, 54), $composer3, 102236160, 196608, 15896);
            AnimatedVisibilityKt.AnimatedVisibility(!StringsKt.isBlank(OmegaAgentHome_DzVHIIc$lambda$42(query$delegate3)), (Modifier) null, EnterExitTransitionKt.scaleIn-L8ZKh-E$default((FiniteAnimationSpec) null, 0.6f, 0L, 5, (Object) null).plus(EnterExitTransitionKt.fadeIn$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), EnterExitTransitionKt.scaleOut-L8ZKh-E$default((FiniteAnimationSpec) null, 0.6f, 0L, 5, (Object) null).plus(EnterExitTransitionKt.fadeOut$default((FiniteAnimationSpec) null, 0.0f, 3, (Object) null)), (String) null, ComposableLambdaKt.rememberComposableLambda(-1845352273, true, new OmegaOpenBotKt$OmegaAgentHome$2$4$1$4(s, send2), $composer3, 54), $composer3, 200064, 18);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(52)), RoundedCornerShapeKt.getCircleShape()), s.m395getSurface20d7_KjU(), (Shape) null, 2, (Object) null);
            $composer3.startReplaceGroup(-1664662213);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv211 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$101$lambda$100$lambda$98$lambda$97();
                    }
                };
                $composer3.updateRememberedValue(value$iv211);
                it$iv6 = value$iv211;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv9 = TestTagKt.testTag(OmegaMotionKt.pressable$default(modifier2, false, false, (Function0) it$iv6, 3, null), "omega_home_new");
            Alignment contentAlignment$iv2 = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv9 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
            factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv9 = factory$iv$iv$iv8;
                $composer3.createNode(factory$iv$iv$iv9);
            } else {
                factory$iv$iv$iv9 = factory$iv$iv$iv8;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv9);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
            int i19 = ($changed$iv$iv$iv9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
            int i110 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 2003857030, "C635@37717L62:OmegaOpenBot.kt#ekthvz");
            OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getPlus(), "新对话", null, Dp.constructor-impl(22), s.m389getInk0d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt.OmegaAgentHome_DzVHIIc$lambda$102(nav, bottomInset, function0, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaEngine.Snapshot OmegaAgentHome_DzVHIIc$lambda$27(State<OmegaEngine.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaEngine.Snapshot) thisObj$iv;
    }

    private static final List<ChatSessionEntity> OmegaAgentHome_DzVHIIc$lambda$29(State<? extends List<ChatSessionEntity>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> OmegaAgentHome_DzVHIIc$lambda$31(MutableState<Set<String>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Set) $this$getValue$iv.getValue();
    }

    private static final boolean OmegaAgentHome_DzVHIIc$lambda$34(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaAgentHome_DzVHIIc$lambda$35(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final Set<String> OmegaAgentHome_DzVHIIc$lambda$37(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> OmegaAgentHome_DzVHIIc$lambda$38(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    private static final List<Plan> OmegaAgentHome_DzVHIIc$lambda$39(State<? extends List<Plan>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaAgentHome_DzVHIIc$lambda$41$lambda$40() {
        return SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaAgentHome_DzVHIIc$lambda$42(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaAgentHome_DzVHIIc$lambda$45$lambda$44() {
        return SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaAgentHome_DzVHIIc$lambda$46(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaAgentHome_DzVHIIc$lambda$47(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaAgentHome_DzVHIIc$lambda$49$lambda$48() {
        return SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaAgentHome_DzVHIIc$lambda$50(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaAgentHome_DzVHIIc$lambda$51(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean OmegaAgentHome_DzVHIIc$lambda$53(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void OmegaAgentHome_DzVHIIc$lambda$54(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final SoulMetadata OmegaAgentHome_DzVHIIc$lambda$57(State<SoulMetadata> state) {
        Object thisObj$iv = state.getValue();
        return (SoulMetadata) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$66$lambda$65() {
        OmegaHomeChat.newChat$default(OmegaHomeChat.INSTANCE, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$68$lambda$67(NavController $nav) {
        NavController.navigate$default($nav, OmegaRoutes.plan$default(OmegaRoutes.INSTANCE, null, null, 3, null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$70$lambda$69(Function1 $onTab) {
        $onTab.invoke(2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$72$lambda$71() {
        OmegaHomeChat.INSTANCE.newChat("在沙箱里用 Python 帮我");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaAgentHome_DzVHIIc$lambda$75(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$78$lambda$77(MutableState $menu$delegate) {
        OmegaAgentHome_DzVHIIc$lambda$54($menu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$80$lambda$79(MutableState $menu$delegate) {
        OmegaAgentHome_DzVHIIc$lambda$54($menu$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$82$lambda$81() {
        OmegaHomeChat.newChat$default(OmegaHomeChat.INSTANCE, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$84$lambda$83(NavController $nav) {
        NavController.navigate$default($nav, OmegaRoutes.plan$default(OmegaRoutes.INSTANCE, null, null, 3, null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$101$lambda$87$lambda$86$lambda$85(Function0 $onOpenEngine) {
        $onOpenEngine.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$101$lambda$89$lambda$88(HapticFeedback $haptic, CoroutineScope $scope, MutableState $refreshing$delegate) {
        OmegaAgentHome_DzVHIIc$lambda$35($refreshing$delegate, true);
        $haptic.performHapticFeedback-CdsT49E(HapticFeedbackType.Companion.getLongPress-5zf0vsI());
        BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new OmegaOpenBotKt$OmegaAgentHome$2$2$1$1($refreshing$delegate, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$101$lambda$91$lambda$90(HapticFeedback $haptic, MutableState $query$delegate) {
        String t = StringsKt.trim(OmegaAgentHome_DzVHIIc$lambda$42($query$delegate)).toString();
        if (t.length() > 0) {
            $haptic.performHapticFeedback-CdsT49E(HapticFeedbackType.Companion.getConfirm-5zf0vsI());
            $query$delegate.setValue("");
            OmegaHomeChat.INSTANCE.newChat(t);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$101$lambda$100$lambda$96$lambda$95$lambda$94(MutableState $query$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $query$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$101$lambda$100$lambda$96$lambda$93$lambda$92(Function0 $send, KeyboardActionScope $this$KeyboardActions) {
        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
        $send.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaAgentHome_DzVHIIc$lambda$101$lambda$100$lambda$98$lambda$97() {
        OmegaHomeChat.newChat$default(OmegaHomeChat.INSTANCE, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final void OmegaModelNotice(final Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        final Modifier modifier3;
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(function0, "onConfigure");
        Composer $composer2 = $composer.startRestartGroup(-311686286);
        ComposerKt.sourceInformation($composer2, "C(OmegaModelNotice)P(1)644@38042L7,645@38054L756:OmegaOpenBot.kt#ekthvz");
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
            modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-311686286, $dirty2, -1, "com.omegabot.ui.OmegaModelNotice (OmegaOpenBot.kt:643)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = TestTagKt.testTag(PaddingKt.padding-qDBjuR0(OmegaMotionKt.pressable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), Color.copy-wmQWz5c$default(s.m395getSurface20d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), false, false, function0, 3, null), Dp.constructor-impl(14), Dp.constructor-impl(11), Dp.constructor-impl(10), Dp.constructor-impl(11)), "omega_model_banner");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $i$f$Row = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaModelNotice_u24lambda_u24103 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -2048519556, "C650@38379L61,651@38449L29,652@38487L125,653@38621L107,654@38737L67:OmegaOpenBot.kt#ekthvz");
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), RoundedCornerShapeKt.getCircleShape()), s.m396getWarn0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer2, 6);
            TextKt.Text--4IGK_g("还没有可用的模型", RowScope.weight$default($this$OmegaModelNotice_u24lambda_u24103, Modifier.Companion, 1.0f, false, 2, (Object) null), s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), 0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (Object) null), $composer2, 6, 3072, 57336);
            TextKt.Text--4IGK_g("去配置", (Modifier) null, s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getBody(), 0L, TextUnitKt.getSp(14), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer2, 6, 0, 65530);
            OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevRight(), null, null, Dp.constructor-impl(16), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer2, 3126, 484);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda24
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt.OmegaModelNotice$lambda$104(function0, modifier3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: TaskTile-RPmYEkk, reason: not valid java name */
    public static final void m235TaskTileRPmYEkk(final OmegaGlyphDef glyph, final long tint, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(690548695);
        ComposerKt.sourceInformation($composer3, "C(TaskTile)P(!,1:c#ui.graphics.Color)660@38911L7,661@38923L221:OmegaOpenBot.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(glyph) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(tint) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(690548695, $dirty2, -1, "com.omegabot.ui.TaskTile (OmegaOpenBot.kt:659)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(48)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14))), Color.copy-wmQWz5c$default(tint, s.getDark() ? 0.18f : 0.14f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment contentAlignment$iv = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1635716736, "C662@39088L50:OmegaOpenBot.kt#ekthvz");
            int $this$dp$iv = $dirty2 & 14;
            $composer2 = $composer3;
            OmegaIconsKt.m173OmegaGlyphvibLBgY(glyph, null, null, Dp.constructor-impl(24), tint, false, 0L, null, false, $composer3, $this$dp$iv | 3120 | (($dirty2 << 9) & 57344), 484);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda25
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt.TaskTile_RPmYEkk$lambda$106(glyph, tint, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0566  */
    /* JADX WARN: Code duplicated, block: B:103:0x0605  */
    /* JADX WARN: Code duplicated, block: B:106:0x0611  */
    /* JADX WARN: Code duplicated, block: B:107:0x0617  */
    /* JADX WARN: Code duplicated, block: B:118:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:121:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:124:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:125:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:136:0x0873  */
    /* JADX WARN: Code duplicated, block: B:137:0x0876  */
    /* JADX WARN: Code duplicated, block: B:140:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:143:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:144:0x09ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x0a1b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0a2e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0a31  */
    /* JADX WARN: Code duplicated, block: B:155:0x0ae7  */
    /* JADX WARN: Code duplicated, block: B:158:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:159:0x0af9  */
    /* JADX WARN: Code duplicated, block: B:162:0x0b2a  */
    /* JADX WARN: Code duplicated, block: B:166:0x0b40 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x0bb4  */
    /* JADX WARN: Code duplicated, block: B:171:0x0bc8  */
    /* JADX WARN: Code duplicated, block: B:174:0x0bfa  */
    /* JADX WARN: Code duplicated, block: B:178:0x0c0b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0c51  */
    /* JADX WARN: Code duplicated, block: B:181:0x0c56  */
    /* JADX WARN: Code duplicated, block: B:185:0x0ca6  */
    /* JADX WARN: Code duplicated, block: B:189:0x0cc1  */
    /* JADX WARN: Code duplicated, block: B:190:0x0cc6  */
    /* JADX WARN: Code duplicated, block: B:193:0x0d5c  */
    /* JADX WARN: Code duplicated, block: B:197:0x0d6a  */
    /* JADX WARN: Code duplicated, block: B:200:0x0dad  */
    /* JADX WARN: Code duplicated, block: B:82:0x049c  */
    /* JADX WARN: Code duplicated, block: B:85:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:86:0x04ae  */
    public static final void OmegaChatTopBarOB(final OmegaChatModelInfo info, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, Composer $composer, final int $changed) {
        String str;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        boolean z;
        int compositeKeyHash$iv$iv2;
        Composer $composer2;
        Function0 factory$iv$iv$iv3;
        Function0 factory$iv$iv$iv4;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        String name;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv5;
        Function0 factory$iv$iv$iv6;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String label;
        Modifier modifier$iv;
        int compositeKeyHash$iv$iv4;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        CompositionLocalMap localMap$iv$iv2;
        Modifier modifier$iv$iv;
        int compositeKeyHash$iv$iv5;
        Function0 factory$iv$iv$iv8;
        Function0 factory$iv$iv$iv9;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        BoxScope $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118;
        Object value$iv;
        final MutableState menu$delegate;
        long jColor;
        boolean z2;
        Object it$iv;
        long jM395getSurface20d7_KjU;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onOpenEngine");
        Intrinsics.checkNotNullParameter(function2, "onNewChat");
        Intrinsics.checkNotNullParameter(function3, "onConfigure");
        Composer $composer3 = $composer.startRestartGroup(-1543307001);
        ComposerKt.sourceInformation($composer3, "C(OmegaChatTopBarOB)P(!2,4,3)671@39532L7,672@39576L16,673@39658L16,674@39691L34,675@39730L2848:OmegaOpenBot.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(info) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1543307001, $dirty2, -1, "com.omegabot.ui.OmegaChatTopBarOB (OmegaOpenBot.kt:670)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            State engine$delegate = SnapshotStateKt.collectAsState(OmegaEngine.INSTANCE.getState(), (CoroutineContext) null, $composer3, 0, 1);
            State soul$delegate = SnapshotStateKt.collectAsState(SoulStore.INSTANCE.getCachedMetadata(), (CoroutineContext) null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-905729395);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState menu$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            Modifier modifier$iv2 = WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv10);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 682664285, "C676@39792L2601:OmegaOpenBot.kt#ekthvz");
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(62)), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
            Function0 factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv11);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                str = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
            } else {
                str = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i4 = ((6 >> 6) & 112) | 6;
                BoxScope $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 864708208, "C677@39877L127,678@40017L1286,697@41316L1067:OmegaOpenBot.kt#ekthvz");
                String str2 = str;
                OmegaRoundButton(OmegaIcons.INSTANCE.getChevLeft(), "返回", TestTagKt.testTag($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122.align(Modifier.Companion, Alignment.Companion.getCenterStart()), "omega_chat_back"), function0, $composer3, (($dirty2 << 6) & 7168) | 54, 0);
                Modifier modifier$iv4 = TestTagKt.testTag(PaddingKt.padding-qDBjuR0$default(OmegaMotionKt.pressable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.widthIn-VpY3zN4$default($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122.align(Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, Dp.constructor-impl(230), 1, (Object) null), Dp.constructor-impl(48)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24))), s.m395getSurface20d7_KjU(), (Shape) null, 2, (Object) null), false, false, info.getOpenPicker(), 3, null), Dp.constructor-impl(8), 0.0f, Dp.constructor-impl(16), 0.0f, 10, (Object) null), "omega_chat_capsule");
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope = RowScopeInstance.INSTANCE;
                int i6 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 864591120, "C683@40382L58,684@40457L29,685@40503L786:OmegaOpenBot.kt#ekthvz");
                float f = Dp.constructor-impl(32);
                if (info.getNoModel() && OmegaChatTopBarOB$lambda$107(engine$delegate).getModelOk()) {
                    z = true;
                } else {
                    z = false;
                }
                OmegaComponentsKt.m95OmegaFaceKz89ssw(f, null, z, $composer3, 6, 2);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv5 = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                $composer2 = $composer3;
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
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
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv4);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -742189095, "C686@40532L160,687@40713L558:OmegaOpenBot.kt#ekthvz");
                name = OmegaChatTopBarOB$lambda$108(soul$delegate).getName();
                if (StringsKt.isBlank(name)) {
                    name = "Omega";
                }
                TextKt.Text--4IGK_g(name, (Modifier) null, s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, TextUnitKt.getSp(16), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(19), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646137, (Object) null), $composer3, 0, 3072, 57338);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv6 = Modifier.Companion;
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv5 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer3.createNode(factory$iv$iv$iv6);
                } else {
                    factory$iv$iv$iv6 = factory$iv$iv$iv5;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv5);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i10 = ((384 >> 6) & 112) | 6;
                RowScope $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24115_u24lambda_u24114_u24lambda_u24113 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -570269229, "C688@40791L312,692@41128L28,693@41181L68:OmegaOpenBot.kt#ekthvz");
                if (info.getNoModel()) {
                    label = "未配置模型";
                } else {
                    label = info.getLabel();
                }
                TextKt.Text--4IGK_g(label, $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24115_u24lambda_u24114_u24lambda_u24113.weight(Modifier.Companion, 1.0f, false), s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, TextUnitKt.getSp(12.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(15), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (Object) null), $composer3, 0, 3120, 55288);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
                OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevDown(), "选择模型", null, Dp.constructor-impl(13), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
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
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                modifier$iv = $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122.align(Modifier.Companion, Alignment.Companion.getCenterEnd());
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, str2);
                Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv6 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(factory$iv$iv$iv7);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    modifier$iv$iv = modifier$iv;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    modifier$iv$iv = modifier$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                    int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope = BoxScopeInstance.INSTANCE;
                    int i12 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 865578873, "C698@41375L320,702@41761L16,702@41837L532,702@41712L657:OmegaOpenBot.kt#ekthvz");
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, str2);
                    Modifier modifier$iv7 = Modifier.Companion;
                    Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv7 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                    factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer3.createNode(factory$iv$iv$iv9);
                    } else {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv7);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                    int i13 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i14 = ((0 >> 6) & 112) | 6;
                    $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -741341400, "C699@41443L15,699@41401L57:OmegaOpenBot.kt#ekthvz");
                    OmegaGlyphDef more = OmegaIcons.INSTANCE.getMore();
                    $composer3.startReplaceGroup(1915749494);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    value$iv = $composer3.rememberedValue();
                    if (value$iv == Composer.Companion.getEmpty()) {
                        menu$delegate = menu$delegate2;
                        value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda29
                            public final Object invoke() {
                                return OmegaOpenBotKt.OmegaChatTopBarOB$lambda$123$lambda$122$lambda$121$lambda$118$lambda$117$lambda$116(menu$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        menu$delegate = menu$delegate2;
                    }
                    $composer3.endReplaceGroup();
                    OmegaRoundButton(more, "更多选项", null, (Function0) value$iv, $composer3, 3126, 4);
                    $composer3.startReplaceGroup(1915750829);
                    ComposerKt.sourceInformation($composer3, "700@41520L157");
                    if (!OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning() || OmegaChatTopBarOB$lambda$107(engine$delegate).getUnread() > 0) {
                        Modifier modifierClip = ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(-2), Dp.constructor-impl(2)), Dp.constructor-impl(10)), RoundedCornerShapeKt.getCircleShape());
                        if (OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning()) {
                            jColor = s.m392getOk0d7_KjU();
                        } else {
                            jColor = ColorKt.Color(4280187890L);
                        }
                        z2 = false;
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(modifierClip, jColor, (Shape) null, 2, (Object) null), $composer3, 0);
                    } else {
                        z2 = false;
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    boolean zOmegaChatTopBarOB$lambda$110 = OmegaChatTopBarOB$lambda$110(menu$delegate);
                    $composer3.startReplaceGroup(-1080445384);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda30
                            public final Object invoke() {
                                return OmegaOpenBotKt.OmegaChatTopBarOB$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119(menu$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                        it$iv = value$iv3;
                    }
                    Function0 function4 = (Function0) it$iv;
                    $composer3.endReplaceGroup();
                    if (s.getDark()) {
                        jM395getSurface20d7_KjU = s.m395getSurface20d7_KjU();
                    } else {
                        jM395getSurface20d7_KjU = Color.Companion.getWhite-0d7_KjU();
                    }
                    AndroidMenu_androidKt.DropdownMenu-IlH_yew(zOmegaChatTopBarOB$lambda$110, function4, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, jM395getSurface20d7_KjU, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1458369216, true, new OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3(function2, info, function1, function3, s, menu$delegate, engine$delegate), $composer3, 54), $composer3, 48, 48, 1916);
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
                    $composer3.startReplaceGroup(1684670324);
                    ComposerKt.sourceInformation($composer3, "711@42453L109");
                    if (info.getNoModel() || !OmegaChatTopBarOB$lambda$107(engine$delegate).getModelOk()) {
                        OmegaModelNotice(function3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(4)), $composer3, (($dirty2 >> 12) & 14) | 48, 0);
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
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv6);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                int i15 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                int i16 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 865578873, "C698@41375L320,702@41761L16,702@41837L532,702@41712L657:OmegaOpenBot.kt#ekthvz");
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, str2);
                Modifier modifier$iv8 = Modifier.Companion;
                Alignment contentAlignment$iv4 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int $changed$iv$iv8 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer3.createNode(factory$iv$iv$iv9);
                } else {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv8);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i18 = ((0 >> 6) & 112) | 6;
                $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -741341400, "C699@41443L15,699@41401L57:OmegaOpenBot.kt#ekthvz");
                OmegaGlyphDef more2 = OmegaIcons.INSTANCE.getMore();
                $composer3.startReplaceGroup(1915749494);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                value$iv = $composer3.rememberedValue();
                if (value$iv == Composer.Companion.getEmpty()) {
                    menu$delegate = menu$delegate2;
                    value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda29
                        public final Object invoke() {
                            return OmegaOpenBotKt.OmegaChatTopBarOB$lambda$123$lambda$122$lambda$121$lambda$118$lambda$117$lambda$116(menu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    menu$delegate = menu$delegate2;
                }
                $composer3.endReplaceGroup();
                OmegaRoundButton(more2, "更多选项", null, (Function0) value$iv, $composer3, 3126, 4);
                $composer3.startReplaceGroup(1915750829);
                ComposerKt.sourceInformation($composer3, "700@41520L157");
                if (OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning()) {
                    Modifier modifierClip2 = ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(-2), Dp.constructor-impl(2)), Dp.constructor-impl(10)), RoundedCornerShapeKt.getCircleShape());
                    if (OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning()) {
                        jColor = s.m392getOk0d7_KjU();
                    } else {
                        jColor = ColorKt.Color(4280187890L);
                    }
                    z2 = false;
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(modifierClip2, jColor, (Shape) null, 2, (Object) null), $composer3, 0);
                } else {
                    Modifier modifierClip3 = ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(-2), Dp.constructor-impl(2)), Dp.constructor-impl(10)), RoundedCornerShapeKt.getCircleShape());
                    if (OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning()) {
                        jColor = s.m392getOk0d7_KjU();
                    } else {
                        jColor = ColorKt.Color(4280187890L);
                    }
                    z2 = false;
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(modifierClip3, jColor, (Shape) null, 2, (Object) null), $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean zOmegaChatTopBarOB$lambda$111 = OmegaChatTopBarOB$lambda$110(menu$delegate);
                $composer3.startReplaceGroup(-1080445384);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda30
                        public final Object invoke() {
                            return OmegaOpenBotKt.OmegaChatTopBarOB$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119(menu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                    it$iv = value$iv4;
                }
                Function0 function5 = (Function0) it$iv;
                $composer3.endReplaceGroup();
                if (s.getDark()) {
                    jM395getSurface20d7_KjU = s.m395getSurface20d7_KjU();
                } else {
                    jM395getSurface20d7_KjU = Color.Companion.getWhite-0d7_KjU();
                }
                AndroidMenu_androidKt.DropdownMenu-IlH_yew(zOmegaChatTopBarOB$lambda$111, function5, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, jM395getSurface20d7_KjU, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1458369216, true, new OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3(function2, info, function1, function3, s, menu$delegate, engine$delegate), $composer3, 54), $composer3, 48, 48, 1916);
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
                $composer3.startReplaceGroup(1684670324);
                ComposerKt.sourceInformation($composer3, "711@42453L109");
                if (info.getNoModel()) {
                    OmegaModelNotice(function3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(4)), $composer3, (($dirty2 >> 12) & 14) | 48, 0);
                } else {
                    OmegaModelNotice(function3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(4)), $composer3, (($dirty2 >> 12) & 14) | 48, 0);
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
            $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
            $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i19 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i20 = ((6 >> 6) & 112) | 6;
            BoxScope $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24123 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 864708208, "C677@39877L127,678@40017L1286,697@41316L1067:OmegaOpenBot.kt#ekthvz");
            String str3 = str;
            OmegaRoundButton(OmegaIcons.INSTANCE.getChevLeft(), "返回", TestTagKt.testTag($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24123.align(Modifier.Companion, Alignment.Companion.getCenterStart()), "omega_chat_back"), function0, $composer3, (($dirty2 << 6) & 7168) | 54, 0);
            Modifier modifier$iv9 = TestTagKt.testTag(PaddingKt.padding-qDBjuR0$default(OmegaMotionKt.pressable$default(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.widthIn-VpY3zN4$default($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24123.align(Modifier.Companion, Alignment.Companion.getCenter()), 0.0f, Dp.constructor-impl(230), 1, (Object) null), Dp.constructor-impl(48)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24))), s.m395getSurface20d7_KjU(), (Shape) null, 2, (Object) null), false, false, info.getOpenPicker(), 3, null), Dp.constructor-impl(8), 0.0f, Dp.constructor-impl(16), 0.0f, 10, (Object) null), "omega_chat_capsule");
            Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv9 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv9);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
            int i21 = ($changed$iv$iv$iv9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            int i22 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 864591120, "C683@40382L58,684@40457L29,685@40503L786:OmegaOpenBot.kt#ekthvz");
            float f2 = Dp.constructor-impl(32);
            if (info.getNoModel()) {
                z = false;
            } else {
                z = false;
            }
            OmegaComponentsKt.m95OmegaFaceKz89ssw(f2, null, z, $composer3, 6, 2);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10)), $composer3, 6);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv10 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv10 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv10 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
            $composer2 = $composer3;
            Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
            factory$iv$iv$iv3 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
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
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv10);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
            int i23 = ($changed$iv$iv$iv10 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            int i24 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -742189095, "C686@40532L160,687@40713L558:OmegaOpenBot.kt#ekthvz");
            name = OmegaChatTopBarOB$lambda$108(soul$delegate).getName();
            if (StringsKt.isBlank(name)) {
                name = "Omega";
            }
            TextKt.Text--4IGK_g(name, (Modifier) null, s.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getRow(), 0L, TextUnitKt.getSp(16), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(19), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646137, (Object) null), $composer3, 0, 3072, 57338);
            Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv11 = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv11 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
            factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer3.createNode(factory$iv$iv$iv6);
            } else {
                factory$iv$iv$iv6 = factory$iv$iv$iv5;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv11);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
            int i25 = ($changed$iv$iv$iv11 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i110 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24115_u24lambda_u24114_u24lambda_u24114 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -570269229, "C688@40791L312,692@41128L28,693@41181L68:OmegaOpenBot.kt#ekthvz");
            if (info.getNoModel()) {
                label = "未配置模型";
            } else {
                label = info.getLabel();
            }
            TextKt.Text--4IGK_g(label, $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24115_u24lambda_u24114_u24lambda_u24114.weight(Modifier.Companion, 1.0f, false), s.m390getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(OmegaType.INSTANCE.getCaption(), 0L, TextUnitKt.getSp(12.5d), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(15), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646141, (Object) null), $composer3, 0, 3120, 55288);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(2)), $composer3, 6);
            OmegaIconsKt.m173OmegaGlyphvibLBgY(OmegaIcons.INSTANCE.getChevDown(), "选择模型", null, Dp.constructor-impl(13), s.m390getInk20d7_KjU(), false, 0L, null, false, $composer3, 3126, 484);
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
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            modifier$iv = $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24123.align(Modifier.Companion, Alignment.Companion.getCenterEnd());
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, str3);
            Alignment contentAlignment$iv5 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
            int $changed$iv$iv12 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(factory$iv$iv$iv7);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                modifier$iv$iv = modifier$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                int i111 = ($changed$iv$iv$iv12 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                int i112 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 865578873, "C698@41375L320,702@41761L16,702@41837L532,702@41712L657:OmegaOpenBot.kt#ekthvz");
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, str3);
                Modifier modifier$iv12 = Modifier.Companion;
                Alignment contentAlignment$iv6 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                int $changed$iv$iv13 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
                factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer3.createNode(factory$iv$iv$iv9);
                } else {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv13);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                int i113 = ($changed$iv$iv$iv13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i114 = ((0 >> 6) & 112) | 6;
                $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -741341400, "C699@41443L15,699@41401L57:OmegaOpenBot.kt#ekthvz");
                OmegaGlyphDef more3 = OmegaIcons.INSTANCE.getMore();
                $composer3.startReplaceGroup(1915749494);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                value$iv = $composer3.rememberedValue();
                if (value$iv == Composer.Companion.getEmpty()) {
                    menu$delegate = menu$delegate2;
                    value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda29
                        public final Object invoke() {
                            return OmegaOpenBotKt.OmegaChatTopBarOB$lambda$123$lambda$122$lambda$121$lambda$118$lambda$117$lambda$116(menu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    menu$delegate = menu$delegate2;
                }
                $composer3.endReplaceGroup();
                OmegaRoundButton(more3, "更多选项", null, (Function0) value$iv, $composer3, 3126, 4);
                $composer3.startReplaceGroup(1915750829);
                ComposerKt.sourceInformation($composer3, "700@41520L157");
                if (OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning()) {
                    Modifier modifierClip4 = ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(-2), Dp.constructor-impl(2)), Dp.constructor-impl(10)), RoundedCornerShapeKt.getCircleShape());
                    if (OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning()) {
                        jColor = s.m392getOk0d7_KjU();
                    } else {
                        jColor = ColorKt.Color(4280187890L);
                    }
                    z2 = false;
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(modifierClip4, jColor, (Shape) null, 2, (Object) null), $composer3, 0);
                } else {
                    Modifier modifierClip5 = ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(-2), Dp.constructor-impl(2)), Dp.constructor-impl(10)), RoundedCornerShapeKt.getCircleShape());
                    if (OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning()) {
                        jColor = s.m392getOk0d7_KjU();
                    } else {
                        jColor = ColorKt.Color(4280187890L);
                    }
                    z2 = false;
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(modifierClip5, jColor, (Shape) null, 2, (Object) null), $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                boolean zOmegaChatTopBarOB$lambda$112 = OmegaChatTopBarOB$lambda$110(menu$delegate);
                $composer3.startReplaceGroup(-1080445384);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda30
                        public final Object invoke() {
                            return OmegaOpenBotKt.OmegaChatTopBarOB$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119(menu$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    it$iv = value$iv5;
                }
                Function0 function6 = (Function0) it$iv;
                $composer3.endReplaceGroup();
                if (s.getDark()) {
                    jM395getSurface20d7_KjU = s.m395getSurface20d7_KjU();
                } else {
                    jM395getSurface20d7_KjU = Color.Companion.getWhite-0d7_KjU();
                }
                AndroidMenu_androidKt.DropdownMenu-IlH_yew(zOmegaChatTopBarOB$lambda$112, function6, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, jM395getSurface20d7_KjU, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1458369216, true, new OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3(function2, info, function1, function3, s, menu$delegate, engine$delegate), $composer3, 54), $composer3, 48, 48, 1916);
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
                $composer3.startReplaceGroup(1684670324);
                ComposerKt.sourceInformation($composer3, "711@42453L109");
                if (info.getNoModel()) {
                    OmegaModelNotice(function3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(4)), $composer3, (($dirty2 >> 12) & 14) | 48, 0);
                } else {
                    OmegaModelNotice(function3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(4)), $composer3, (($dirty2 >> 12) & 14) | 48, 0);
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
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                modifier$iv$iv = modifier$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv12);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
            int i115 = ($changed$iv$iv$iv12 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
            int i116 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 865578873, "C698@41375L320,702@41761L16,702@41837L532,702@41712L657:OmegaOpenBot.kt#ekthvz");
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, str3);
            Modifier modifier$iv13 = Modifier.Companion;
            Alignment contentAlignment$iv7 = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
            int $changed$iv$iv14 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv14 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
            factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                factory$iv$iv$iv9 = factory$iv$iv$iv8;
                $composer3.createNode(factory$iv$iv$iv9);
            } else {
                factory$iv$iv$iv9 = factory$iv$iv$iv8;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv14);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
            int i117 = ($changed$iv$iv$iv14 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i118 = ((0 >> 6) & 112) | 6;
            $this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -741341400, "C699@41443L15,699@41401L57:OmegaOpenBot.kt#ekthvz");
            OmegaGlyphDef more4 = OmegaIcons.INSTANCE.getMore();
            $composer3.startReplaceGroup(1915749494);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            value$iv = $composer3.rememberedValue();
            if (value$iv == Composer.Companion.getEmpty()) {
                menu$delegate = menu$delegate2;
                value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda29
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaChatTopBarOB$lambda$123$lambda$122$lambda$121$lambda$118$lambda$117$lambda$116(menu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                menu$delegate = menu$delegate2;
            }
            $composer3.endReplaceGroup();
            OmegaRoundButton(more4, "更多选项", null, (Function0) value$iv, $composer3, 3126, 4);
            $composer3.startReplaceGroup(1915750829);
            ComposerKt.sourceInformation($composer3, "700@41520L157");
            if (OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning()) {
                Modifier modifierClip6 = ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(-2), Dp.constructor-impl(2)), Dp.constructor-impl(10)), RoundedCornerShapeKt.getCircleShape());
                if (OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning()) {
                    jColor = s.m392getOk0d7_KjU();
                } else {
                    jColor = ColorKt.Color(4280187890L);
                }
                z2 = false;
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(modifierClip6, jColor, (Shape) null, 2, (Object) null), $composer3, 0);
            } else {
                Modifier modifierClip7 = ClipKt.clip(SizeKt.size-3ABfNKs(OffsetKt.offset-VpY3zN4($this$OmegaChatTopBarOB_u24lambda_u24123_u24lambda_u24122_u24lambda_u24121_u24lambda_u24118.align(Modifier.Companion, Alignment.Companion.getTopEnd()), Dp.constructor-impl(-2), Dp.constructor-impl(2)), Dp.constructor-impl(10)), RoundedCornerShapeKt.getCircleShape());
                if (OmegaChatTopBarOB$lambda$107(engine$delegate).getRunning()) {
                    jColor = s.m392getOk0d7_KjU();
                } else {
                    jColor = ColorKt.Color(4280187890L);
                }
                z2 = false;
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(modifierClip7, jColor, (Shape) null, 2, (Object) null), $composer3, 0);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean zOmegaChatTopBarOB$lambda$113 = OmegaChatTopBarOB$lambda$110(menu$delegate);
            $composer3.startReplaceGroup(-1080445384);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaOpenBot.kt#9igjgp");
            it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda30
                    public final Object invoke() {
                        return OmegaOpenBotKt.OmegaChatTopBarOB$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119(menu$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv = value$iv6;
            }
            Function0 function7 = (Function0) it$iv;
            $composer3.endReplaceGroup();
            if (s.getDark()) {
                jM395getSurface20d7_KjU = s.m395getSurface20d7_KjU();
            } else {
                jM395getSurface20d7_KjU = Color.Companion.getWhite-0d7_KjU();
            }
            AndroidMenu_androidKt.DropdownMenu-IlH_yew(zOmegaChatTopBarOB$lambda$113, function7, (Modifier) null, 0L, (ScrollState) null, (PopupProperties) null, (Shape) null, jM395getSurface20d7_KjU, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1458369216, true, new OmegaOpenBotKt$OmegaChatTopBarOB$1$1$2$3(function2, info, function1, function3, s, menu$delegate, engine$delegate), $composer3, 54), $composer3, 48, 48, 1916);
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
            $composer3.startReplaceGroup(1684670324);
            ComposerKt.sourceInformation($composer3, "711@42453L109");
            if (info.getNoModel()) {
                OmegaModelNotice(function3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(4)), $composer3, (($dirty2 >> 12) & 14) | 48, 0);
            } else {
                OmegaModelNotice(function3, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(4)), $composer3, (($dirty2 >> 12) & 14) | 48, 0);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda31
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt.OmegaChatTopBarOB$lambda$124(info, function0, function1, function2, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaEngine.Snapshot OmegaChatTopBarOB$lambda$107(State<OmegaEngine.Snapshot> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaEngine.Snapshot) thisObj$iv;
    }

    private static final SoulMetadata OmegaChatTopBarOB$lambda$108(State<SoulMetadata> state) {
        Object thisObj$iv = state.getValue();
        return (SoulMetadata) thisObj$iv;
    }

    private static final boolean OmegaChatTopBarOB$lambda$110(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaChatTopBarOB$lambda$111(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatTopBarOB$lambda$123$lambda$122$lambda$121$lambda$118$lambda$117$lambda$116(MutableState $menu$delegate) {
        OmegaChatTopBarOB$lambda$111($menu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaChatTopBarOB$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119(MutableState $menu$delegate) {
        OmegaChatTopBarOB$lambda$111($menu$delegate, false);
        return Unit.INSTANCE;
    }

    public static final void OmegaReplyBubble(final Integer seg, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(-714996778);
        ComposerKt.sourceInformation($composer2, "C(OmegaReplyBubble)P(1)728@43251L7,736@43568L1007,733@43432L1283:OmegaOpenBot.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(seg) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-714996778, $dirty, -1, "com.omegabot.ui.OmegaReplyBubble (OmegaOpenBot.kt:726)");
            }
            $composer2.startReplaceGroup(267021722);
            ComposerKt.sourceInformation($composer2, "727@43204L9");
            if (seg == null) {
                function2.invoke($composer2, Integer.valueOf(($dirty >> 3) & 14));
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda20
                        public final Object invoke(Object obj, Object obj2) {
                            return OmegaOpenBotKt.OmegaReplyBubble$lambda$125(seg, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.endReplaceGroup();
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            final boolean first = (seg.intValue() & 1) != 0;
            final boolean last = (2 & seg.intValue()) != 0;
            boolean single = (4 & seg.intValue()) != 0;
            final long fill = s.getDark() ? s.m395getSurface20d7_KjU() : Color.copy-wmQWz5c$default(Color.Companion.getBlack-0d7_KjU(), 0.055f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            Modifier modifierThen = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(40), 0.0f, 11, (Object) null).then(single ? (Modifier) Modifier.Companion : SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null));
            $composer2.startReplaceGroup(267034947);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaOpenBot.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(first) | $composer2.changed(last) | $composer2.changed(fill);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda21
                    public final Object invoke(Object obj) {
                        return OmegaOpenBotKt.OmegaReplyBubble$lambda$128$lambda$127(first, last, fill, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0(DrawModifierKt.drawBehind(modifierThen, (Function1) it$iv), Dp.constructor-impl(16), first ? Dp.constructor-impl(12) : Dp.constructor-impl(0), Dp.constructor-impl(16), last ? Dp.constructor-impl(12) : Dp.constructor-impl(0));
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -394666969, "C755@44704L9:OmegaOpenBot.kt#ekthvz");
            function2.invoke($composer2, Integer.valueOf(($dirty >> 3) & 14));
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda23
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt.OmegaReplyBubble$lambda$130(seg, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaReplyBubble$lambda$128$lambda$127(boolean $first, boolean $last, long $fill, DrawScope $this$drawBehind) {
        float bottom;
        Intrinsics.checkNotNullParameter($this$drawBehind, "$this$drawBehind");
        float r = $this$drawBehind.toPx-0680j_4(Dp.constructor-impl(20));
        float ext = $this$drawBehind.toPx-0680j_4(Dp.constructor-impl(3));
        float top = $first ? 0.0f : -ext;
        long arg0$iv = $this$drawBehind.getSize-NH-jbRc();
        if ($last) {
            int bits$iv$iv$iv = (int) (arg0$iv & 4294967295L);
            bottom = Float.intBitsToFloat(bits$iv$iv$iv);
        } else {
            int bits$iv$iv$iv2 = (int) (arg0$iv & 4294967295L);
            bottom = Float.intBitsToFloat(bits$iv$iv$iv2) + ext;
        }
        Path $this$OmegaReplyBubble_u24lambda_u24128_u24lambda_u24127_u24lambda_u24126 = AndroidPath_androidKt.Path();
        int bits$iv$iv$iv3 = (int) ($this$drawBehind.getSize-NH-jbRc() >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv3);
        float x$iv = $first ? r : 0.0f;
        float y$iv = x$iv;
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long v2$iv$iv2 = CornerRadius.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        float x$iv2 = $first ? r : 0.0f;
        float y$iv2 = x$iv2;
        long v1$iv$iv2 = Float.floatToRawIntBits(x$iv2);
        long v2$iv$iv3 = Float.floatToRawIntBits(y$iv2);
        long v2$iv$iv4 = CornerRadius.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv3 & 4294967295L));
        float x$iv3 = $last ? r : 0.0f;
        float y$iv3 = x$iv3;
        long v1$iv$iv3 = Float.floatToRawIntBits(x$iv3);
        long v2$iv$iv5 = Float.floatToRawIntBits(y$iv3);
        long j = CornerRadius.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv5 & 4294967295L));
        float x$iv4 = $last ? $this$drawBehind.toPx-0680j_4(Dp.constructor-impl(6)) : 0.0f;
        long v1$iv$iv4 = Float.floatToRawIntBits(x$iv4);
        long v2$iv$iv6 = Float.floatToRawIntBits(x$iv4);
        Path.addRoundRect$default($this$OmegaReplyBubble_u24lambda_u24128_u24lambda_u24127_u24lambda_u24126, new RoundRect(0.0f, top, fIntBitsToFloat, bottom, v2$iv$iv2, v2$iv$iv4, j, CornerRadius.constructor-impl((v1$iv$iv4 << 32) | (v2$iv$iv6 & 4294967295L)), (DefaultConstructorMarker) null), (Path.Direction) null, 2, (Object) null);
        DrawScope.drawPath-LG529CI$default($this$drawBehind, $this$OmegaReplyBubble_u24lambda_u24128_u24lambda_u24127_u24lambda_u24126, $fill, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 60, (Object) null);
        return Unit.INSTANCE;
    }

    public static final void OmegaActionSheet(final Function0<Unit> function0, final List<? extends Triple<OmegaGlyphDef, String, ? extends Function0<Unit>>> list, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(list, "items");
        Composer $composer2 = $composer.startRestartGroup(-1944698991);
        ComposerKt.sourceInformation($composer2, "C(OmegaActionSheet)P(1)762@44964L7,766@45154L1105,763@45003L1256:OmegaOpenBot.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1944698991, $dirty2, -1, "com.omegabot.ui.OmegaActionSheet (OmegaOpenBot.kt:761)");
            }
            CompositionLocal this_$iv = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(1397742760, true, new AnonymousClass1(function0, s, list), $composer2, 54), $composer2, ($dirty2 & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaOpenBotKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaOpenBotKt.OmegaActionSheet$lambda$131(function0, list, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaOpenBotKt$OmegaActionSheet$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaOpenBot.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ List<Triple<OmegaGlyphDef, String, Function0<Unit>>> $items;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ OmegaSkin $s;

        AnonymousClass1(Function0<Unit> function0, OmegaSkin omegaSkin, List<? extends Triple<OmegaGlyphDef, String, ? extends Function0<Unit>>> list) {
            this.$onDismiss = function0;
            this.$s = omegaSkin;
            this.$items = list;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            Function0<Unit> function0;
            ComposerKt.sourceInformation($composer, "C767@45164L1089:OmegaOpenBot.kt#ekthvz");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1397742760, $changed, -1, "com.omegabot.ui.OmegaActionSheet.<anonymous> (OmegaOpenBot.kt:767)");
            }
            Modifier modifier$iv = TestTagKt.testTag(OmegaMotionKt.pressable$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, this.$onDismiss, 1, null), "omega_action_sheet");
            Alignment contentAlignment$iv = Alignment.Companion.getBottomCenter();
            OmegaSkin omegaSkin = this.$s;
            Iterable iterable = this.$items;
            final Function0<Unit> function1 = this.$onDismiss;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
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
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -205804148, "C774@45637L2,771@45361L882:OmegaOpenBot.kt#ekthvz");
            Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.padding-qDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(12), 0.0f, 2, (Object) null)), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(12), 7, (Object) null), 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24))), omegaSkin.getDark() ? omegaSkin.m395getSurface20d7_KjU() : Color.Companion.getWhite-0d7_KjU(), (Shape) null, 2, (Object) null);
            $composer.startReplaceGroup(-1530651545);
            String str3 = "CC(remember):OmegaOpenBot.kt#9igjgp";
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaOpenBot.kt#9igjgp");
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaActionSheet$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4$default(OmegaMotionKt.pressable$default(modifier, false, false, (Function0) it$iv, 1, null), 0.0f, Dp.constructor-impl(8), 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, $i$f$Column);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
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
            ComposerKt.sourceInformationMarkerStart($composer, 322972236, "C:OmegaOpenBot.kt#ekthvz");
            $composer.startReplaceGroup(-128128687);
            ComposerKt.sourceInformation($composer, "*778@45820L22,777@45757L454");
            Iterable $this$forEach$iv = iterable;
            int $i$f$forEach = 0;
            Iterator it = $this$forEach$iv.iterator();
            while (it.hasNext()) {
                Object element$iv = it.next();
                Triple triple = (Triple) element$iv;
                OmegaGlyphDef glyph = (OmegaGlyphDef) triple.component1();
                String label = (String) triple.component2();
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final Function0 act = (Function0) triple.component3();
                int $i$f$forEach2 = $i$f$forEach;
                Iterator it2 = it;
                int $changed$iv$iv$iv3 = $changed$iv$iv$iv2;
                Modifier materialized$iv$iv3 = materialized$iv$iv2;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                $composer.startReplaceGroup(1172500953);
                ComposerKt.sourceInformation($composer, str3);
                boolean invalid$iv = $composer.changed(function1) | $composer.changed(act);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaOpenBotKt$OmegaActionSheet$1$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return OmegaOpenBotKt.AnonymousClass1.invoke$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2(function1, act);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                String str4 = str3;
                Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(OmegaMotionKt.pressable$default(modifierFillMaxWidth$default, false, false, (Function0) it$iv2, 3, null), Dp.constructor-impl(20), Dp.constructor-impl(15));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv3 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, str);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                String str5 = str;
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, str2);
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv6;
                    $composer.useNode();
                }
                String str6 = str2;
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    function0 = function1;
                } else {
                    function0 = function1;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScope rowScope = RowScopeInstance.INSTANCE;
                    int i6 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 2041837294, "C781@46010L51,782@46086L29,783@46140L49:OmegaOpenBot.kt#ekthvz");
                    OmegaIconsKt.m173OmegaGlyphvibLBgY(glyph, null, null, Dp.constructor-impl(22), omegaSkin.m389getInk0d7_KjU(), false, 0L, null, false, $composer, 3120, 484);
                    SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
                    TextKt.Text--4IGK_g(label, (Modifier) null, omegaSkin.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getRow(), $composer, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $changed$iv$iv$iv2 = $changed$iv$iv$iv3;
                    materialized$iv$iv2 = materialized$iv$iv3;
                    str3 = str4;
                    it = it2;
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    str = str5;
                    str2 = str6;
                    function1 = function0;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScope rowScope2 = RowScopeInstance.INSTANCE;
                int i8 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 2041837294, "C781@46010L51,782@46086L29,783@46140L49:OmegaOpenBot.kt#ekthvz");
                OmegaIconsKt.m173OmegaGlyphvibLBgY(glyph, null, null, Dp.constructor-impl(22), omegaSkin.m389getInk0d7_KjU(), false, 0L, null, false, $composer, 3120, 484);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), $composer, 6);
                TextKt.Text--4IGK_g(label, (Modifier) null, omegaSkin.m389getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, OmegaType.INSTANCE.getRow(), $composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $changed$iv$iv$iv2 = $changed$iv$iv$iv3;
                materialized$iv$iv2 = materialized$iv$iv3;
                str3 = str4;
                it = it2;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                str = str5;
                str2 = str6;
                function1 = function0;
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
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$3$lambda$2(Function0 $onDismiss, Function0 $act) {
            $onDismiss.invoke();
            $act.invoke();
            return Unit.INSTANCE;
        }
    }
}
