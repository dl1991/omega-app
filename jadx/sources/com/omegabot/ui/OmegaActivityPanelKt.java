package com.omegabot.ui;

import android.os.Bundle;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.navigation.compose.NavHostControllerKt;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.uistate.UiStates;
import com.omegabot.core.OmegaActivityFeed;
import com.omegabot.core.OmegaPlanner;
import com.omegabot.core.Plan;
import com.omegabot.core.PlanState;
import com.omegabot.core.PlanStep;
import com.omegabot.core.StepStatus;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.service.SessionActivityTracker;
import com.openminis.app.ui.chat.ChatToolFormattingKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaActivityPanel.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u001a\u0015\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f²\u0006\f\u0010\r\u001a\u0004\u0018\u00010\u000eX\u008a\u0084\u0002²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0001X\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0001X\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0001X\u008a\u0084\u0002²\u0006\u0010\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u008a\u0084\u0002²\u0006\u0010\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018X\u008a\u0084\u0002²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0006X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0006X\u008a\u008e\u0002"}, d2 = {"omegaStepLabel", "", "tool", ChatSearchUnits.TITLE, "fmtDur", "ms", "", "OmegaActivityPanelHost", "", "nav", "Landroidx/navigation/NavHostController;", "(Landroidx/navigation/NavHostController;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "entry", "Landroidx/navigation/NavBackStackEntry;", "processing", "", "thinking", "", "toolRunning", "toolName", "toolTitle", "sessionId", "tasks", "", "Lcom/openminis/app/service/SessionActivityTracker$OverlayTask;", "steps", "Lcom/omegabot/core/OmegaActivityFeed$Step;", "plans", "Lcom/omegabot/core/Plan;", "demo", UiStates.EXPANDED, "startedAt", MainScreenWatch.KEY_NOW}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaActivityPanelKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaActivityPanelHost$lambda$2(NavHostController navHostController, int i, Composer composer, int i2) {
        OmegaActivityPanelHost(navHostController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaActivityPanelHost$lambda$26(NavHostController navHostController, int i, Composer composer, int i2) {
        OmegaActivityPanelHost(navHostController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaActivityPanelHost$lambda$35(NavHostController navHostController, int i, Composer composer, int i2) {
        OmegaActivityPanelHost(navHostController, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    public static final String omegaStepLabel(String tool, String title) {
        Intrinsics.checkNotNullParameter(tool, "tool");
        String base = ChatToolFormattingKt.friendlyToolTitleFor(tool);
        String t = title != null ? StringsKt.trim((CharSequence) title).toString() : null;
        if (t == null) {
            t = "";
        }
        boolean z = true;
        if (t.length() == 0) {
            return base;
        }
        CharSequence $this$any$iv = t;
        for (int i = 0; i < $this$any$iv.length(); i++) {
            char element$iv = $this$any$iv.charAt(i);
            char it = (19968 > element$iv || element$iv >= 40960) ? (char) 0 : (char) 1;
            if (it != 0) {
                return z ? t : base + ScheduledTaskDetailModel.CARD_SEPARATOR + t;
            }
        }
        z = false;
        if (z) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fmtDur(long ms) {
        StringBuilder sbAppend;
        long s = RangesKt.coerceAtLeast(ms / ((long) 1000), 0L);
        if (s < 60) {
            sbAppend = new StringBuilder().append(s);
        } else {
            long j = 60;
            sbAppend = new StringBuilder().append(s / j).append(" 分 ").append(s % j);
        }
        return sbAppend.append(" 秒").toString();
    }

    /* JADX WARN: Code duplicated, block: B:192:0x054f  */
    /* JADX WARN: Code duplicated, block: B:196:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:200:0x066d  */
    public static final void OmegaActivityPanelHost(final NavHostController nav, Composer $composer, final int $changed) {
        Object element$iv;
        PlanStep planStep;
        String doing;
        Function0<ComposeUiNode> function0;
        CompositionLocalMap localMap$iv$iv;
        Object it$iv;
        Object it$iv2;
        Composer $composer2;
        Object element$iv2;
        Iterable steps;
        Object element$iv3;
        Bundle arguments;
        NavDestination destination;
        Intrinsics.checkNotNullParameter(nav, "nav");
        Composer $composer3 = $composer.startRestartGroup(1671204062);
        ComposerKt.sourceInformation($composer3, "C(OmegaActivityPanelHost)89@3918L30,94@4173L16,95@4244L16,96@4321L16,97@4397L16,98@4475L16,99@4553L16,100@4623L16,101@4681L16,102@4734L16,105@4858L16,107@5004L25,107@4987L42,108@5055L29,108@5034L50,109@5106L35,110@5157L59,111@5244L290,111@5221L313,123@5789L7,124@5815L22,137@6444L7570:OmegaActivityPanel.kt#ekthvz");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(nav) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1671204062, $dirty2, -1, "com.omegabot.ui.OmegaActivityPanelHost (OmegaActivityPanel.kt:88)");
            }
            State<NavBackStackEntry> stateCurrentBackStackEntryAsState = NavHostControllerKt.currentBackStackEntryAsState(nav, $composer3, $dirty2 & 14);
            NavBackStackEntry navBackStackEntryOmegaActivityPanelHost$lambda$1 = OmegaActivityPanelHost$lambda$1(stateCurrentBackStackEntryAsState);
            String route = (navBackStackEntryOmegaActivityPanelHost$lambda$1 == null || (destination = navBackStackEntryOmegaActivityPanelHost$lambda$1.getDestination()) == null) ? null : destination.getRoute();
            if (!Intrinsics.areEqual(route, Routes.CHAT)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaActivityPanelKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OmegaActivityPanelKt.OmegaActivityPanelHost$lambda$2(nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            State processing$delegate = SnapshotStateKt.collectAsState(SessionActivityTracker.INSTANCE.getProcessingSessions(), null, $composer3, 0, 1);
            State thinking$delegate = SnapshotStateKt.collectAsState(SessionActivityTracker.INSTANCE.isThinking(), null, $composer3, 0, 1);
            State toolRunning$delegate = SnapshotStateKt.collectAsState(SessionActivityTracker.INSTANCE.isToolRunning(), null, $composer3, 0, 1);
            State toolName$delegate = SnapshotStateKt.collectAsState(SessionActivityTracker.INSTANCE.getCurrentToolName(), null, $composer3, 0, 1);
            State toolTitle$delegate = SnapshotStateKt.collectAsState(SessionActivityTracker.INSTANCE.getCurrentToolTitle(), null, $composer3, 0, 1);
            State sessionId$delegate = SnapshotStateKt.collectAsState(SessionActivityTracker.INSTANCE.getCurrentSessionId(), null, $composer3, 0, 1);
            State tasks$delegate = SnapshotStateKt.collectAsState(SessionActivityTracker.INSTANCE.getOverlayTasks(), null, $composer3, 0, 1);
            State steps$delegate = SnapshotStateKt.collectAsState(OmegaActivityFeed.INSTANCE.getSteps(), null, $composer3, 0, 1);
            State plans$delegate = SnapshotStateKt.collectAsState(OmegaPlanner.INSTANCE.getPlans(), null, $composer3, 0, 1);
            Iterator it = OmegaActivityPanelHost$lambda$11(plans$delegate).iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (!(((Plan) element$iv).getState() == PlanState.RUNNING));
            Plan plan = (Plan) element$iv;
            State demo$delegate = SnapshotStateKt.collectAsState(OmegaActivityFeed.INSTANCE.getDemo(), null, $composer3, 0, 1);
            boolean active = !OmegaActivityPanelHost$lambda$3(processing$delegate).isEmpty() || OmegaActivityPanelHost$lambda$5(toolRunning$delegate) || OmegaActivityPanelHost$lambda$4(thinking$delegate) || plan != null || OmegaActivityPanelHost$lambda$13(demo$delegate);
            Object[] objArr = new Object[0];
            $composer3.startReplaceGroup(1296050196);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaActivityPanel.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaActivityPanelKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OmegaActivityPanelKt.OmegaActivityPanelHost$lambda$15$lambda$14();
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv3 = value$iv;
            }
            $composer3.endReplaceGroup();
            MutableState expanded$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv3, $composer3, 48);
            Boolean boolValueOf = Boolean.valueOf(OmegaActivityPanelHost$lambda$13(demo$delegate));
            $composer3.startReplaceGroup(1296051832);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaActivityPanel.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(demo$delegate) | $composer3.changed(expanded$delegate);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new OmegaActivityPanelKt$OmegaActivityPanelHost$2$1(demo$delegate, expanded$delegate, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv4 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv4, $composer3, 0);
            $composer3.startReplaceGroup(1296053470);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaActivityPanel.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotLongStateKt.mutableLongStateOf(0L);
                $composer3.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            MutableLongState startedAt$delegate = (MutableLongState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1296055126);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaActivityPanel.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer3.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            MutableLongState now$delegate = (MutableLongState) it$iv6;
            $composer3.endReplaceGroup();
            Boolean boolValueOf2 = Boolean.valueOf(active);
            $composer3.startReplaceGroup(1296058141);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaActivityPanel.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(active) | $composer3.changed(steps$delegate) | $composer3.changed(expanded$delegate);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new OmegaActivityPanelKt$OmegaActivityPanelHost$3$1(active, steps$delegate, startedAt$delegate, now$delegate, expanded$delegate, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv7 = value$iv5;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv7, $composer3, 0);
            NavBackStackEntry navBackStackEntryOmegaActivityPanelHost$lambda$2 = OmegaActivityPanelHost$lambda$1(stateCurrentBackStackEntryAsState);
            String chatId = (navBackStackEntryOmegaActivityPanelHost$lambda$2 == null || (arguments = navBackStackEntryOmegaActivityPanelHost$lambda$2.getArguments()) == null) ? null : arguments.getString("sessionId");
            if (Intrinsics.areEqual(route, Routes.CHAT) && chatId != null && !OmegaActivityPanelHost$lambda$3(processing$delegate).isEmpty() && !OmegaActivityPanelHost$lambda$3(processing$delegate).contains(chatId) && plan == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer3.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaActivityPanelKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OmegaActivityPanelKt.OmegaActivityPanelHost$lambda$26(nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume;
            OmegaHaptics haptics = OmegaNavKt.rememberOmegaHaptics($composer3, 0);
            if (plan == null || (steps = plan.getSteps()) == null) {
                planStep = null;
            } else {
                Iterable $this$firstOrNull$iv = steps;
                int $i$f$firstOrNull = 0;
                Iterator it2 = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        element$iv3 = null;
                        break;
                    }
                    element$iv3 = it2.next();
                    Iterable $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                    int $i$f$firstOrNull2 = $i$f$firstOrNull;
                    if (((PlanStep) element$iv3).getStatus() == StepStatus.RUNNING) {
                        break;
                    }
                    $this$firstOrNull$iv = $this$firstOrNull$iv2;
                    $i$f$firstOrNull = $i$f$firstOrNull2;
                }
                planStep = (PlanStep) element$iv3;
            }
            PlanStep runningStep = planStep;
            if (OmegaActivityPanelHost$lambda$5(toolRunning$delegate) && OmegaActivityPanelHost$lambda$6(toolName$delegate) != null) {
                String strOmegaActivityPanelHost$lambda$6 = OmegaActivityPanelHost$lambda$6(toolName$delegate);
                Intrinsics.checkNotNull(strOmegaActivityPanelHost$lambda$6);
                doing = omegaStepLabel(strOmegaActivityPanelHost$lambda$6, OmegaActivityPanelHost$lambda$7(toolTitle$delegate));
            } else if (OmegaActivityPanelHost$lambda$4(thinking$delegate)) {
                doing = "思考中…";
            } else if (runningStep != null) {
                doing = runningStep.getTitle();
            } else if (!OmegaActivityPanelHost$lambda$3(processing$delegate).isEmpty()) {
                doing = "回复中…";
            } else if (plan != null) {
                doing = "等待下一步";
            } else {
                doing = OmegaActivityPanelHost$lambda$13(demo$delegate) ? "执行命令 · python3 summarize.py" : "空闲";
            }
            String it3 = OmegaActivityPanelHost$lambda$13(demo$delegate) ? "整理明天的天气并写成简报" : null;
            if (it3 == null) {
                it3 = plan != null ? plan.getGoal() : null;
                if (it3 == null) {
                    List<SessionActivityTracker.OverlayTask> listOmegaActivityPanelHost$lambda$9 = OmegaActivityPanelHost$lambda$9(tasks$delegate);
                    int $i$f$lastOrNull = 0;
                    ListIterator<SessionActivityTracker.OverlayTask> listIterator = listOmegaActivityPanelHost$lambda$9.listIterator(listOmegaActivityPanelHost$lambda$9.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            element$iv2 = null;
                            break;
                        }
                        element$iv2 = listIterator.previous();
                        SessionActivityTracker.OverlayTask it4 = (SessionActivityTracker.OverlayTask) element$iv2;
                        List<SessionActivityTracker.OverlayTask> list = listOmegaActivityPanelHost$lambda$9;
                        int $i$f$lastOrNull2 = $i$f$lastOrNull;
                        if (Intrinsics.areEqual(it4.getSessionId(), OmegaActivityPanelHost$lambda$8(sessionId$delegate)) || OmegaActivityPanelHost$lambda$3(processing$delegate).contains(it4.getSessionId())) {
                            break;
                        }
                        listOmegaActivityPanelHost$lambda$9 = list;
                        $i$f$lastOrNull = $i$f$lastOrNull2;
                    }
                    SessionActivityTracker.OverlayTask overlayTask = (SessionActivityTracker.OverlayTask) element$iv2;
                    if (overlayTask == null || (it3 = overlayTask.getTitle()) == null || StringsKt.isBlank(it3)) {
                        it3 = null;
                    }
                    if (it3 == null) {
                        it3 = "当前任务";
                    }
                }
            }
            String task = it3;
            Modifier modifier$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1752115851, "C140@6622L7,141@6702L7,143@6817L7191,138@6522L7486:OmegaActivityPanel.kt#ekthvz");
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(260, 0, null, 6, null);
                $composer3.startReplaceGroup(2134725569);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaActivityPanel.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv6 = new Function1() { // from class: com.omegabot.ui.OmegaActivityPanelKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(OmegaActivityPanelKt.OmegaActivityPanelHost$lambda$34$lambda$31$lambda$30(((Integer) obj).intValue()));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    it$iv = value$iv6;
                }
                $composer3.endReplaceGroup();
                EnterTransition enterTransitionPlus = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default, (Function1) it$iv).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(200, 0, null, 6, null), 0.0f, 2, null));
                TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(200, 0, null, 6, null);
                $composer3.startReplaceGroup(2134728129);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaActivityPanel.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv7 = new Function1() { // from class: com.omegabot.ui.OmegaActivityPanelKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(OmegaActivityPanelKt.OmegaActivityPanelHost$lambda$34$lambda$33$lambda$32(((Integer) obj).intValue()));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv7);
                    it$iv2 = value$iv7;
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                AnimatedVisibilityKt.AnimatedVisibility(active, PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.statusBarsPadding(Modifier.INSTANCE), 0.0f, Dp.m7946constructorimpl(60), 0.0f, 0.0f, 13, null), enterTransitionPlus, EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default2, (Function1) it$iv2).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(160, 0, null, 6, null), 0.0f, 2, null)), (String) null, ComposableLambdaKt.rememberComposableLambda(399374144, true, new OmegaActivityPanelKt$OmegaActivityPanelHost$5$3(s, expanded$delegate, doing, toolRunning$delegate, now$delegate, startedAt$delegate, task, plan, steps$delegate, route, chatId, haptics, nav, sessionId$delegate), $composer3, 54), $composer3, 200064, 16);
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
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i4 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1752115851, "C140@6622L7,141@6702L7,143@6817L7191,138@6522L7486:OmegaActivityPanel.kt#ekthvz");
            TweenSpec tweenSpecTween$default3 = AnimationSpecKt.tween$default(260, 0, null, 6, null);
            $composer3.startReplaceGroup(2134725569);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaActivityPanel.kt#9igjgp");
            it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = new Function1() { // from class: com.omegabot.ui.OmegaActivityPanelKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(OmegaActivityPanelKt.OmegaActivityPanelHost$lambda$34$lambda$31$lambda$30(((Integer) obj).intValue()));
                    }
                };
                $composer3.updateRememberedValue(value$iv8);
                it$iv = value$iv8;
            }
            $composer3.endReplaceGroup();
            EnterTransition enterTransitionPlus2 = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default3, (Function1) it$iv).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(200, 0, null, 6, null), 0.0f, 2, null));
            TweenSpec tweenSpecTween$default4 = AnimationSpecKt.tween$default(200, 0, null, 6, null);
            $composer3.startReplaceGroup(2134728129);
            ComposerKt.sourceInformation($composer3, "CC(remember):OmegaActivityPanel.kt#9igjgp");
            it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = new Function1() { // from class: com.omegabot.ui.OmegaActivityPanelKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(OmegaActivityPanelKt.OmegaActivityPanelHost$lambda$34$lambda$33$lambda$32(((Integer) obj).intValue()));
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
                it$iv2 = value$iv9;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            AnimatedVisibilityKt.AnimatedVisibility(active, PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.statusBarsPadding(Modifier.INSTANCE), 0.0f, Dp.m7946constructorimpl(60), 0.0f, 0.0f, 13, null), enterTransitionPlus2, EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default4, (Function1) it$iv2).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(160, 0, null, 6, null), 0.0f, 2, null)), (String) null, ComposableLambdaKt.rememberComposableLambda(399374144, true, new OmegaActivityPanelKt$OmegaActivityPanelHost$5$3(s, expanded$delegate, doing, toolRunning$delegate, now$delegate, startedAt$delegate, task, plan, steps$delegate, route, chatId, haptics, nav, sessionId$delegate), $composer3, 54), $composer3, 200064, 16);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup3 != null) {
            scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaActivityPanelKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaActivityPanelKt.OmegaActivityPanelHost$lambda$35(nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final NavBackStackEntry OmegaActivityPanelHost$lambda$1(State<NavBackStackEntry> state) {
        Object thisObj$iv = state.getValue();
        return (NavBackStackEntry) thisObj$iv;
    }

    private static final Set<String> OmegaActivityPanelHost$lambda$3(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    private static final boolean OmegaActivityPanelHost$lambda$4(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaActivityPanelHost$lambda$5(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final String OmegaActivityPanelHost$lambda$6(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final String OmegaActivityPanelHost$lambda$7(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String OmegaActivityPanelHost$lambda$8(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final List<SessionActivityTracker.OverlayTask> OmegaActivityPanelHost$lambda$9(State<? extends List<SessionActivityTracker.OverlayTask>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<OmegaActivityFeed.Step> OmegaActivityPanelHost$lambda$10(State<? extends List<OmegaActivityFeed.Step>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final List<Plan> OmegaActivityPanelHost$lambda$11(State<? extends List<Plan>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaActivityPanelHost$lambda$13(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState OmegaActivityPanelHost$lambda$15$lambda$14() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean OmegaActivityPanelHost$lambda$16(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void OmegaActivityPanelHost$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long OmegaActivityPanelHost$lambda$20(MutableLongState $startedAt$delegate) {
        MutableLongState $this$getValue$iv = $startedAt$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long OmegaActivityPanelHost$lambda$23(MutableLongState $now$delegate) {
        MutableLongState $this$getValue$iv = $now$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaActivityPanelHost$lambda$34$lambda$31$lambda$30(int it) {
        return -it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaActivityPanelHost$lambda$34$lambda$33$lambda$32(int it) {
        return -it;
    }
}
