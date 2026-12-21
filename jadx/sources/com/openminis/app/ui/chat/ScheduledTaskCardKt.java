package com.openminis.app.ui.chat;

import android.app.Application;
import android.content.Context;
import android.icu.text.DisplayContext;
import android.icu.text.RelativeDateTimeFormatter;
import android.icu.util.ULocale;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.window.DialogProperties;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import com.openminis.app.scheduled.ScheduledTaskStore;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: ScheduledTaskCard.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0001¢\u0006\u0002\u0010\r\u001a \u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0000\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0016X\u008a\u0084\u0002"}, d2 = {"ScheduledAccent", "Landroidx/compose/ui/graphics/Color;", "getScheduledAccent", "()J", "J", "ScheduledTaskCard", "", "marker", "Lcom/openminis/app/scheduled/ScheduledTaskMarker;", "modifier", "Landroidx/compose/ui/Modifier;", "hostSessionId", "", "(Lcom/openminis/app/scheduled/ScheduledTaskMarker;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "relativeFireTime", "context", "Landroid/content/Context;", "atMs", "", "nowMs", "app_githubDebug", "confirming", "", "cancelled", "showingDetail", "now", "live"}, k = 2, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
public final class ScheduledTaskCardKt {
    private static final long ScheduledAccent = ColorKt.Color(4294286859L);

    /* JADX INFO: compiled from: ScheduledTaskCard.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScheduledTaskDetailModel.RelativeUnit.values().length];
            try {
                iArr[ScheduledTaskDetailModel.RelativeUnit.SECOND.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ScheduledTaskDetailModel.RelativeUnit.MINUTE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ScheduledTaskDetailModel.RelativeUnit.HOUR.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ScheduledTaskDetailModel.RelativeUnit.DAY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ScheduledTaskDetailModel.RelativeUnit.WEEK.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ScheduledTaskDetailModel.RelativeUnit.MONTH.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[ScheduledTaskDetailModel.RelativeUnit.YEAR.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskCard$lambda$25(ScheduledTaskMarker scheduledTaskMarker, Modifier modifier, String str, int i, int i2, Composer composer, int i3) {
        ScheduledTaskCard(scheduledTaskMarker, modifier, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final long getScheduledAccent() {
        return ScheduledAccent;
    }

    public static final void ScheduledTaskCard(final ScheduledTaskMarker marker, Modifier modifier, String hostSessionId, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        String hostSessionId2;
        Modifier modifier3;
        ScheduledTaskCardKt$ScheduledTaskCard$now$2$1 value$iv;
        boolean z;
        Object value$iv2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(marker, "marker");
        Composer $composer3 = $composer.startRestartGroup(2101807102);
        ComposerKt.sourceInformation($composer3, "C(ScheduledTaskCard)P(1,2)77@3361L7,79@3461L34,82@3667L49,84@3822L34,91@4327L300,91@4265L362,105@5025L59,106@5101L123,108@5250L69,108@5225L95,112@5458L43,113@5518L44,114@5579L44,115@5644L53,116@5719L49,119@5949L50,130@6547L46,133@6665L24,155@7369L1254,131@6598L2025,192@8898L22,202@9319L520,212@9869L182,194@9033L256,191@8854L1208:ScheduledTaskCard.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(marker) ? 4 : 2;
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
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            hostSessionId2 = hostSessionId;
        } else if (($changed & 384) == 0) {
            hostSessionId2 = hostSessionId;
            $dirty |= $composer3.changed(hostSessionId2) ? 256 : 128;
        } else {
            hostSessionId2 = hostSessionId;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            $composer2 = $composer3;
        } else {
            modifier3 = i2 != 0 ? (Modifier) Modifier.Companion : modifier2;
            String hostSessionId3 = i3 != 0 ? null : hostSessionId2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2101807102, $dirty2, -1, "com.openminis.app.ui.chat.ScheduledTaskCard (ScheduledTaskCard.kt:76)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM());
            $composer3.startReplaceGroup(578765618);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
            }
            final MutableState confirming$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            String taskId = marker.getTaskId();
            $composer3.startReplaceGroup(578772225);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(taskId);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv2 = value$iv4;
            }
            MutableState cancelled$delegate = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(578777170);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv3 = value$iv5;
            }
            final MutableState showingDetail$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            Long nextFireAtMs = marker.getNextFireAtMs();
            $composer3.startReplaceGroup(578793596);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 14) == 4;
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                value$iv = new ScheduledTaskCardKt$ScheduledTaskCard$now$2$1(marker, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv4;
            }
            $composer3.endReplaceGroup();
            final State now$delegate = SnapshotStateKt.produceState(lValueOf, nextFireAtMs, (Function2) value$iv, $composer3, 0);
            $composer3.startReplaceGroup(578815691);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Object value$iv6 = new ScheduledTaskStore(applicationContext);
                $composer3.updateRememberedValue(value$iv6);
                it$iv5 = value$iv6;
            }
            ScheduledTaskStore store = (ScheduledTaskStore) it$iv5;
            $composer3.endReplaceGroup();
            String taskId2 = marker.getTaskId();
            $composer3.startReplaceGroup(578818187);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(taskId2);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
                final Flow $this$map$iv = store.observe();
                Object value$iv7 = (Flow) new Flow<Boolean>() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$lambda$14$$inlined$map$1

                    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$lambda$14$$inlined$map$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ ScheduledTaskMarker $marker$inlined;
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$lambda$14$$inlined$map$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
                        @DebugMetadata(c = "com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$lambda$14$$inlined$map$1$2", f = "ScheduledTaskCard.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, (Continuation) this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, ScheduledTaskMarker scheduledTaskMarker) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$marker$inlined = scheduledTaskMarker;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0018  */
                        public final Object emit(Object value, Continuation $completion) {
                            AnonymousClass1 anonymousClass1;
                            boolean z;
                            if ($completion instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) $completion;
                                if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label -= Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1($completion);
                                }
                            } else {
                                anonymousClass1 = new AnonymousClass1($completion);
                            }
                            Object $result = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (anonymousClass1.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    FlowCollector flowCollector = this.$this_unsafeFlow;
                                    Iterable tasks = (List) value;
                                    Iterable $this$any$iv = tasks;
                                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                        z = false;
                                    } else {
                                        Iterator<T> it = $this$any$iv.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                Object element$iv = it.next();
                                                ScheduledTask it2 = (ScheduledTask) element$iv;
                                                if (Intrinsics.areEqual(it2.getId(), this.$marker$inlined.getTaskId()) && it2.getEnabled()) {
                                                    z = true;
                                                }
                                            } else {
                                                z = false;
                                            }
                                        }
                                    }
                                    Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(boolBoxBoolean, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    break;
                                case SendReturnMode.PREF_SEND /* 1 */:
                                    ResultKt.throwOnFailure($result);
                                    break;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    public Object collect(FlowCollector collector, Continuation $completion) {
                        Object objCollect = $this$map$iv.collect(new AnonymousClass2(collector, marker), $completion);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                it$iv6 = value$iv7;
            }
            Flow flow = (Flow) it$iv6;
            $composer3.endReplaceGroup();
            String taskId3 = marker.getTaskId();
            $composer3.startReplaceGroup(578822901);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(taskId3);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv7 == Composer.Companion.getEmpty()) {
                ScheduledTask scheduledTask = store.get(marker.getTaskId());
                if (scheduledTask != null) {
                    z = true;
                    boolean z2 = scheduledTask.getEnabled();
                    value$iv2 = Boolean.valueOf(z2);
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    z = true;
                }
                value$iv2 = Boolean.valueOf(z2);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv7;
                z = true;
            }
            boolean zBooleanValue = ((Boolean) value$iv2).booleanValue();
            $composer3.endReplaceGroup();
            String hostSessionId4 = hostSessionId3;
            State live$delegate = SnapshotStateKt.collectAsState(flow, Boolean.valueOf(zBooleanValue), (CoroutineContext) null, $composer3, 0, 2);
            ScheduledTaskDetailModel.CardPhrases phrases = new ScheduledTaskDetailModel.CardPhrases(StringResources_androidKt.stringResource(R.string.scheduled_card_run, $composer3, 0), StringResources_androidKt.stringResource(R.string.scheduled_card_left, $composer3, 0), StringResources_androidKt.stringResource(R.string.scheduled_card_next, $composer3, 0), StringResources_androidKt.stringResource(R.string.scheduled_card_task_complete, $composer3, 0), StringResources_androidKt.stringResource(R.string.scheduled_card_cancelled, $composer3, 0));
            ScheduledTaskDetailModel scheduledTaskDetailModel = ScheduledTaskDetailModel.INSTANCE;
            boolean zScheduledTaskCard$lambda$4 = ScheduledTaskCard$lambda$4(cancelled$delegate);
            long jScheduledTaskCard$lambda$10 = ScheduledTaskCard$lambda$10(now$delegate);
            boolean zScheduledTaskCard$lambda$16 = ScheduledTaskCard$lambda$16(live$delegate);
            $composer3.startReplaceGroup(578845250);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changedInstance(context) | $composer3.changed(now$delegate);
            Object value$iv8 = $composer3.rememberedValue();
            if (invalid$iv5 || value$iv8 == Composer.Companion.getEmpty()) {
                value$iv8 = new Function1() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj) {
                        return ScheduledTaskCardKt.ScheduledTaskCard$lambda$18$lambda$17(context, now$delegate, ((Long) obj).longValue());
                    }
                };
                $composer3.updateRememberedValue(value$iv8);
            }
            $composer3.endReplaceGroup();
            final String subline = scheduledTaskDetailModel.cardSubline(marker, zScheduledTaskCard$lambda$4, jScheduledTaskCard$lambda$10, phrases, zScheduledTaskCard$lambda$16, (Function1) value$iv8);
            String cancelLabel = StringResources_androidKt.stringResource(R.string.scheduled_card_cancel, $composer3, 0);
            long j = ScheduledAccent;
            $composer3.startReplaceGroup(578868136);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            Object value$iv9 = $composer3.rememberedValue();
            if (value$iv9 == Composer.Companion.getEmpty()) {
                value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ScheduledTaskCardKt.ScheduledTaskCard$lambda$20$lambda$19(showingDetail$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv9);
            }
            Function0 function0 = (Function0) value$iv9;
            $composer3.endReplaceGroup();
            Function2<Composer, Integer, Unit> function2M444getLambda1$app_githubDebug = ComposableSingletons$ScheduledTaskCardKt.INSTANCE.m444getLambda1$app_githubDebug();
            $composer3.startReplaceGroup(578879751);
            ComposerKt.sourceInformation($composer3, "145@7056L261");
            Function2 function2 = (!ScheduledTaskCard$lambda$16(live$delegate) || ScheduledTaskCard$lambda$4(cancelled$delegate)) ? null : (Function2) ComposableLambdaKt.rememberComposableLambda(-629741390, true, new AnonymousClass2(cancelLabel, confirming$delegate), $composer3, 54);
            $composer3.endReplaceGroup();
            TaskCardFrameKt.m756TaskCardFrameAnklqjM(j, function0, null, modifier3, false, function2M444getLambda1$app_githubDebug, function2, null, ComposableLambdaKt.rememberComposableLambda(1230998761, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt.ScheduledTaskCard.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$TaskCardFrame, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$TaskCardFrame, "$this$TaskCardFrame");
                    ComposerKt.sourceInformation($composer4, "C156@7396L175,156@7379L192,163@7832L785,163@7814L803:ScheduledTaskCard.kt#6dln9g");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1230998761, $changed2, -1, "com.openminis.app.ui.chat.ScheduledTaskCard.<anonymous> (ScheduledTaskCard.kt:156)");
                        }
                        final ScheduledTaskMarker scheduledTaskMarker = marker;
                        TaskCardFrameKt.TaskCardTitleRow(ComposableLambdaKt.rememberComposableLambda(1612251349, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt.ScheduledTaskCard.3.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope $this$TaskCardTitleRow, Composer $composer5, int $changed3) {
                                Intrinsics.checkNotNullParameter($this$TaskCardTitleRow, "$this$TaskCardTitleRow");
                                ComposerKt.sourceInformation($composer5, "C157@7423L45,157@7410L76,158@7499L62:ScheduledTaskCard.kt#6dln9g");
                                if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1612251349, $changed3, -1, "com.openminis.app.ui.chat.ScheduledTaskCard.<anonymous>.<anonymous> (ScheduledTaskCard.kt:157)");
                                    }
                                    TaskCardFrameKt.m755TaskCardChipRPmYEkk(StringResources_androidKt.stringResource(R.string.scheduled_card_label, $composer5, 0), ScheduledTaskCardKt.getScheduledAccent(), $composer5, 48);
                                    String label = scheduledTaskMarker.getLabel();
                                    ScheduledTaskMarker scheduledTaskMarker2 = scheduledTaskMarker;
                                    if (label.length() == 0) {
                                        label = StringsKt.take(scheduledTaskMarker2.getPrompt(), 40);
                                    }
                                    TaskCardFrameKt.TaskCardTitle(label, $composer5, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), $composer4, 6);
                        final String str = subline;
                        TaskCardFrameKt.TaskCardStatusRow(ComposableLambdaKt.rememberComposableLambda(252545513, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt.ScheduledTaskCard.3.2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                                invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope $this$TaskCardStatusRow, Composer $composer5, int $changed3) {
                                Intrinsics.checkNotNullParameter($this$TaskCardStatusRow, "$this$TaskCardStatusRow");
                                ComposerKt.sourceInformation($composer5, "C168@8023L10,176@8480L26,164@7846L761:ScheduledTaskCard.kt#6dln9g");
                                if (($changed3 & 17) != 16 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(252545513, $changed3, -1, "com.openminis.app.ui.chat.ScheduledTaskCard.<anonymous>.<anonymous> (ScheduledTaskCard.kt:164)");
                                    }
                                    long jM775getSubtitleSizeXSAIIZE = TaskCardMetrics.INSTANCE.m775getSubtitleSizeXSAIIZE();
                                    long jM774getSubtitleLineHeightXSAIIZE = TaskCardMetrics.INSTANCE.m774getSubtitleLineHeightXSAIIZE();
                                    long j2 = ChatColorsKt.getChatColors($composer5, 0).getSecondaryText-0d7_KjU();
                                    int i4 = TextOverflow.Companion.getEllipsis-gIe3tQ8();
                                    TextKt.Text--4IGK_g(str, SizeKt.wrapContentHeight(SizeKt.height-3ABfNKs(Modifier.Companion, TaskCardFrameKt.taskCardStatusLineHeight($composer5, 0)), Alignment.Companion.getCenterVertically(), true), j2, jM775getSubtitleSizeXSAIIZE, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, jM774getSubtitleLineHeightXSAIIZE, i4, false, 1, 0, (Function1) null, (TextStyle) null, $composer5, 3072, 3126, 119792);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }, $composer4, 54), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer3, (($dirty2 << 6) & 7168) | 100860342, 144);
            $composer2 = $composer3;
            $composer2.startReplaceGroup(578931153);
            ComposerKt.sourceInformation($composer2, "186@8780L25,183@8658L158");
            if (ScheduledTaskCard$lambda$7(showingDetail$delegate)) {
                $composer2.startReplaceGroup(578935817);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskCard.kt#9igjgp");
                Object it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.Companion.getEmpty()) {
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ScheduledTaskCardKt.ScheduledTaskCard$lambda$22$lambda$21(showingDetail$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                    it$iv8 = value$iv10;
                }
                $composer2.endReplaceGroup();
                ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet(marker, hostSessionId4, (Function0) it$iv8, $composer2, ($dirty2 & 14) | 384 | (($dirty2 >> 3) & 112));
            }
            $composer2.endReplaceGroup();
            if (ScheduledTaskCard$lambda$1(confirming$delegate)) {
                $composer2.startReplaceGroup(578939590);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskCard.kt#9igjgp");
                Object it$iv9 = $composer2.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return ScheduledTaskCardKt.ScheduledTaskCard$lambda$24$lambda$23(confirming$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    it$iv9 = value$iv11;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv9, ComposableLambdaKt.rememberComposableLambda(1122410164, true, new AnonymousClass6(context, marker, cancelled$delegate, confirming$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1508272566, true, new AnonymousClass7(confirming$delegate), $composer2, 54), (Function2) null, ComposableSingletons$ScheduledTaskCardKt.INSTANCE.m448getLambda5$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(2087066169, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt.ScheduledTaskCard.8
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C196@9077L179,195@9051L224:ScheduledTaskCard.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(2087066169, $changed2, -1, "com.openminis.app.ui.chat.ScheduledTaskCard.<anonymous> (ScheduledTaskCard.kt:195)");
                            }
                            int i4 = R.string.scheduled_card_cancel_confirm_body;
                            String label = marker.getLabel();
                            ScheduledTaskMarker scheduledTaskMarker = marker;
                            if (label.length() == 0) {
                                label = StringsKt.take(scheduledTaskMarker.getPrompt(), 40);
                            }
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(i4, new Object[]{label}, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer4, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            hostSessionId2 = hostSessionId4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final String str = hostSessionId2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskCardKt.ScheduledTaskCard$lambda$25(marker, modifier4, str, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ScheduledTaskCard$lambda$1(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskCard$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ScheduledTaskCard$lambda$4(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskCard$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ScheduledTaskCard$lambda$7(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void ScheduledTaskCard$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final long ScheduledTaskCard$lambda$10(State<Long> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).longValue();
    }

    private static final boolean ScheduledTaskCard$lambda$16(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskCard$lambda$18$lambda$17(Context $context, State $now$delegate, long it) {
        return relativeFireTime($context, it, ScheduledTaskCard$lambda$10($now$delegate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskCard$lambda$20$lambda$19(MutableState $showingDetail$delegate) {
        ScheduledTaskCard$lambda$8($showingDetail$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskCard.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $cancelLabel;
        final /* synthetic */ MutableState<Boolean> $confirming$delegate;

        AnonymousClass2(String str, MutableState<Boolean> mutableState) {
            this.$cancelLabel = str;
            this.$confirming$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C149@7215L21,146@7074L229:ScheduledTaskCard.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-629741390, $changed, -1, "com.openminis.app.ui.chat.ScheduledTaskCard.<anonymous> (ScheduledTaskCard.kt:146)");
                }
                String str = this.$cancelLabel;
                long scheduledAccent = ScheduledTaskCardKt.getScheduledAccent();
                $composer.startReplaceGroup(-940428700);
                ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskCard.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$confirming$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$2$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ScheduledTaskCardKt.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                TaskCardFrameKt.m753TaskCardActionDisc8V94_ZQ(str, scheduledAccent, false, (Function0) it$iv, ComposableSingletons$ScheduledTaskCardKt.INSTANCE.m445getLambda2$app_githubDebug(), $composer, 27696, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirming$delegate) {
            ScheduledTaskCardKt.ScheduledTaskCard$lambda$2($confirming$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskCard$lambda$22$lambda$21(MutableState $showingDetail$delegate) {
        ScheduledTaskCard$lambda$8($showingDetail$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskCard$lambda$24$lambda$23(MutableState $confirming$delegate) {
        ScheduledTaskCard$lambda$2($confirming$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$6, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskCard.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $cancelled$delegate;
        final /* synthetic */ MutableState<Boolean> $confirming$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ ScheduledTaskMarker $marker;

        AnonymousClass6(Context context, ScheduledTaskMarker scheduledTaskMarker, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
            this.$context = context;
            this.$marker = scheduledTaskMarker;
            this.$cancelled$delegate = mutableState;
            this.$confirming$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C203@9358L398,203@9337L488:ScheduledTaskCard.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1122410164, $changed, -1, "com.openminis.app.ui.chat.ScheduledTaskCard.<anonymous> (ScheduledTaskCard.kt:203)");
            }
            $composer.startReplaceGroup(-940359747);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changed(this.$marker) | $composer.changed(this.$cancelled$delegate);
            final Context context = this.$context;
            final ScheduledTaskMarker scheduledTaskMarker = this.$marker;
            final MutableState<Boolean> mutableState = this.$cancelled$delegate;
            final MutableState<Boolean> mutableState2 = this.$confirming$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$6$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTaskCardKt.AnonymousClass6.invoke$lambda$1$lambda$0(context, scheduledTaskMarker, mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskCardKt.INSTANCE.m446getLambda3$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context $context, ScheduledTaskMarker $marker, MutableState $cancelled$delegate, MutableState $confirming$delegate) {
            Context applicationContext = $context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            new ScheduledTaskManager((Application) applicationContext).setEnabled($marker.getTaskId(), false);
            ScheduledTaskCardKt.ScheduledTaskCard$lambda$5($cancelled$delegate, true);
            ScheduledTaskCardKt.ScheduledTaskCard$lambda$2($confirming$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$7, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskCard.kt */
    @Metadata(k = 3, mv = {2, SendReturnMode.PREF_SEND, 0}, xi = 48)
    static final class AnonymousClass7 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirming$delegate;

        AnonymousClass7(MutableState<Boolean> mutableState) {
            this.$confirming$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirming$delegate) {
            ScheduledTaskCardKt.ScheduledTaskCard$lambda$2($confirming$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C213@9908L22,213@9887L150:ScheduledTaskCard.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1508272566, $changed, -1, "com.openminis.app.ui.chat.ScheduledTaskCard.<anonymous> (ScheduledTaskCard.kt:213)");
            }
            $composer.startReplaceGroup(-940342523);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskCard.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirming$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskCardKt$ScheduledTaskCard$7$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTaskCardKt.AnonymousClass7.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskCardKt.INSTANCE.m447getLambda4$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String relativeFireTime(Context context, long atMs, long nowMs) throws NoWhenBranchMatchedException {
        RelativeDateTimeFormatter.RelativeUnit icuUnit;
        Intrinsics.checkNotNullParameter(context, "context");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        if (locale == null) {
            locale = Locale.getDefault();
        }
        RelativeDateTimeFormatter f = RelativeDateTimeFormatter.getInstance(ULocale.forLocale(locale), null, RelativeDateTimeFormatter.Style.SHORT, DisplayContext.CAPITALIZATION_NONE);
        long sec = RangesKt.coerceAtLeast((atMs - nowMs) / 1000, 0L);
        Pair pairRelativeUnit = ScheduledTaskDetailModel.INSTANCE.relativeUnit(sec);
        long value = ((Number) pairRelativeUnit.component1()).longValue();
        ScheduledTaskDetailModel.RelativeUnit unit = (ScheduledTaskDetailModel.RelativeUnit) pairRelativeUnit.component2();
        switch (WhenMappings.$EnumSwitchMapping$0[unit.ordinal()]) {
            case SendReturnMode.PREF_SEND /* 1 */:
                icuUnit = RelativeDateTimeFormatter.RelativeUnit.SECONDS;
                break;
            case 2:
                icuUnit = RelativeDateTimeFormatter.RelativeUnit.MINUTES;
                break;
            case 3:
                icuUnit = RelativeDateTimeFormatter.RelativeUnit.HOURS;
                break;
            case 4:
                icuUnit = RelativeDateTimeFormatter.RelativeUnit.DAYS;
                break;
            case 5:
                icuUnit = RelativeDateTimeFormatter.RelativeUnit.WEEKS;
                break;
            case 6:
                icuUnit = RelativeDateTimeFormatter.RelativeUnit.MONTHS;
                break;
            case 7:
                icuUnit = RelativeDateTimeFormatter.RelativeUnit.YEARS;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String str = f.format(value, RelativeDateTimeFormatter.Direction.NEXT, icuUnit);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
