package com.omegabot.ui;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.ChevronRightKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.SwipeToDismissBoxKt;
import androidx.compose.material3.SwipeToDismissBoxState;
import androidx.compose.material3.SwipeToDismissBoxValue;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.pulltorefresh.PullToRefreshKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.Navigator;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.omegabot.core.OmegaPlanner;
import com.omegabot.core.Plan;
import com.omegabot.core.PlanState;
import com.omegabot.core.PlanStep;
import com.omegabot.core.StepStatus;
import com.openminis.app.mibot.queue.TaskRun;
import com.openminis.app.mibot.queue.TaskRunQueue;
import com.openminis.app.mibot.queue.TaskRunState;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: OmegaShell.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\u001a\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e\u001a*\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0013\b\u0002\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001a4\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0013H\u0003¢\u0006\u0002\u0010\u001c\u001a\u0015\u0010\u001d\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u000e\u001a\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002\u001aE\u0010#\u001a\u00020\u00032\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010%\u001a\u00020&2\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00030'¢\u0006\u0002\b\u0013¢\u0006\u0002\b)H\u0003¢\u0006\u0002\u0010*\u001a\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0002\u001a\u0010\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u000201H\u0002\u001a\u0015\u00102\u001a\u00020\u00032\u0006\u00100\u001a\u00020,H\u0007¢\u0006\u0002\u00103\u001a%\u00104\u001a\u00020\u00032\f\u00105\u001a\b\u0012\u0004\u0012\u000207062\b\b\u0002\u0010%\u001a\u00020&H\u0007¢\u0006\u0002\u00108\"\u001f\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0013\u0010\u0006\u001a\u00020\u0007¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\t\"\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069²\u0006\n\u0010:\u001a\u00020;X\u008a\u008e\u0002²\u0006\n\u0010<\u001a\u00020=X\u008a\u008e\u0002²\u0006\n\u0010>\u001a\u00020=X\u008a\u008e\u0002²\u0006\n\u0010?\u001a\u00020=X\u008a\u008e\u0002²\u0006\n\u0010@\u001a\u00020=X\u008a\u0084\u0002²\u0006\n\u0010A\u001a\u00020=X\u008a\u0084\u0002²\u0006\n\u0010B\u001a\u00020=X\u008a\u0084\u0002²\u0006\n\u0010C\u001a\u00020=X\u008a\u0084\u0002²\u0006\f\u0010D\u001a\u0004\u0018\u00010\u0011X\u008a\u0084\u0002²\u0006\n\u0010E\u001a\u00020FX\u008a\u0084\u0002²\u0006\n\u0010G\u001a\u00020=X\u008a\u0084\u0002²\u0006\u0016\u0010H\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020;0IX\u008a\u0084\u0002²\u0006\u0010\u0010J\u001a\b\u0012\u0004\u0012\u00020\"06X\u008a\u0084\u0002²\u0006\u0010\u0010K\u001a\b\u0012\u0004\u0012\u00020.06X\u008a\u0084\u0002²\u0006\f\u0010L\u001a\u0004\u0018\u00010\u0011X\u008a\u0084\u0002²\u0006\n\u0010M\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010N\u001a\u00020=X\u008a\u0084\u0002²\u0006\f\u0010O\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002²\u0006\n\u0010P\u001a\u00020QX\u008a\u0084\u0002²\u0006\u0010\u0010R\u001a\b\u0012\u0004\u0012\u00020\"06X\u008a\u0084\u0002²\u0006\u0010\u0010S\u001a\b\u0012\u0004\u0012\u00020.06X\u008a\u0084\u0002²\u0006\u0010\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00110UX\u008a\u0084\u0002²\u0006\n\u0010V\u001a\u00020=X\u008a\u008e\u0002"}, d2 = {"LocalOmegaTabBack", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lkotlin/Function0;", "", "getLocalOmegaTabBack", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "OmegaNavBarHeight", "Landroidx/compose/ui/unit/Dp;", "getOmegaNavBarHeight", "()F", "F", "OmegaShell", "nav", "Landroidx/navigation/NavController;", "(Landroidx/navigation/NavController;Landroidx/compose/runtime/Composer;I)V", "OmegaTabHeader", ChatSearchUnits.TITLE, "", "actions", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "appScope", "Lkotlinx/coroutines/CoroutineScope;", "SwipeRow", RootControl.KEY_START, "Lcom/omegabot/ui/SwipeAct;", "end", "content", "(Lcom/omegabot/ui/SwipeAct;Lcom/omegabot/ui/SwipeAct;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TasksTab", "retryPlan", "ctx", "Landroid/content/Context;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/omegabot/core/Plan;", "TaskRowCard", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "runStepStatus", "Lcom/omegabot/core/StepStatus;", "r", "Lcom/openminis/app/mibot/queue/TaskRun;", "runStateLabel", "st", "Lcom/openminis/app/mibot/queue/TaskRunState;", "StatusDot", "(Lcom/omegabot/core/StepStatus;Landroidx/compose/runtime/Composer;I)V", "OmegaRowGroup", "rows", "", "Lcom/omegabot/ui/OmegaRowSpec;", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "tab", "", "drawer", "", "engineSheet", "postOpen", "inChat", "dbgChat", "dbgDrawer", "dbgEngine", "dbgRoute", "navStyle", "Lcom/omegabot/ui/OmegaNavStyle;", "tabBar", "badges", "", "plansForBadge", "runsForBadge", "realId", "homeSid", "menuDemo", "firstRowId", "drawerP", "", "plans", "runs", "hidden", "", "refreshing"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaShellKt {
    private static final ProvidableCompositionLocal<Function0<Unit>> LocalOmegaTabBack = CompositionLocalKt.staticCompositionLocalOf(new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda23
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OmegaShellKt.LocalOmegaTabBack$lambda$0();
        }
    });
    private static final float OmegaNavBarHeight = Dp.m7946constructorimpl(86);
    private static final CoroutineScope appScope = CoroutineScopeKt.MainScope();

    /* JADX INFO: compiled from: OmegaShell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[SwipeToDismissBoxValue.values().length];
            try {
                iArr[SwipeToDismissBoxValue.StartToEnd.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SwipeToDismissBoxValue.EndToStart.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TaskRunState.values().length];
            try {
                iArr2[TaskRunState.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr2[TaskRunState.HELD.ordinal()] = 2;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr2[TaskRunState.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[TaskRunState.DONE.ordinal()] = 4;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[StepStatus.values().length];
            try {
                iArr3[StepStatus.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr3[StepStatus.WAITING.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr3[StepStatus.DONE.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr3[StepStatus.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaRowGroup$lambda$96(List list, Modifier modifier, int i, int i2, Composer composer, int i3) {
        OmegaRowGroup(list, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaShell$lambda$57(NavController navController, int i, Composer composer, int i2) {
        OmegaShell(navController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaTabHeader$lambda$60(String str, Function2 function2, int i, int i2, Composer composer, int i3) {
        OmegaTabHeader(str, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusDot$lambda$91(StepStatus stepStatus, int i, Composer composer, int i2) {
        StatusDot(stepStatus, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwipeRow$lambda$65(SwipeAct swipeAct, SwipeAct swipeAct2, Function2 function2, int i, Composer composer, int i2) {
        SwipeRow(swipeAct, swipeAct2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TaskRowCard$lambda$90(Function0 function0, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        TaskRowCard(function0, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TasksTab$lambda$87(NavController navController, int i, Composer composer, int i2) {
        TasksTab(navController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function0 LocalOmegaTabBack$lambda$0() {
        return null;
    }

    public static final ProvidableCompositionLocal<Function0<Unit>> getLocalOmegaTabBack() {
        return LocalOmegaTabBack;
    }

    public static final float getOmegaNavBarHeight() {
        return OmegaNavBarHeight;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:128:0x04be  */
    /* JADX WARN: Code duplicated, block: B:131:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:143:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:144:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:155:0x063a  */
    /* JADX WARN: Code duplicated, block: B:156:0x063d  */
    /* JADX WARN: Code duplicated, block: B:158:0x0640  */
    /* JADX WARN: Code duplicated, block: B:159:0x064d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0653  */
    /* JADX WARN: Code duplicated, block: B:162:0x0656  */
    /* JADX WARN: Code duplicated, block: B:166:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:167:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:170:0x0715  */
    /* JADX WARN: Code duplicated, block: B:176:0x0739  */
    /* JADX WARN: Code duplicated, block: B:183:0x076c  */
    /* JADX WARN: Code duplicated, block: B:190:0x079f  */
    /* JADX WARN: Code duplicated, block: B:192:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:195:0x07c1  */
    public static final void OmegaShell(NavController nav, Composer $composer, final int $changed) {
        MutableIntState tab$delegate;
        State tabBar$delegate;
        float barInset;
        Object it$iv;
        boolean invalid$iv;
        Object it$iv2;
        Object it$iv3;
        boolean invalid$iv2;
        Object it$iv4;
        float f;
        int i;
        boolean z;
        TweenSpec tweenSpecTween$default;
        long it;
        long jColor;
        final MutableIntState tab$delegate2;
        Composer $composer2;
        final NavController navController;
        boolean invalid$iv3;
        Object it$iv5;
        boolean invalid$iv4;
        Object it$iv6;
        boolean invalid$iv5;
        Object it$iv7;
        Intrinsics.checkNotNullParameter(nav, "nav");
        Composer $composer3 = $composer.startRestartGroup(1108699182);
        ComposerKt.sourceInformation($composer3, "C(OmegaShell)194@9141L7,195@9181L37,195@9164L54,196@9254L7,197@9297L25,197@9280L42,198@9363L25,198@9346L42,199@9426L25,199@9409L42,200@9512L24,200@9456L80,201@9573L20,201@9541L52,203@9735L16,204@9838L28,204@9756L110,205@9911L16,206@9956L439,206@9932L463,214@10421L197,214@10400L218,218@10644L118,218@10623L139,221@10811L16,222@10876L16,223@10923L100,223@10897L126,224@11066L16,225@11112L305,225@11087L330,232@11448L105,232@11422L131,233@11583L103,234@11727L16,236@11869L16,238@11985L16,239@12046L16,240@12087L34,240@12127L16,241@12192L309,241@12148L353,246@12541L16,247@12601L16,248@12649L12,249@12714L16,250@12753L42,251@12825L312,251@12800L337,258@13169L7,259@13228L139,262@13542L3854,262@13407L3989,336@17470L23,337@17523L54,338@17610L38,335@17428L231:OmegaShell.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(nav) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1108699182, $dirty2, -1, "com.omegabot.ui.OmegaShell (OmegaShell.kt:193)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            Object[] objArr = new Object[0];
            $composer3.startReplaceGroup(-302342861);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            Object it$iv8 = $composer3.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.OmegaShell$lambda$2$lambda$1();
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv8 = value$iv;
            }
            $composer3.endReplaceGroup();
            final MutableIntState tab$delegate3 = (MutableIntState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv8, $composer3, 48);
            ProvidableCompositionLocal<Boolean> localReduceMotion = OmegaSkinsKt.getLocalReduceMotion();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localReduceMotion);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            boolean reduce = ((Boolean) objConsume2).booleanValue();
            Object[] objArr2 = new Object[0];
            $composer3.startReplaceGroup(-302339161);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.OmegaShell$lambda$6$lambda$5();
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv9 = value$iv2;
            }
            $composer3.endReplaceGroup();
            MutableState drawer$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr2, (Function0) it$iv9, $composer3, 48);
            Object[] objArr3 = new Object[0];
            $composer3.startReplaceGroup(-302337049);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            Object it$iv10 = $composer3.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.OmegaShell$lambda$10$lambda$9();
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv10 = value$iv3;
            }
            $composer3.endReplaceGroup();
            final MutableState engineSheet$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr3, (Function0) it$iv10, $composer3, 48);
            Object[] objArr4 = new Object[0];
            $composer3.startReplaceGroup(-302335033);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            Object it$iv11 = $composer3.rememberedValue();
            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.OmegaShell$lambda$14$lambda$13();
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv11 = value$iv4;
            }
            $composer3.endReplaceGroup();
            final MutableState postOpen$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr4, (Function0) it$iv11, $composer3, 48);
            boolean z2 = (OmegaShell$lambda$3(tab$delegate3) == 0 || OmegaShell$lambda$7(drawer$delegate)) ? false : true;
            $composer3.startReplaceGroup(-302332282);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv6 = $composer3.changed(tab$delegate3);
            Object it$iv12 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.OmegaShell$lambda$18$lambda$17(tab$delegate3);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv12 = value$iv5;
            }
            $composer3.endReplaceGroup();
            BackHandlerKt.BackHandler(z2, (Function0) it$iv12, $composer3, 0, 0);
            boolean zOmegaShell$lambda$15 = OmegaShell$lambda$15(postOpen$delegate);
            $composer3.startReplaceGroup(-302330334);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv7 = $composer3.changed(postOpen$delegate);
            Object it$iv13 = $composer3.rememberedValue();
            if (invalid$iv7 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.OmegaShell$lambda$20$lambda$19(postOpen$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv6);
                it$iv13 = value$iv6;
            }
            $composer3.endReplaceGroup();
            BackHandlerKt.BackHandler(zOmegaShell$lambda$15, (Function0) it$iv13, $composer3, 0, 0);
            State inChat$delegate = SnapshotStateKt.collectAsState(OmegaHomeChat.INSTANCE.getInChat(), null, $composer3, 0, 1);
            boolean z3 = OmegaShell$lambda$3(tab$delegate3) == 0 && OmegaShell$lambda$21(inChat$delegate) && !OmegaShell$lambda$7(drawer$delegate) && !OmegaShell$lambda$11(engineSheet$delegate);
            $composer3.startReplaceGroup(-302321846);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            Object it$iv14 = $composer3.rememberedValue();
            if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.OmegaShell$lambda$23$lambda$22();
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                it$iv14 = value$iv7;
            }
            $composer3.endReplaceGroup();
            BackHandlerKt.BackHandler(z3, (Function0) it$iv14, $composer3, 48, 0);
            State dbgChat$delegate = SnapshotStateKt.collectAsState(OmegaShellDebug.INSTANCE.getOpenChat(), null, $composer3, 0, 1);
            Boolean boolValueOf = Boolean.valueOf(OmegaShell$lambda$24(dbgChat$delegate));
            $composer3.startReplaceGroup(-302317659);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv8 = $composer3.changed(dbgChat$delegate) | $composer3.changedInstance(ctx) | $composer3.changed(tab$delegate3);
            Object it$iv15 = $composer3.rememberedValue();
            if (invalid$iv8 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = (Function2) new OmegaShellKt$OmegaShell$4$1(ctx, dbgChat$delegate, tab$delegate3, null);
                $composer3.updateRememberedValue(value$iv8);
                it$iv15 = value$iv8;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv15, $composer3, 0);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-302303021);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv9 = $composer3.changedInstance(ctx) | $composer3.changedInstance(nav);
            Object it$iv16 = $composer3.rememberedValue();
            if (invalid$iv9 || it$iv16 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = (Function2) new OmegaShellKt$OmegaShell$5$1(ctx, nav, null);
                $composer3.updateRememberedValue(value$iv9);
                it$iv16 = value$iv9;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv16, $composer3, 6);
            Unit unit2 = Unit.INSTANCE;
            $composer3.startReplaceGroup(-302295964);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv10 = $composer3.changed(tab$delegate3);
            Object it$iv17 = $composer3.rememberedValue();
            if (invalid$iv10 || it$iv17 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = (Function2) new OmegaShellKt$OmegaShell$6$1(tab$delegate3, null);
                $composer3.updateRememberedValue(value$iv10);
                it$iv17 = value$iv10;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv17, $composer3, 6);
            State dbgDrawer$delegate = SnapshotStateKt.collectAsState(OmegaShellDebug.INSTANCE.getOpenDrawer(), null, $composer3, 0, 1);
            State dbgEngine$delegate = SnapshotStateKt.collectAsState(OmegaShellDebug.INSTANCE.getOpenEngine(), null, $composer3, 0, 1);
            Boolean boolValueOf2 = Boolean.valueOf(OmegaShell$lambda$28(dbgDrawer$delegate));
            $composer3.startReplaceGroup(-302287054);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv11 = $composer3.changed(dbgDrawer$delegate) | $composer3.changed(tab$delegate3) | $composer3.changed(drawer$delegate);
            Object it$iv18 = $composer3.rememberedValue();
            if (invalid$iv11 || it$iv18 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11 = (Function2) new OmegaShellKt$OmegaShell$7$1(dbgDrawer$delegate, tab$delegate3, drawer$delegate, null);
                $composer3.updateRememberedValue(value$iv11);
                it$iv18 = value$iv11;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv18, $composer3, 0);
            State dbgRoute$delegate = SnapshotStateKt.collectAsState(OmegaShellDebug.INSTANCE.getRoute(), null, $composer3, 0, 1);
            String strOmegaShell$lambda$31 = OmegaShell$lambda$31(dbgRoute$delegate);
            $composer3.startReplaceGroup(-302280801);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv12 = $composer3.changed(dbgRoute$delegate) | $composer3.changedInstance(nav);
            Object it$iv19 = $composer3.rememberedValue();
            if (invalid$iv12 || it$iv19 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = (Function2) new OmegaShellKt$OmegaShell$8$1(dbgRoute$delegate, nav, null);
                $composer3.updateRememberedValue(value$iv12);
                it$iv19 = value$iv12;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(strOmegaShell$lambda$31, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv19, $composer3, 0);
            Boolean boolValueOf3 = Boolean.valueOf(OmegaShell$lambda$29(dbgEngine$delegate));
            $composer3.startReplaceGroup(-302270249);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv13 = $composer3.changed(dbgEngine$delegate) | $composer3.changed(tab$delegate3) | $composer3.changed(engineSheet$delegate);
            OmegaShellKt$OmegaShell$9$1 value$iv13 = $composer3.rememberedValue();
            if (invalid$iv13 || value$iv13 == Composer.INSTANCE.getEmpty()) {
                value$iv13 = new OmegaShellKt$OmegaShell$9$1(dbgEngine$delegate, tab$delegate3, engineSheet$delegate, null);
                $composer3.updateRememberedValue(value$iv13);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv13, $composer3, 0);
            $composer3.startReplaceGroup(-302265931);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv14 = $composer3.changed(ctx);
            Object it$iv20 = $composer3.rememberedValue();
            if (!invalid$iv14) {
                tab$delegate = tab$delegate3;
                if (it$iv20 == Composer.INSTANCE.getEmpty()) {
                }
                ((Number) it$iv20).intValue();
                $composer3.endReplaceGroup();
                State navStyle$delegate = SnapshotStateKt.collectAsState(OmegaNavPrefs.INSTANCE.getStyle(), null, $composer3, 0, 1);
                tabBar$delegate = SnapshotStateKt.collectAsState(OmegaNavPrefs.INSTANCE.getTabBar(), null, $composer3, 0, 1);
                if (OmegaShell$lambda$36(tabBar$delegate)) {
                    barInset = OmegaNavBarHeight;
                } else {
                    barInset = Dp.m7946constructorimpl(0);
                }
                State badges$delegate = SnapshotStateKt.collectAsState(OmegaNavBadges.INSTANCE.getCounts(), null, $composer3, 0, 1);
                State plansForBadge$delegate = SnapshotStateKt.collectAsState(OmegaPlanner.INSTANCE.getPlans(), null, $composer3, 0, 1);
                $composer3.startReplaceGroup(-302249872);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv14 = TaskRunQueue.INSTANCE.get(ctx);
                    $composer3.updateRememberedValue(value$iv14);
                    it$iv = value$iv14;
                }
                $composer3.endReplaceGroup();
                State runsForBadge$delegate = SnapshotStateKt.collectAsState(((TaskRunQueue) it$iv).getRuns(), null, $composer3, 0, 1);
                List<Plan> listOmegaShell$lambda$38 = OmegaShell$lambda$38(plansForBadge$delegate);
                List<TaskRun> listOmegaShell$lambda$40 = OmegaShell$lambda$40(runsForBadge$delegate);
                $composer3.startReplaceGroup(-302246237);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
                invalid$iv = $composer3.changed(plansForBadge$delegate) | $composer3.changed(runsForBadge$delegate);
                it$iv2 = $composer3.rememberedValue();
                if (!invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv15 = (Function2) new OmegaShellKt$OmegaShell$11$1(plansForBadge$delegate, runsForBadge$delegate, null);
                    $composer3.updateRememberedValue(value$iv15);
                    it$iv2 = value$iv15;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(listOmegaShell$lambda$38, listOmegaShell$lambda$40, (Function2) it$iv2, $composer3, 0);
                State realId$delegate = SnapshotStateKt.collectAsState(OmegaHomeChat.INSTANCE.getRealId(), null, $composer3, 0, 1);
                State homeSid$delegate = SnapshotStateKt.collectAsState(OmegaHomeChat.INSTANCE.getSessionId(), null, $composer3, 0, 1);
                boolean imeOpen = WindowInsets_androidKt.isImeVisible(WindowInsets.INSTANCE, $composer3, 6);
                State menuDemo$delegate = SnapshotStateKt.collectAsState(OmegaShellDebug.INSTANCE.getMenuForFirstRow(), null, $composer3, 0, 1);
                $composer3.startReplaceGroup(-302228552);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
                it$iv3 = $composer3.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    $composer3.updateRememberedValue(value$iv16);
                    it$iv3 = value$iv16;
                }
                MutableState firstRowId$delegate = (MutableState) it$iv3;
                $composer3.endReplaceGroup();
                Boolean boolValueOf4 = Boolean.valueOf(OmegaShell$lambda$44(menuDemo$delegate));
                $composer3.startReplaceGroup(-302225978);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
                invalid$iv2 = $composer3.changed(menuDemo$delegate) | $composer3.changedInstance(ctx);
                it$iv4 = $composer3.rememberedValue();
                if (!invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv17 = (Function2) new OmegaShellKt$OmegaShell$12$1(ctx, menuDemo$delegate, firstRowId$delegate, null);
                    $composer3.updateRememberedValue(value$iv17);
                    it$iv4 = value$iv17;
                }
                $composer3.endReplaceGroup();
                EffectsKt.LaunchedEffect(boolValueOf4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv4, $composer3, 0);
                ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
                ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = $composer3.consume(localOmegaSkin);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                OmegaSkin skin = (OmegaSkin) objConsume3;
                if (OmegaShell$lambda$7(drawer$delegate)) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                if (reduce) {
                    z = false;
                    tweenSpecTween$default = AnimationSpecKt.tween$default(0, 0, null, 6, null);
                } else {
                    if (OmegaShell$lambda$7(drawer$delegate)) {
                        i = 260;
                    } else {
                        i = 220;
                    }
                    z = false;
                    tweenSpecTween$default = AnimationSpecKt.tween$default(i, 0, null, 6, null);
                }
                State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(f, tweenSpecTween$default, 0.0f, "drawerPush", null, $composer3, 3072, 20);
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                it = OmegaComponentsKt.omegaCanvasColor(skin);
                if (Color.m5204equalsimpl0(it, Color.INSTANCE.m5229getBlack0d7_KjU())) {
                    jColor = ColorKt.Color(4278913805L);
                } else {
                    jColor = it;
                }
                tab$delegate2 = tab$delegate;
                $composer2 = $composer3;
                BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxSize$default, jColor, null, 2, null), null, false, ComposableLambdaKt.rememberComposableLambda(50719256, true, new AnonymousClass14(stateAnimateFloatAsState, skin, drawer$delegate, tab$delegate2, nav, postOpen$delegate, imeOpen, tabBar$delegate, reduce, barInset, engineSheet$delegate, inChat$delegate, navStyle$delegate, badges$delegate, realId$delegate, homeSid$delegate, firstRowId$delegate), $composer2, 54), $composer2, 3072, 6);
                if (OmegaShell$lambda$11(engineSheet$delegate)) {
                    navController = nav;
                } else {
                    $composer2.startReplaceGroup(-302077627);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
                    invalid$iv3 = $composer2.changed(engineSheet$delegate);
                    it$iv5 = $composer2.rememberedValue();
                    if (!invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv18 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaShellKt.OmegaShell$lambda$52$lambda$51(engineSheet$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv18);
                        it$iv5 = value$iv18;
                    }
                    Function0 function0 = (Function0) it$iv5;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-302075900);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
                    invalid$iv4 = $composer2.changed(tab$delegate2);
                    it$iv6 = $composer2.rememberedValue();
                    if (!invalid$iv4 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv19 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OmegaShellKt.OmegaShell$lambda$54$lambda$53(tab$delegate2, (String) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv19);
                        it$iv6 = value$iv19;
                    }
                    Function1 function1 = (Function1) it$iv6;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-302073132);
                    ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
                    navController = nav;
                    invalid$iv5 = $composer2.changedInstance(navController);
                    it$iv7 = $composer2.rememberedValue();
                    if (!invalid$iv5 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv20 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaShellKt.OmegaShell$lambda$56$lambda$55(navController);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv20);
                        it$iv7 = value$iv20;
                    }
                    $composer2.endReplaceGroup();
                    OmegaEngineUiKt.OmegaEngineSheet(function0, function1, (Function0) it$iv7, $composer2, 0);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                tab$delegate = tab$delegate3;
            }
            OmegaNavPrefs.INSTANCE.init(ctx);
            OmegaNavPrefs.INSTANCE.initTabBar(ctx);
            OmegaSessionMeta.INSTANCE.init(ctx);
            $composer3.updateRememberedValue(0);
            it$iv20 = 0;
            ((Number) it$iv20).intValue();
            $composer3.endReplaceGroup();
            State navStyle$delegate2 = SnapshotStateKt.collectAsState(OmegaNavPrefs.INSTANCE.getStyle(), null, $composer3, 0, 1);
            tabBar$delegate = SnapshotStateKt.collectAsState(OmegaNavPrefs.INSTANCE.getTabBar(), null, $composer3, 0, 1);
            if (OmegaShell$lambda$36(tabBar$delegate)) {
                barInset = OmegaNavBarHeight;
            } else {
                barInset = Dp.m7946constructorimpl(0);
            }
            State badges$delegate2 = SnapshotStateKt.collectAsState(OmegaNavBadges.INSTANCE.getCounts(), null, $composer3, 0, 1);
            State plansForBadge$delegate2 = SnapshotStateKt.collectAsState(OmegaPlanner.INSTANCE.getPlans(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-302249872);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv110 = TaskRunQueue.INSTANCE.get(ctx);
                $composer3.updateRememberedValue(value$iv110);
                it$iv = value$iv110;
            }
            $composer3.endReplaceGroup();
            State runsForBadge$delegate2 = SnapshotStateKt.collectAsState(((TaskRunQueue) it$iv).getRuns(), null, $composer3, 0, 1);
            List<Plan> listOmegaShell$lambda$39 = OmegaShell$lambda$38(plansForBadge$delegate2);
            List<TaskRun> listOmegaShell$lambda$41 = OmegaShell$lambda$40(runsForBadge$delegate2);
            $composer3.startReplaceGroup(-302246237);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            invalid$iv = $composer3.changed(plansForBadge$delegate2) | $composer3.changed(runsForBadge$delegate2);
            it$iv2 = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv111 = (Function2) new OmegaShellKt$OmegaShell$11$1(plansForBadge$delegate2, runsForBadge$delegate2, null);
            $composer3.updateRememberedValue(value$iv111);
            it$iv2 = value$iv111;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(listOmegaShell$lambda$39, listOmegaShell$lambda$41, (Function2) it$iv2, $composer3, 0);
            State realId$delegate2 = SnapshotStateKt.collectAsState(OmegaHomeChat.INSTANCE.getRealId(), null, $composer3, 0, 1);
            State homeSid$delegate2 = SnapshotStateKt.collectAsState(OmegaHomeChat.INSTANCE.getSessionId(), null, $composer3, 0, 1);
            boolean imeOpen2 = WindowInsets_androidKt.isImeVisible(WindowInsets.INSTANCE, $composer3, 6);
            State menuDemo$delegate2 = SnapshotStateKt.collectAsState(OmegaShellDebug.INSTANCE.getMenuForFirstRow(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-302228552);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv112 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv112);
                it$iv3 = value$iv112;
            }
            MutableState firstRowId$delegate2 = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            Boolean boolValueOf5 = Boolean.valueOf(OmegaShell$lambda$44(menuDemo$delegate2));
            $composer3.startReplaceGroup(-302225978);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaShell.kt#9igjgp");
            invalid$iv2 = $composer3.changed(menuDemo$delegate2) | $composer3.changedInstance(ctx);
            it$iv4 = $composer3.rememberedValue();
            if (!invalid$iv2) {
            }
            Object value$iv113 = (Function2) new OmegaShellKt$OmegaShell$12$1(ctx, menuDemo$delegate2, firstRowId$delegate2, null);
            $composer3.updateRememberedValue(value$iv113);
            it$iv4 = value$iv113;
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv4, $composer3, 0);
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin2 = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = $composer3.consume(localOmegaSkin2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin skin2 = (OmegaSkin) objConsume4;
            if (OmegaShell$lambda$7(drawer$delegate)) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (reduce) {
                z = false;
                tweenSpecTween$default = AnimationSpecKt.tween$default(0, 0, null, 6, null);
            } else {
                if (OmegaShell$lambda$7(drawer$delegate)) {
                    i = 260;
                } else {
                    i = 220;
                }
                z = false;
                tweenSpecTween$default = AnimationSpecKt.tween$default(i, 0, null, 6, null);
            }
            State<Float> stateAnimateFloatAsState2 = AnimateAsStateKt.animateFloatAsState(f, tweenSpecTween$default, 0.0f, "drawerPush", null, $composer3, 3072, 20);
            Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            it = OmegaComponentsKt.omegaCanvasColor(skin2);
            if (Color.m5204equalsimpl0(it, Color.INSTANCE.m5229getBlack0d7_KjU())) {
                jColor = ColorKt.Color(4278913805L);
            } else {
                jColor = it;
            }
            tab$delegate2 = tab$delegate;
            $composer2 = $composer3;
            BoxWithConstraintsKt.BoxWithConstraints(BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxSize$default2, jColor, null, 2, null), null, false, ComposableLambdaKt.rememberComposableLambda(50719256, true, new AnonymousClass14(stateAnimateFloatAsState2, skin2, drawer$delegate, tab$delegate2, nav, postOpen$delegate, imeOpen2, tabBar$delegate, reduce, barInset, engineSheet$delegate, inChat$delegate, navStyle$delegate2, badges$delegate2, realId$delegate2, homeSid$delegate2, firstRowId$delegate2), $composer2, 54), $composer2, 3072, 6);
            if (OmegaShell$lambda$11(engineSheet$delegate)) {
                navController = nav;
            } else {
                $composer2.startReplaceGroup(-302077627);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
                invalid$iv3 = $composer2.changed(engineSheet$delegate);
                it$iv5 = $composer2.rememberedValue();
                if (!invalid$iv3) {
                    Object value$iv114 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaShellKt.OmegaShell$lambda$52$lambda$51(engineSheet$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv114);
                    it$iv5 = value$iv114;
                } else {
                    Object value$iv115 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaShellKt.OmegaShell$lambda$52$lambda$51(engineSheet$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv115);
                    it$iv5 = value$iv115;
                }
                Function0 function2 = (Function0) it$iv5;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-302075900);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
                invalid$iv4 = $composer2.changed(tab$delegate2);
                it$iv6 = $composer2.rememberedValue();
                if (!invalid$iv4) {
                    Object value$iv116 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaShellKt.OmegaShell$lambda$54$lambda$53(tab$delegate2, (String) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv116);
                    it$iv6 = value$iv116;
                } else {
                    Object value$iv117 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OmegaShellKt.OmegaShell$lambda$54$lambda$53(tab$delegate2, (String) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv117);
                    it$iv6 = value$iv117;
                }
                Function1 function3 = (Function1) it$iv6;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-302073132);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
                navController = nav;
                invalid$iv5 = $composer2.changedInstance(navController);
                it$iv7 = $composer2.rememberedValue();
                if (!invalid$iv5) {
                    Object value$iv21 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaShellKt.OmegaShell$lambda$56$lambda$55(navController);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv21);
                    it$iv7 = value$iv21;
                } else {
                    Object value$iv22 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaShellKt.OmegaShell$lambda$56$lambda$55(navController);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv22);
                    it$iv7 = value$iv22;
                }
                $composer2.endReplaceGroup();
                OmegaEngineUiKt.OmegaEngineSheet(function2, function3, (Function0) it$iv7, $composer2, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            navController = nav;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaShellKt.OmegaShell$lambda$57(navController, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableIntState OmegaShell$lambda$2$lambda$1() {
        return SnapshotIntStateKt.mutableIntStateOf(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaShell$lambda$3(MutableIntState $tab$delegate) {
        MutableIntState $this$getValue$iv = $tab$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaShell$lambda$4(MutableIntState $tab$delegate, int i) {
        $tab$delegate.setIntValue(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaShell$lambda$6$lambda$5() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaShell$lambda$7(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaShell$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaShell$lambda$10$lambda$9() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean OmegaShell$lambda$11(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaShell$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaShell$lambda$14$lambda$13() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaShell$lambda$15(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaShell$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaShell$lambda$18$lambda$17(MutableIntState $tab$delegate) {
        $tab$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaShell$lambda$20$lambda$19(MutableState $postOpen$delegate) {
        OmegaShell$lambda$16($postOpen$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaShell$lambda$21(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaShell$lambda$23$lambda$22() {
        OmegaHomeChat.INSTANCE.showHome();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaShell$lambda$24(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaShell$lambda$28(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaShell$lambda$29(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaShell$lambda$31(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OmegaNavStyle OmegaShell$lambda$35(State<? extends OmegaNavStyle> state) {
        Object thisObj$iv = state.getValue();
        return (OmegaNavStyle) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaShell$lambda$36(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<Integer, Integer> OmegaShell$lambda$37(State<? extends Map<Integer, Integer>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Plan> OmegaShell$lambda$38(State<? extends List<Plan>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<TaskRun> OmegaShell$lambda$40(State<? extends List<TaskRun>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaShell$lambda$42(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaShell$lambda$43(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaShell$lambda$44(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaShell$lambda$46(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float OmegaShell$lambda$49(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: renamed from: com.omegabot.ui.OmegaShellKt$OmegaShell$14, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaShell.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass14 implements Function3<BoxWithConstraintsScope, Composer, Integer, Unit> {
        final /* synthetic */ State<Map<Integer, Integer>> $badges$delegate;
        final /* synthetic */ float $barInset;
        final /* synthetic */ MutableState<Boolean> $drawer$delegate;
        final /* synthetic */ State<Float> $drawerP$delegate;
        final /* synthetic */ MutableState<Boolean> $engineSheet$delegate;
        final /* synthetic */ MutableState<String> $firstRowId$delegate;
        final /* synthetic */ State<String> $homeSid$delegate;
        final /* synthetic */ boolean $imeOpen;
        final /* synthetic */ State<Boolean> $inChat$delegate;
        final /* synthetic */ NavController $nav;
        final /* synthetic */ State<OmegaNavStyle> $navStyle$delegate;
        final /* synthetic */ MutableState<Boolean> $postOpen$delegate;
        final /* synthetic */ State<String> $realId$delegate;
        final /* synthetic */ boolean $reduce;
        final /* synthetic */ OmegaSkin $skin;
        final /* synthetic */ MutableIntState $tab$delegate;
        final /* synthetic */ State<Boolean> $tabBar$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass14(State<Float> state, OmegaSkin omegaSkin, MutableState<Boolean> mutableState, MutableIntState mutableIntState, NavController navController, MutableState<Boolean> mutableState2, boolean z, State<Boolean> state2, boolean z2, float f, MutableState<Boolean> mutableState3, State<Boolean> state3, State<? extends OmegaNavStyle> state4, State<? extends Map<Integer, Integer>> state5, State<String> state6, State<String> state7, MutableState<String> mutableState4) {
            this.$drawerP$delegate = state;
            this.$skin = omegaSkin;
            this.$drawer$delegate = mutableState;
            this.$tab$delegate = mutableIntState;
            this.$nav = navController;
            this.$postOpen$delegate = mutableState2;
            this.$imeOpen = z;
            this.$tabBar$delegate = state2;
            this.$reduce = z2;
            this.$barInset = f;
            this.$engineSheet$delegate = mutableState3;
            this.$inChat$delegate = state3;
            this.$navStyle$delegate = state4;
            this.$badges$delegate = state5;
            this.$realId$delegate = state6;
            this.$homeSid$delegate = state7;
            this.$firstRowId$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
            invoke(boxWithConstraintsScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(final BoxWithConstraintsScope BoxWithConstraints, Composer $composer, int $changed) {
            Modifier.Companion companionM272borderxT4_qwU;
            Function0<ComposeUiNode> function0;
            Object value$iv;
            Function0<Unit> function1;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            ComposerKt.sourceInformation($composer, "C265@13760L7,269@13922L169,268@13872L2837,321@16796L18,323@16880L54,324@16960L49,325@17034L31,326@17092L22,327@17137L50,328@17209L12,329@17245L67,319@16731L659:OmegaShell.kt#ekthvz");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(BoxWithConstraints) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(50719256, $dirty2, -1, "com.omegabot.ui.OmegaShell.<anonymous> (OmegaShell.kt:264)");
            }
            float arg0$iv = BoxWithConstraints.mo723getMaxWidthD9Ej5fM();
            float drawerW = ((Dp) RangesKt.coerceAtMost(Dp.m7944boximpl(Dp.m7946constructorimpl(arg0$iv * 0.84f)), Dp.m7944boximpl(Dp.m7946constructorimpl(360)))).m7960unboximpl();
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Density density = (Density) objConsume;
            final float drawerWpx = density.mo422toPx0680j_4(drawerW);
            final float cardR = density.mo422toPx0680j_4(Dp.m7946constructorimpl(30));
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer.startReplaceGroup(1930001238);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv = $composer.changed(drawerWpx) | $composer.changed(this.$drawerP$delegate) | $composer.changed(cardR);
            final State<Float> state = this.$drawerP$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$3$lambda$2(drawerWpx, cardR, state, (GraphicsLayerScope) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierFillMaxSize$default, (Function1) it$iv);
            if (OmegaShellKt.OmegaShell$lambda$49(this.$drawerP$delegate) > 0.0f) {
                Modifier.Companion companion = Modifier.INSTANCE;
                float $this$dp$iv = OmegaShellKt.OmegaShell$lambda$49(this.$drawerP$delegate) * 0.8f;
                float $this$dp$iv2 = Dp.m7946constructorimpl($this$dp$iv);
                long jM9381getEdge0d7_KjU = this.$skin.m9381getEdge0d7_KjU();
                long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM9381getEdge0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9381getEdge0d7_KjU) : 0.9f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9381getEdge0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9381getEdge0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9381getEdge0d7_KjU) : 0.0f);
                float arg0$iv2 = Dp.m7946constructorimpl(30);
                float other$iv = OmegaShellKt.OmegaShell$lambda$49(this.$drawerP$delegate);
                companionM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(companion, $this$dp$iv2, jM5201copywmQWz5c, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(arg0$iv2 * other$iv)));
            } else {
                companionM272borderxT4_qwU = Modifier.INSTANCE;
            }
            Modifier modifier$iv$iv = modifierGraphicsLayer.then(companionM272borderxT4_qwU);
            final MutableIntState mutableIntState = this.$tab$delegate;
            final MutableState<Boolean> mutableState = this.$postOpen$delegate;
            boolean z = this.$imeOpen;
            State<Boolean> state2 = this.$tabBar$delegate;
            boolean z2 = this.$reduce;
            NavController navController = this.$nav;
            float f = this.$barInset;
            MutableState<Boolean> mutableState2 = this.$drawer$delegate;
            MutableState<Boolean> mutableState3 = this.$engineSheet$delegate;
            State<Boolean> state3 = this.$inChat$delegate;
            State<OmegaNavStyle> state4 = this.$navStyle$delegate;
            State<Map<Integer, Integer>> state5 = this.$badges$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i2 = ((0 >> 6) & 112) | 6;
            BoxScope $this$invoke_u24lambda_u2410 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1120844063, "C274@14351L1248,274@14247L1352,298@15680L20,299@15723L223,296@15608L349,311@16311L392,306@15966L737:OmegaShell.kt#ekthvz");
            ProvidableCompositionLocal<Function0<Unit>> localOmegaTabBack = OmegaShellKt.getLocalOmegaTabBack();
            $composer.startReplaceGroup(36155548);
            ComposerKt.sourceInformation($composer, "274@14323L24");
            if (OmegaShellKt.OmegaShell$lambda$36(state2)) {
                function1 = null;
            } else {
                $composer.startReplaceGroup(36156260);
                ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
                boolean invalid$iv2 = $composer.changed(mutableIntState);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaShellKt.AnonymousClass14.invoke$lambda$10$lambda$5$lambda$4(mutableIntState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv2;
                }
                function1 = (Function0) value$iv;
                $composer.endReplaceGroup();
            }
            $composer.endReplaceGroup();
            CompositionLocalKt.CompositionLocalProvider(localOmegaTabBack.provides(function1), ComposableLambdaKt.rememberComposableLambda(1464366226, true, new OmegaShellKt$OmegaShell$14$2$2(z2, mutableIntState, mutableState, navController, f, mutableState2, mutableState3), $composer, 54), $composer, ProvidedValue.$stable | 48);
            boolean zOmegaShell$lambda$15 = OmegaShellKt.OmegaShell$lambda$15(mutableState);
            $composer.startReplaceGroup(36199680);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(mutableState);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$10$lambda$7$lambda$6(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            Function0 function2 = (Function0) it$iv3;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(36201259);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(mutableState) | $composer.changed(mutableIntState);
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$10$lambda$9$lambda$8(mutableState, mutableIntState, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer.endReplaceGroup();
            OmegaNavBarsKt.OmegaPostPanel(zOmegaShell$lambda$15, function2, (Function1) it$iv4, $composer, 0);
            AnimatedVisibilityKt.AnimatedVisibility((!OmegaShellKt.OmegaShell$lambda$36(state2) || z || (OmegaShellKt.OmegaShell$lambda$3(mutableIntState) == 0 && OmegaShellKt.OmegaShell$lambda$21(state3))) ? false : true, $this$invoke_u24lambda_u2410.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(160, 0, null, 6, null), 0.0f, 2, null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(100, 0, null, 6, null), 0.0f, 2, null), (String) null, ComposableLambdaKt.rememberComposableLambda(246302586, true, new OmegaShellKt$OmegaShell$14$2$5(mutableState, mutableIntState, state4, state5), $composer, 54), $composer, 200064, 16);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            boolean zOmegaShell$lambda$7 = OmegaShellKt.OmegaShell$lambda$7(this.$drawer$delegate);
            String strOmegaShell$lambda$42 = OmegaShellKt.OmegaShell$lambda$42(this.$realId$delegate);
            if (strOmegaShell$lambda$42 == null) {
                strOmegaShell$lambda$42 = OmegaShellKt.OmegaShell$lambda$43(this.$homeSid$delegate);
            }
            String str = strOmegaShell$lambda$42;
            String strOmegaShell$lambda$46 = OmegaShellKt.OmegaShell$lambda$46(this.$firstRowId$delegate);
            $composer.startReplaceGroup(1930093055);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv5 = $composer.changed(this.$drawer$delegate);
            final MutableState<Boolean> mutableState4 = this.$drawer$delegate;
            Object it$iv5 = $composer.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$12$lambda$11(mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            Function0 function3 = (Function0) it$iv5;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1930095779);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv6 = $composer.changed(this.$tab$delegate);
            final MutableIntState mutableIntState2 = this.$tab$delegate;
            Object it$iv6 = $composer.rememberedValue();
            if (invalid$iv6 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$14$lambda$13(mutableIntState2, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            Function1 function4 = (Function1) it$iv6;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1930098334);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv7 = $composer.changed(this.$tab$delegate);
            final MutableIntState mutableIntState3 = this.$tab$delegate;
            Object it$iv7 = $composer.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$16$lambda$15(mutableIntState3);
                    }
                };
                $composer.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            Function0 function5 = (Function0) it$iv7;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1930100684);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv8 = $composer.changedInstance(this.$nav);
            final NavController navController2 = this.$nav;
            Object it$iv8 = $composer.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$18$lambda$17(navController2);
                    }
                };
                $composer.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            Function0 function6 = (Function0) it$iv8;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1930102531);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv9 = $composer.changed(this.$tab$delegate);
            final MutableIntState mutableIntState4 = this.$tab$delegate;
            Object it$iv9 = $composer.rememberedValue();
            if (invalid$iv9 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$20$lambda$19(mutableIntState4);
                    }
                };
                $composer.updateRememberedValue(value$iv9);
                it$iv9 = value$iv9;
            }
            Function0 function7 = (Function0) it$iv9;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1930103999);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv10 = $composer.changed(this.$tab$delegate);
            final MutableIntState mutableIntState5 = this.$tab$delegate;
            Object it$iv10 = $composer.rememberedValue();
            if (invalid$iv10 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$22$lambda$21(mutableIntState5);
                    }
                };
                $composer.updateRememberedValue(value$iv10);
                it$iv10 = value$iv10;
            }
            Function0 function8 = (Function0) it$iv10;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1930106265);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv11 = $composer.changed(this.$tab$delegate);
            final MutableIntState mutableIntState6 = this.$tab$delegate;
            Object it$iv11 = $composer.rememberedValue();
            if (invalid$iv11 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv11 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$24$lambda$23(mutableIntState6, ((Integer) obj).intValue());
                    }
                };
                $composer.updateRememberedValue(value$iv11);
                it$iv11 = value$iv11;
            }
            Function1 function9 = (Function1) it$iv11;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(1930107472);
            ComposerKt.sourceInformation($composer, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv12 = (($dirty2 & 14) == 4) | $composer.changedInstance(this.$nav);
            final NavController navController3 = this.$nav;
            Object value$iv12 = $composer.rememberedValue();
            if (invalid$iv12 || value$iv12 == Composer.INSTANCE.getEmpty()) {
                value$iv12 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$28$lambda$27(BoxWithConstraints, navController3, (String) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv12);
            }
            $composer.endReplaceGroup();
            OmegaDrawerKt.m9165OmegaDrawerEputwDU(zOmegaShell$lambda$7, function3, str, function4, function5, function6, function7, strOmegaShell$lambda$46, function8, function9, (Function1) value$iv12, Dp.m7944boximpl(drawerW), $composer, 0, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(float $drawerWpx, float $cardR, State $drawerP$delegate, GraphicsLayerScope graphicsLayer) {
            Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
            graphicsLayer.setTranslationX(OmegaShellKt.OmegaShell$lambda$49($drawerP$delegate) * $drawerWpx);
            if (OmegaShellKt.OmegaShell$lambda$49($drawerP$delegate) > 0.0f) {
                graphicsLayer.setShape(RoundedCornerShapeKt.RoundedCornerShape(RangesKt.coerceAtLeast(OmegaShellKt.OmegaShell$lambda$49($drawerP$delegate) * $cardR, 0.0f)));
                graphicsLayer.setClip(true);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$5$lambda$4(MutableIntState $tab$delegate) {
            OmegaShellKt.OmegaShell$lambda$4($tab$delegate, 0);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$7$lambda$6(MutableState $postOpen$delegate) {
            OmegaShellKt.OmegaShell$lambda$16($postOpen$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9$lambda$8(MutableState $postOpen$delegate, MutableIntState $tab$delegate, String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            OmegaShellKt.OmegaShell$lambda$16($postOpen$delegate, false);
            OmegaShellKt.OmegaShell$lambda$4($tab$delegate, 0);
            OmegaHomeChat.INSTANCE.newChat(text);
            OmegaToast.INSTANCE.show("已放进对话框，确认后发送", OmegaToastData.Tone.OK);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$11(MutableState $drawer$delegate) {
            OmegaShellKt.OmegaShell$lambda$8($drawer$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13(MutableIntState $tab$delegate, String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            OmegaShellKt.OmegaShell$lambda$4($tab$delegate, 0);
            OmegaHomeChat.INSTANCE.open(id);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$16$lambda$15(MutableIntState $tab$delegate) {
            OmegaShellKt.OmegaShell$lambda$4($tab$delegate, 0);
            OmegaHomeChat.newChat$default(OmegaHomeChat.INSTANCE, null, 1, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17(NavController $nav) {
            NavController.navigate$default($nav, Routes.SKILLS, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$19(MutableIntState $tab$delegate) {
            OmegaShellKt.OmegaShell$lambda$4($tab$delegate, 3);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$22$lambda$21(MutableIntState $tab$delegate) {
            OmegaShellKt.OmegaShell$lambda$4($tab$delegate, 0);
            OmegaHomeChat.INSTANCE.showHome();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$24$lambda$23(MutableIntState $tab$delegate, int it) {
            OmegaShellKt.OmegaShell$lambda$4($tab$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$28$lambda$27(BoxWithConstraintsScope $this_BoxWithConstraints, NavController $nav, String r) {
            Intrinsics.checkNotNullParameter(r, "r");
            try {
                Result.Companion companion = Result.INSTANCE;
                $nav.navigate(r, new Function1() { // from class: com.omegabot.ui.OmegaShellKt$OmegaShell$14$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaShellKt.AnonymousClass14.invoke$lambda$28$lambda$27$lambda$26$lambda$25((NavOptionsBuilder) obj);
                    }
                });
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$28$lambda$27$lambda$26$lambda$25(NavOptionsBuilder navigate) {
            Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
            navigate.setLaunchSingleTop(true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaShell$lambda$52$lambda$51(MutableState $engineSheet$delegate) {
        OmegaShell$lambda$12($engineSheet$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaShell$lambda$54$lambda$53(MutableIntState $tab$delegate, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        $tab$delegate.setIntValue(0);
        OmegaHomeChat.INSTANCE.open(id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaShell$lambda$56$lambda$55(NavController $nav) {
        NavController.navigate$default($nav, Routes.PROVIDER_LIST, (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    public static final void OmegaTabHeader(final String title, Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        Function2<? super Composer, ? super Integer, Unit> function3;
        char c;
        Composer $composer2;
        final Function2<? super Composer, ? super Integer, Unit> function4;
        Intrinsics.checkNotNullParameter(title, "title");
        Composer $composer3 = $composer.startRestartGroup(1398557251);
        ComposerKt.sourceInformation($composer3, "C(OmegaTabHeader)P(1)346@17849L7,347@17890L7,348@17902L488:OmegaShell.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            function3 = function2;
        } else if (($changed & 48) == 0) {
            function3 = function2;
            $dirty |= $composer3.changedInstance(function3) ? 32 : 16;
        } else {
            function3 = function2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function4 = function3;
            $composer2 = $composer3;
        } else {
            Function2<? super Composer, ? super Integer, Unit> function2M9086getLambda1$app_githubDebug = i2 != 0 ? ComposableSingletons$OmegaShellKt.INSTANCE.m9086getLambda1$app_githubDebug() : function3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1398557251, $dirty2, -1, "com.omegabot.ui.OmegaTabHeader (OmegaShell.kt:345)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            ProvidableCompositionLocal<Function0<Unit>> providableCompositionLocal = LocalOmegaTabBack;
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(providableCompositionLocal);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Function0 back = (Function0) objConsume2;
            Modifier modifier$iv = PaddingKt.m838paddingqDBjuR0(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), back != null ? Dp.m7946constructorimpl(14) : Dp.m7946constructorimpl(24), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Function2<? super Composer, ? super Integer, Unit> function5 = function2M9086getLambda1$app_githubDebug;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$OmegaTabHeader_u24lambda_u2459 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -593831221, "C350@18224L82,351@18315L69:OmegaShell.kt#ekthvz");
            $composer3.startReplaceGroup(2059053967);
            ComposerKt.sourceInformation($composer3, "349@18123L59,349@18184L29");
            if (back != null) {
                OmegaOpenBotKt.OmegaRoundButton(OmegaIcons.INSTANCE.getChevLeft(), "返回", null, back, $composer3, 54, 4);
                c = 6;
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
            } else {
                c = 6;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$OmegaTabHeader_u24lambda_u2459, Modifier.INSTANCE, 1.0f, false, 2, null), s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getHero(), $composer3, $dirty2 & 14, 0, 65528);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv2 = (48 << 3) & 112;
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
                $composer3.createNode(constructor2);
            } else {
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
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -976198532, "C351@18373L9:OmegaShell.kt#ekthvz");
            function4 = function5;
            function4.invoke($composer3, Integer.valueOf(($dirty2 >> 3) & 14));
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaShellKt.OmegaTabHeader$lambda$60(title, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SwipeRow(final SwipeAct start, final SwipeAct end, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1627226251);
        ComposerKt.sourceInformation($composer2, "C(SwipeRow)P(2,1)364@18766L22,365@18857L321,365@18805L374,377@19358L1026,396@20392L13,373@19184L1221:OmegaShell.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(start) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(end) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1627226251, $dirty2, -1, "com.omegabot.ui.SwipeRow (OmegaShell.kt:363)");
            }
            final OmegaHaptics haptics = OmegaNavKt.rememberOmegaHaptics($composer2, 0);
            $composer2.startReplaceGroup(1888251456);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | $composer2.changedInstance(haptics) | (($dirty2 & 112) == 32);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(OmegaShellKt.SwipeRow$lambda$64$lambda$63(start, end, haptics, (SwipeToDismissBoxValue) obj));
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            final SwipeToDismissBoxState state = SwipeToDismissBoxKt.rememberSwipeToDismissBoxState(null, (Function1) it$iv, null, $composer2, 0, 5);
            SwipeToDismissBoxKt.SwipeToDismissBox(state, ComposableLambdaKt.rememberComposableLambda(-1899831767, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaShellKt.SwipeRow.1

                /* JADX INFO: renamed from: com.omegabot.ui.OmegaShellKt$SwipeRow$1$WhenMappings */
                /* JADX INFO: compiled from: OmegaShell.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[SwipeToDismissBoxValue.values().length];
                        try {
                            iArr[SwipeToDismissBoxValue.StartToEnd.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[SwipeToDismissBoxValue.EndToStart.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope SwipeToDismissBox, Composer $composer3, int $changed2) {
                    SwipeAct act;
                    Function0<ComposeUiNode> function0;
                    Intrinsics.checkNotNullParameter(SwipeToDismissBox, "$this$SwipeToDismissBox");
                    ComposerKt.sourceInformation($composer3, "C385@19713L647:OmegaShell.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1899831767, $changed2, -1, "com.omegabot.ui.SwipeRow.<anonymous> (OmegaShell.kt:378)");
                    }
                    switch (WhenMappings.$EnumSwitchMapping$0[state.getDismissDirection().ordinal()]) {
                        case 1:
                            act = start;
                            break;
                        case 2:
                            act = end;
                            break;
                        default:
                            act = null;
                            break;
                    }
                    if (act != null) {
                        boolean alignStart = state.getDismissDirection() == SwipeToDismissBoxValue.StartToEnd;
                        Modifier modifierClip = ClipKt.clip(PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(4)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM()));
                        long jM9432getColor0d7_KjU = act.m9432getColor0d7_KjU();
                        Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9432getColor0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9432getColor0d7_KjU) : 0.22f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9432getColor0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9432getColor0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9432getColor0d7_KjU) : 0.0f), null, 2, null), Dp.m7946constructorimpl(20), 0.0f, 2, null);
                        Arrangement arrangement = Arrangement.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = alignStart ? arrangement.getStart() : arrangement.getEnd();
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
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
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i2 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1196180800, "C390@20144L71,391@20236L28,392@20285L57:OmegaShell.kt#ekthvz");
                        IconKt.m2682Iconww6aTOc(act.getIcon(), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), act.m9432getColor0d7_KjU(), $composer3, 432, 0);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(act.getLabel(), (Modifier) null, act.m9432getColor0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer3, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), null, start != null, end != null, false, ComposableLambdaKt.rememberComposableLambda(-810295186, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.omegabot.ui.OmegaShellKt.SwipeRow.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope SwipeToDismissBox, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(SwipeToDismissBox, "$this$SwipeToDismissBox");
                    ComposerKt.sourceInformation($composer3, "C396@20394L9:OmegaShell.kt#ekthvz");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-810295186, $changed2, -1, "com.omegabot.ui.SwipeRow.<anonymous> (OmegaShell.kt:396)");
                    }
                    function2.invoke($composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, SwipeToDismissBoxState.$stable | 1572912, 36);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaShellKt.SwipeRow$lambda$65(start, end, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SwipeRow$lambda$64$lambda$63(SwipeAct $start, SwipeAct $end, OmegaHaptics $haptics, SwipeToDismissBoxValue v) {
        Intrinsics.checkNotNullParameter(v, "v");
        switch (WhenMappings.$EnumSwitchMapping$0[v.ordinal()]) {
            case 1:
                if ($start != null) {
                    $haptics.confirm();
                    $start.getRun().invoke();
                }
                break;
            case 2:
                if ($end != null) {
                    $haptics.confirm();
                    $end.getRun().invoke();
                }
                break;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:109:0x0522  */
    public static final void TasksTab(final NavController nav, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        CompositionLocalMap localMap$iv$iv;
        boolean invalid$iv;
        Object it$iv;
        Composer $composer2 = $composer.startRestartGroup(-1972004474);
        ComposerKt.sourceInformation($composer2, "C(TasksTab)404@20624L7,405@20659L7,406@20685L22,407@20744L16,408@20777L34,409@20839L16,410@20898L16,411@20937L34,412@20988L24,413@21029L46,415@21189L36,415@21227L16,415@21245L16,417@21406L36,419@21448L5879:OmegaShell.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(nav) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1972004474, $dirty2, -1, "com.omegabot.ui.TasksTab (OmegaShell.kt:403)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume2;
            OmegaHaptics haptics = OmegaNavKt.rememberOmegaHaptics($composer2, 0);
            State plans$delegate = SnapshotStateKt.collectAsState(OmegaPlanner.INSTANCE.getPlans(), null, $composer2, 0, 1);
            $composer2.startReplaceGroup(-985974712);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = TaskRunQueue.INSTANCE.get(ctx);
                $composer2.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            final TaskRunQueue queue = (TaskRunQueue) it$iv2;
            $composer2.endReplaceGroup();
            State runs$delegate = SnapshotStateKt.collectAsState(queue.getRuns(), null, $composer2, 0, 1);
            State hidden$delegate = SnapshotStateKt.collectAsState(OmegaPendingRemoval.INSTANCE.getIds(), null, $composer2, 0, 1);
            $composer2.startReplaceGroup(-985969592);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            final MutableState refreshing$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Object objTasksTab$lambda$66 = TasksTab$lambda$66(plans$delegate);
            $composer2.startReplaceGroup(-985966636);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(objTasksTab$lambda$66);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = OmegaPlanner.INSTANCE.queuedSteps();
                $composer2.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            List steps = (List) it$iv4;
            $composer2.endReplaceGroup();
            Iterable $this$filter$iv = TasksTab$lambda$68(runs$delegate);
            int $i$f$filter = 0;
            Collection destination$iv$iv = new ArrayList();
            Iterable $this$filterTo$iv$iv = $this$filter$iv;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                Iterable $this$filter$iv2 = $this$filter$iv;
                TaskRun it = (TaskRun) element$iv$iv;
                int $i$f$filter2 = $i$f$filter;
                Iterable $this$filterTo$iv$iv2 = $this$filterTo$iv$iv;
                if ((it.getState() == TaskRunState.DONE || TasksTab$lambda$69(hidden$delegate).contains(it.getId())) ? false : true) {
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$filter$iv = $this$filter$iv2;
                $i$f$filter = $i$f$filter2;
                $this$filterTo$iv$iv = $this$filterTo$iv$iv2;
            }
            ArrayList arrayList = (List) destination$iv$iv;
            Function1[] function1Arr = new Function1[3];
            $composer2.startReplaceGroup(-985961526);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaShellKt.TasksTab$lambda$76$lambda$75((TaskRun) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            $composer2.endReplaceGroup();
            function1Arr[0] = (Function1) it$iv5;
            $composer2.startReplaceGroup(-985960330);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaShellKt.TasksTab$lambda$78$lambda$77((TaskRun) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            $composer2.endReplaceGroup();
            function1Arr[1] = (Function1) it$iv6;
            $composer2.startReplaceGroup(-985959754);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = new Function1() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OmegaShellKt.TasksTab$lambda$80$lambda$79((TaskRun) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            $composer2.endReplaceGroup();
            function1Arr[2] = (Function1) it$iv7;
            List active = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(function1Arr));
            Iterable $this$filter$iv3 = TasksTab$lambda$66(plans$delegate);
            int $i$f$filter3 = 0;
            Collection destination$iv$iv2 = new ArrayList();
            Iterable $this$filterTo$iv$iv3 = $this$filter$iv3;
            for (Object element$iv$iv2 : $this$filterTo$iv$iv3) {
                Iterable $this$filter$iv4 = $this$filter$iv3;
                Plan it2 = (Plan) element$iv$iv2;
                int $i$f$filter4 = $i$f$filter3;
                Iterable $this$filterTo$iv$iv4 = $this$filterTo$iv$iv3;
                if ((it2.getState() == PlanState.RUNNING || it2.getState() == PlanState.DRAFT || TasksTab$lambda$69(hidden$delegate).contains(it2.getId())) ? false : true) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
                $this$filter$iv3 = $this$filter$iv4;
                $i$f$filter3 = $i$f$filter4;
                $this$filterTo$iv$iv3 = $this$filterTo$iv$iv4;
            }
            List recent = CollectionsKt.take((List) destination$iv$iv2, 20);
            $composer2.startReplaceGroup(-985954582);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(nav);
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaShellKt.TasksTab$lambda$83$lambda$82(nav);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                it$iv8 = value$iv7;
            }
            Function0 newPlan = (Function0) it$iv8;
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 203394230, "C420@21510L81,420@21489L102,423@21681L85,425@21825L5496,421@21600L5721:OmegaShell.kt#ekthvz");
                OmegaTabHeader("任务", ComposableLambdaKt.rememberComposableLambda(-1399560127, true, new OmegaShellKt$TasksTab$1$1(haptics, newPlan), $composer2, 54), $composer2, 54, 0);
                boolean zTasksTab$lambda$71 = TasksTab$lambda$71(refreshing$delegate);
                $composer2.startReplaceGroup(976392826);
                ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
                invalid$iv = $composer2.changedInstance(scope) | $composer2.changedInstance(queue);
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv8 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaShellKt.TasksTab$lambda$86$lambda$85$lambda$84(scope, refreshing$delegate, queue);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                    it$iv = value$iv8;
                }
                $composer2.endReplaceGroup();
                PullToRefreshKt.PullToRefreshBox(zTasksTab$lambda$71, (Function0) it$iv, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(-1590238794, true, new OmegaShellKt$TasksTab$1$3(steps, active, recent, newPlan, s, ctx, nav, queue), $composer2, 54), $composer2, 1573248, 56);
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
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i4 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 203394230, "C420@21510L81,420@21489L102,423@21681L85,425@21825L5496,421@21600L5721:OmegaShell.kt#ekthvz");
            OmegaTabHeader("任务", ComposableLambdaKt.rememberComposableLambda(-1399560127, true, new OmegaShellKt$TasksTab$1$1(haptics, newPlan), $composer2, 54), $composer2, 54, 0);
            boolean zTasksTab$lambda$72 = TasksTab$lambda$71(refreshing$delegate);
            $composer2.startReplaceGroup(976392826);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaShell.kt#9igjgp");
            invalid$iv = $composer2.changedInstance(scope) | $composer2.changedInstance(queue);
            it$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv9 = new Function0() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OmegaShellKt.TasksTab$lambda$86$lambda$85$lambda$84(scope, refreshing$delegate, queue);
                }
            };
            $composer2.updateRememberedValue(value$iv9);
            it$iv = value$iv9;
            $composer2.endReplaceGroup();
            PullToRefreshKt.PullToRefreshBox(zTasksTab$lambda$72, (Function0) it$iv, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(-1590238794, true, new OmegaShellKt$TasksTab$1$3(steps, active, recent, newPlan, s, ctx, nav, queue), $composer2, 54), $composer2, 1573248, 56);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaShellKt.TasksTab$lambda$87(nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<Plan> TasksTab$lambda$66(State<? extends List<Plan>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final List<TaskRun> TasksTab$lambda$68(State<? extends List<TaskRun>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final Set<String> TasksTab$lambda$69(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    private static final boolean TasksTab$lambda$71(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TasksTab$lambda$72(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable TasksTab$lambda$76$lambda$75(TaskRun it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.getState() != TaskRunState.RUNNING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable TasksTab$lambda$78$lambda$77(TaskRun it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(-it.getPriority());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable TasksTab$lambda$80$lambda$79(TaskRun it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getCreatedAt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TasksTab$lambda$83$lambda$82(NavController $nav) {
        NavController.navigate$default($nav, OmegaRoutes.plan$default(OmegaRoutes.INSTANCE, null, null, 3, null), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TasksTab$lambda$86$lambda$85$lambda$84(CoroutineScope $scope, MutableState $refreshing$delegate, TaskRunQueue $queue) {
        TasksTab$lambda$72($refreshing$delegate, true);
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new OmegaShellKt$TasksTab$1$2$1$1($queue, $refreshing$delegate, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void retryPlan(Context ctx, Plan p) {
        Iterable $this$filter$iv = p.getSteps();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            PlanStep it = (PlanStep) element$iv$iv;
            if (it.getStatus() == StepStatus.FAILED) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List failed = (List) destination$iv$iv;
        if (failed.isEmpty()) {
            OmegaPlanner.INSTANCE.start(ctx, p.getId());
        } else {
            List $this$forEach$iv = failed;
            for (Object element$iv : $this$forEach$iv) {
                PlanStep it2 = (PlanStep) element$iv;
                OmegaPlanner.INSTANCE.retry(ctx, p.getId(), it2.getId());
            }
        }
        OmegaToast.INSTANCE.show("已重试「" + StringsKt.take(p.getGoal(), 12) + "」", OmegaToastData.Tone.OK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TaskRowCard(final Function0<Unit> function0, Modifier modifier, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        long jM5240getWhite0d7_KjU;
        int i2;
        Object obj;
        float f;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-865007114);
        ComposerKt.sourceInformation($composer2, "C(TaskRowCard)P(2,1)518@27818L7,519@27830L469:OmegaShell.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            modifier3 = i3 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-865007114, $dirty2, -1, "com.omegabot.ui.TaskRowCard (OmegaShell.kt:517)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.m836paddingVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(4)), 0.0f, 1, null).then(modifier3), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM()));
            if (s.getDark()) {
                jM5240getWhite0d7_KjU = s.m9389getSurface0d7_KjU();
                i2 = 14;
                obj = null;
                f = 0.86f;
            } else {
                jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                i2 = 14;
                obj = null;
                f = 0.92f;
            }
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f), null, 2, null);
            Modifier.Companion companionPressable$default = Modifier.INSTANCE;
            if (function0 != null) {
                companionPressable$default = OmegaMotionKt.pressable$default(companionPressable$default, false, false, function0, 3, null);
            }
            Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(modifierM260backgroundbw27NRU$default.then(companionPressable$default), Dp.m7946constructorimpl(14));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            int $changed$iv = (($dirty2 << 3) & 7168) | 384;
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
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
            modifier3 = modifier2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return OmegaShellKt.TaskRowCard$lambda$90(function0, modifier4, function3, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StepStatus runStepStatus(TaskRun r) {
        switch (WhenMappings.$EnumSwitchMapping$1[r.getState().ordinal()]) {
            case 1:
                return StepStatus.RUNNING;
            case 2:
                return StepStatus.WAITING;
            case 3:
                return StepStatus.FAILED;
            default:
                return StepStatus.PENDING;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String runStateLabel(TaskRunState st) {
        switch (WhenMappings.$EnumSwitchMapping$1[st.ordinal()]) {
            case 1:
                return "执行中";
            case 2:
                return "暂停 · 等你";
            case 3:
                return "失败";
            case 4:
                return "完成";
            default:
                return "排队中";
        }
    }

    public static final void StatusDot(final StepStatus st, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(st, "st");
        Composer $composer2 = $composer.startRestartGroup(1360320663);
        ComposerKt.sourceInformation($composer2, "C(StatusDot)546@28831L7:OmegaShell.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(st) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1360320663, $dirty2, -1, "com.omegabot.ui.StatusDot (OmegaShell.kt:545)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            switch (WhenMappings.$EnumSwitchMapping$2[st.ordinal()]) {
                case 1:
                    $composer2.startReplaceGroup(1154123063);
                    ComposerKt.sourceInformation($composer2, "548@28885L31");
                    OmegaComponentsKt.m9138LiveDotooI7E80(s.m9378getAccent20d7_KjU(), null, false, Dp.m7946constructorimpl(9), 0L, $composer2, 3072, 22);
                    $composer2.endReplaceGroup();
                    break;
                case 2:
                    $composer2.startReplaceGroup(1154125044);
                    ComposerKt.sourceInformation($composer2, "549@28947L28");
                    OmegaComponentsKt.m9138LiveDotooI7E80(s.m9391getWarn0d7_KjU(), null, false, Dp.m7946constructorimpl(9), 0L, $composer2, 3072, 22);
                    $composer2.endReplaceGroup();
                    break;
                case 3:
                    $composer2.startReplaceGroup(1154126849);
                    ComposerKt.sourceInformation($composer2, "550@29003L41");
                    OmegaComponentsKt.m9138LiveDotooI7E80(s.m9387getOk0d7_KjU(), null, false, Dp.m7946constructorimpl(9), 0L, $composer2, 3456, 18);
                    $composer2.endReplaceGroup();
                    break;
                case 4:
                    $composer2.startReplaceGroup(1154129122);
                    ComposerKt.sourceInformation($composer2, "551@29074L42");
                    OmegaComponentsKt.m9138LiveDotooI7E80(s.m9379getBad0d7_KjU(), null, false, Dp.m7946constructorimpl(9), 0L, $composer2, 3456, 18);
                    $composer2.endReplaceGroup();
                    break;
                default:
                    $composer2.startReplaceGroup(1154131011);
                    ComposerKt.sourceInformation($composer2, "552@29133L43");
                    OmegaComponentsKt.m9138LiveDotooI7E80(s.m9385getInk20d7_KjU(), null, false, Dp.m7946constructorimpl(9), 0L, $composer2, 3456, 18);
                    $composer2.endReplaceGroup();
                    break;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaShellKt.StatusDot$lambda$91(st, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void OmegaRowGroup(final List<OmegaRowSpec> rows, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        long jM5240getWhite0d7_KjU;
        int i2;
        Object obj;
        float f;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Intrinsics.checkNotNullParameter(rows, "rows");
        Composer $composer2 = $composer.startRestartGroup(1417949551);
        ComposerKt.sourceInformation($composer2, "C(OmegaRowGroup)P(1)562@29634L7,563@29646L1118:OmegaShell.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(rows) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            Modifier.Companion modifier3 = i3 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1417949551, $dirty, -1, "com.omegabot.ui.OmegaRowGroup (OmegaShell.kt:561)");
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume;
            Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(PaddingKt.m837paddingVpY3zN4$default(modifier3, Dp.m7946constructorimpl(16), 0.0f, 2, null), 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9278getCardD9Ej5fM()));
            if (s.getDark()) {
                jM5240getWhite0d7_KjU = s.m9389getSurface0d7_KjU();
                i2 = 14;
                obj = null;
                f = 0.86f;
            } else {
                jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                i2 = 14;
                obj = null;
                f = 0.92f;
            }
            Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f), null, 2, null);
            int $changed$iv = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            String str = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier modifier4 = modifier3;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            int i5 = 0;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1877208675, "C:OmegaShell.kt#ekthvz");
            $composer2.startReplaceGroup(632181697);
            ComposerKt.sourceInformation($composer2, "*568@29936L671");
            List<OmegaRowSpec> $this$forEachIndexed$iv = rows;
            int $i$f$forEachIndexed = 0;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                OmegaRowSpec r = (OmegaRowSpec) item$iv;
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                int i7 = i5;
                int compositeKeyHash$iv$iv2 = compositeKeyHash$iv$iv;
                int $changed$iv2 = $changed$iv;
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, false, r.getOnClick(), 3, null), Dp.m7946constructorimpl(18), Dp.m7946constructorimpl(15));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str2);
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
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i9 = ((384 >> 6) & 112) | 6;
                RowScope $this$OmegaRowGroup_u24lambda_u2495_u24lambda_u2494_u24lambda_u2493 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 1654605114, "C569@30108L238:OmegaShell.kt#ekthvz");
                Modifier modifier$iv3 = RowScope.weight$default($this$OmegaRowGroup_u24lambda_u2495_u24lambda_u2494_u24lambda_u2493, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                int $changed$iv$iv$iv3 = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, $changed$iv$iv$iv3);
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str);
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                String str3 = str;
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, str2);
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor3;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer2.useNode();
                }
                String str4 = str2;
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i11 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1632486582, "C570@30158L76:OmegaShell.kt#ekthvz");
                TextKt.m3225Text4IGK_g(r.getTitle(), (Modifier) null, r.getDanger() ? s.m9379getBad0d7_KjU() : s.m9384getInk0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, 0, 0, 65530);
                $composer2.startReplaceGroup(-362978132);
                ComposerKt.sourceInformation($composer2, "571@30274L54");
                if (r.getSub() != null) {
                    TextKt.m3225Text4IGK_g(r.getSub(), (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, 0, 0, 65530);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-1470638476);
                ComposerKt.sourceInformation($composer2, "573@30389L86,573@30477L28");
                if (r.getTrailing() != null) {
                    TextKt.m3225Text4IGK_g(r.getTrailing(), (Modifier) null, s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getCaption(), $composer2, 0, 0, 65018);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-1470633399);
                ComposerKt.sourceInformation($composer2, "574@30539L54");
                if (!r.getDanger()) {
                    IconKt.m2682Iconww6aTOc(ChevronRightKt.getChevronRight(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, s.m9385getInk20d7_KjU(), $composer2, 48, 4);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(632204038);
                ComposerKt.sourceInformation($composer2, "576@30644L104");
                int i12 = index$iv;
                if (i12 < CollectionsKt.getLastIndex(rows)) {
                    Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(18), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 1, null), Dp.m7946constructorimpl((float) 0.5d));
                    long jM9381getEdge0d7_KjU = s.m9381getEdge0d7_KjU();
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(modifierM873height3ABfNKs, Color.m5201copywmQWz5c(jM9381getEdge0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9381getEdge0d7_KjU) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9381getEdge0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9381getEdge0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9381getEdge0d7_KjU) : 0.0f), null, 2, null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                index$iv = index$iv2;
                i5 = i7;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                compositeKeyHash$iv$iv = compositeKeyHash$iv$iv2;
                $changed$iv = $changed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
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
            modifier2 = modifier4;
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaShellKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return OmegaShellKt.OmegaRowGroup$lambda$96(rows, modifier2, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }
}
