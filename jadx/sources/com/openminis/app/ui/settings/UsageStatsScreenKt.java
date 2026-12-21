package com.openminis.app.ui.settings;

import android.text.format.DateFormat;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.ExpandMoreKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SegmentedButtonColors;
import androidx.compose.material3.SegmentedButtonDefaults;
import androidx.compose.material3.SegmentedButtonKt;
import androidx.compose.material3.SingleChoiceSegmentedButtonRowScope;
import androidx.compose.material3.SwitchColors;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.openminis.app.R;
import com.openminis.app.browser.BrowserTabPool;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.diagnostics.HangDetector;
import com.openminis.app.diagnostics.LaunchCycleBeacon;
import com.openminis.app.diagnostics.ResourceWatermark;
import com.openminis.app.usage.LiveInstance;
import com.openminis.app.usage.LiveModel;
import com.openminis.app.usage.Tokens;
import com.openminis.app.usage.UsageBucket;
import com.openminis.app.usage.UsageDisplay;
import com.openminis.app.usage.UsageGranularity;
import com.openminis.app.usage.UsageGroup;
import com.openminis.app.usage.UsageGroupBy;
import com.openminis.app.usage.UsageRange;
import com.openminis.app.usage.UsageReport;
import com.openminis.app.usage.UsageTotals;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: UsageStatsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes28.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\"\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0000\u001a\r\u0010\n\u001a\u00020\u000bH\u0003¢\u0006\u0002\u0010\f\u001a/\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014H\u0007¢\u0006\u0002\u0010\u0015\u001a*\u0010\u0016\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00180\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012H\u0002\u001a)\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u000e0 H\u0003¢\u0006\u0002\u0010!\u001a\u0015\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010%\u001a\r\u0010&\u001a\u00020'H\u0003¢\u0006\u0002\u0010(\u001a\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010%\u001a\u001d\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u000bH\u0003¢\u0006\u0002\u0010.\u001a'\u0010/\u001a\u00020\u000e2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u000204H\u0003¢\u0006\u0004\b5\u00106\u001a\u0015\u00107\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010%\u001aE\u00108\u001a\u00020\u000e2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00072\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u000e0 2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0 H\u0003¢\u0006\u0002\u0010>\u001a\u0015\u0010?\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010%\u001a\u001d\u0010@\u001a\u00020\u00012\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010D\u001a5\u0010E\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020B2\u0006\u0010F\u001a\u0002042\u0006\u0010C\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010I\u001a\u001d\u0010J\u001a\u00020\u00012\u0006\u0010-\u001a\u00020B2\u0006\u0010C\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010D\u001a;\u0010K\u001a\u00020\u000e2\u0006\u0010L\u001a\u00020M2\u0006\u00103\u001a\u0002042\u0006\u0010F\u001a\u0002042\u0006\u0010N\u001a\u00020\u00072\f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014H\u0003¢\u0006\u0002\u0010P\u001a\u0015\u0010Q\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020SH\u0003¢\u0006\u0002\u0010T\u001a\r\u0010U\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010V\u001a\u001d\u0010W\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00012\u0006\u00103\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010X\u001a)\u0010Y\u001a\u00020\u000e*\u00020Z2\u0006\u0010[\u001a\u00020\u00012\u000e\u0010\\\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0014H\u0003¢\u0006\u0002\u0010]\u001a\u001b\u0010^\u001a\u00020\u000e2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014H\u0003¢\u0006\u0002\u0010`\u001a\r\u0010a\u001a\u00020\u000eH\u0003¢\u0006\u0002\u0010V\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006b²\u0006\n\u0010c\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020:X\u008a\u008e\u0002²\u0006\n\u0010d\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010e\u001a\u00020MX\u008a\u008e\u0002²\u0006\n\u0010f\u001a\u00020MX\u008a\u008e\u0002²\u0006\f\u0010g\u001a\u0004\u0018\u00010$X\u008a\u008e\u0002²\u0006\n\u0010h\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010i\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\f\u0010j\u001a\u0004\u0018\u00010kX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010MX\u008a\u008e\u0002²\u0006\n\u0010l\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010m\u001a\u00020\u0007X\u008a\u008e\u0002"}, d2 = {"providerDisplayName", "", "rawValue", "classifyAttribution", "Lcom/openminis/app/ui/settings/Attribution;", "modelId", "hasSnapshot", "", "resolvesInConfig", "TAG", "segmentColors", "Lcom/openminis/app/ui/settings/SegmentColors;", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/ui/settings/SegmentColors;", "UsageStatsScreen", "", "chatDao", "Lcom/openminis/app/data/db/ChatDao;", "providerConfig", "Lcom/openminis/app/data/model/ProviderConfig;", "onBack", "Lkotlin/Function0;", "(Lcom/openminis/app/data/db/ChatDao;Lcom/openminis/app/data/model/ProviderConfig;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "liveConfig", "Lkotlin/Pair;", "", "Lcom/openminis/app/usage/LiveInstance;", "Lcom/openminis/app/usage/LiveModel;", "config", "RangeTabs", "selected", "Lcom/openminis/app/usage/UsageRange;", "onSelect", "Lkotlin/Function1;", "(Lcom/openminis/app/usage/UsageRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RangeCaption", "r", "Lcom/openminis/app/usage/UsageReport;", "(Lcom/openminis/app/usage/UsageReport;Landroidx/compose/runtime/Composer;I)V", "dayFormatter", "Ljava/time/format/DateTimeFormatter;", "(Landroidx/compose/runtime/Composer;I)Ljava/time/format/DateTimeFormatter;", "OverviewCard", "SplitBar", "t", "Lcom/openminis/app/usage/Tokens;", "c", "(Lcom/openminis/app/usage/Tokens;Lcom/openminis/app/ui/settings/SegmentColors;Landroidx/compose/runtime/Composer;I)V", "Legend", "color", "Landroidx/compose/ui/graphics/Color;", "label", "value", "", "Legend-3J-VO9M", "(JLjava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "TrendCard", "DimensionBar", "groupBy", "Lcom/openminis/app/usage/UsageGroupBy;", "merge", "onGroupBy", "onMerge", "(Lcom/openminis/app/usage/UsageGroupBy;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "GroupList", "groupTitle", "g", "Lcom/openminis/app/usage/UsageGroup;", "byModel", "(Lcom/openminis/app/usage/UsageGroup;ZLandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "GroupRow", "reportTotal", "merged", "divider", "(Lcom/openminis/app/usage/UsageGroup;JZZZLandroidx/compose/runtime/Composer;I)V", "childTitle", "OtherRow", "count", "", "open", "onToggle", "(IJJZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ShareBar", "share", "", "(DLandroidx/compose/runtime/Composer;I)V", "RowDivider", "(Landroidx/compose/runtime/Composer;I)V", "DetailRow", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "EmptyState", "Landroidx/compose/foundation/layout/ColumnScope;", "message", "onShowAll", "(Landroidx/compose/foundation/layout/ColumnScope;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ErrorState", "onRetry", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Footer", "app_githubDebug", "range", "mergeModels", "reloadKey", "readForReload", "report", "loading", "failed", "loadedDay", "Ljava/time/LocalDate;", "otherOpen", "expanded"}, k = 2, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
public final class UsageStatsScreenKt {
    private static final String TAG = "UsageStats";

    /* JADX INFO: compiled from: UsageStatsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UsageGranularity.values().length];
            try {
                iArr[UsageGranularity.HOUR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UsageGranularity.DAY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UsageGranularity.WEEK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[UsageGranularity.MONTH.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DetailRow$lambda$87(String str, String str2, int i, Composer composer, int i2) {
        DetailRow(str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DimensionBar$lambda$63(UsageGroupBy usageGroupBy, boolean z, Function1 function1, Function1 function2, int i, Composer composer, int i2) {
        DimensionBar(usageGroupBy, z, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyState$lambda$88(ColumnScope columnScope, String str, Function0 function0, int i, Composer composer, int i2) {
        EmptyState(columnScope, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorState$lambda$89(Function0 function0, int i, Composer composer, int i2) {
        ErrorState(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Footer$lambda$91(int i, Composer composer, int i2) {
        Footer(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupList$lambda$68(UsageReport usageReport, int i, Composer composer, int i2) {
        GroupList(usageReport, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupRow$lambda$77(UsageGroup usageGroup, long j, boolean z, boolean z2, boolean z3, int i, Composer composer, int i2) {
        GroupRow(usageGroup, j, z, z2, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Legend_3J_VO9M$lambda$54(long j, String str, long j2, int i, Composer composer, int i2) {
        m810Legend3JVO9M(j, str, j2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OtherRow$lambda$81(int i, long j, long j2, boolean z, Function0 function0, int i2, Composer composer, int i3) {
        OtherRow(i, j, j2, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OverviewCard$lambda$49(UsageReport usageReport, int i, Composer composer, int i2) {
        OverviewCard(usageReport, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RangeCaption$lambda$45(UsageReport usageReport, int i, Composer composer, int i2) {
        RangeCaption(usageReport, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RangeCaption$lambda$46(UsageReport usageReport, int i, Composer composer, int i2) {
        RangeCaption(usageReport, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RangeCaption$lambda$47(UsageReport usageReport, int i, Composer composer, int i2) {
        RangeCaption(usageReport, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RangeTabs$lambda$44(UsageRange usageRange, Function1 function1, int i, Composer composer, int i2) {
        RangeTabs(usageRange, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RowDivider$lambda$85(int i, Composer composer, int i2) {
        RowDivider(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareBar$lambda$84(double d, int i, Composer composer, int i2) {
        ShareBar(d, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SplitBar$lambda$52(Tokens tokens, SegmentColors segmentColors, int i, Composer composer, int i2) {
        SplitBar(tokens, segmentColors, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrendCard$lambda$55(UsageReport usageReport, int i, Composer composer, int i2) {
        TrendCard(usageReport, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrendCard$lambda$61(UsageReport usageReport, int i, Composer composer, int i2) {
        TrendCard(usageReport, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageStatsScreen$lambda$39(ChatDao chatDao, ProviderConfig providerConfig, Function0 function0, int i, int i2, Composer composer, int i3) {
        UsageStatsScreen(chatDao, providerConfig, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final String providerDisplayName(String rawValue) {
        Object obj;
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(ProviderType.valueOf(rawValue).getDisplayName());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = rawValue;
        }
        return (String) obj;
    }

    public static final Attribution classifyAttribution(String modelId, boolean hasSnapshot, boolean resolvesInConfig) {
        if (modelId == null) {
            return Attribution.UNKNOWN_SESSION;
        }
        if (hasSnapshot) {
            return !resolvesInConfig ? Attribution.MEASURED_REMOVED : Attribution.MEASURED;
        }
        return Attribution.ESTIMATED;
    }

    private static final SegmentColors segmentColors(Composer $composer, int $changed) {
        $composer.startReplaceGroup(1430419303);
        ComposerKt.sourceInformation($composer, "C(segmentColors)164@6962L11:UsageStatsScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1430419303, $changed, -1, "com.openminis.app.ui.settings.segmentColors (UsageStatsScreen.kt:163)");
        }
        ColorScheme cs = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable);
        SegmentColors segmentColors = new SegmentColors(cs.getPrimary-0d7_KjU(), cs.getTertiary-0d7_KjU(), Color.copy-wmQWz5c$default(cs.getPrimary-0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), ColorKt.Color(4294089262L), null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return segmentColors;
    }

    public static final void UsageStatsScreen(final ChatDao chatDao, ProviderConfig providerConfig, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        ProviderConfig providerConfig2;
        ProviderConfig providerConfig3;
        MutableIntState reloadKey$delegate;
        Intrinsics.checkNotNullParameter(chatDao, "chatDao");
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-658038104);
        ComposerKt.sourceInformation($composer2, "C(UsageStatsScreen)P(!1,2)188@7796L42,188@7779L59,189@7875L41,189@7858L58,190@7957L24,190@7940L41,191@8020L24,191@8003L41,195@8309L25,195@8292L42,196@8353L47,197@8420L33,198@8472L34,199@8528L45,200@8589L55,204@8833L7,205@8878L321,205@8845L354,213@9266L972,213@9205L1033,241@10269L36,241@10324L1279,241@10244L1359:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(chatDao) : $composer2.changedInstance(chatDao) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            providerConfig2 = providerConfig;
        } else if (($changed & 48) == 0) {
            providerConfig2 = providerConfig;
            $dirty |= $composer2.changedInstance(providerConfig2) ? 32 : 16;
        } else {
            providerConfig2 = providerConfig;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            providerConfig3 = providerConfig2;
        } else {
            ProviderConfig providerConfig4 = i2 != 0 ? null : providerConfig2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-658038104, $dirty2, -1, "com.openminis.app.ui.settings.UsageStatsScreen (UsageStatsScreen.kt:187)");
            }
            Object[] objArr = new Object[0];
            $composer2.startReplaceGroup(-174127525);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda10
                    public final Object invoke() {
                        return UsageStatsScreenKt.UsageStatsScreen$lambda$2$lambda$1();
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            MutableState range$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv, $composer2, 48);
            Object[] objArr2 = new Object[0];
            $composer2.startReplaceGroup(-174124998);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return UsageStatsScreenKt.UsageStatsScreen$lambda$6$lambda$5();
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            MutableState groupBy$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) it$iv2, $composer2, 48);
            Object[] objArr3 = new Object[0];
            $composer2.startReplaceGroup(-174122391);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return UsageStatsScreenKt.UsageStatsScreen$lambda$10$lambda$9();
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            MutableState mergeModels$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) it$iv3, $composer2, 48);
            Object[] objArr4 = new Object[0];
            $composer2.startReplaceGroup(-174120375);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return UsageStatsScreenKt.UsageStatsScreen$lambda$14$lambda$13();
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            final MutableIntState reloadKey$delegate2 = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) it$iv4, $composer2, 48);
            Object[] objArr5 = new Object[0];
            $composer2.startReplaceGroup(-174111126);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda15
                    public final Object invoke() {
                        return UsageStatsScreenKt.UsageStatsScreen$lambda$18$lambda$17();
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            MutableIntState readForReload$delegate = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr5, (Function0) it$iv5, $composer2, 48);
            $composer2.startReplaceGroup(-174109696);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv6 = mutableStateMutableStateOf$default;
            }
            MutableState report$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-174107566);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            MutableState loading$delegate = (MutableState) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-174105901);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv7);
                it$iv8 = value$iv7;
            }
            MutableState failed$delegate = (MutableState) it$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-174104098);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv8);
                it$iv9 = value$iv8;
            }
            final MutableState loadedDay$delegate = (MutableState) it$iv9;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-174102136);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(providerConfig4);
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv || it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv9 = liveConfig(providerConfig4);
                $composer2.updateRememberedValue(value$iv9);
                it$iv10 = value$iv9;
            }
            Pair live = (Pair) it$iv10;
            $composer2.endReplaceGroup();
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            providerConfig3 = providerConfig4;
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume;
            $composer2.startReplaceGroup(-174092622);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(reloadKey$delegate2) | $composer2.changedInstance(lifecycleOwner);
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda16
                    public final Object invoke(Object obj) {
                        return UsageStatsScreenKt.UsageStatsScreen$lambda$37$lambda$36(lifecycleOwner, loadedDay$delegate, reloadKey$delegate2, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv10);
                it$iv11 = value$iv10;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(lifecycleOwner, (Function1) it$iv11, $composer2, 0);
            Object[] objArr6 = {UsageStatsScreen$lambda$3(range$delegate), UsageStatsScreen$lambda$7(groupBy$delegate), Boolean.valueOf(UsageStatsScreen$lambda$11(mergeModels$delegate)), Integer.valueOf(UsageStatsScreen$lambda$15(reloadKey$delegate2)), live};
            $composer2.startReplaceGroup(-174079555);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(range$delegate) | $composer2.changed(groupBy$delegate) | $composer2.changed(mergeModels$delegate) | $composer2.changedInstance(live) | $composer2.changed(readForReload$delegate) | $composer2.changed(reloadKey$delegate2) | (($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(chatDao)));
            Object value$iv11 = $composer2.rememberedValue();
            if (invalid$iv3 || value$iv11 == Composer.Companion.getEmpty()) {
                reloadKey$delegate = reloadKey$delegate2;
                value$iv11 = new UsageStatsScreenKt$UsageStatsScreen$2$1(live, chatDao, loading$delegate, failed$delegate, range$delegate, groupBy$delegate, mergeModels$delegate, readForReload$delegate, reloadKey$delegate, report$delegate, loadedDay$delegate, null);
                $composer2.updateRememberedValue(value$iv11);
            } else {
                reloadKey$delegate = reloadKey$delegate2;
            }
            $composer2.endReplaceGroup();
            $composer2 = $composer2;
            EffectsKt.LaunchedEffect(objArr6, (Function2) value$iv11, $composer2, 0);
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.usage_title, $composer2, 0), function0, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(1714920070, true, new AnonymousClass3(range$delegate, reloadKey$delegate, groupBy$delegate, mergeModels$delegate, loading$delegate, report$delegate, failed$delegate), $composer2, 54), $composer2, (($dirty2 >> 3) & 112) | 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final ProviderConfig providerConfig5 = providerConfig3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.UsageStatsScreen$lambda$39(chatDao, providerConfig5, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState UsageStatsScreen$lambda$2$lambda$1() {
        return SnapshotStateKt.mutableStateOf$default(UsageRange.LAST_7_DAYS, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UsageRange UsageStatsScreen$lambda$3(MutableState<UsageRange> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (UsageRange) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UsageStatsScreen$lambda$4(MutableState<UsageRange> mutableState, UsageRange usageRange) {
        mutableState.setValue(usageRange);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState UsageStatsScreen$lambda$6$lambda$5() {
        return SnapshotStateKt.mutableStateOf$default(UsageGroupBy.PROVIDER, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UsageGroupBy UsageStatsScreen$lambda$7(MutableState<UsageGroupBy> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (UsageGroupBy) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UsageStatsScreen$lambda$8(MutableState<UsageGroupBy> mutableState, UsageGroupBy usageGroupBy) {
        mutableState.setValue(usageGroupBy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState UsageStatsScreen$lambda$10$lambda$9() {
        return SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean UsageStatsScreen$lambda$11(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UsageStatsScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState UsageStatsScreen$lambda$14$lambda$13() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int UsageStatsScreen$lambda$15(MutableIntState $reloadKey$delegate) {
        IntState $this$getValue$iv = (IntState) $reloadKey$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UsageStatsScreen$lambda$16(MutableIntState $reloadKey$delegate, int i) {
        $reloadKey$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState UsageStatsScreen$lambda$18$lambda$17() {
        return SnapshotIntStateKt.mutableIntStateOf(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int UsageStatsScreen$lambda$19(MutableIntState $readForReload$delegate) {
        IntState $this$getValue$iv = (IntState) $readForReload$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UsageReport UsageStatsScreen$lambda$22(MutableState<UsageReport> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (UsageReport) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean UsageStatsScreen$lambda$25(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UsageStatsScreen$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean UsageStatsScreen$lambda$28(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UsageStatsScreen$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final LocalDate UsageStatsScreen$lambda$31(MutableState<LocalDate> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (LocalDate) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult UsageStatsScreen$lambda$37$lambda$36(final LifecycleOwner $lifecycleOwner, final MutableState $loadedDay$delegate, final MutableIntState $reloadKey$delegate, DisposableEffectScope $this$DisposableEffect) {
        Intrinsics.checkNotNullParameter($this$DisposableEffect, "$this$DisposableEffect");
        final LifecycleObserver lifecycleObserver = new LifecycleEventObserver() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda11
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                UsageStatsScreenKt.UsageStatsScreen$lambda$37$lambda$36$lambda$34($loadedDay$delegate, $reloadKey$delegate, lifecycleOwner, event);
            }
        };
        $lifecycleOwner.getLifecycle().addObserver(lifecycleObserver);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$UsageStatsScreen$lambda$37$lambda$36$$inlined$onDispose$1
            public void dispose() {
                $lifecycleOwner.getLifecycle().removeObserver(lifecycleObserver);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void UsageStatsScreen$lambda$37$lambda$36$lambda$34(MutableState $loadedDay$delegate, MutableIntState $reloadKey$delegate, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event != Lifecycle.Event.ON_RESUME || UsageStatsScreen$lambda$31($loadedDay$delegate) == null || Intrinsics.areEqual(UsageStatsScreen$lambda$31($loadedDay$delegate), LocalDate.now())) {
            return;
        }
        $reloadKey$delegate.setIntValue(UsageStatsScreen$lambda$15($reloadKey$delegate) + 1);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.UsageStatsScreenKt$UsageStatsScreen$3, reason: invalid class name */
    /* JADX INFO: compiled from: UsageStatsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $failed$delegate;
        final /* synthetic */ MutableState<UsageGroupBy> $groupBy$delegate;
        final /* synthetic */ MutableState<Boolean> $loading$delegate;
        final /* synthetic */ MutableState<Boolean> $mergeModels$delegate;
        final /* synthetic */ MutableState<UsageRange> $range$delegate;
        final /* synthetic */ MutableIntState $reloadKey$delegate;
        final /* synthetic */ MutableState<UsageReport> $report$delegate;

        AnonymousClass3(MutableState<UsageRange> mutableState, MutableIntState mutableIntState, MutableState<UsageGroupBy> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<UsageReport> mutableState5, MutableState<Boolean> mutableState6) {
            this.$range$delegate = mutableState;
            this.$reloadKey$delegate = mutableIntState;
            this.$groupBy$delegate = mutableState2;
            this.$mergeModels$delegate = mutableState3;
            this.$loading$delegate = mutableState4;
            this.$report$delegate = mutableState5;
            this.$failed$delegate = mutableState6;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $range$delegate, UsageRange it) {
            Intrinsics.checkNotNullParameter(it, "it");
            UsageStatsScreenKt.UsageStatsScreen$lambda$4($range$delegate, it);
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C242@10351L14,242@10334L31,245@10511L155,268@11567L30:UsageStatsScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed($this$SettingsScaffold) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1714920070, $dirty2, -1, "com.openminis.app.ui.settings.UsageStatsScreen.<anonymous> (UsageStatsScreen.kt:242)");
            }
            UsageRange usageRangeUsageStatsScreen$lambda$3 = UsageStatsScreenKt.UsageStatsScreen$lambda$3(this.$range$delegate);
            $composer.startReplaceGroup(-637106658);
            ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$range$delegate);
            final MutableState<UsageRange> mutableState = this.$range$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$UsageStatsScreen$3$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return UsageStatsScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState, (UsageRange) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            UsageStatsScreenKt.RangeTabs(usageRangeUsageStatsScreen$lambda$3, (Function1) it$iv, $composer, 0);
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(2)), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            MutableState<Boolean> mutableState2 = this.$loading$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (6 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -677987657, "C:UsageStatsScreen.kt#jsbuih");
            $composer.startReplaceGroup(1779244748);
            ComposerKt.sourceInformation($composer, "246@10608L48");
            if (UsageStatsScreenKt.UsageStatsScreen$lambda$25(mutableState2)) {
                ProgressIndicatorKt.LinearProgressIndicator-rIrjwxo(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0L, 0L, 0, 0.0f, $composer, 6, 30);
            }
            $composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            UsageReport r = UsageStatsScreenKt.UsageStatsScreen$lambda$22(this.$report$delegate);
            if (UsageStatsScreenKt.UsageStatsScreen$lambda$28(this.$failed$delegate) && r == null) {
                $composer.startReplaceGroup(-637094198);
                ComposerKt.sourceInformation($composer, "250@10751L15,250@10740L26");
                $composer.startReplaceGroup(-637093857);
                ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(this.$reloadKey$delegate);
                final MutableIntState mutableIntState = this.$reloadKey$delegate;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$UsageStatsScreen$3$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return UsageStatsScreenKt.AnonymousClass3.invoke$lambda$4$lambda$3(mutableIntState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                UsageStatsScreenKt.ErrorState((Function0) it$iv2, $composer, 0);
                $composer.endReplaceGroup();
            } else if (r == null) {
                $composer.startReplaceGroup(-637092556);
                $composer.endReplaceGroup();
            } else if (r.getTotals().getTokens().getTotal() == 0 && (r.getRangeStartMs() == null || r.getQuery().getRange() == UsageRange.ALL)) {
                $composer.startReplaceGroup(-637085686);
                ComposerKt.sourceInformation($composer, "254@11016L40,254@11005L58");
                UsageStatsScreenKt.EmptyState($this$SettingsScaffold, StringResources_androidKt.stringResource(R.string.usage_empty_all, $composer, 0), null, $composer, ($dirty2 & 14) | 384);
                $composer.endReplaceGroup();
            } else if (r.getTotals().getTokens().getTotal() == 0) {
                $composer.startReplaceGroup(1725284097);
                ComposerKt.sourceInformation($composer, "256@11125L15,257@11168L42,257@11212L26,257@11157L81");
                UsageStatsScreenKt.RangeCaption(r, $composer, 0);
                String strStringResource = StringResources_androidKt.stringResource(R.string.usage_empty_range, $composer, 0);
                $composer.startReplaceGroup(-637079094);
                ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                boolean invalid$iv3 = $composer.changed(this.$range$delegate);
                final MutableState<UsageRange> mutableState3 = this.$range$delegate;
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$UsageStatsScreen$3$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return UsageStatsScreenKt.AnonymousClass3.invoke$lambda$6$lambda$5(mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer.endReplaceGroup();
                UsageStatsScreenKt.EmptyState($this$SettingsScaffold, strStringResource, (Function0) it$iv3, $composer, $dirty2 & 14);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1725452799);
                ComposerKt.sourceInformation($composer, "260@11291L15,261@11323L15,262@11355L12,263@11431L16,263@11459L20,263@11384L96,264@11497L12,265@11526L8");
                UsageStatsScreenKt.RangeCaption(r, $composer, 0);
                UsageStatsScreenKt.OverviewCard(r, $composer, 0);
                UsageStatsScreenKt.TrendCard(r, $composer, 0);
                UsageGroupBy usageGroupByUsageStatsScreen$lambda$7 = UsageStatsScreenKt.UsageStatsScreen$lambda$7(this.$groupBy$delegate);
                boolean zUsageStatsScreen$lambda$11 = UsageStatsScreenKt.UsageStatsScreen$lambda$11(this.$mergeModels$delegate);
                $composer.startReplaceGroup(-637072096);
                ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                boolean invalid$iv4 = $composer.changed(this.$groupBy$delegate);
                final MutableState<UsageGroupBy> mutableState4 = this.$groupBy$delegate;
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$UsageStatsScreen$3$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj) {
                            return UsageStatsScreenKt.AnonymousClass3.invoke$lambda$8$lambda$7(mutableState4, (UsageGroupBy) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                Function1 function1 = (Function1) it$iv4;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-637071196);
                ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                boolean invalid$iv5 = $composer.changed(this.$mergeModels$delegate);
                final MutableState<Boolean> mutableState5 = this.$mergeModels$delegate;
                Object it$iv5 = $composer.rememberedValue();
                if (invalid$iv5 || it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$UsageStatsScreen$3$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj) {
                            return UsageStatsScreenKt.AnonymousClass3.invoke$lambda$10$lambda$9(mutableState5, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer.updateRememberedValue(value$iv5);
                    it$iv5 = value$iv5;
                }
                $composer.endReplaceGroup();
                UsageStatsScreenKt.DimensionBar(usageGroupByUsageStatsScreen$lambda$7, zUsageStatsScreen$lambda$11, function1, (Function1) it$iv5, $composer, 0);
                UsageStatsScreenKt.GroupList(r, $composer, 0);
                UsageStatsScreenKt.Footer($composer, 0);
                $composer.endReplaceGroup();
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(MutableIntState $reloadKey$delegate) {
            UsageStatsScreenKt.UsageStatsScreen$lambda$16($reloadKey$delegate, UsageStatsScreenKt.UsageStatsScreen$lambda$15($reloadKey$delegate) + 1);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(MutableState $range$delegate) {
            UsageStatsScreenKt.UsageStatsScreen$lambda$4($range$delegate, UsageRange.ALL);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9(MutableState $mergeModels$delegate, boolean it) {
            UsageStatsScreenKt.UsageStatsScreen$lambda$12($mergeModels$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(MutableState $groupBy$delegate, UsageGroupBy it) {
            Intrinsics.checkNotNullParameter(it, "it");
            UsageStatsScreenKt.UsageStatsScreen$lambda$8($groupBy$delegate, it);
            return Unit.INSTANCE;
        }
    }

    private static final Pair<List<LiveInstance>, List<LiveModel>> liveConfig(ProviderConfig config) {
        if (config == null) {
            return TuplesKt.to(CollectionsKt.emptyList(), CollectionsKt.emptyList());
        }
        Iterable $this$map$iv = config.getInstances();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            ProviderInstance it = (ProviderInstance) item$iv$iv;
            destination$iv$iv.add(new LiveInstance(it.getId(), it.getProviderType().name(), it.getLabel()));
        }
        Iterable instances = (List) destination$iv$iv;
        Iterable $this$associate$iv = instances;
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associate$iv) {
            LiveInstance it2 = (LiveInstance) element$iv$iv;
            Pair pair = TuplesKt.to(it2.getId(), it2.getProviderType());
            destination$iv$iv2.put(pair.getFirst(), pair.getSecond());
        }
        Map typeById = destination$iv$iv2;
        Iterable $this$mapNotNull$iv = config.getModelEntries();
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            ModelEntry e = (ModelEntry) element$iv$iv$iv;
            String it3 = (String) typeById.get(e.getProviderInstanceId());
            LiveModel liveModel = it3 != null ? new LiveModel(e.getModel().getId(), it3) : null;
            if (liveModel != null) {
                destination$iv$iv3.add(liveModel);
            }
            typeById = typeById;
            $this$mapNotNull$iv = $this$mapNotNull$iv;
        }
        List models = (List) destination$iv$iv3;
        return TuplesKt.to(instances, models);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RangeTabs(final UsageRange selected, final Function1<? super UsageRange, Unit> function1, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1591885419);
        ComposerKt.sourceInformation($composer2, "C(RangeTabs)P(1)291@12745L342,291@12625L462:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(selected) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1591885419, $dirty2, -1, "com.openminis.app.ui.settings.RangeTabs (UsageStatsScreen.kt:284)");
            }
            List ranges = CollectionsKt.listOf(new Pair[]{TuplesKt.to(UsageRange.TODAY, Integer.valueOf(R.string.usage_range_today)), TuplesKt.to(UsageRange.LAST_7_DAYS, Integer.valueOf(R.string.usage_range_7d)), TuplesKt.to(UsageRange.LAST_30_DAYS, Integer.valueOf(R.string.usage_range_30d)), TuplesKt.to(UsageRange.ALL, Integer.valueOf(R.string.usage_range_all))});
            SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(PaddingKt.padding-qDBjuR0(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(16), Dp.constructor-impl(16), Dp.constructor-impl(8)), 0.0f, ComposableLambdaKt.rememberComposableLambda(-32352586, true, new C01511(ranges, selected, function1), $composer2, 54), $composer2, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.RangeTabs$lambda$44(selected, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.UsageStatsScreenKt$RangeTabs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UsageStatsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class C01511 implements Function3<SingleChoiceSegmentedButtonRowScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<UsageRange, Unit> $onSelect;
        final /* synthetic */ List<Pair<UsageRange, Integer>> $ranges;
        final /* synthetic */ UsageRange $selected;

        C01511(List<? extends Pair<? extends UsageRange, Integer>> list, UsageRange usageRange, Function1<? super UsageRange, Unit> function1) {
            this.$ranges = list;
            this.$selected = usageRange;
            this.$onSelect = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((SingleChoiceSegmentedButtonRowScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SingleChoiceSegmentedButtonRowScope $this$SingleChoiceSegmentedButtonRow, Composer $composer, int $changed) {
            Composer composer = $composer;
            Intrinsics.checkNotNullParameter($this$SingleChoiceSegmentedButtonRow, "$this$SingleChoiceSegmentedButtonRow");
            ComposerKt.sourceInformation(composer, "C*295@12893L15,296@12958L25,298@13026L45,293@12808L263:UsageStatsScreen.kt#jsbuih");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= composer.changed($this$SingleChoiceSegmentedButtonRow) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-32352586, $dirty2, -1, "com.openminis.app.ui.settings.RangeTabs.<anonymous> (UsageStatsScreen.kt:292)");
                }
                Iterable $this$forEachIndexed$iv = this.$ranges;
                UsageRange usageRange = this.$selected;
                final Function1<UsageRange, Unit> function1 = this.$onSelect;
                List<Pair<UsageRange, Integer>> list = this.$ranges;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Pair pair = (Pair) item$iv;
                    final UsageRange r = (UsageRange) pair.component1();
                    final int label = ((Number) pair.component2()).intValue();
                    boolean z = r == usageRange;
                    composer.startReplaceGroup(-1400401407);
                    ComposerKt.sourceInformation(composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                    boolean invalid$iv = composer.changed(function1) | composer.changed(r);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$RangeTabs$1$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return UsageStatsScreenKt.C01511.invoke$lambda$2$lambda$1$lambda$0(function1, r);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SegmentedButtonKt.SegmentedButton($this$SingleChoiceSegmentedButtonRow, z, (Function0) it$iv, SegmentedButtonDefaults.INSTANCE.itemShape(index$iv, list.size(), (CornerBasedShape) null, $composer, 3072, 4), (Modifier) null, false, (SegmentedButtonColors) null, (BorderStroke) null, (MutableInteractionSource) null, ComposableSingletons$UsageStatsScreenKt.INSTANCE.m489getLambda1$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(680860105, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$RangeTabs$1$1$2
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                            invoke((Composer) p1, ((Number) p2).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C298@13033L21,298@13028L41:UsageStatsScreen.kt#jsbuih");
                            if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(680860105, $changed2, -1, "com.openminis.app.ui.settings.RangeTabs.<anonymous>.<anonymous>.<anonymous> (UsageStatsScreen.kt:298)");
                            }
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(label, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, (TextStyle) null, $composer2, 0, 3072, 122878);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54), $composer, ($dirty2 & 14) | 805306368, 6, 248);
                    composer = $composer;
                    function1 = function1;
                    usageRange = usageRange;
                    list = list;
                    index$iv = index$iv2;
                    $dirty2 = $dirty2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onSelect, UsageRange $r) {
            $onSelect.invoke($r);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RangeCaption(final UsageReport r, Composer $composer, final int $changed) {
        String str;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(920138699);
        ComposerKt.sourceInformation($composer3, "C(RangeCaption)308@13266L14,313@13545L55,314@13632L10,315@13684L11,312@13531L262:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(r) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(920138699, $dirty2, -1, "com.openminis.app.ui.settings.RangeCaption (UsageStatsScreen.kt:304)");
            }
            Long rangeStartMs = r.getRangeStartMs();
            if (rangeStartMs == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return UsageStatsScreenKt.RangeCaption$lambda$45(r, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            long start = rangeStartMs.longValue();
            Long rangeEndMs = r.getRangeEndMs();
            if (rangeEndMs == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke(Object obj, Object obj2) {
                            return UsageStatsScreenKt.RangeCaption$lambda$46(r, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            long end = rangeEndMs.longValue();
            ZoneId zone = r.getQuery().getZone();
            DateTimeFormatter fmt = dayFormatter($composer3, 0);
            LocalDate first = Instant.ofEpochMilli(start).atZone(zone).toLocalDate();
            LocalDate last = Instant.ofEpochMilli(end - 1).atZone(zone).toLocalDate();
            if (Intrinsics.areEqual(first, last)) {
                str = first.format(fmt);
            } else {
                str = first.format(fmt) + " – " + last.format(fmt);
            }
            String dates = str;
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_range_caption_fmt, new Object[]{dates}, $composer3, 0), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(4)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.RangeCaption$lambda$47(r, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final DateTimeFormatter dayFormatter(Composer $composer, int $changed) {
        $composer.startReplaceGroup(1700063010);
        ComposerKt.sourceInformation($composer, "C(dayFormatter)323@13905L137:UsageStatsScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1700063010, $changed, -1, "com.openminis.app.ui.settings.dayFormatter (UsageStatsScreen.kt:321)");
        }
        Locale locale = Locale.getDefault();
        $composer.startReplaceGroup(1599685566);
        ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changed(locale);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
            Object value$iv = DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(locale, "Md"), locale);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) it$iv;
        $composer.endReplaceGroup();
        Intrinsics.checkNotNull(dateTimeFormatter);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return dateTimeFormatter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OverviewCard(final UsageReport r, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1512259061);
        ComposerKt.sourceInformation($composer2, "C(OverviewCard)333@14222L15,334@14258L3183,334@14242L3199:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(r) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1512259061, $dirty2, -1, "com.openminis.app.ui.settings.OverviewCard (UsageStatsScreen.kt:331)");
            }
            final UsageTotals t = r.getTotals();
            final SegmentColors colors = segmentColors($composer2, 0);
            SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(-22246361, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt.OverviewCard.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:102:0x093e  */
                public final void invoke(ColumnScope $this$SettingsSection, Composer $composer3, int $changed2) {
                    Function0 factory$iv$iv$iv;
                    Function0 factory$iv$iv$iv2;
                    String avg;
                    Function0 factory$iv$iv$iv3;
                    Function0 factory$iv$iv$iv4;
                    Function0 factory$iv$iv$iv5;
                    Function0 factory$iv$iv$iv6;
                    Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                    ComposerKt.sourceInformation($composer3, "C335@14268L3167:UsageStatsScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-22246361, $changed2, -1, "com.openminis.app.ui.settings.OverviewCard.<anonymous> (UsageStatsScreen.kt:335)");
                        }
                        Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                        UsageReport usageReport = r;
                        UsageTotals usageTotals = t;
                        SegmentColors segmentColors = colors;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                        Function0 factory$iv$iv$iv7 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv = factory$iv$iv$iv7;
                            $composer3.createNode(factory$iv$iv$iv);
                        } else {
                            factory$iv$iv$iv = factory$iv$iv$iv7;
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
                        int i2 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 551854510, "C336@14319L43,336@14386L10,336@14432L11,336@14314L147,337@14474L561,348@15182L76,349@15346L10,349@15390L11,349@15271L148,350@15432L30,351@15475L26,352@15514L29,353@15556L600,363@16169L30,364@16280L11,364@16212L96,365@16321L30,370@16627L798:UsageStatsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_total_tokens, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium(), $composer3, 0, 0, 65530);
                        Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getBottom();
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv2 = Modifier.Companion;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv2 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                        Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv2 = factory$iv$iv$iv8;
                            $composer3.createNode(factory$iv$iv$iv2);
                        } else {
                            factory$iv$iv$iv2 = factory$iv$iv$iv8;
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
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScope rowScope = RowScopeInstance.INSTANCE;
                        int i4 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -873465009, "C338@14534L93,339@14644L28,341@14715L86,342@14845L10,343@14910L11,340@14689L332:UsageStatsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g(UsageDisplay.INSTANCE.tokens(usageTotals.getTokens().getTotal()), (Modifier) null, 0L, TextUnitKt.getSp(40), (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 199680, 0, 131030);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_non_cached_fmt, new Object[]{UsageDisplay.INSTANCE.tokens(usageTotals.getTokens().getNonCached())}, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(8), 7, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 48, 0, 65528);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        Double dailyAvg = usageReport.getDailyAvg();
                        $composer3.startReplaceGroup(-1367650396);
                        ComposerKt.sourceInformation($composer3, "*347@15076L78");
                        if (dailyAvg == null) {
                            avg = null;
                        } else {
                            double it = dailyAvg.doubleValue();
                            avg = StringResources_androidKt.stringResource(R.string.usage_daily_avg_fmt, new Object[]{UsageDisplay.INSTANCE.tokens((long) it)}, $composer3, 0);
                        }
                        $composer3.endReplaceGroup();
                        String active = StringResources_androidKt.stringResource(R.string.usage_active_days_fmt, new Object[]{Integer.valueOf(usageReport.getActiveDays()), Integer.valueOf(usageReport.getCalendarDays())}, $composer3, 0);
                        TextKt.Text--4IGK_g(CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{avg, active}), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                        UsageStatsScreenKt.SplitBar(usageTotals.getTokens(), segmentColors, $composer3, 0);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                        Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv3 = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                        Function0 factory$iv$iv$iv9 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv3 = factory$iv$iv$iv9;
                            $composer3.createNode(factory$iv$iv$iv3);
                        } else {
                            factory$iv$iv$iv3 = factory$iv$iv$iv9;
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
                        int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i6 = ((6 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u247_u24lambda_u244 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -872402949, "C354@15603L258,358@15878L264:UsageStatsScreen.kt#jsbuih");
                        Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u244, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv4 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                        Function0 factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv4 = factory$iv$iv$iv10;
                            $composer3.createNode(factory$iv$iv$iv4);
                        } else {
                            factory$iv$iv$iv4 = factory$iv$iv$iv10;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                        int i8 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1705000743, "C355@15674L40,355@15653L78,356@15777L45,356@15752L91:UsageStatsScreen.kt#jsbuih");
                        UsageStatsScreenKt.m810Legend3JVO9M(segmentColors.m675getInput0d7_KjU(), StringResources_androidKt.stringResource(R.string.usage_seg_input, $composer3, 0), usageTotals.getTokens().getInput(), $composer3, 0);
                        UsageStatsScreenKt.m810Legend3JVO9M(segmentColors.m673getCacheRead0d7_KjU(), StringResources_androidKt.stringResource(R.string.usage_seg_cache_read, $composer3, 0), usageTotals.getTokens().getCacheRead(), $composer3, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u244, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                        Function0 factory$iv$iv$iv11 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv5 = factory$iv$iv$iv11;
                            $composer3.createNode(factory$iv$iv$iv5);
                        } else {
                            factory$iv$iv$iv5 = factory$iv$iv$iv11;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv5);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        int i10 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1704727757, "C359@15954L46,359@15928L94,360@16065L41,360@16043L81:UsageStatsScreen.kt#jsbuih");
                        UsageStatsScreenKt.m810Legend3JVO9M(segmentColors.m674getCacheWrite0d7_KjU(), StringResources_androidKt.stringResource(R.string.usage_seg_cache_write, $composer3, 0), usageTotals.getTokens().getCacheWrite(), $composer3, 0);
                        UsageStatsScreenKt.m810Legend3JVO9M(segmentColors.m676getOutput0d7_KjU(), StringResources_androidKt.stringResource(R.string.usage_seg_output, $composer3, 0), usageTotals.getTokens().getOutput(), $composer3, 0);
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
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer3, 0);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                        Double basis = usageTotals.getCacheBasis();
                        Double hitRate = usageTotals.getHitRate();
                        if (hitRate != null) {
                            hitRate.doubleValue();
                            if (!((basis != null ? basis.doubleValue() : 0.0d) >= 0.05d)) {
                                hitRate = null;
                            }
                        } else {
                            hitRate = null;
                        }
                        Double rate = hitRate;
                        Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                        int $changed$iv$iv6 = (390 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                        Function0 factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            factory$iv$iv$iv6 = factory$iv$iv$iv12;
                            $composer3.createNode(factory$iv$iv$iv6);
                        } else {
                            factory$iv$iv$iv6 = factory$iv$iv$iv12;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer3);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv6);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                        int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i12 = ((390 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u247_u24lambda_u246 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -871288251, "C371@16727L40,371@16791L10,371@16722L91,372@16830L28,373@16930L10,373@16875L111,374@17003L27:UsageStatsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_cache_hit, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65534);
                        SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                        TextKt.Text--4IGK_g(UsageDisplay.INSTANCE.percent(rate), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 196608, 0, 65502);
                        SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u246, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
                        $composer3.startReplaceGroup(-1413569319);
                        ComposerKt.sourceInformation($composer3, "377@17151L75,378@17274L10,379@17342L11,376@17121L272");
                        if (rate != null && basis != null && basis.doubleValue() < 0.995d) {
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_cache_basis_fmt, new Object[]{UsageDisplay.INSTANCE.percent(basis)}, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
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
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda22
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.OverviewCard$lambda$49(r, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SplitBar(final Tokens t, final SegmentColors c, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(253079289);
        ComposerKt.sourceInformation($composer2, "C(SplitBar)P(1)392@17670L11,393@17705L359,390@17547L517:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(t) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(c) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(253079289, $dirty, -1, "com.openminis.app.ui.settings.SplitBar (UsageStatsScreen.kt:388)");
            }
            final float total = t.getTotal();
            Modifier modifier = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(10)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(5))), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), (Shape) null, 2, (Object) null);
            $composer2.startReplaceGroup(977993351);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv = (($dirty & 14) == 4) | $composer2.changed(total) | (($dirty & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda19
                    public final Object invoke(Object obj) {
                        return UsageStatsScreenKt.SplitBar$lambda$51$lambda$50(total, t, c, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifier, (Function1) it$iv, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda20
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.SplitBar$lambda$52(t, c, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SplitBar$lambda$51$lambda$50(float $total, Tokens $t, SegmentColors $c, DrawScope $this$Canvas) {
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        if ($total <= 0.0f) {
            return Unit.INSTANCE;
        }
        float x = 0.0f;
        for (Pair pair : CollectionsKt.listOf(new Pair[]{TuplesKt.to(Long.valueOf($t.getInput()), Color.box-impl($c.m675getInput0d7_KjU())), TuplesKt.to(Long.valueOf($t.getCacheWrite()), Color.box-impl($c.m674getCacheWrite0d7_KjU())), TuplesKt.to(Long.valueOf($t.getCacheRead()), Color.box-impl($c.m673getCacheRead0d7_KjU())), TuplesKt.to(Long.valueOf($t.getOutput()), Color.box-impl($c.m676getOutput0d7_KjU()))})) {
            long value = ((Number) pair.component1()).longValue();
            long color = ((Color) pair.component2()).unbox-impl();
            long arg0$iv = $this$Canvas.getSize-NH-jbRc();
            int bits$iv$iv$iv = (int) (arg0$iv >> 32);
            float w = (Float.intBitsToFloat(bits$iv$iv$iv) * value) / $total;
            if (w > 0.0f) {
                long v1$iv$iv = Float.floatToRawIntBits(x);
                long v2$iv$iv = Float.floatToRawIntBits(0.0f);
                long v1$iv$iv2 = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                long arg0$iv2 = $this$Canvas.getSize-NH-jbRc();
                int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
                float height$iv = Float.intBitsToFloat(bits$iv$iv$iv2);
                long v1$iv$iv3 = Float.floatToRawIntBits(w);
                long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
                DrawScope.drawRect-n-J9OG0$default($this$Canvas, color, v1$iv$iv2, Size.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, HangDetector.STALL_STACK_DEPTH, (Object) null);
            }
            x += w;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Legend-3J-VO9M, reason: not valid java name */
    public static final void m810Legend3JVO9M(final long color, final String label, final long value, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1689570200);
        ComposerKt.sourceInformation($composer2, "C(Legend)P(0:c#ui.graphics.Color)406@18147L308:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(color) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(value) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1689570200, $dirty2, -1, "com.openminis.app.ui.settings.Legend (UsageStatsScreen.kt:405)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(2), 1, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i2 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1620514354, "C407@18255L60,408@18324L28,409@18428L10,409@18361L88:UsageStatsScreen.kt#jsbuih");
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), RoundedCornerShapeKt.getCircleShape()), color, (Shape) null, 2, (Object) null), $composer2, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer2, 6);
            TextKt.Text--4IGK_g(label + " " + UsageDisplay.INSTANCE.tokens(value), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65534);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.Legend_3J_VO9M$lambda$54(color, label, value, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TrendCard(final UsageReport r, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-571751533);
        ComposerKt.sourceInformation($composer2, "C(TrendCard)419@18670L15,420@18706L42,424@18902L14,425@18938L42,444@19926L206,450@20153L3928,450@20137L3944:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(r) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-571751533, $dirty2, -1, "com.openminis.app.ui.settings.TrendCard (UsageStatsScreen.kt:416)");
            }
            List series = r.getSeries();
            if (series.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda26
                        public final Object invoke(Object obj, Object obj2) {
                            return UsageStatsScreenKt.TrendCard$lambda$55(r, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            SegmentColors colors = segmentColors($composer2, 0);
            $composer2.startReplaceGroup(946000560);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(r);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState selected$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            Iterator it = series.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            UsageBucket it2 = (UsageBucket) it.next();
            long total = it2.getTokens().getTotal();
            while (it.hasNext()) {
                UsageBucket it3 = (UsageBucket) it.next();
                long total2 = it3.getTokens().getTotal();
                if (total < total2) {
                    total = total2;
                }
            }
            long peak = total;
            ZoneId zone = r.getQuery().getZone();
            UsageGranularity granularity = r.getGranularity();
            if (granularity == null) {
                granularity = UsageGranularity.DAY;
            }
            UsageGranularity granularity2 = granularity;
            DateTimeFormatter dayFmt = dayFormatter($composer2, 0);
            String todayLabel = StringResources_androidKt.stringResource(R.string.usage_today_short, $composer2, 0);
            LocalDate today = Instant.ofEpochMilli(r.getQuery().getNowMs()).atZone(zone).toLocalDate();
            int i = R.string.usage_a11y_chart_fmt;
            String str = UsageDisplay.INSTANCE.tokens(r.getTotals().getTokens().getTotal());
            String str2 = UsageDisplay.INSTANCE.tokens(peak);
            List $this$maxBy$iv = series;
            Iterator iterator$iv = $this$maxBy$iv.iterator();
            if (!iterator$iv.hasNext()) {
                throw new NoSuchElementException();
            }
            Object maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                UsageBucket it4 = (UsageBucket) maxElem$iv;
                long maxValue$iv = it4.getTokens().getTotal();
                do {
                    Object e$iv = iterator$iv.next();
                    UsageBucket it5 = (UsageBucket) e$iv;
                    long v$iv = it5.getTokens().getTotal();
                    if (maxValue$iv < v$iv) {
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
            UsageBucket p0 = (UsageBucket) maxElem$iv;
            String a11y = StringResources_androidKt.stringResource(i, new Object[]{str, str2, TrendCard$fullLabel(zone, granularity2, dayFmt, today, todayLabel, p0)}, $composer2, 0);
            SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1217294601, true, new AnonymousClass2(a11y, series, selected$delegate, granularity2, peak, colors, zone, dayFmt, today, todayLabel), $composer2, 54), $composer2, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda27
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.TrendCard$lambda$61(r, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer TrendCard$lambda$57(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Integer) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String TrendCard$label(ZoneId zone, UsageGranularity granularity, LocalDate today, String todayLabel, DateTimeFormatter dayFmt, UsageBucket b) throws NoWhenBranchMatchedException {
        ZonedDateTime start = Instant.ofEpochMilli(b.getStartMs()).atZone(zone);
        switch (WhenMappings.$EnumSwitchMapping$0[granularity.ordinal()]) {
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                return String.valueOf(start.getHour());
            case 2:
                return Intrinsics.areEqual(start.toLocalDate(), today) ? todayLabel : String.valueOf(start.getDayOfMonth());
            case LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD /* 3 */:
                String str = start.toLocalDate().format(dayFmt);
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            case 4:
                String displayName = start.getMonth().getDisplayName(java.time.format.TextStyle.SHORT, Locale.getDefault());
                Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
                return displayName;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TrendCard$fullLabel(ZoneId zone, UsageGranularity granularity, DateTimeFormatter dayFmt, LocalDate today, String todayLabel, UsageBucket b) {
        ZonedDateTime start = Instant.ofEpochMilli(b.getStartMs()).atZone(zone);
        switch (WhenMappings.$EnumSwitchMapping$0[granularity.ordinal()]) {
            case BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES /* 1 */:
                String str = String.format("%02d:00", Arrays.copyOf(new Object[]{Integer.valueOf(start.getHour())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            case 4:
                return TrendCard$label(zone, granularity, today, todayLabel, dayFmt, b);
            default:
                String str2 = start.toLocalDate().format(dayFmt);
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.UsageStatsScreenKt$TrendCard$2, reason: invalid class name */
    /* JADX INFO: compiled from: UsageStatsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ String $a11y;
        final /* synthetic */ SegmentColors $colors;
        final /* synthetic */ DateTimeFormatter $dayFmt;
        final /* synthetic */ UsageGranularity $granularity;
        final /* synthetic */ long $peak;
        final /* synthetic */ MutableState<Integer> $selected$delegate;
        final /* synthetic */ List<UsageBucket> $series;
        final /* synthetic */ LocalDate $today;
        final /* synthetic */ String $todayLabel;
        final /* synthetic */ ZoneId $zone;

        AnonymousClass2(String str, List<UsageBucket> list, MutableState<Integer> mutableState, UsageGranularity usageGranularity, long j, SegmentColors segmentColors, ZoneId zoneId, DateTimeFormatter dateTimeFormatter, LocalDate localDate, String str2) {
            this.$a11y = str;
            this.$series = list;
            this.$selected$delegate = mutableState;
            this.$granularity = usageGranularity;
            this.$peak = j;
            this.$colors = segmentColors;
            this.$zone = zoneId;
            this.$dayFmt = dateTimeFormatter;
            this.$today = localDate;
            this.$todayLabel = str2;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) throws NoWhenBranchMatchedException {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:100:0x06eb  */
        /* JADX WARN: Code duplicated, block: B:104:0x07b3  */
        /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x0301  */
        /* JADX WARN: Code duplicated, block: B:44:0x0311  */
        /* JADX WARN: Code duplicated, block: B:47:0x031f  */
        /* JADX WARN: Code duplicated, block: B:48:0x0372  */
        /* JADX WARN: Code duplicated, block: B:71:0x0525  */
        /* JADX WARN: Code duplicated, block: B:74:0x05eb  */
        /* JADX WARN: Code duplicated, block: B:77:0x05f7  */
        /* JADX WARN: Code duplicated, block: B:78:0x05fd  */
        /* JADX WARN: Code duplicated, block: B:90:0x06aa  */
        /* JADX WARN: Code duplicated, block: B:92:0x06b2  */
        /* JADX WARN: Code duplicated, block: B:95:0x06c6  */
        /* JADX WARN: Code duplicated, block: B:96:0x06c8  */
        /* JADX WARN: Code duplicated, block: B:99:0x06cd  */
        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) throws NoWhenBranchMatchedException {
            Function0 factory$iv$iv$iv;
            MeasurePolicy measurePolicy$iv;
            Integer numTrendCard$lambda$57;
            UsageBucket sel;
            String str;
            SegmentColors segmentColors;
            long j;
            LocalDate localDate;
            String strStringResource;
            final long placeholder;
            final long highlight;
            boolean invalid$iv;
            Object value$iv;
            boolean invalid$iv2;
            Object it$iv;
            final SegmentColors segmentColors2;
            boolean invalid$iv3;
            Object value$iv2;
            int step;
            Alignment.Vertical verticalAlignment$iv;
            MeasurePolicy measurePolicy$iv2;
            Modifier modifier$iv$iv;
            int compositeKeyHash$iv$iv;
            Modifier materialized$iv$iv;
            Function0 factory$iv$iv$iv2;
            Function0 factory$iv$iv$iv3;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            RowScope $this$invoke_u24lambda_u2410_u24lambda_u249;
            Composer $composer2;
            List<UsageBucket> $this$forEachIndexed$iv;
            int index$iv;
            UsageBucket b;
            int i;
            boolean z;
            boolean show;
            String strTrendCard$label;
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C451@20163L3912:UsageStatsScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1217294601, $changed, -1, "com.openminis.app.ui.settings.TrendCard.<anonymous> (UsageStatsScreen.kt:451)");
                }
                Modifier modifier$iv$iv2 = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
                final String str2 = this.$a11y;
                final List<UsageBucket> list = this.$series;
                final MutableState<Integer> mutableState = this.$selected$delegate;
                final UsageGranularity usageGranularity = this.$granularity;
                long j2 = this.$peak;
                SegmentColors segmentColors3 = this.$colors;
                ZoneId zoneId = this.$zone;
                DateTimeFormatter dateTimeFormatter = this.$dayFmt;
                LocalDate localDate2 = this.$today;
                String str3 = this.$todayLabel;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
                Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(factory$iv$iv$iv4);
                } else {
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i3 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 2040526223, "C452@20209L714,463@20936L30,464@21011L11,465@21080L11,468@21228L29,469@21300L291,475@21607L1567,466@21134L2040,501@23187L29,504@23366L699:UsageStatsScreen.kt#jsbuih");
                Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv5;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv5;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    measurePolicy$iv = measurePolicy$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i5 = ((390 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2410_u24lambda_u241 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 1822269411, "C453@20309L36,453@20369L10,453@20304L121,454@20442L27,459@20798L10,460@20862L11,456@20551L358:UsageStatsScreen.kt#jsbuih");
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_trend, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 196608, 0, 65502);
                    SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u241, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 0);
                    numTrendCard$lambda$57 = UsageStatsScreenKt.TrendCard$lambda$57(mutableState);
                    if (numTrendCard$lambda$57 != null) {
                        int it = numTrendCard$lambda$57.intValue();
                        sel = (UsageBucket) CollectionsKt.getOrNull(list, it);
                    } else {
                        sel = null;
                    }
                    $composer.startReplaceGroup(-79756140);
                    ComposerKt.sourceInformation($composer, "458@20682L72");
                    if (sel != null) {
                        str = "C101@5233L9:Row.kt#2w3rfo";
                        segmentColors = segmentColors3;
                        j = j2;
                        localDate = localDate2;
                        strStringResource = StringResources_androidKt.stringResource(R.string.usage_trend_peak_fmt, new Object[]{UsageDisplay.INSTANCE.tokens(j)}, $composer, 0);
                    } else {
                        localDate = localDate2;
                        str = "C101@5233L9:Row.kt#2w3rfo";
                        segmentColors = segmentColors3;
                        j = j2;
                        strStringResource = UsageStatsScreenKt.TrendCard$fullLabel(zoneId, usageGranularity, dateTimeFormatter, localDate, str3, sel) + " · " + UsageDisplay.INSTANCE.tokens(sel.getTokens().getTotal());
                    }
                    $composer.endReplaceGroup();
                    TextKt.Text--4IGK_g(strStringResource, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                    placeholder = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant-0d7_KjU();
                    highlight = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    Modifier modifier = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(140));
                    $composer.startReplaceGroup(1728420193);
                    ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                    invalid$iv = $composer.changed(str2);
                    value$iv = $composer.rememberedValue();
                    if (!invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                        value$iv = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$TrendCard$2$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return UsageStatsScreenKt.AnonymousClass2.invoke$lambda$10$lambda$3$lambda$2(str2, (SemanticsPropertyReceiver) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    $composer.endReplaceGroup();
                    Modifier modifierSemantics$default = SemanticsModifierKt.semantics$default(modifier, false, (Function1) value$iv, 1, (Object) null);
                    $composer.startReplaceGroup(1728422759);
                    ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                    invalid$iv2 = $composer.changedInstance(list) | $composer.changed(mutableState);
                    it$iv = $composer.rememberedValue();
                    if (!invalid$iv2 || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv3 = (PointerInputEventHandler) new UsageStatsScreenKt$TrendCard$2$1$3$1(list, mutableState);
                        $composer.updateRememberedValue(value$iv3);
                        it$iv = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default, list, (PointerInputEventHandler) it$iv);
                    $composer.startReplaceGroup(1728433859);
                    ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                    segmentColors2 = segmentColors;
                    invalid$iv3 = $composer.changedInstance(list) | $composer.changed(mutableState) | $composer.changed(highlight) | $composer.changed(usageGranularity) | $composer.changed(placeholder) | $composer.changed(j) | $composer.changed(segmentColors2);
                    value$iv2 = $composer.rememberedValue();
                    if (!invalid$iv3 || value$iv2 == Composer.Companion.getEmpty()) {
                        final long j3 = j;
                        value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$TrendCard$2$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return UsageStatsScreenKt.AnonymousClass2.invoke$lambda$10$lambda$7$lambda$6(list, highlight, usageGranularity, placeholder, j3, segmentColors2, mutableState, (DrawScope) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    }
                    $composer.endReplaceGroup();
                    CanvasKt.Canvas(modifierPointerInput, (Function1) value$iv2, $composer, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
                    step = RangesKt.coerceAtLeast((list.size() + 6) / 7, 1);
                    Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    verticalAlignment$iv = Alignment.Companion.getTop();
                    measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv3 = (6 << 3) & 112;
                    modifier$iv$iv = modifier$iv2;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                    factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        factory$iv$iv$iv3 = factory$iv$iv$iv2;
                        $composer.createNode(factory$iv$iv$iv3);
                    } else {
                        factory$iv$iv$iv3 = factory$iv$iv$iv2;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                    int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str);
                    int i7 = ((6 >> 6) & 112) | 6;
                    $this$invoke_u24lambda_u2410_u24lambda_u249 = RowScopeInstance.INSTANCE;
                    $composer2 = $composer;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1825354562, "C:UsageStatsScreen.kt#jsbuih");
                    $composer2.startReplaceGroup(-79664710);
                    ComposerKt.sourceInformation($composer2, "*509@23635L10,510@23704L11,507@23531L502");
                    $this$forEachIndexed$iv = list;
                    index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        int index$iv2 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        b = (UsageBucket) item$iv;
                        i = index$iv;
                        if ((CollectionsKt.getLastIndex(list) - i) % step == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        show = z;
                        if (show) {
                            strTrendCard$label = UsageStatsScreenKt.TrendCard$label(zoneId, usageGranularity, localDate, str3, dateTimeFormatter, b);
                        } else {
                            strTrendCard$label = "";
                        }
                        TextKt.Text--4IGK_g(strTrendCard$label, RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u249, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getVisible-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 3504, 50680);
                        $composer2 = $composer2;
                        index$iv = index$iv2;
                        materialized$iv$iv = materialized$iv$iv;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                        modifier$iv$iv = modifier$iv$iv;
                        measurePolicy$iv2 = measurePolicy$iv2;
                        verticalAlignment$iv = verticalAlignment$iv;
                    }
                    Composer $composer3 = $composer2;
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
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
                        return;
                    }
                    return;
                }
                measurePolicy$iv = measurePolicy$iv4;
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i9 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2410_u24lambda_u242 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, 1822269411, "C453@20309L36,453@20369L10,453@20304L121,454@20442L27,459@20798L10,460@20862L11,456@20551L358:UsageStatsScreen.kt#jsbuih");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_trend, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), $composer, 196608, 0, 65502);
                SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u242, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer, 0);
                numTrendCard$lambda$57 = UsageStatsScreenKt.TrendCard$lambda$57(mutableState);
                if (numTrendCard$lambda$57 != null) {
                    int it2 = numTrendCard$lambda$57.intValue();
                    sel = (UsageBucket) CollectionsKt.getOrNull(list, it2);
                } else {
                    sel = null;
                }
                $composer.startReplaceGroup(-79756140);
                ComposerKt.sourceInformation($composer, "458@20682L72");
                if (sel != null) {
                    str = "C101@5233L9:Row.kt#2w3rfo";
                    segmentColors = segmentColors3;
                    j = j2;
                    localDate = localDate2;
                    strStringResource = StringResources_androidKt.stringResource(R.string.usage_trend_peak_fmt, new Object[]{UsageDisplay.INSTANCE.tokens(j)}, $composer, 0);
                } else {
                    localDate = localDate2;
                    str = "C101@5233L9:Row.kt#2w3rfo";
                    segmentColors = segmentColors3;
                    j = j2;
                    strStringResource = UsageStatsScreenKt.TrendCard$fullLabel(zoneId, usageGranularity, dateTimeFormatter, localDate, str3, sel) + " · " + UsageDisplay.INSTANCE.tokens(sel.getTokens().getTotal());
                }
                $composer.endReplaceGroup();
                TextKt.Text--4IGK_g(strStringResource, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer, 6);
                placeholder = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutlineVariant-0d7_KjU();
                highlight = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                Modifier modifier2 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(140));
                $composer.startReplaceGroup(1728420193);
                ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                invalid$iv = $composer.changed(str2);
                value$iv = $composer.rememberedValue();
                if (!invalid$iv) {
                }
                value$iv = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$TrendCard$2$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return UsageStatsScreenKt.AnonymousClass2.invoke$lambda$10$lambda$3$lambda$2(str2, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                $composer.endReplaceGroup();
                Modifier modifierSemantics$default2 = SemanticsModifierKt.semantics$default(modifier2, false, (Function1) value$iv, 1, (Object) null);
                $composer.startReplaceGroup(1728422759);
                ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                invalid$iv2 = $composer.changedInstance(list) | $composer.changed(mutableState);
                it$iv = $composer.rememberedValue();
                if (!invalid$iv2) {
                }
                Object value$iv4 = (PointerInputEventHandler) new UsageStatsScreenKt$TrendCard$2$1$3$1(list, mutableState);
                $composer.updateRememberedValue(value$iv4);
                it$iv = value$iv4;
                $composer.endReplaceGroup();
                Modifier modifierPointerInput2 = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics$default2, list, (PointerInputEventHandler) it$iv);
                $composer.startReplaceGroup(1728433859);
                ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                segmentColors2 = segmentColors;
                invalid$iv3 = $composer.changedInstance(list) | $composer.changed(mutableState) | $composer.changed(highlight) | $composer.changed(usageGranularity) | $composer.changed(placeholder) | $composer.changed(j) | $composer.changed(segmentColors2);
                value$iv2 = $composer.rememberedValue();
                if (!invalid$iv3) {
                    final long j4 = j;
                    value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$TrendCard$2$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return UsageStatsScreenKt.AnonymousClass2.invoke$lambda$10$lambda$7$lambda$6(list, highlight, usageGranularity, placeholder, j4, segmentColors2, mutableState, (DrawScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    final long j5 = j;
                    value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$TrendCard$2$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return UsageStatsScreenKt.AnonymousClass2.invoke$lambda$10$lambda$7$lambda$6(list, highlight, usageGranularity, placeholder, j5, segmentColors2, mutableState, (DrawScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                }
                $composer.endReplaceGroup();
                CanvasKt.Canvas(modifierPointerInput2, (Function1) value$iv2, $composer, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
                step = RangesKt.coerceAtLeast((list.size() + 6) / 7, 1);
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                verticalAlignment$iv = Alignment.Companion.getTop();
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv4 = (6 << 3) & 112;
                modifier$iv$iv = modifier$iv3;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv4);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, str);
                int i11 = ((6 >> 6) & 112) | 6;
                $this$invoke_u24lambda_u2410_u24lambda_u249 = RowScopeInstance.INSTANCE;
                $composer2 = $composer;
                ComposerKt.sourceInformationMarkerStart($composer2, 1825354562, "C:UsageStatsScreen.kt#jsbuih");
                $composer2.startReplaceGroup(-79664710);
                ComposerKt.sourceInformation($composer2, "*509@23635L10,510@23704L11,507@23531L502");
                $this$forEachIndexed$iv = list;
                index$iv = 0;
                while (r53.hasNext()) {
                    int index$iv3 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    b = (UsageBucket) item$iv;
                    i = index$iv;
                    if ((CollectionsKt.getLastIndex(list) - i) % step == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    show = z;
                    if (show) {
                        strTrendCard$label = UsageStatsScreenKt.TrendCard$label(zoneId, usageGranularity, localDate, str3, dateTimeFormatter, b);
                    } else {
                        strTrendCard$label = "";
                    }
                    TextKt.Text--4IGK_g(strTrendCard$label, RowScope.weight$default($this$invoke_u24lambda_u2410_u24lambda_u249, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, TextOverflow.Companion.getVisible-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 3504, 50680);
                    $composer2 = $composer2;
                    index$iv = index$iv3;
                    materialized$iv$iv = materialized$iv$iv;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv;
                    modifier$iv$iv = modifier$iv$iv;
                    measurePolicy$iv2 = measurePolicy$iv2;
                    verticalAlignment$iv = verticalAlignment$iv;
                }
                Composer $composer4 = $composer2;
                $composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer4);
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
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$3$lambda$2(String $a11y, SemanticsPropertyReceiver $this$semantics) {
            Intrinsics.checkNotNullParameter($this$semantics, "$this$semantics");
            SemanticsPropertiesKt.setContentDescription($this$semantics, $a11y);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$7$lambda$6(List $series, long $highlight, UsageGranularity $granularity, long $placeholder, long $peak, SegmentColors $colors, MutableState $selected$delegate, DrawScope $this$Canvas) {
            float f;
            int i;
            float fIntBitsToFloat;
            Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
            long arg0$iv = $this$Canvas.getSize-NH-jbRc();
            int bits$iv$iv$iv = (int) (arg0$iv >> 32);
            float slot = Float.intBitsToFloat(bits$iv$iv$iv) / $series.size();
            float barW = RangesKt.coerceAtLeast(0.7f * slot, 1.0f);
            int i2 = 2;
            float f2 = 0.0f;
            PathEffect dash = PathEffect.Companion.dashPathEffect$default(PathEffect.Companion, new float[]{6.0f, 6.0f}, 0.0f, 2, (Object) null);
            List $this$forEachIndexed$iv = $series;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                UsageBucket b = (UsageBucket) item$iv;
                int i3 = index$iv;
                float left = (i3 * slot) + ((slot - barW) / i2);
                Integer numTrendCard$lambda$57 = UsageStatsScreenKt.TrendCard$lambda$57($selected$delegate);
                if (numTrendCard$lambda$57 != null && i3 == numTrendCard$lambda$57.intValue()) {
                    float x$iv = i3 * slot;
                    long v1$iv$iv = Float.floatToRawIntBits(x$iv);
                    long v2$iv$iv = Float.floatToRawIntBits(0.0f);
                    long j = Offset.constructor-impl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
                    long arg0$iv2 = $this$Canvas.getSize-NH-jbRc();
                    int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
                    float height$iv = Float.intBitsToFloat(bits$iv$iv$iv2);
                    long v1$iv$iv2 = Float.floatToRawIntBits(slot);
                    long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
                    f = 0.0f;
                    i = 2;
                    DrawScope.drawRect-n-J9OG0$default($this$Canvas, $highlight, j, Size.constructor-impl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, HangDetector.STALL_STACK_DEPTH, (Object) null);
                } else {
                    f = f2;
                    i = i2;
                }
                long total = b.getTokens().getTotal();
                if (total != 0) {
                    long arg0$iv3 = $this$Canvas.getSize-NH-jbRc();
                    int bits$iv$iv$iv3 = (int) (arg0$iv3 & 4294967295L);
                    float top = Float.intBitsToFloat(bits$iv$iv$iv3);
                    if ($peak > 0) {
                        long arg0$iv4 = $this$Canvas.getSize-NH-jbRc();
                        int bits$iv$iv$iv4 = (int) (arg0$iv4 & 4294967295L);
                        fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv4) / $peak;
                    } else {
                        fIntBitsToFloat = f;
                    }
                    float scale = fIntBitsToFloat;
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to(Long.valueOf(b.getTokens().getInput()), Color.box-impl($colors.m675getInput0d7_KjU()));
                    pairArr[1] = TuplesKt.to(Long.valueOf(b.getTokens().getCacheWrite()), Color.box-impl($colors.m674getCacheWrite0d7_KjU()));
                    pairArr[i] = TuplesKt.to(Long.valueOf(b.getTokens().getCacheRead()), Color.box-impl($colors.m673getCacheRead0d7_KjU()));
                    pairArr[3] = TuplesKt.to(Long.valueOf(b.getTokens().getOutput()), Color.box-impl($colors.m676getOutput0d7_KjU()));
                    float top2 = top;
                    for (Pair pair : CollectionsKt.listOf(pairArr)) {
                        long value = ((Number) pair.component1()).longValue();
                        long color = ((Color) pair.component2()).unbox-impl();
                        float h = value * scale;
                        if (h > f) {
                            float y$iv = top2 - h;
                            long v1$iv$iv3 = Float.floatToRawIntBits(left);
                            long v2$iv$iv3 = Float.floatToRawIntBits(y$iv);
                            long v1$iv$iv4 = Offset.constructor-impl((v1$iv$iv3 << 32) | (v2$iv$iv3 & 4294967295L));
                            long v1$iv$iv5 = Float.floatToRawIntBits(barW);
                            long v2$iv$iv4 = Float.floatToRawIntBits(h);
                            DrawScope.drawRect-n-J9OG0$default($this$Canvas, color, v1$iv$iv4, Size.constructor-impl((v1$iv$iv5 << 32) | (v2$iv$iv4 & 4294967295L)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, HangDetector.STALL_STACK_DEPTH, (Object) null);
                            top2 -= h;
                        }
                    }
                } else if ($granularity != UsageGranularity.HOUR && barW >= 4.0f) {
                    long v1$iv$iv6 = Float.floatToRawIntBits(left);
                    long v2$iv$iv5 = Float.floatToRawIntBits(0.0f);
                    long v1$iv$iv7 = Offset.constructor-impl((v1$iv$iv6 << 32) | (v2$iv$iv5 & 4294967295L));
                    long arg0$iv5 = $this$Canvas.getSize-NH-jbRc();
                    int bits$iv$iv$iv5 = (int) (arg0$iv5 & 4294967295L);
                    float height$iv2 = Float.intBitsToFloat(bits$iv$iv$iv5);
                    long v1$iv$iv8 = Float.floatToRawIntBits(barW);
                    long v2$iv$iv6 = Float.floatToRawIntBits(height$iv2);
                    long v1$iv$iv9 = Size.constructor-impl((v1$iv$iv8 << 32) | (v2$iv$iv6 & 4294967295L));
                    long v1$iv$iv10 = Float.floatToRawIntBits(3.0f);
                    long v2$iv$iv7 = Float.floatToRawIntBits(3.0f);
                    DrawScope.drawRoundRect-u-Aw5IA$default($this$Canvas, $placeholder, v1$iv$iv7, v1$iv$iv9, CornerRadius.constructor-impl((v1$iv$iv10 << 32) | (v2$iv$iv7 & 4294967295L)), new Stroke(1.0f, 0.0f, 0, 0, dash, 14, (DefaultConstructorMarker) null), 0.0f, (ColorFilter) null, 0, 224, (Object) null);
                }
                index$iv = index$iv2;
                f2 = f;
                i2 = i;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DimensionBar(final UsageGroupBy groupBy, final boolean merge, final Function1<? super UsageGroupBy, Unit> function1, final Function1<? super Boolean, Unit> function2, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1478059007);
        ComposerKt.sourceInformation($composer3, "C(DimensionBar)527@24313L1078:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(groupBy) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(merge) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1478059007, $dirty2, -1, "com.openminis.app.ui.settings.DimensionBar (UsageStatsScreen.kt:526)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(24), Dp.constructor-impl(16), 0.0f, 8, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$DimensionBar_u24lambda_u2462 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1135029185, "C532@24652L374,532@24600L426:UsageStatsScreen.kt#jsbuih");
            List dims = CollectionsKt.listOf(new Pair[]{TuplesKt.to(UsageGroupBy.PROVIDER, Integer.valueOf(R.string.usage_dim_provider)), TuplesKt.to(UsageGroupBy.MODEL, Integer.valueOf(R.string.usage_dim_model))});
            SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(RowScope.weight$default($this$DimensionBar_u24lambda_u2462, Modifier.Companion, 1.0f, false, 2, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(1731465976, true, new UsageStatsScreenKt$DimensionBar$1$1(dims, groupBy, function1), $composer3, 54), $composer3, 384, 2);
            $composer3.startReplaceGroup(794687601);
            ComposerKt.sourceInformation($composer3, "543@25084L29,544@25131L43,544@25198L10,544@25242L11,544@25126L145,545@25284L28,546@25325L50");
            if (groupBy == UsageGroupBy.MODEL) {
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_merge_models, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer3, 6);
                $composer2 = $composer3;
                SwitchKt.Switch(merge, function2, (Modifier) null, (Function2) null, false, (SwitchColors) null, (MutableInteractionSource) null, $composer2, (($dirty2 >> 3) & 14) | (($dirty2 >> 6) & 112), 124);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.DimensionBar$lambda$63(groupBy, merge, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupList(final UsageReport r, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(185173251);
        ComposerKt.sourceInformation($composer3, "C(GroupList)554@25502L43,556@25623L37,557@25722L537,557@25665L594:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(r) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(185173251, $dirty2, -1, "com.openminis.app.ui.settings.GroupList (UsageStatsScreen.kt:552)");
            }
            long total = r.getTotals().getTokens().getTotal();
            $composer3.startReplaceGroup(-717917791);
            ComposerKt.sourceInformation($composer3, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(r);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = UsageDisplay.fold$default(UsageDisplay.INSTANCE, r.getGroups(), 0, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            UsageDisplay.Folded folded = (UsageDisplay.Folded) it$iv;
            $composer3.endReplaceGroup();
            boolean byModel = r.getQuery().getGroupBy() == UsageGroupBy.MODEL;
            $composer3.startReplaceGroup(-717913925);
            ComposerKt.sourceInformation($composer3, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(r);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState otherOpen$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            SettingsComponentsKt.SettingsSection(null, null, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(0), 0.0f, 0.0f, 13, (Object) null), ComposableLambdaKt.rememberComposableLambda(-460369817, true, new C01491(folded, total, otherOpen$delegate, byModel, r), $composer3, 54), $composer3, 3456, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda25
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.GroupList$lambda$68(r, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.UsageStatsScreenKt$GroupList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: UsageStatsScreen.kt */
    @Metadata(k = LaunchCycleBeacon.RESTART_COUNT_FORCE_HOME_THRESHOLD, mv = {2, BrowserTabPool.MIN_IDLE_TIMEOUT_MINUTES, 0}, xi = 48)
    static final class C01491 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ boolean $byModel;
        final /* synthetic */ UsageDisplay.Folded $folded;
        final /* synthetic */ MutableState<Boolean> $otherOpen$delegate;
        final /* synthetic */ UsageReport $r;
        final /* synthetic */ long $total;

        C01491(UsageDisplay.Folded folded, long j, MutableState<Boolean> mutableState, boolean z, UsageReport usageReport) {
            this.$folded = folded;
            this.$total = j;
            this.$otherOpen$delegate = mutableState;
            this.$byModel = z;
            this.$r = usageReport;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C*564@26174L77:UsageStatsScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-460369817, $changed, -1, "com.openminis.app.ui.settings.GroupList.<anonymous> (UsageStatsScreen.kt:558)");
                }
                Iterable rows = this.$folded.getTop();
                $composer.startReplaceGroup(-843975695);
                ComposerKt.sourceInformation($composer, "*559@25782L75");
                Iterable $this$forEach$iv = rows;
                long j = this.$total;
                boolean z = this.$byModel;
                UsageReport usageReport = this.$r;
                for (Object element$iv : $this$forEach$iv) {
                    UsageGroup g = (UsageGroup) element$iv;
                    UsageStatsScreenKt.GroupRow(g, j, z, !usageReport.getQuery().getExactModelId(), true, $composer, 24576);
                    usageReport = usageReport;
                    z = z;
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-843972280);
                ComposerKt.sourceInformation($composer, "561@25975L26,561@25912L89,*562@26056L75");
                if (!this.$folded.getRest().isEmpty()) {
                    int size = this.$folded.getRest().size();
                    long restTotal = this.$folded.getRestTotal();
                    long j2 = this.$total;
                    boolean zGroupList$lambda$66 = UsageStatsScreenKt.GroupList$lambda$66(this.$otherOpen$delegate);
                    $composer.startReplaceGroup(-843969105);
                    ComposerKt.sourceInformation($composer, "CC(remember):UsageStatsScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(this.$otherOpen$delegate);
                    final MutableState<Boolean> mutableState = this.$otherOpen$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$GroupList$1$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return UsageStatsScreenKt.C01491.invoke$lambda$2$lambda$1(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    UsageStatsScreenKt.OtherRow(size, restTotal, j2, zGroupList$lambda$66, (Function0) it$iv, $composer, 0);
                    if (UsageStatsScreenKt.GroupList$lambda$66(this.$otherOpen$delegate)) {
                        Iterable $this$forEach$iv2 = this.$folded.getRest();
                        long j3 = this.$total;
                        boolean z2 = this.$byModel;
                        UsageReport usageReport2 = this.$r;
                        for (Object element$iv2 : $this$forEach$iv2) {
                            UsageGroup g2 = (UsageGroup) element$iv2;
                            UsageStatsScreenKt.GroupRow(g2, j3, z2, !usageReport2.getQuery().getExactModelId(), true, $composer, 24576);
                            usageReport2 = usageReport2;
                            z2 = z2;
                        }
                    }
                }
                $composer.endReplaceGroup();
                UsageGroup it = this.$folded.getUnknown();
                if (it != null) {
                    UsageStatsScreenKt.GroupRow(it, this.$total, this.$byModel, !this.$r.getQuery().getExactModelId(), false, $composer, 24576);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState $otherOpen$delegate) {
            UsageStatsScreenKt.GroupList$lambda$67($otherOpen$delegate, !UsageStatsScreenKt.GroupList$lambda$66($otherOpen$delegate));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GroupList$lambda$66(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupList$lambda$67(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final String groupTitle(UsageGroup g, boolean byModel, Composer $composer, int $changed) {
        String strProviderDisplayName;
        $composer.startReplaceGroup(-1831478507);
        ComposerKt.sourceInformation($composer, "C(groupTitle)P(1):UsageStatsScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1831478507, $changed, -1, "com.openminis.app.ui.settings.groupTitle (UsageStatsScreen.kt:569)");
        }
        if (byModel && Intrinsics.areEqual(g.getKey(), "")) {
            $composer.startReplaceGroup(1836454860);
            ComposerKt.sourceInformation($composer, "570@26408L44");
            strProviderDisplayName = StringResources_androidKt.stringResource(R.string.usage_unknown_model, $composer, 0);
            $composer.endReplaceGroup();
        } else if (byModel) {
            $composer.startReplaceGroup(1095584466);
            $composer.endReplaceGroup();
            strProviderDisplayName = g.getLabel();
            if (strProviderDisplayName == null) {
                strProviderDisplayName = g.getKey();
            }
        } else if (Intrinsics.areEqual(g.getKey(), "unknown")) {
            $composer.startReplaceGroup(1836458991);
            ComposerKt.sourceInformation($composer, "572@26537L47");
            strProviderDisplayName = StringResources_androidKt.stringResource(R.string.usage_unknown_provider, $composer, 0);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(1836460890);
            $composer.endReplaceGroup();
            strProviderDisplayName = providerDisplayName(g.getKey());
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strProviderDisplayName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupRow(final UsageGroup g, final long reportTotal, final boolean byModel, final boolean merged, final boolean divider, Composer $composer, final int $changed) {
        int i;
        String subtitle;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer2;
        Function0 factory$iv$iv$iv3;
        int $dirty;
        Composer $composer3 = $composer.startRestartGroup(-1306931642);
        ComposerKt.sourceInformation($composer3, "C(GroupRow)P(2,4!1,3)578@26769L41,585@27107L3171:UsageStatsScreen.kt#jsbuih");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changedInstance(g) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(reportTotal) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(byModel) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changed(merged) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changed(divider) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $dirty = $dirty3;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1306931642, $dirty3, -1, "com.openminis.app.ui.settings.GroupRow (UsageStatsScreen.kt:577)");
            }
            String key = g.getKey();
            $composer3.startReplaceGroup(-1679176181);
            ComposerKt.sourceInformation($composer3, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(key);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState expanded$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            Double share = UsageDisplay.INSTANCE.share(g.getTokens().getTotal(), reportTotal);
            if (byModel) {
                $composer3.startReplaceGroup(-514715363);
                ComposerKt.sourceInformation($composer3, "581@26917L83");
                String strPluralStringResource = StringResources_androidKt.pluralStringResource(R.plurals.usage_n_providers, g.getProviderCount(), new Object[]{Integer.valueOf(g.getProviderCount())}, $composer3, 0);
                $composer3.endReplaceGroup();
                subtitle = strPluralStringResource;
                i = 0;
            } else {
                $composer3.startReplaceGroup(-514611482);
                ComposerKt.sourceInformation($composer3, "583@27022L74");
                i = 0;
                String strPluralStringResource2 = StringResources_androidKt.pluralStringResource(R.plurals.usage_n_models, g.getModelCount(), new Object[]{Integer.valueOf(g.getModelCount())}, $composer3, 0);
                $composer3.endReplaceGroup();
                subtitle = strPluralStringResource2;
            }
            int $changed$iv = i;
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            int i2 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int $changed2 = (($changed$iv >> 6) & 112) | 6;
            ColumnScope $this$GroupRow_u24lambda_u2476 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 249101334, "C587@27178L24,586@27124L1789,616@28961L1277,616@28922L1316:UsageStatsScreen.kt#jsbuih");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer3.startReplaceGroup(-1931628519);
            ComposerKt.sourceInformation($composer3, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(expanded$delegate);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return UsageStatsScreenKt.GroupRow$lambda$76$lambda$73$lambda$72(expanded$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv2, 15, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            $composer2 = $composer3;
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1002270918, "C589@27274L1179,609@28466L29,610@28508L22:UsageStatsScreen.kt#jsbuih");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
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
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope $this$GroupRow_u24lambda_u2476_u24lambda_u2475_u24lambda_u2474 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1071375043, "C591@27370L22,592@27436L10,590@27344L285,597@27646L28,598@27728L10,598@27772L11,598@27691L124,599@27832L27,600@27940L10,600@27876L85,601@27978L28,602@28079L10,602@28123L11,602@28023L129,606@28373L11,603@28169L270:UsageStatsScreen.kt#jsbuih");
            $dirty = $dirty3;
            TextKt.Text--4IGK_g(groupTitle(g, byModel, $composer3, ($dirty3 & 14) | (($dirty3 >> 3) & 112)), $this$GroupRow_u24lambda_u2476_u24lambda_u2475_u24lambda_u2474.weight(Modifier.Companion, 1.0f, false), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 3120, 55292);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
            TextKt.Text--4IGK_g(subtitle, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 3072, 57338);
            SpacerKt.Spacer(RowScope.weight$default($this$GroupRow_u24lambda_u2476_u24lambda_u2475_u24lambda_u2474, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
            TextKt.Text--4IGK_g(UsageDisplay.INSTANCE.tokens(g.getTokens().getTotal()), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 0, 65534);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
            TextKt.Text--4IGK_g(UsageDisplay.INSTANCE.percent(share), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
            IconKt.Icon-ww6aTOc(GroupRow$lambda$70(expanded$delegate) ? ExpandMoreKt.getExpandMore(Icons.INSTANCE.getDefault()) : KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 48, 4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
            ShareBar(share != null ? share.doubleValue() : 0.0d, $composer3, 0);
            $composer3.startReplaceGroup(1279299004);
            ComposerKt.sourceInformation($composer3, "613@28700L51,613@28775L10,613@28819L11,613@28695L194");
            if (byModel && Intrinsics.areEqual(g.getKey(), "")) {
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_attr_unknown_session, $composer3, 0), PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 48, 0, 65528);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            AnimatedVisibilityKt.AnimatedVisibility($this$GroupRow_u24lambda_u2476, GroupRow$lambda$70(expanded$delegate), (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(1683858232, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$GroupRow$1$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((AnimatedVisibilityScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedVisibilityScope $this$AnimatedVisibility, Composer $composer4, int $changed3) {
                    Function0 factory$iv$iv$iv7;
                    Intrinsics.checkNotNullParameter($this$AnimatedVisibility, "$this$AnimatedVisibility");
                    ComposerKt.sourceInformation($composer4, "C617@28975L1253:UsageStatsScreen.kt#jsbuih");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1683858232, $changed3, -1, "com.openminis.app.ui.settings.GroupRow.<anonymous>.<anonymous> (UsageStatsScreen.kt:617)");
                    }
                    Modifier modifier$iv3 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(32), 0.0f, Dp.constructor-impl(16), Dp.constructor-impl(12), 2, (Object) null);
                    UsageGroup usageGroup = g;
                    boolean z = byModel;
                    boolean z2 = merged;
                    int $changed$iv2 = 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv4 = (6 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                    Function0 factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv8;
                        $composer4.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv8;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer4);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv4);
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                    int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                    int i8 = 0;
                    ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i9 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1069669020, "C629@29665L49,629@29655L97,630@29779L48,630@29769L100,631@29896L52,631@29886L105,632@30018L44,632@30008L93,633@30128L52,633@30118L96:UsageStatsScreen.kt#jsbuih");
                    $composer4.startReplaceGroup(-727243133);
                    ComposerKt.sourceInformation($composer4, "*619@29116L22,619@29106L70");
                    Iterator it = usageGroup.getChildren().iterator();
                    while (it.hasNext()) {
                        UsageGroup c = (UsageGroup) it.next();
                        UsageStatsScreenKt.DetailRow(UsageStatsScreenKt.childTitle(c, z, $composer4, 0), UsageDisplay.INSTANCE.tokens(c.getTokens().getTotal()), $composer4, 0);
                        it = it;
                        $changed$iv$iv$iv4 = $changed$iv$iv$iv4;
                        $changed$iv2 = $changed$iv2;
                        i8 = i8;
                    }
                    $composer4.endReplaceGroup();
                    $composer4.startReplaceGroup(-727238070);
                    ComposerKt.sourceInformation($composer4, "623@29311L72,624@29431L10,625@29499L11,622@29281L339");
                    if (z && z2 && !usageGroup.getRawIds().isEmpty()) {
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_raw_ids_fmt, new Object[]{CollectionsKt.joinToString$default(usageGroup.getRawIds(), " · ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)}, $composer4, 0), PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4), 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 48, 0, 65528);
                    }
                    $composer4.endReplaceGroup();
                    UsageStatsScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.usage_detail_fresh_input, $composer4, 0), UsageDisplay.INSTANCE.tokens(usageGroup.getTokens().getInput()), $composer4, 0);
                    UsageStatsScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.usage_detail_cache_read, $composer4, 0), UsageDisplay.INSTANCE.tokens(usageGroup.getTokens().getCacheRead()), $composer4, 0);
                    UsageStatsScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.usage_detail_cache_creation, $composer4, 0), UsageDisplay.INSTANCE.tokens(usageGroup.getTokens().getCacheWrite()), $composer4, 0);
                    UsageStatsScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.usage_detail_output, $composer4, 0), UsageDisplay.INSTANCE.tokens(usageGroup.getTokens().getOutput()), $composer4, 0);
                    UsageStatsScreenKt.DetailRow(StringResources_androidKt.stringResource(R.string.usage_detail_cache_hit_rate, $composer4, 0), UsageDisplay.INSTANCE.percent(usageGroup.getHitRate()), $composer4, 0);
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
            }, $composer3, 54), $composer3, ($changed2 & 14) | 1572864, 30);
            $composer3.startReplaceGroup(-1931530310);
            ComposerKt.sourceInformation($composer3, "636@30260L12");
            if (divider) {
                RowDivider($composer3, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.GroupRow$lambda$77(g, reportTotal, byModel, merged, divider, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean GroupRow$lambda$70(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void GroupRow$lambda$71(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupRow$lambda$76$lambda$73$lambda$72(MutableState $expanded$delegate) {
        GroupRow$lambda$71($expanded$delegate, !GroupRow$lambda$70($expanded$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String childTitle(UsageGroup c, boolean byModel, Composer $composer, int $changed) {
        String label;
        $composer.startReplaceGroup(803026802);
        ComposerKt.sourceInformation($composer, "C(childTitle)P(1):UsageStatsScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(803026802, $changed, -1, "com.openminis.app.ui.settings.childTitle (UsageStatsScreen.kt:641)");
        }
        if (byModel && Intrinsics.areEqual(c.getKey(), "unknown")) {
            $composer.startReplaceGroup(-1357655726);
            ComposerKt.sourceInformation($composer, "642@30430L47");
            label = StringResources_androidKt.stringResource(R.string.usage_unknown_provider, $composer, 0);
            $composer.endReplaceGroup();
        } else if (byModel) {
            $composer.startReplaceGroup(-1357653731);
            $composer.endReplaceGroup();
            label = providerDisplayName(c.getKey());
        } else if (Intrinsics.areEqual(c.getKey(), "removed")) {
            $composer.startReplaceGroup(-1357651181);
            ComposerKt.sourceInformation($composer, "644@30572L48");
            label = StringResources_androidKt.stringResource(R.string.usage_removed_instances, $composer, 0);
            $composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(c.getKey(), "unrecorded")) {
            $composer.startReplaceGroup(-1357647854);
            ComposerKt.sourceInformation($composer, "645@30676L47");
            label = StringResources_androidKt.stringResource(R.string.usage_instance_unknown, $composer, 0);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(862648047);
            $composer.endReplaceGroup();
            label = c.getLabel();
            if (label == null) {
                label = c.getKey();
            }
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OtherRow(final int count, final long value, final long reportTotal, final boolean open, final Function0<Unit> function0, Composer $composer, final int $changed) {
        int $dirty;
        Composer $composer2;
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Composer $composer3 = $composer.startRestartGroup(275396142);
        ComposerKt.sourceInformation($composer3, "C(OtherRow)P(!1,4,3,2)652@30931L1077:UsageStatsScreen.kt#jsbuih");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(count) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(value) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(reportTotal) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changed(open) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 16384 : ResourceWatermark.TASK_SCAN_CAP;
        }
        int $dirty3 = $dirty2;
        if (($dirty3 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $dirty = $dirty3;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(275396142, $dirty3, -1, "com.openminis.app.ui.settings.OtherRow (UsageStatsScreen.kt:650)");
            }
            Double share = UsageDisplay.INSTANCE.share(value, reportTotal);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, $i$f$Column);
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            $dirty = $dirty3;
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
                $composer3.createNode(factory$iv$iv$iv3);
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
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 917685973, "C653@30948L1033,669@31990L12:UsageStatsScreen.kt#jsbuih");
            Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(16), Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            $composer2 = $composer3;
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
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 585335535, "C654@31070L824,666@31907L29,667@31949L22:UsageStatsScreen.kt#jsbuih");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.Companion;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i6 = ((384 >> 6) & 112) | 6;
            RowScope $this$OtherRow_u24lambda_u2480_u24lambda_u2479_u24lambda_u2478 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1081387793, "C655@31145L47,655@31216L10,655@31140L129,656@31286L27,657@31385L10,657@31330L76,658@31423L28,659@31524L10,659@31568L11,659@31468L129,663@31814L11,660@31614L266:UsageStatsScreen.kt#jsbuih");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_other_fmt, new Object[]{Integer.valueOf(count)}, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 196608, 0, 65502);
            SpacerKt.Spacer(RowScope.weight$default($this$OtherRow_u24lambda_u2480_u24lambda_u2479_u24lambda_u2478, Modifier.Companion, 1.0f, false, 2, (Object) null), $composer3, 0);
            TextKt.Text--4IGK_g(UsageDisplay.INSTANCE.tokens(value), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyLarge(), $composer3, 0, 0, 65534);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer3, 6);
            TextKt.Text--4IGK_g(UsageDisplay.INSTANCE.percent(share), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
            IconKt.Icon-ww6aTOc(open ? ExpandMoreKt.getExpandMore(Icons.INSTANCE.getDefault()) : KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, (Modifier) null, Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), $composer3, 48, 4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer3, 6);
            ShareBar(share != null ? share.doubleValue() : 0.0d, $composer3, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            RowDivider($composer3, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda29
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.OtherRow$lambda$81(count, value, reportTotal, open, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ShareBar(final double share, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(346092862);
        ComposerKt.sourceInformation($composer2, "C(ShareBar)675@32092L11,676@32148L11,677@32248L248,677@32172L324:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(share) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(346092862, $dirty2, -1, "com.openminis.app.ui.settings.ShareBar (UsageStatsScreen.kt:674)");
            }
            final long track = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU();
            final long fill = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU();
            Modifier modifierClip = ClipKt.clip(SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(4)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(2)));
            $composer2.startReplaceGroup(-469690797);
            ComposerKt.sourceInformation($composer2, "CC(remember):UsageStatsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(track) | (($dirty2 & 14) == 4) | $composer2.changed(fill);
            Object value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda8
                    public final Object invoke(Object obj) {
                        return UsageStatsScreenKt.ShareBar$lambda$83$lambda$82(track, share, fill, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierClip, (Function1) value$iv, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.ShareBar$lambda$84(share, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShareBar$lambda$83$lambda$82(long $track, double $share, long $fill, DrawScope $this$Canvas) {
        float w;
        Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
        DrawScope.drawRect-n-J9OG0$default($this$Canvas, $track, 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126, (Object) null);
        if ($share > 0.0d) {
            long arg0$iv = $this$Canvas.getSize-NH-jbRc();
            int bits$iv$iv$iv = (int) (arg0$iv >> 32);
            float fIntBitsToFloat = Float.intBitsToFloat(bits$iv$iv$iv) * ((float) $share);
            long arg0$iv2 = $this$Canvas.getSize-NH-jbRc();
            int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
            w = RangesKt.coerceAtLeast(fIntBitsToFloat, Float.intBitsToFloat(bits$iv$iv$iv2));
        } else {
            w = 0.0f;
        }
        long arg0$iv3 = $this$Canvas.getSize-NH-jbRc();
        int bits$iv$iv$iv3 = (int) (arg0$iv3 & 4294967295L);
        float height$iv = Float.intBitsToFloat(bits$iv$iv$iv3);
        long v1$iv$iv = Float.floatToRawIntBits(w);
        long v2$iv$iv = Float.floatToRawIntBits(height$iv);
        DrawScope.drawRect-n-J9OG0$default($this$Canvas, $fill, 0L, Size.constructor-impl((v2$iv$iv & 4294967295L) | (v1$iv$iv << 32)), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 122, (Object) null);
        return Unit.INSTANCE;
    }

    private static final void RowDivider(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1536966274);
        ComposerKt.sourceInformation($composer2, "C(RowDivider)689@32669L11,687@32543L179:UsageStatsScreen.kt#jsbuih");
        if ($changed == 0 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1536966274, $changed, -1, "com.openminis.app.ui.settings.RowDivider (UsageStatsScreen.kt:686)");
            }
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16), 0.0f, Dp.constructor-impl(14), 0.0f, 10, (Object) null), Dp.constructor-impl((float) 0.5d)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda23
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.RowDivider$lambda$85($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DetailRow(final String label, final String value, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(270782022);
        ComposerKt.sourceInformation($composer3, "C(DetailRow)695@32796L323:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(value) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(270782022, $dirty2, -1, "com.openminis.app.ui.settings.DetailRow (UsageStatsScreen.kt:694)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(3), 1, (Object) null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((54 >> 6) & 112) | 6;
            RowScope $this$DetailRow_u24lambda_u2486 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -303373001, "C696@32944L10,696@32988L11,696@32910L139,697@33092L10,697@33058L55:UsageStatsScreen.kt#jsbuih");
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(label, RowScope.weight$default($this$DetailRow_u24lambda_u2486, Modifier.Companion, 1.0f, false, 2, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, $dirty2 & 14, 0, 65528);
            TextKt.Text--4IGK_g(value, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, ($dirty2 >> 3) & 14, 0, 65534);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda21
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.DetailRow$lambda$87(label, value, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EmptyState(final ColumnScope $this$EmptyState, final String message, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(2080957130);
        ComposerKt.sourceInformation($composer2, "C(EmptyState)705@33318L449,705@33302L465:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(message) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 145) != 144 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2080957130, $dirty2, -1, "com.openminis.app.ui.settings.EmptyState (UsageStatsScreen.kt:704)");
            }
            SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(1348476206, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt.EmptyState.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$SettingsSection, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                    ComposerKt.sourceInformation($composer3, "C706@33328L433:UsageStatsScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1348476206, $changed2, -1, "com.openminis.app.ui.settings.EmptyState.<anonymous> (UsageStatsScreen.kt:706)");
                        }
                        Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24));
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                        String str = message;
                        Function0<Unit> function1 = function0;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                        int $changed$iv$iv = (390 << 3) & 112;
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
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((390 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1311820316, "C707@33477L10,707@33522L11,707@33441L110:UsageStatsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65530);
                        $composer3.startReplaceGroup(-596502300);
                        ComposerKt.sourceInformation($composer3, "709@33605L30,710@33652L85");
                        if (function1 != null) {
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                            ButtonKt.OutlinedButton(function1, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$UsageStatsScreenKt.INSTANCE.m491getLambda3$app_githubDebug(), $composer3, 805306368, 510);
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
            }, $composer2, 54), $composer2, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda28
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.EmptyState$lambda$88($this$EmptyState, message, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ErrorState(final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1101257134);
        ComposerKt.sourceInformation($composer2, "C(ErrorState)718@33849L362,718@33833L378:UsageStatsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1101257134, $dirty2, -1, "com.openminis.app.ui.settings.ErrorState (UsageStatsScreen.kt:717)");
            }
            SettingsComponentsKt.SettingsSection(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1136324150, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt.ErrorState.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$SettingsSection, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                    ComposerKt.sourceInformation($composer3, "C719@33859L346:UsageStatsScreen.kt#jsbuih");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1136324150, $changed2, -1, "com.openminis.app.ui.settings.ErrorState.<anonymous> (UsageStatsScreen.kt:719)");
                        }
                        Modifier modifier$iv = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(24));
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
                        Function0<Unit> function1 = function0;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                        int $changed$iv$iv = (390 << 3) & 112;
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
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((390 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 574608822, "C720@33977L36,720@34037L10,720@33972L87,721@34072L30,722@34115L80:UsageStatsScreen.kt#jsbuih");
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.usage_error, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65534);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer3, 6);
                        ButtonKt.OutlinedButton(function1, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$UsageStatsScreenKt.INSTANCE.m492getLambda4$app_githubDebug(), $composer3, 805306368, 510);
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
            }, $composer2, 54), $composer2, 3072, 7);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.ErrorState$lambda$89(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Footer(Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-491306682);
        ComposerKt.sourceInformation($composer2, "C(Footer)729@34254L308:UsageStatsScreen.kt#jsbuih");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-491306682, $changed, -1, "com.openminis.app.ui.settings.Footer (UsageStatsScreen.kt:728)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -755403331, "C:UsageStatsScreen.kt#jsbuih");
            $composer2.startReplaceGroup(-578557178);
            ComposerKt.sourceInformation($composer2, "*731@34429L20,731@34473L10,731@34517L11,731@34424L122");
            Iterator it = CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.string.usage_note_retained), Integer.valueOf(R.string.usage_note_background)}).iterator();
            while (it.hasNext()) {
                int note = ((Number) it.next()).intValue();
                Iterator it2 = it;
                String strStringResource = StringResources_androidKt.stringResource(note, $composer2, 0);
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                int note2 = MaterialTheme.$stable;
                TextKt.Text--4IGK_g(strStringResource, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, materialTheme.getTypography($composer2, note2).getBodySmall(), $composer2, 0, 0, 65530);
                it = it2;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.UsageStatsScreenKt$$ExternalSyntheticLambda24
                public final Object invoke(Object obj, Object obj2) {
                    return UsageStatsScreenKt.Footer$lambda$91($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
