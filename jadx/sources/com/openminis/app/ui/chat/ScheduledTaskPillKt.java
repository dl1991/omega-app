package com.openminis.app.ui.chat;

import android.content.Context;
import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ScheduleKt;
import androidx.compose.material.icons.outlined.HourglassEmptyKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.AlphaKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.R;
import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.scheduled.ScheduledRunNow;
import com.openminis.app.scheduled.ScheduledSessionHold;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import com.openminis.app.ui.glass.FrostKt;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ScheduledTaskPill.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0001¢\u0006\u0002\u0010\u0005\u001ac\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0003¢\u0006\u0002\u0010\u0011\u001a\u001d\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0018\u001a\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\nH\u0003¢\u0006\u0002\u0010\u001b\u001a \u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002\u001a\u001f\u0010#\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0002\u0010$\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%²\u0006\u0010\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u008a\u0084\u0002²\u0006\u0016\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020+0*X\u008a\u0084\u0002²\u0006\u0016\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020-0*X\u008a\u0084\u0002²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010(X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"ScheduledTaskPill", "", "currentSessionId", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PillCard", "state", "Lcom/openminis/app/ui/chat/ScheduledPillModel$State;", MainScreenWatch.KEY_NOW, "", "onOpen", "onHide", "onCancelAll", "runNowOffered", "", "onRunNow", "(Lcom/openminis/app/ui/chat/ScheduledPillModel$State;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TabularDigits", "Landroidx/compose/ui/text/TextStyle;", "PillRing", "fraction", "", "waiting", "(FZLandroidx/compose/runtime/Composer;I)V", "visibleCountdown", "remainingMs", "(JLandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "formatMeasures", "locale", "Ljava/util/Locale;", "width", "Landroid/icu/text/MeasureFormat$FormatWidth;", "c", "Lcom/openminis/app/ui/chat/ScheduledPillModel$Coarse;", "spokenText", "(Lcom/openminis/app/ui/chat/ScheduledPillModel$State;Ljava/lang/Long;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_githubDebug", "tasks", "", "Lcom/openminis/app/scheduled/ScheduledTask;", "running", "", "", "agentJobs", "Lcom/openminis/app/agent/jobs/AgentJob;", "openTask", "confirmCancelAll", "menuOpen"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScheduledTaskPillKt {
    private static final TextStyle TabularDigits = new TextStyle(0, 0, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, "tnum", 0, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777151, (DefaultConstructorMarker) null);

    /* JADX INFO: compiled from: ScheduledTaskPill.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScheduledPillModel.Phase.values().length];
            try {
                iArr[ScheduledPillModel.Phase.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ScheduledPillModel.Phase.WAITING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ScheduledPillModel.Phase.COUNTDOWN.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PillCard$lambda$51(ScheduledPillModel.State state, long j, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, Composer composer, int i2) {
        PillCard(state, j, function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PillRing$lambda$55(float f, boolean z, int i, Composer composer, int i2) {
        PillRing(f, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskPill$lambda$29(Function0 function0, int i, Composer composer, int i2) {
        ScheduledTaskPill(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ScheduledTaskPill(final Function0<String> currentSessionId, Composer $composer, final int $changed) {
        ScheduledTaskPillKt$ScheduledTaskPill$1$1 value$iv;
        ScheduledTaskPillKt$ScheduledTaskPill$2$1 value$iv2;
        EnterTransition enterTransitionPlus;
        ExitTransition exitTransitionPlus;
        final MutableState openTask$delegate;
        String sessionId;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(currentSessionId, "currentSessionId");
        Composer $composer3 = $composer.startRestartGroup(-1809872038);
        ComposerKt.sourceInformation($composer3, "C(ScheduledTaskPill)121@5634L7,122@5660L61,123@5742L38,124@5833L34,124@5808L60,125@5924L16,126@5984L16,127@6016L59,133@6421L96,137@6596L53,137@6572L77,141@6879L7,143@6959L262,143@6921L300,154@7294L49,155@7372L34,160@7652L1790,156@7411L2031,204@9810L28,207@10037L437,214@10504L136,203@9766L885:ScheduledTaskPill.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(currentSessionId) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1809872038, $dirty2, -1, "com.openminis.app.ui.chat.ScheduledTaskPill (ScheduledTaskPill.kt:120)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            $composer3.startReplaceGroup(958232086);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Object value$iv3 = new ScheduledTaskManager(applicationContext);
                $composer3.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            ScheduledTaskManager manager = (ScheduledTaskManager) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(958234687);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = manager.getStore().observe();
                $composer3.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            }
            Flow tasksFlow = (Flow) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(958237595);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = manager.getStore().all();
                $composer3.updateRememberedValue(value$iv5);
                it$iv3 = value$iv5;
            }
            $composer3.endReplaceGroup();
            final State tasks$delegate = SnapshotStateKt.collectAsState(tasksFlow, (List) it$iv3, null, $composer3, 0, 2);
            final State running$delegate = SnapshotStateKt.collectAsState(ScheduledSessionHold.INSTANCE.getRunningTaskIds(), null, $composer3, 0, 1);
            final State agentJobs$delegate = SnapshotStateKt.collectAsState(AgentJobRegistry.INSTANCE.getJobs(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(958243476);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer3.updateRememberedValue(value$iv6);
                it$iv4 = value$iv6;
            }
            final MutableLongState now$delegate = (MutableLongState) it$iv4;
            $composer3.endReplaceGroup();
            String sessionId2 = currentSessionId.invoke();
            ScheduledPillModel scheduledPillModel = ScheduledPillModel.INSTANCE;
            List<ScheduledTask> listScheduledTaskPill$lambda$3 = ScheduledTaskPill$lambda$3(tasks$delegate);
            Set<String> setKeySet = ScheduledTaskPill$lambda$4(running$delegate).keySet();
            long jScheduledTaskPill$lambda$7 = ScheduledTaskPill$lambda$7(now$delegate);
            $composer3.startReplaceGroup(958256473);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(tasks$delegate) | $composer3.changed(running$delegate) | $composer3.changed(agentJobs$delegate);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(ScheduledTaskPillKt.ScheduledTaskPill$lambda$10$lambda$9(tasks$delegate, running$delegate, agentJobs$delegate, now$delegate, (String) obj));
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                it$iv5 = value$iv7;
            }
            $composer3.endReplaceGroup();
            List<PillJob> listJobs = scheduledPillModel.jobs(sessionId2, listScheduledTaskPill$lambda$3, setKeySet, jScheduledTaskPill$lambda$7, (Function1) it$iv5);
            List<PillJob> $this$mapTo$iv = listJobs;
            Collection destination$iv = new HashSet();
            for (Object item$iv : $this$mapTo$iv) {
                PillJob it = (PillJob) item$iv;
                destination$iv.add(it.getId());
                $this$mapTo$iv = $this$mapTo$iv;
            }
            HashSet liveIds = (HashSet) destination$iv;
            $composer3.startReplaceGroup(958262030);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(liveIds) | $composer3.changed(sessionId2);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv = new ScheduledTaskPillKt$ScheduledTaskPill$1$1(liveIds, sessionId2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv6;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(liveIds, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer3, 0);
            Set<String> setEmptySet = ScheduledPillDismissals.INSTANCE.getHidden().get(sessionId2);
            if (setEmptySet == null) {
                setEmptySet = SetsKt.emptySet();
            }
            ScheduledPillModel.State state = ScheduledPillModel.INSTANCE.isDismissed(liveIds, setEmptySet) ? null : ScheduledPillModel.INSTANCE.state(listJobs);
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = AndroidCompositionLocals_androidKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) objConsume2;
            boolean shown = state != null;
            Boolean boolValueOf = Boolean.valueOf(shown);
            $composer3.startReplaceGroup(958273855);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(shown) | $composer3.changedInstance(lifecycleOwner);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new ScheduledTaskPillKt$ScheduledTaskPill$2$1(shown, lifecycleOwner, now$delegate, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv7;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, lifecycleOwner, (Function2) value$iv2, $composer3, 0);
            boolean reduceMotion = ComposerPlaceholderUiKt.animationsDisabled(context);
            $composer3.startReplaceGroup(958284362);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            Object value$iv8 = $composer3.rememberedValue();
            if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv8);
            }
            MutableState openTask$delegate2 = (MutableState) value$iv8;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(958286843);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            Object value$iv9 = $composer3.rememberedValue();
            if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv9);
            }
            final MutableState confirmCancelAll$delegate = (MutableState) value$iv9;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(958290085);
            ComposerKt.sourceInformation($composer3, "158@7530L7");
            if (reduceMotion) {
                enterTransitionPlus = EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(0, 0, null, 6, null), 0.0f, 2, null);
            } else {
                $composer3.startReplaceGroup(958291872);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
                Object it$iv8 = $composer3.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(ScheduledTaskPillKt.ScheduledTaskPill$lambda$21$lambda$20(((Integer) obj).intValue()));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv10);
                    it$iv8 = value$iv10;
                }
                $composer3.endReplaceGroup();
                enterTransitionPlus = EnterExitTransitionKt.slideInVertically$default(null, (Function1) it$iv8, 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(958293064);
            ComposerKt.sourceInformation($composer3, "159@7625L7");
            if (reduceMotion) {
                exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(0, 0, null, 6, null), 0.0f, 2, null);
            } else {
                $composer3.startReplaceGroup(958294912);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
                Object it$iv9 = $composer3.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv11 = new Function1() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(ScheduledTaskPillKt.ScheduledTaskPill$lambda$23$lambda$22(((Integer) obj).intValue()));
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11);
                    it$iv9 = value$iv11;
                }
                $composer3.endReplaceGroup();
                exitTransitionPlus = EnterExitTransitionKt.slideOutVertically$default(null, (Function1) it$iv9, 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null));
            }
            $composer3.endReplaceGroup();
            AnimatedVisibilityKt.AnimatedVisibility(shown, (Modifier) null, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(966745986, true, new AnonymousClass5(state, tasks$delegate, sessionId2, liveIds, running$delegate, context, manager, now$delegate, openTask$delegate2, confirmCancelAll$delegate), $composer3, 54), $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 18);
            ScheduledTask t = ScheduledTaskPill$lambda$15(openTask$delegate2);
            $composer3.startReplaceGroup(958353832);
            ComposerKt.sourceInformation($composer3, "*199@9693L19,196@9477L246");
            if (t == null) {
                openTask$delegate = openTask$delegate2;
                sessionId = sessionId2;
            } else {
                ScheduledTaskMarker scheduledTaskMarker = new ScheduledTaskMarker(t.getId(), t.getLabel(), ScheduledTask.nextTriggerMs$default(t, 0L, 1, null), t.getPrompt(), null, false, null, null, null, null, PointerIconCompat.TYPE_TEXT, null);
                $composer3.startReplaceGroup(-837094773);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
                Object it$iv10 = $composer3.rememberedValue();
                if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                    openTask$delegate = openTask$delegate2;
                    Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduledTaskPillKt.ScheduledTaskPill$lambda$26$lambda$25$lambda$24(openTask$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv12);
                    it$iv10 = value$iv12;
                } else {
                    openTask$delegate = openTask$delegate2;
                }
                $composer3.endReplaceGroup();
                sessionId = sessionId2;
                ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet(scheduledTaskMarker, sessionId, (Function0) it$iv10, $composer3, 384);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            if (ScheduledTaskPill$lambda$18(confirmCancelAll$delegate)) {
                $composer3.startReplaceGroup(958364853);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
                Object it$iv11 = $composer3.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduledTaskPillKt.ScheduledTaskPill$lambda$28$lambda$27(confirmCancelAll$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv13);
                    it$iv11 = value$iv13;
                }
                $composer3.endReplaceGroup();
                $composer2 = $composer3;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv11, ComposableLambdaKt.rememberComposableLambda(1734846695, true, new AnonymousClass8(manager, sessionId, confirmCancelAll$delegate), $composer3, 54), null, ComposableLambdaKt.rememberComposableLambda(-2072073495, true, new AnonymousClass9(confirmCancelAll$delegate), $composer3, 54), null, ComposableSingletons$ScheduledTaskPillKt.INSTANCE.m10613getLambda3$app_githubDebug(), ComposableSingletons$ScheduledTaskPillKt.INSTANCE.m10614getLambda4$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskPillKt.ScheduledTaskPill$lambda$29(currentSessionId, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ScheduledTask> ScheduledTaskPill$lambda$3(State<? extends List<ScheduledTask>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, Integer> ScheduledTaskPill$lambda$4(State<? extends Map<String, Integer>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    private static final Map<String, AgentJob> ScheduledTaskPill$lambda$5(State<? extends Map<String, AgentJob>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ScheduledTaskPill$lambda$7(MutableLongState $now$delegate) {
        MutableLongState $this$getValue$iv = $now$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ScheduledTaskPill$lambda$10$lambda$9(State $tasks$delegate, State $running$delegate, State $agentJobs$delegate, MutableLongState $now$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ScheduledSessionHold.INSTANCE.upstreamUnfinished(it, ScheduledTaskPill$lambda$3($tasks$delegate), ScheduledTaskPill$lambda$4($running$delegate).keySet(), ScheduledTaskPill$lambda$5($agentJobs$delegate), ScheduledTaskPill$lambda$7($now$delegate));
    }

    private static final ScheduledTask ScheduledTaskPill$lambda$15(MutableState<ScheduledTask> mutableState) {
        MutableState<ScheduledTask> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskPill$lambda$16(MutableState<ScheduledTask> mutableState, ScheduledTask scheduledTask) {
        mutableState.setValue(scheduledTask);
    }

    private static final boolean ScheduledTaskPill$lambda$18(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskPill$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ScheduledTaskPill$lambda$21$lambda$20(int it) {
        return -it;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskPillKt$ScheduledTaskPill$5, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskPill.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function3<AnimatedVisibilityScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmCancelAll$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ HashSet<String> $liveIds;
        final /* synthetic */ ScheduledTaskManager $manager;
        final /* synthetic */ MutableLongState $now$delegate;
        final /* synthetic */ MutableState<ScheduledTask> $openTask$delegate;
        final /* synthetic */ State<Map<String, Integer>> $running$delegate;
        final /* synthetic */ String $sessionId;
        final /* synthetic */ ScheduledPillModel.State $state;
        final /* synthetic */ State<List<ScheduledTask>> $tasks$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass5(ScheduledPillModel.State state, State<? extends List<ScheduledTask>> state2, String str, HashSet<String> hashSet, State<? extends Map<String, Integer>> state3, Context context, ScheduledTaskManager scheduledTaskManager, MutableLongState mutableLongState, MutableState<ScheduledTask> mutableState, MutableState<Boolean> mutableState2) {
            this.$state = state;
            this.$tasks$delegate = state2;
            this.$sessionId = str;
            this.$liveIds = hashSet;
            this.$running$delegate = state3;
            this.$context = context;
            this.$manager = scheduledTaskManager;
            this.$now$delegate = mutableLongState;
            this.$openTask$delegate = mutableState;
            this.$confirmCancelAll$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
            invoke(animatedVisibilityScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            ComposerKt.sourceInformation($composer, "C165@7790L54,166@7867L183,170@8078L27,175@8443L386,183@8854L571,162@7713L1723:ScheduledTaskPill.kt#6dln9g");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(966745986, $changed, -1, "com.openminis.app.ui.chat.ScheduledTaskPill.<anonymous> (ScheduledTaskPill.kt:161)");
            }
            final ScheduledPillModel.State s = this.$state;
            if (s == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            long jScheduledTaskPill$lambda$7 = ScheduledTaskPillKt.ScheduledTaskPill$lambda$7(this.$now$delegate);
            $composer.startReplaceGroup(-837155634);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$tasks$delegate) | $composer.changed(s);
            final State<List<ScheduledTask>> state = this.$tasks$delegate;
            final MutableState<ScheduledTask> mutableState = this.$openTask$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$ScheduledTaskPill$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskPillKt.AnonymousClass5.invoke$lambda$2$lambda$1(state, s, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            Function0 function0 = (Function0) it$iv;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-837153041);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            boolean invalid$iv2 = $composer.changed(this.$sessionId) | $composer.changedInstance(this.$liveIds);
            final String str = this.$sessionId;
            final HashSet<String> hashSet = this.$liveIds;
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$ScheduledTaskPill$5$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskPillKt.AnonymousClass5.invoke$lambda$4$lambda$3(str, hashSet);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            Function0 function1 = (Function0) it$iv2;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-837146445);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            final MutableState<Boolean> mutableState2 = this.$confirmCancelAll$delegate;
            Object it$iv3 = $composer.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$ScheduledTaskPill$5$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskPillKt.AnonymousClass5.invoke$lambda$6$lambda$5(mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            Function0 function2 = (Function0) it$iv3;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-837134406);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            boolean invalid$iv3 = $composer.changed(s) | $composer.changed(this.$running$delegate);
            final State<Map<String, Integer>> state2 = this.$running$delegate;
            Object it$iv4 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$ScheduledTaskPill$5$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(ScheduledTaskPillKt.AnonymousClass5.invoke$lambda$8$lambda$7(s, state2));
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            Function0 function3 = (Function0) it$iv4;
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(-837121069);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            boolean invalid$iv4 = $composer.changed(this.$tasks$delegate) | $composer.changed(s) | $composer.changedInstance(this.$context) | $composer.changedInstance(this.$manager) | $composer.changed(this.$sessionId);
            final Context context = this.$context;
            final ScheduledTaskManager scheduledTaskManager = this.$manager;
            final String str2 = this.$sessionId;
            final State<List<ScheduledTask>> state3 = this.$tasks$delegate;
            final MutableLongState mutableLongState = this.$now$delegate;
            Object value$iv5 = $composer.rememberedValue();
            if (invalid$iv4 || value$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$ScheduledTaskPill$5$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskPillKt.AnonymousClass5.invoke$lambda$12$lambda$11(context, s, scheduledTaskManager, str2, state3, mutableLongState);
                    }
                };
                $composer.updateRememberedValue(value$iv5);
            }
            $composer.endReplaceGroup();
            ScheduledTaskPillKt.PillCard(s, jScheduledTaskPill$lambda$7, function0, function1, function2, function3, (Function0) value$iv5, $composer, CpioConstants.C_ISBLK);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(State $tasks$delegate, ScheduledPillModel.State $s, MutableState $openTask$delegate) {
            Iterable $this$firstOrNull$iv = ScheduledTaskPillKt.ScheduledTaskPill$lambda$3($tasks$delegate);
            for (Object element$iv : $this$firstOrNull$iv) {
                ScheduledTask it = (ScheduledTask) element$iv;
                if (Intrinsics.areEqual(it.getId(), $s.getJob().getId())) {
                    ScheduledTaskPillKt.ScheduledTaskPill$lambda$16($openTask$delegate, (ScheduledTask) element$iv);
                    return Unit.INSTANCE;
                }
            }
            element$iv = null;
            ScheduledTaskPillKt.ScheduledTaskPill$lambda$16($openTask$delegate, (ScheduledTask) element$iv);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(String $sessionId, HashSet $liveIds) {
            AppLogger.INSTANCE.info("SchedPill", "hide session=" + StringsKt.take($sessionId, 8) + " tasks=" + $liveIds.size());
            ScheduledPillDismissals.INSTANCE.hide($liveIds, $sessionId);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(MutableState $confirmCancelAll$delegate) {
            ScheduledTaskPillKt.ScheduledTaskPill$lambda$19($confirmCancelAll$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$8$lambda$7(ScheduledPillModel.State $s, State $running$delegate) {
            return ScheduledRunNow.INSTANCE.canOffer($s.getPhase() == ScheduledPillModel.Phase.COUNTDOWN, $s.getJob().getNextFireAt(), ScheduledTaskPillKt.ScheduledTaskPill$lambda$4($running$delegate).keySet().contains($s.getJob().getId()), ScheduledRunNow.INSTANCE.isStarting($s.getJob().getId()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$11(Context $context, ScheduledPillModel.State $s, ScheduledTaskManager $manager, String $sessionId, State $tasks$delegate, MutableLongState $now$delegate) {
            Object element$iv;
            Iterable $this$firstOrNull$iv = ScheduledTaskPillKt.ScheduledTaskPill$lambda$3($tasks$delegate);
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (!Intrinsics.areEqual(((ScheduledTask) element$iv).getId(), $s.getJob().getId()));
            ScheduledTask it2 = (ScheduledTask) element$iv;
            String shown = it2 != null ? ScheduledTaskManager.INSTANCE.pendingRunKey$app_githubDebug(it2, ScheduledTaskPillKt.ScheduledTaskPill$lambda$7($now$delegate)) : null;
            boolean started = ScheduledRunNow.start$default(ScheduledRunNow.INSTANCE, $context, $s.getJob().getId(), $manager, shown, 0L, 16, null);
            AppLogger.INSTANCE.info("SchedPill", "run now session=" + StringsKt.take($sessionId, 8) + " task=" + StringsKt.take($s.getJob().getId(), 8) + " started=" + started);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ScheduledTaskPill$lambda$23$lambda$22(int it) {
        return -it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskPill$lambda$26$lambda$25$lambda$24(MutableState $openTask$delegate) {
        $openTask$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskPill$lambda$28$lambda$27(MutableState $confirmCancelAll$delegate) {
        ScheduledTaskPill$lambda$19($confirmCancelAll$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskPillKt$ScheduledTaskPill$8, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskPill.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmCancelAll$delegate;
        final /* synthetic */ ScheduledTaskManager $manager;
        final /* synthetic */ String $sessionId;

        AnonymousClass8(ScheduledTaskManager scheduledTaskManager, String str, MutableState<Boolean> mutableState) {
            this.$manager = scheduledTaskManager;
            this.$sessionId = str;
            this.$confirmCancelAll$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C208@10076L277,208@10055L405:ScheduledTaskPill.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1734846695, $changed, -1, "com.openminis.app.ui.chat.ScheduledTaskPill.<anonymous> (ScheduledTaskPill.kt:208)");
            }
            $composer.startReplaceGroup(-837082259);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$manager) | $composer.changed(this.$sessionId);
            final ScheduledTaskManager scheduledTaskManager = this.$manager;
            final String str = this.$sessionId;
            final MutableState<Boolean> mutableState = this.$confirmCancelAll$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$ScheduledTaskPill$8$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskPillKt.AnonymousClass8.invoke$lambda$1$lambda$0(scheduledTaskManager, str, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ScheduledTaskPillKt.INSTANCE.m10611getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ScheduledTaskManager $manager, String $sessionId, MutableState $confirmCancelAll$delegate) {
            ScheduledTaskPillKt.ScheduledTaskPill$lambda$19($confirmCancelAll$delegate, false);
            int n = $manager.disableAllCreatedBy($sessionId, "user cancelled all from the timer pill");
            AppLogger.INSTANCE.info("SchedPill", "cancel all session=" + StringsKt.take($sessionId, 8) + " cancelled=" + n);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskPillKt$ScheduledTaskPill$9, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskPill.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass9 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmCancelAll$delegate;

        AnonymousClass9(MutableState<Boolean> mutableState) {
            this.$confirmCancelAll$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmCancelAll$delegate) {
            ScheduledTaskPillKt.ScheduledTaskPill$lambda$19($confirmCancelAll$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C215@10543L28,215@10522L104:ScheduledTaskPill.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2072073495, $changed, -1, "com.openminis.app.ui.chat.ScheduledTaskPill.<anonymous> (ScheduledTaskPill.kt:215)");
            }
            $composer.startReplaceGroup(-837067564);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmCancelAll$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$ScheduledTaskPill$9$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskPillKt.AnonymousClass9.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ScheduledTaskPillKt.INSTANCE.m10612getLambda2$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PillCard(final ScheduledPillModel.State state, final long now, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Boolean> function3, final Function0<Unit> function4, Composer $composer, final int $changed) {
        Long remainingMs;
        String clock;
        float ring;
        Function0<ComposeUiNode> function5;
        Function0<ComposeUiNode> function6;
        int $dirty;
        final String runNowLabel;
        Composer $composer2;
        Function0<ComposeUiNode> function7;
        Function0<ComposeUiNode> function8;
        Function0<ComposeUiNode> function9;
        String clock2;
        String strWidthTemplate;
        final MutableState menuOpen$delegate;
        Function0<ComposeUiNode> function10;
        Composer $composer3 = $composer.startRestartGroup(1551842019);
        ComposerKt.sourceInformation($composer3, "C(PillCard)P(6!1,3,2!1,5)232@10967L7,233@10995L34,247@11781L30,248@11827L45,249@11893L40,250@11956L46,251@12025L43,254@12112L5398:ScheduledTaskPill.kt#6dln9g");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(state) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(now) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer3.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer3.changedInstance(function3) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty2 |= $composer3.changedInstance(function4) ? 1048576 : 524288;
        }
        int $dirty3 = $dirty2;
        if ((599187 & $dirty3) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $dirty = $dirty3;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1551842019, $dirty3, -1, "com.openminis.app.ui.chat.PillCard (ScheduledTaskPill.kt:231)");
            }
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final HapticFeedback haptics = (HapticFeedback) objConsume;
            $composer3.startReplaceGroup(482985853);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            Object value$iv = $composer3.rememberedValue();
            if (value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            }
            final MutableState menuOpen$delegate2 = (MutableState) value$iv;
            $composer3.endReplaceGroup();
            Long nextFireAt = state.getJob().getNextFireAt();
            if (nextFireAt != null) {
                long it = nextFireAt.longValue();
                remainingMs = Long.valueOf(it - now);
            } else {
                remainingMs = null;
            }
            boolean running = state.getPhase() == ScheduledPillModel.Phase.RUNNING;
            switch (WhenMappings.$EnumSwitchMapping$0[state.getPhase().ordinal()]) {
                case 1:
                    $composer3.startReplaceGroup(482993638);
                    ComposerKt.sourceInformation($composer3, "237@11238L43");
                    clock = StringResources_androidKt.stringResource(R.string.sched_pill_running, $composer3, 0);
                    $composer3.endReplaceGroup();
                    break;
                case 2:
                    $composer3.startReplaceGroup(482996454);
                    ComposerKt.sourceInformation($composer3, "238@11326L43");
                    clock = StringResources_androidKt.stringResource(R.string.sched_pill_waiting, $composer3, 0);
                    $composer3.endReplaceGroup();
                    break;
                case 3:
                    $composer3.startReplaceGroup(2088077592);
                    ComposerKt.sourceInformation($composer3, "*239@11435L20");
                    if (remainingMs == null) {
                        clock = null;
                    } else {
                        long it2 = remainingMs.longValue();
                        clock = visibleCountdown(it2, $composer3, 0);
                    }
                    if (clock == null) {
                        clock = "";
                    }
                    $composer3.endReplaceGroup();
                    break;
                default:
                    $composer3.startReplaceGroup(482991811);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            String counter = ScheduledPillModel.INSTANCE.runCounter(state.getJob(), running);
            switch (WhenMappings.$EnumSwitchMapping$0[state.getPhase().ordinal()]) {
                case 1:
                    ring = 1.0f;
                    break;
                case 2:
                    ring = 0.0f;
                    break;
                case 3:
                    ring = ScheduledPillModel.INSTANCE.progress(state.getJob(), now);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            final String spoken = spokenText(state, remainingMs, $composer3, $dirty3 & 14);
            final String hint = StringResources_androidKt.stringResource(R.string.sched_pill_a11y_hint, $composer3, 0);
            final String hideLabel = StringResources_androidKt.stringResource(R.string.sched_pill_hide, $composer3, 0);
            final String cancelLabel = StringResources_androidKt.stringResource(R.string.sched_pill_cancel_all, $composer3, 0);
            String runNowLabel2 = StringResources_androidKt.stringResource(R.string.sched_pill_run_now, $composer3, 0);
            final boolean offerRunNow = function3.invoke().booleanValue();
            Alignment center = Alignment.INSTANCE.getCenter();
            String clock3 = clock;
            float ring2 = ring;
            float ring3 = 6;
            Modifier modifier$iv$iv = PaddingKt.m838paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(ring3), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function5 = constructor;
                $composer3.createNode(function5);
            } else {
                function5 = constructor;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1475038938, "C258@12285L5219:ScheduledTaskPill.kt#6dln9g");
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function6 = constructor2;
                $composer3.createNode(function6);
            } else {
                function6 = constructor2;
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
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 40171619, "C263@12540L98,267@12846L159,272@13071L557,259@12303L3990,331@16359L20,331@16381L1113,331@16306L1188:ScheduledTaskPill.kt#6dln9g");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier.Companion companion = Modifier.INSTANCE;
            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
            float fM7946constructorimpl = Dp.m7946constructorimpl(6);
            long scheduledAccent = ScheduledTaskCardKt.getScheduledAccent();
            Modifier modifierM11207frostedvM50KUM = FrostKt.m11207frostedvM50KUM(companion, circleShape, null, false, fM7946constructorimpl, null, Color.m5201copywmQWz5c(scheduledAccent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent) : 0.06f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent) : 0.0f), $composer3, 1600518, 18);
            float fM7946constructorimpl2 = Dp.m7946constructorimpl((float) 0.75d);
            long scheduledAccent2 = ScheduledTaskCardKt.getScheduledAccent();
            Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(modifierM11207frostedvM50KUM, fM7946constructorimpl2, Color.m5201copywmQWz5c(scheduledAccent2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent2) : 0.28f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent2) : 0.0f), RoundedCornerShapeKt.getCircleShape());
            $composer3.startReplaceGroup(1525328856);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(haptics);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskPillKt.PillCard$lambda$50$lambda$49$lambda$36$lambda$35(haptics, menuOpen$delegate2);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer3.endReplaceGroup();
            Modifier modifierM310combinedClickablehoGz1lA = ClickableKt.m310combinedClickablehoGz1lA(modifierM272borderxT4_qwU, (239 & 1) != 0, (239 & 2) != 0 ? null : null, (239 & 4) != 0 ? null : null, (239 & 8) != 0 ? null : null, (239 & 16) != 0 ? null : (Function0) it$iv, (239 & 32) != 0 ? null : null, (239 & 64) != 0, (239 & 128) != 0 ? null : null, function0);
            $composer3.startReplaceGroup(1525336454);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            $dirty = $dirty3;
            boolean invalid$iv2 = (($dirty3 & 896) == 256) | $composer3.changed(spoken) | $composer3.changed(hint) | $composer3.changed(offerRunNow) | $composer3.changed(runNowLabel2) | (($dirty3 & 3670016) == 1048576) | $composer3.changed(hideLabel) | (($dirty3 & 7168) == 2048) | $composer3.changed(cancelLabel) | ((57344 & $dirty3) == 16384);
            Object value$iv3 = $composer3.rememberedValue();
            if (invalid$iv2 || value$iv3 == Composer.INSTANCE.getEmpty()) {
                runNowLabel = runNowLabel2;
                value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduledTaskPillKt.PillCard$lambda$50$lambda$49$lambda$42$lambda$41(spoken, hint, offerRunNow, runNowLabel, hideLabel, cancelLabel, function0, function4, function1, function2, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
            } else {
                runNowLabel = runNowLabel2;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv$iv2 = PaddingKt.m838paddingqDBjuR0(SemanticsModifierKt.clearAndSetSemantics(modifierM310combinedClickablehoGz1lA, (Function1) value$iv3), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(13), Dp.m7946constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            $composer2 = $composer3;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function7 = constructor3;
                $composer3.createNode(function7);
            } else {
                function7 = constructor3;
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
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i6 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 302794181, "C284@13745L84,295@14246L2033:ScheduledTaskPill.kt#6dln9g");
            PillRing(ring2, state.getPhase() == ScheduledPillModel.Phase.WAITING, $composer3, 0);
            $composer3.startReplaceGroup(-128778697);
            ComposerKt.sourceInformation($composer3, "286@13890L321");
            if (state.getOthers() > 0) {
                TextKt.m3225Text4IGK_g("+" + state.getOthers(), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 0.0f, 14, null), ScheduledTaskCardKt.getScheduledAccent(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200112, 3072, 122832);
            }
            $composer3.endReplaceGroup();
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifier$iv$iv3 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(8), 0.0f, 0.0f, 0.0f, 14, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically2, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv4 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function8 = constructor4;
                $composer3.createNode(function8);
            } else {
                function8 = constructor4;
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
            int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i8 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1812943551, "C298@14520L898:ScheduledTaskPill.kt#6dln9g");
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenterStart();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv5 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function9 = constructor5;
                $composer3.createNode(function9);
            } else {
                function9 = constructor5;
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
            int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1003560791, "C300@14681L299,305@15005L391:ScheduledTaskPill.kt#6dln9g");
            boolean isStatus = state.getPhase() != ScheduledPillModel.Phase.COUNTDOWN;
            if (isStatus) {
                strWidthTemplate = "0";
                clock2 = clock3;
            } else {
                clock2 = clock3;
                strWidthTemplate = ScheduledPillModel.INSTANCE.widthTemplate(clock2);
            }
            TextKt.m3225Text4IGK_g(strWidthTemplate, AlphaKt.alpha(Modifier.INSTANCE, 0.0f), 0L, TextUnitKt.getSp(17), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TabularDigits, $composer3, 199728, 1575936, 57300);
            TextKt.m3225Text4IGK_g(clock2, (Modifier) null, ScheduledTaskCardKt.getScheduledAccent(), TextUnitKt.getSp(isStatus ? 13 : 17), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TabularDigits, $composer3, 196992, 1576320, 53202);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-2019699443);
            ComposerKt.sourceInformation($composer3, "316@15486L753");
            if (counter != null) {
                Alignment centerEnd = Alignment.INSTANCE.getCenterEnd();
                Modifier modifier$iv$iv4 = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7946constructorimpl(5), 0.0f, 0.0f, 0.0f, 14, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(centerEnd, false);
                int $changed$iv$iv6 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv4);
                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function10 = constructor6;
                    $composer3.createNode(function10);
                } else {
                    function10 = constructor6;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                int i12 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1002563893, "C317@15603L292,322@15924L289:ScheduledTaskPill.kt#6dln9g");
                TextKt.m3225Text4IGK_g(ScheduledPillModel.INSTANCE.widthTemplate(counter), AlphaKt.alpha(Modifier.INSTANCE, 0.0f), 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, TabularDigits, $composer3, 199728, 1575936, 57300);
                long sp = TextUnitKt.getSp(12);
                FontWeight medium = FontWeight.INSTANCE.getMedium();
                TextStyle textStyle = TabularDigits;
                long scheduledAccent3 = ScheduledTaskCardKt.getScheduledAccent();
                TextKt.m3225Text4IGK_g(counter, (Modifier) null, Color.m5201copywmQWz5c(scheduledAccent3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent3) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent3) : 0.0f), sp, (FontStyle) null, medium, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyle, $composer3, 200064, 1576320, 53202);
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
            boolean zPillCard$lambda$31 = PillCard$lambda$31(menuOpen$delegate2);
            $composer3.startReplaceGroup(1525441133);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                menuOpen$delegate = menuOpen$delegate2;
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskPillKt.PillCard$lambda$50$lambda$49$lambda$48$lambda$47(menuOpen$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            } else {
                menuOpen$delegate = menuOpen$delegate2;
            }
            $composer3.endReplaceGroup();
            AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zPillCard$lambda$31, (Function0) it$iv2, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-13653678, true, new ScheduledTaskPillKt$PillCard$1$1$5(offerRunNow, function4, function1, function2, runNowLabel, menuOpen$delegate, hideLabel, cancelLabel), $composer3, 54), $composer3, 48, 48, 2044);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskPillKt.PillCard$lambda$51(state, now, function0, function1, function2, function3, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean PillCard$lambda$31(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PillCard$lambda$32(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PillCard$lambda$50$lambda$49$lambda$36$lambda$35(HapticFeedback $haptics, MutableState $menuOpen$delegate) {
        $haptics.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5990getLongPress5zf0vsI());
        PillCard$lambda$32($menuOpen$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PillCard$lambda$50$lambda$49$lambda$42$lambda$41(String $spoken, String $hint, boolean $offerRunNow, String $runNowLabel, String $hideLabel, String $cancelLabel, final Function0 $onOpen, final Function0 $onRunNow, final Function0 $onHide, final Function0 $onCancelAll, SemanticsPropertyReceiver clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        SemanticsPropertiesKt.setContentDescription(clearAndSetSemantics, $spoken);
        SemanticsPropertiesKt.m7147setRolekuIjeqM(clearAndSetSemantics, Role.INSTANCE.m7128getButtono7Vup1c());
        SemanticsPropertiesKt.onClick(clearAndSetSemantics, $hint, new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ScheduledTaskPillKt.PillCard$lambda$50$lambda$49$lambda$42$lambda$41$lambda$37($onOpen));
            }
        });
        CustomAccessibilityAction[] customAccessibilityActionArr = new CustomAccessibilityAction[3];
        customAccessibilityActionArr[0] = $offerRunNow ? new CustomAccessibilityAction($runNowLabel, new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ScheduledTaskPillKt.PillCard$lambda$50$lambda$49$lambda$42$lambda$41$lambda$38($onRunNow));
            }
        }) : null;
        customAccessibilityActionArr[1] = new CustomAccessibilityAction($hideLabel, new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ScheduledTaskPillKt.PillCard$lambda$50$lambda$49$lambda$42$lambda$41$lambda$39($onHide));
            }
        });
        customAccessibilityActionArr[2] = new CustomAccessibilityAction($cancelLabel, new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ScheduledTaskPillKt.PillCard$lambda$50$lambda$49$lambda$42$lambda$41$lambda$40($onCancelAll));
            }
        });
        SemanticsPropertiesKt.setCustomActions(clearAndSetSemantics, CollectionsKt.listOfNotNull((Object[]) customAccessibilityActionArr));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PillCard$lambda$50$lambda$49$lambda$42$lambda$41$lambda$37(Function0 $onOpen) {
        $onOpen.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PillCard$lambda$50$lambda$49$lambda$42$lambda$41$lambda$38(Function0 $onRunNow) {
        $onRunNow.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PillCard$lambda$50$lambda$49$lambda$42$lambda$41$lambda$39(Function0 $onHide) {
        $onHide.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PillCard$lambda$50$lambda$49$lambda$42$lambda$41$lambda$40(Function0 $onCancelAll) {
        $onCancelAll.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PillCard$lambda$50$lambda$49$lambda$48$lambda$47(MutableState $menuOpen$delegate) {
        PillCard$lambda$32($menuOpen$delegate, false);
        return Unit.INSTANCE;
    }

    private static final void PillRing(final float fraction, final boolean waiting, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-168599616);
        ComposerKt.sourceInformation($composer2, "C(PillRing)362@17823L1085:ScheduledTaskPill.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(fraction) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(waiting) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-168599616, $dirty, -1, "com.openminis.app.ui.chat.PillRing (ScheduledTaskPill.kt:361)");
            }
            Alignment center = Alignment.INSTANCE.getCenter();
            Modifier modifier$iv$iv = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(26));
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            int $changed$iv$iv = (54 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1006680006, "C363@17947L727,363@17907L767,380@18683L219:ScheduledTaskPill.kt#6dln9g");
            Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(26));
            $composer2.startReplaceGroup(586663889);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskPill.kt#9igjgp");
            boolean invalid$iv = ($dirty & 14) == 4;
            Object value$iv = $composer2.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduledTaskPillKt.PillRing$lambda$54$lambda$53$lambda$52(fraction, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierM887size3ABfNKs, (Function1) value$iv, $composer2, 6);
            IconKt.m2682Iconww6aTOc(waiting ? HourglassEmptyKt.getHourglassEmpty(Icons.Outlined.INSTANCE) : ScheduleKt.getSchedule(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), ScheduledTaskCardKt.getScheduledAccent(), $composer2, 3504, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskPillKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskPillKt.PillRing$lambda$55(fraction, waiting, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PillRing$lambda$54$lambda$53$lambda$52(float $fraction, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float stroke = Canvas.mo422toPx0680j_4(Dp.m7946constructorimpl((float) 2.5d));
        float f = 2;
        float inset = stroke / f;
        long scheduledAccent = ScheduledTaskCardKt.getScheduledAccent();
        DrawScope.m5763drawCircleVaOC9Bg$default(Canvas, Color.m5201copywmQWz5c(scheduledAccent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent) : 0.0f), 0.0f, 0L, 0.0f, null, null, 0, 126, null);
        long scheduledAccent2 = ScheduledTaskCardKt.getScheduledAccent();
        DrawScope.m5763drawCircleVaOC9Bg$default(Canvas, Color.m5201copywmQWz5c(scheduledAccent2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent2) : 0.18f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent2) : 0.0f), (Size.m5027getMinDimensionimpl(Canvas.mo5782getSizeNHjbRc()) / f) - inset, 0L, 0.0f, new Stroke(stroke, 0.0f, 0, 0, null, 30, null), null, 0, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
        if ($fraction > 0.0f) {
            long v1$iv$iv = Float.floatToRawIntBits(inset);
            long v2$iv$iv = Float.floatToRawIntBits(inset);
            long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
            long arg0$iv = Canvas.mo5782getSizeNHjbRc();
            int bits$iv$iv$iv = (int) (arg0$iv >> 32);
            float width$iv = Float.intBitsToFloat(bits$iv$iv$iv) - stroke;
            long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
            int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
            float height$iv = Float.intBitsToFloat(bits$iv$iv$iv2) - stroke;
            long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
            long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
            DrawScope.m5761drawArcyD3GUKo$default(Canvas, ScheduledTaskCardKt.getScheduledAccent(), -90.0f, $fraction * 360.0f, false, jM4951constructorimpl, Size.m5019constructorimpl((v1$iv$iv2 << 32) | (4294967295L & v2$iv$iv2)), 0.0f, new Stroke(stroke, 0.0f, StrokeCap.INSTANCE.m5574getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        }
        return Unit.INSTANCE;
    }

    private static final String visibleCountdown(long remainingMs, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-534248643);
        ComposerKt.sourceInformation($composer, "C(visibleCountdown)394@19225L7:ScheduledTaskPill.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-534248643, $changed, -1, "com.openminis.app.ui.chat.visibleCountdown (ScheduledTaskPill.kt:391)");
        }
        String it = ScheduledPillModel.INSTANCE.countdown(remainingMs);
        if (it != null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return it;
        }
        ScheduledPillModel.Coarse c = ScheduledPillModel.INSTANCE.coarse(remainingMs);
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Locale locale = ((Context) objConsume).getResources().getConfiguration().getLocales().get(0);
        Intrinsics.checkNotNull(locale);
        String measures = formatMeasures(locale, MeasureFormat.FormatWidth.NARROW, c);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return measures;
    }

    private static final String formatMeasures(Locale locale, MeasureFormat.FormatWidth width, ScheduledPillModel.Coarse c) {
        Object objM13175constructorimpl;
        List $this$formatMeasures_u24lambda_u2457 = CollectionsKt.createListBuilder();
        if (c.getDays() > 0) {
            $this$formatMeasures_u24lambda_u2457.add(new Measure(Long.valueOf(c.getDays()), MeasureUnit.DAY));
            if (c.getHours() > 0) {
                $this$formatMeasures_u24lambda_u2457.add(new Measure(Long.valueOf(c.getHours()), MeasureUnit.HOUR));
            }
        } else {
            if (c.getHours() > 0) {
                $this$formatMeasures_u24lambda_u2457.add(new Measure(Long.valueOf(c.getHours()), MeasureUnit.HOUR));
            }
            if (c.getMinutes() > 0 || c.getHours() == 0) {
                $this$formatMeasures_u24lambda_u2457.add(new Measure(Long.valueOf(c.getMinutes()), MeasureUnit.MINUTE));
            }
        }
        Collection measures = CollectionsKt.build($this$formatMeasures_u24lambda_u2457);
        try {
            Result.Companion companion = Result.INSTANCE;
            MeasureFormat measureFormat = MeasureFormat.getInstance(locale, width);
            Collection $this$toTypedArray$iv = measures;
            Measure[] measureArr = (Measure[]) $this$toTypedArray$iv.toArray(new Measure[0]);
            objM13175constructorimpl = Result.m13175constructorimpl(measureFormat.formatMeasures((Measure[]) Arrays.copyOf(measureArr, measureArr.length)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "";
        }
        return (String) objM13175constructorimpl;
    }

    private static final String spokenText(ScheduledPillModel.State state, Long remainingMs, Composer $composer, int $changed) {
        String strStringResource;
        Object objM13175constructorimpl;
        String spoken;
        $composer.startReplaceGroup(-59636718);
        ComposerKt.sourceInformation($composer, "C(spokenText)P(1)415@20183L46,*443@22012L59:ScheduledTaskPill.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-59636718, $changed, -1, "com.openminis.app.ui.chat.spokenText (ScheduledTaskPill.kt:414)");
        }
        List parts = CollectionsKt.mutableListOf(StringResources_androidKt.stringResource(R.string.sched_pill_a11y_title, $composer, 0), state.getJob().getTitle());
        List list = parts;
        String strStringResource2 = null;
        switch (WhenMappings.$EnumSwitchMapping$0[state.getPhase().ordinal()]) {
            case 1:
                $composer.startReplaceGroup(-1373088879);
                ComposerKt.sourceInformation($composer, "417@20326L48");
                strStringResource = StringResources_androidKt.stringResource(R.string.sched_pill_a11y_running, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(-1373085903);
                ComposerKt.sourceInformation($composer, "418@20419L48");
                strStringResource = StringResources_androidKt.stringResource(R.string.sched_pill_a11y_waiting, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case 3:
                $composer.startReplaceGroup(384107836);
                ComposerKt.sourceInformation($composer, "421@20630L49");
                Integer remaining = state.getJob().getRemaining();
                $composer.startReplaceGroup(-1373081757);
                ComposerKt.sourceInformation($composer, "*420@20554L58");
                if (remaining == null) {
                    strStringResource = null;
                } else {
                    int it = remaining.intValue();
                    strStringResource = StringResources_androidKt.stringResource(R.string.sched_pill_a11y_upcoming_left, new Object[]{Integer.valueOf(it)}, $composer, 0);
                }
                $composer.endReplaceGroup();
                if (strStringResource == null) {
                    strStringResource = StringResources_androidKt.stringResource(R.string.sched_pill_a11y_upcoming, $composer, 0);
                }
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(-1373090583);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
        }
        list.add(strStringResource);
        Integer numRunNumber = ScheduledPillModel.INSTANCE.runNumber(state.getJob(), state.getPhase() == ScheduledPillModel.Phase.RUNNING);
        $composer.startReplaceGroup(-1373074220);
        ComposerKt.sourceInformation($composer, "*424@20834L54,425@20906L47");
        if (numRunNumber != null) {
            int n = numRunNumber.intValue();
            List list2 = parts;
            Integer runTotal = state.getJob().getRunTotal();
            if (runTotal != null) {
                int it2 = runTotal.intValue();
                strStringResource2 = StringResources_androidKt.stringResource(R.string.sched_pill_a11y_run_of, new Object[]{Integer.valueOf(n), Integer.valueOf(it2)}, $composer, 0);
            }
            if (strStringResource2 == null) {
                strStringResource2 = StringResources_androidKt.stringResource(R.string.sched_pill_a11y_run, new Object[]{Integer.valueOf(n)}, $composer, 0);
            }
            list2.add(strStringResource2);
            Unit unit = Unit.INSTANCE;
        }
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-1373067499);
        ComposerKt.sourceInformation($composer, "428@21076L7,*441@21914L56");
        if (remainingMs != null && state.getPhase() != ScheduledPillModel.Phase.WAITING) {
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Locale locale = ((Context) objConsume).getResources().getConfiguration().getLocales().get(0);
            long s = (RangesKt.coerceAtLeast(remainingMs.longValue(), 0L) + ((long) 999)) / ((long) 1000);
            if (s >= 86400) {
                Intrinsics.checkNotNull(locale);
                long j = 86400;
                spoken = formatMeasures(locale, MeasureFormat.FormatWidth.WIDE, new ScheduledPillModel.Coarse(s / j, (s % j) / ((long) 3600), 0L));
            } else if (s >= 3600) {
                Intrinsics.checkNotNull(locale);
                long j2 = 3600;
                spoken = formatMeasures(locale, MeasureFormat.FormatWidth.WIDE, new ScheduledPillModel.Coarse(0L, s / j2, (s % j2) / ((long) 60)));
            } else {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    List $this$spokenText_u24lambda_u2463_u24lambda_u2462 = CollectionsKt.createListBuilder();
                    long j3 = 60;
                    if (s / j3 > 0) {
                        $this$spokenText_u24lambda_u2463_u24lambda_u2462.add(new Measure(Long.valueOf(s / j3), MeasureUnit.MINUTE));
                    }
                    $this$spokenText_u24lambda_u2463_u24lambda_u2462.add(new Measure(Long.valueOf(s % j3), MeasureUnit.SECOND));
                    Collection m = CollectionsKt.build($this$spokenText_u24lambda_u2463_u24lambda_u2462);
                    MeasureFormat measureFormat = MeasureFormat.getInstance(locale, MeasureFormat.FormatWidth.WIDE);
                    Collection $this$toTypedArray$iv = m;
                    Measure[] measureArr = (Measure[]) $this$toTypedArray$iv.toArray(new Measure[0]);
                    objM13175constructorimpl = Result.m13175constructorimpl(measureFormat.formatMeasures((Measure[]) Arrays.copyOf(measureArr, measureArr.length)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = "";
                }
                spoken = (String) objM13175constructorimpl;
            }
            Intrinsics.checkNotNull(spoken);
            if (spoken.length() > 0) {
                parts.add(StringResources_androidKt.stringResource(R.string.sched_pill_a11y_next_in, new Object[]{spoken}, $composer, 0));
            }
        }
        $composer.endReplaceGroup();
        if (state.getOthers() > 0) {
            parts.add(StringResources_androidKt.stringResource(R.string.sched_pill_a11y_more, new Object[]{Integer.valueOf(state.getOthers())}, $composer, 0));
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(parts, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strJoinToString$default;
    }
}
