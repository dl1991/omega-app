package com.openminis.app.ui.chat;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.format.DateFormat;
import android.widget.Toast;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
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
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.ErrorKt;
import androidx.compose.material.icons.filled.ScheduleKt;
import androidx.compose.material.icons.outlined.ContentCopyKt;
import androidx.compose.material.icons.outlined.EventBusyKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DatePickerDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScope;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.uistate.PageDialog;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.scheduled.ScheduledTaskManager;
import com.openminis.app.scheduled.ScheduledTaskMarker;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.DecorativeAnimationKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000|\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u001a-\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0001¢\u0006\u0002\u0010\f\u001a5\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a8\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\u0019H\u0003¢\u0006\u0002\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001e\u001a\u00020\u001fH\u0003¢\u0006\u0002\u0010 \u001a\u0015\u0010!\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fH\u0003¢\u0006\u0002\u0010\"\u001a\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0001H\u0003¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0003¢\u0006\u0002\u0010+\u001a9\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020.2\u0006\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010/\u001a\u000200H\u0003¢\u0006\u0002\u00101\u001a\u001f\u00102\u001a\u00020\t2\u0006\u0010-\u001a\u00020.2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0003¢\u0006\u0002\u00103\u001a\u0015\u00104\u001a\u00020\t2\u0006\u00105\u001a\u00020\tH\u0003¢\u0006\u0002\u00106\u001a\u0015\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\tH\u0003¢\u0006\u0002\u00109\u001a\u001b\u0010:\u001a\u00020\u00052\f\u0010;\u001a\b\u0012\u0004\u0012\u00020=0<H\u0003¢\u0006\u0002\u0010>\u001aC\u0010?\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010@\u001a\u00020\t2\b\b\u0002\u0010A\u001a\u00020B2\b\b\u0002\u0010C\u001a\u0002002\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000bH\u0003¢\u0006\u0002\u0010D\u001a\u001a\u0010E\u001a\u0004\u0018\u00010\t2\u0006\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\tH\u0000\u001a\r\u0010I\u001a\u00020JH\u0001¢\u0006\u0002\u0010K\u001a\u0018\u0010L\u001a\u00020\t2\u0006\u0010M\u001a\u0002002\u0006\u0010N\u001a\u000200H\u0000\u001a\u0018\u0010O\u001a\u00020\t2\u0006\u0010F\u001a\u00020G2\u0006\u0010P\u001a\u00020*H\u0000\u001a\u0018\u0010Q\u001a\u00020\t2\u0006\u0010M\u001a\u0002002\u0006\u0010N\u001a\u000200H\u0002\u001a\u0018\u0010R\u001a\u00020\t2\u0006\u0010F\u001a\u00020G2\u0006\u0010P\u001a\u00020*H\u0002\u001a \u0010S\u001a\u00020\t2\u0006\u0010F\u001a\u00020G2\u0006\u0010P\u001a\u00020*2\u0006\u0010)\u001a\u00020*H\u0002\u001a\u0018\u0010T\u001a\u00020\t2\u0006\u0010F\u001a\u00020G2\u0006\u0010U\u001a\u00020*H\u0002\u001a\u0018\u0010V\u001a\u00020\u00052\u0006\u0010F\u001a\u00020G2\u0006\u0010W\u001a\u00020\tH\u0002\u001a\u0018\u0010X\u001a\u00020\u00052\u0006\u0010F\u001a\u00020G2\u0006\u00105\u001a\u00020\tH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006Y²\u0006\u0010\u0010Z\u001a\b\u0012\u0004\u0012\u00020.0<X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020*X\u008a\u008e\u0002²\u0006\n\u0010[\u001a\u00020BX\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\\\u001a\u00020BX\u008a\u008e\u0002²\u0006\n\u0010]\u001a\u00020BX\u008a\u008e\u0002"}, d2 = {"StatusGreen", "Landroidx/compose/ui/graphics/Color;", "J", "StatusRed", "ScheduledTaskDetailSheet", "", "marker", "Lcom/openminis/app/scheduled/ScheduledTaskMarker;", "hostSessionId", "", "onDismiss", "Lkotlin/Function0;", "(Lcom/openminis/app/scheduled/ScheduledTaskMarker;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ActionCardButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "color", "onClick", "ActionCardButton-FNF3uiM", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SectionCard", ChatSearchUnits.TITLE, "badge", "content", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "HeaderCard", HintConstants.AUTOFILL_HINT_NAME, "trigger", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Status;", "(Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Status;Landroidx/compose/runtime/Composer;I)V", "StatusPill", "(Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Status;Landroidx/compose/runtime/Composer;I)V", "PulsingDot", "PulsingDot-ek8zF_U", "(JLandroidx/compose/runtime/Composer;I)V", "ProgressCard", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Progress;", MainScreenWatch.KEY_NOW, "", "(Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$Progress;JLandroidx/compose/runtime/Composer;I)V", "ParametersCard", MainScreenWatch.KEY_TASK, "Lcom/openminis/app/scheduled/ScheduledTask;", "firesSoFar", "", "(Lcom/openminis/app/scheduled/ScheduledTask;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "deliveryText", "(Lcom/openminis/app/scheduled/ScheduledTask;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "sessionTitle", "sessionId", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "PromptCard", PageDialog.PROMPT, "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "HistoryCard", "rows", "", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$FireRow;", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "LabeledRow", "value", "monospace", "", "maxLines", "(Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "scheduledTaskLabel", "context", "Landroid/content/Context;", "id", "triggerPhrases", "Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$TriggerPhrases;", "(Landroidx/compose/runtime/Composer;I)Lcom/openminis/app/scheduled/ScheduledTaskDetailModel$TriggerPhrases;", "formatTriggerTime", "hour", "minute", "formatTriggerDay", "ms", "formatHm", "formatDay", "formatFireTime", "relative", "deltaMs", "copy", "text", "openSession", "app_githubDebug", "tasks", "confirmingCancel", UiStates.EXPANDED, "overflows"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ScheduledTaskDetailSheetKt {
    private static final long StatusGreen = OmegaTokens.INSTANCE.m9415getOk0d7_KjU();
    private static final long StatusRed = OmegaTokens.INSTANCE.m9411getBad0d7_KjU();

    /* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[ScheduledTaskDetailModel.Status.values().length];
            try {
                iArr[ScheduledTaskDetailModel.Status.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ScheduledTaskDetailModel.Status.WAITING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ScheduledTaskDetailModel.Status.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ScheduledTaskDetailModel.Status.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[ScheduledTaskDetailModel.Status.DISABLED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[ScheduledTaskDetailModel.Status.DELETED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ScheduledTaskDetailModel.DurationUnit.values().length];
            try {
                iArr2[ScheduledTaskDetailModel.DurationUnit.DAY.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[ScheduledTaskDetailModel.DurationUnit.HOUR.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[ScheduledTaskDetailModel.DurationUnit.MINUTE.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[ScheduledTaskDetailModel.DurationUnit.SECOND.ordinal()] = 4;
            } catch (NoSuchFieldError e10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionCardButton_FNF3uiM$lambda$26(ImageVector imageVector, String str, long j, Function0 function0, int i, Composer composer, int i2) {
        m10788ActionCardButtonFNF3uiM(imageVector, str, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HeaderCard$lambda$30(String str, String str2, ScheduledTaskDetailModel.Status status, int i, Composer composer, int i2) {
        HeaderCard(str, str2, status, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HistoryCard$lambda$48(List list, int i, Composer composer, int i2) {
        HistoryCard(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LabeledRow$lambda$50(String str, String str2, boolean z, int i, Function0 function0, int i2, int i3, Composer composer, int i4) {
        LabeledRow(str, str2, z, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ParametersCard$lambda$37(ScheduledTask scheduledTask, String str, String str2, String str3, int i, int i2, Composer composer, int i3) {
        ParametersCard(scheduledTask, str, str2, str3, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProgressCard$lambda$36(ScheduledTaskDetailModel.Progress progress, long j, int i, Composer composer, int i2) {
        ProgressCard(progress, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PromptCard$lambda$46(String str, int i, Composer composer, int i2) {
        PromptCard(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PulsingDot_ek8zF_U$lambda$35(long j, int i, Composer composer, int i2) {
        m10789PulsingDotek8zF_U(j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskDetailSheet$lambda$24(ScheduledTaskMarker scheduledTaskMarker, String str, Function0 function0, int i, Composer composer, int i2) {
        ScheduledTaskDetailSheet(scheduledTaskMarker, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionCard$lambda$29(String str, String str2, Function2 function2, int i, int i2, Composer composer, int i3) {
        SectionCard(str, str2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusPill$lambda$32(ScheduledTaskDetailModel.Status status, int i, Composer composer, int i2) {
        StatusPill(status, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:98:0x029b  */
    public static final void ScheduledTaskDetailSheet(final ScheduledTaskMarker marker, final String hostSessionId, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        Object element$iv;
        boolean z;
        State stateCollectAsState;
        String label;
        String name;
        Object it$iv;
        String strTriggerText;
        int i;
        Composer $composer2;
        String label2;
        ScheduledTask it;
        Intrinsics.checkNotNullParameter(marker, "marker");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(-70764261);
        ComposerKt.sourceInformation($composer3, "C(ScheduledTaskDetailSheet)P(1)112@5016L7,113@5042L61,114@5124L38,115@5215L34,115@5190L60,120@5475L82,124@5728L59,125@5813L111,125@5792L132,138@6450L16,149@6907L34,150@6963L59,160@7507L10,163@7614L2976,157@7393L3197,233@10672L28,236@10918L404,244@11352L188,235@10813L75,232@10628L923:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(marker) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(hostSessionId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-70764261, $dirty2, -1, "com.openminis.app.ui.chat.ScheduledTaskDetailSheet (ScheduledTaskDetailSheet.kt:111)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            $composer3.startReplaceGroup(1076069163);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Object value$iv = new ScheduledTaskManager(applicationContext);
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            ScheduledTaskManager manager = (ScheduledTaskManager) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1076071764);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = manager.getStore().observe();
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            Flow tasksFlow = (Flow) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1076074672);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = manager.getStore().all();
                $composer3.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            $composer3.endReplaceGroup();
            State tasks$delegate = SnapshotStateKt.collectAsState(tasksFlow, (List) it$iv4, null, $composer3, 0, 2);
            Iterable $this$firstOrNull$iv = ScheduledTaskDetailSheet$lambda$3(tasks$delegate);
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (ScheduledTask) element$iv;
                }
            } while (!Intrinsics.areEqual(it.getId(), marker.getTaskId()));
            ScheduledTask task = (ScheduledTask) element$iv;
            $composer3.startReplaceGroup(1076083040);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 112) == 32;
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = hostSessionId != null ? ChatViewModelStore.INSTANCE.existing(hostSessionId) : null;
                $composer3.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            ChatViewModel hostVm = (ChatViewModel) it$iv5;
            $composer3.endReplaceGroup();
            StateFlow<Boolean> stateFlowIsStreaming = hostVm != null ? hostVm.isStreaming() : null;
            $composer3.startReplaceGroup(1076087070);
            ComposerKt.sourceInformation($composer3, "121@5603L16");
            if (stateFlowIsStreaming == null) {
                stateCollectAsState = null;
                z = true;
            } else {
                z = true;
                stateCollectAsState = SnapshotStateKt.collectAsState(stateFlowIsStreaming, null, $composer3, 0, 1);
            }
            $composer3.endReplaceGroup();
            boolean hostStreaming = stateCollectAsState != null && ((Boolean) stateCollectAsState.getValue()).booleanValue() == z;
            $composer3.startReplaceGroup(1076091113);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer3.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            MutableLongState now$delegate = (MutableLongState) it$iv6;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(1076093885);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            Object it$iv7 = $composer3.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$1$1(now$delegate, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv7, $composer3, 6);
            boolean fireRunning = ScheduledTaskDetailModel.INSTANCE.isFireRunning(task, marker, hostStreaming);
            ScheduledTaskDetailModel.Status status = ScheduledTaskDetailModel.INSTANCE.status(task, fireRunning, ScheduledTaskDetailSheet$lambda$8(now$delegate));
            ScheduledTaskDetailModel.Progress progress = ScheduledTaskDetailModel.INSTANCE.progress(task, marker, fireRunning, ScheduledTaskDetailSheet$lambda$8(now$delegate));
            List<ScheduledTaskDetailModel.FireRow> listHistory = ScheduledTaskDetailModel.INSTANCE.history(task, marker, hostSessionId, fireRunning);
            String prompt = ScheduledTaskDetailModel.INSTANCE.cleanPrompt(task, marker);
            if (task == null || (label2 = task.getLabel()) == null) {
                label = marker.getLabel();
                if (StringsKt.isBlank(label)) {
                    label = null;
                }
                name = label;
                if (name == null) {
                    name = StringsKt.take(prompt, 40);
                }
            } else {
                String str = label2;
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                name = str;
                if (name == null) {
                    label = marker.getLabel();
                    if (StringsKt.isBlank(label)) {
                        label = null;
                    }
                    name = label;
                    if (name == null) {
                        name = StringsKt.take(prompt, 40);
                    }
                }
            }
            ScheduledTaskDetailModel.TriggerPhrases phrases = triggerPhrases($composer3, 0);
            $composer3.startReplaceGroup(1076115856);
            ComposerKt.sourceInformation($composer3, "*141@6568L10,145@6819L41,142@6605L32");
            if (task == null) {
                strTriggerText = null;
            } else {
                ScheduledTaskDetailModel scheduledTaskDetailModel = ScheduledTaskDetailModel.INSTANCE;
                $composer3.startReplaceGroup(-1108742473);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                Object it$iv8 = $composer3.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv7 = (KFunction) ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$trigger$1$1$1.INSTANCE;
                    $composer3.updateRememberedValue(value$iv7);
                    it$iv = value$iv7;
                } else {
                    it$iv = it$iv8;
                }
                $composer3.endReplaceGroup();
                Function2<? super Integer, ? super Integer, String> function2 = (Function2) ((KFunction) it$iv);
                $composer3.startReplaceGroup(-1108734410);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                boolean invalid$iv2 = $composer3.changedInstance(context);
                Object it$iv9 = $composer3.rememberedValue();
                if (invalid$iv2 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet$lambda$18$lambda$15$lambda$14(context, (String) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv8);
                    it$iv9 = value$iv8;
                }
                Function1<? super String, String> function1 = (Function1) it$iv9;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-1108741267);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                boolean invalid$iv3 = $composer3.changedInstance(context);
                Object it$iv10 = $composer3.rememberedValue();
                if (invalid$iv3 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ScheduledTaskDetailSheetKt.formatDay(context, ((Long) obj).longValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv9);
                    it$iv10 = value$iv9;
                }
                $composer3.endReplaceGroup();
                strTriggerText = scheduledTaskDetailModel.triggerText(task, phrases, function2, function1, (Function1) it$iv10);
            }
            $composer3.endReplaceGroup();
            String trigger = strTriggerText;
            $composer3.startReplaceGroup(1076128816);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            Object value$iv10 = $composer3.rememberedValue();
            if (value$iv10 == Composer.INSTANCE.getEmpty()) {
                i = 2;
                value$iv10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv10);
            } else {
                i = 2;
            }
            final MutableState confirmingCancel$delegate = (MutableState) value$iv10;
            $composer3.endReplaceGroup();
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer3, 6, i);
            final String name2 = name;
            $composer2 = $composer3;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, sheetState, 0.0f, null, ChatColorsKt.getChatColors($composer3, 0).m12725getBackground0d7_KjU(), 0L, 0.0f, 0L, null, new Function2<Composer, Integer, WindowInsets>() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ WindowInsets invoke(Composer composer, Integer num) {
                    return invoke(composer, num.intValue());
                }

                public final WindowInsets invoke(Composer $composer4, int $changed2) {
                    $composer4.startReplaceGroup(-688650300);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-688650300, $changed2, -1, "com.openminis.app.ui.chat.ScheduledTaskDetailSheet.<anonymous> (ScheduledTaskDetailSheet.kt:162)");
                    }
                    WindowInsets windowInsetsWindowInsets$default = WindowInsetsKt.WindowInsets$default(0, 0, 0, 0, 14, null);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    $composer4.endReplaceGroup();
                    return windowInsetsWindowInsets$default;
                }
            }, null, ComposableLambdaKt.rememberComposableLambda(-643765768, true, new AnonymousClass3(onDismiss, name, trigger, status, progress, task, hostSessionId, prompt, listHistory, now$delegate, context, confirmingCancel$delegate), $composer2, 54), $composer2, (($dirty2 >> 6) & 14) | LZMA2Options.DICT_SIZE_MAX, 384, 2522);
            if (ScheduledTaskDetailSheet$lambda$20(confirmingCancel$delegate)) {
                $composer2.startReplaceGroup(1076249290);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                Object it$iv11 = $composer2.rememberedValue();
                if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet$lambda$23$lambda$22(confirmingCancel$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                    it$iv11 = value$iv11;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv11, ComposableLambdaKt.rememberComposableLambda(54722094, true, new AnonymousClass5(manager, marker, confirmingCancel$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(624993900, true, new AnonymousClass6(confirmingCancel$delegate), $composer2, 54), null, ComposableSingletons$ScheduledTaskDetailSheetKt.INSTANCE.m10609getLambda4$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1480401609, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet.7
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C235@10820L65,235@10815L71:ScheduledTaskDetailSheet.kt#6dln9g");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1480401609, $changed2, -1, "com.openminis.app.ui.chat.ScheduledTaskDetailSheet.<anonymous> (ScheduledTaskDetailSheet.kt:235)");
                        }
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_card_cancel_confirm_body, new Object[]{name2}, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet$lambda$24(marker, hostSessionId, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<ScheduledTask> ScheduledTaskDetailSheet$lambda$3(State<? extends List<ScheduledTask>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long ScheduledTaskDetailSheet$lambda$8(MutableLongState $now$delegate) {
        MutableLongState $this$getValue$iv = $now$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskDetailSheet$lambda$18$lambda$15$lambda$14(Context $context, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return scheduledTaskLabel($context, id);
    }

    private static final boolean ScheduledTaskDetailSheet$lambda$20(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskDetailSheet$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$3, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmingCancel$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ List<ScheduledTaskDetailModel.FireRow> $history;
        final /* synthetic */ String $hostSessionId;
        final /* synthetic */ String $name;
        final /* synthetic */ MutableLongState $now$delegate;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ ScheduledTaskDetailModel.Progress $progress;
        final /* synthetic */ String $prompt;
        final /* synthetic */ ScheduledTaskDetailModel.Status $status;
        final /* synthetic */ ScheduledTask $task;
        final /* synthetic */ String $trigger;

        AnonymousClass3(Function0<Unit> function0, String str, String str2, ScheduledTaskDetailModel.Status status, ScheduledTaskDetailModel.Progress progress, ScheduledTask scheduledTask, String str3, String str4, List<ScheduledTaskDetailModel.FireRow> list, MutableLongState mutableLongState, Context context, MutableState<Boolean> mutableState) {
            this.$onDismiss = function0;
            this.$name = str;
            this.$trigger = str2;
            this.$status = status;
            this.$progress = progress;
            this.$task = scheduledTask;
            this.$hostSessionId = str3;
            this.$prompt = str4;
            this.$history = list;
            this.$now$delegate = mutableLongState;
            this.$context = context;
            this.$confirmingCancel$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:103:0x0822  */
        /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:43:0x0448  */
        /* JADX WARN: Code duplicated, block: B:46:0x0454  */
        /* JADX WARN: Code duplicated, block: B:47:0x0458  */
        /* JADX WARN: Code duplicated, block: B:50:0x0487  */
        /* JADX WARN: Code duplicated, block: B:53:0x049a  */
        /* JADX WARN: Code duplicated, block: B:54:0x049d  */
        /* JADX WARN: Code duplicated, block: B:58:0x0502  */
        /* JADX WARN: Code duplicated, block: B:59:0x055b  */
        /* JADX WARN: Code duplicated, block: B:62:0x0575  */
        /* JADX WARN: Code duplicated, block: B:63:0x0580  */
        /* JADX WARN: Code duplicated, block: B:66:0x0593  */
        /* JADX WARN: Code duplicated, block: B:67:0x05be  */
        /* JADX WARN: Code duplicated, block: B:70:0x0660  */
        /* JADX WARN: Code duplicated, block: B:73:0x066c  */
        /* JADX WARN: Code duplicated, block: B:74:0x0672  */
        /* JADX WARN: Code duplicated, block: B:77:0x06a3  */
        /* JADX WARN: Code duplicated, block: B:81:0x06b9 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:85:0x0718  */
        /* JADX WARN: Code duplicated, block: B:92:0x0772  */
        /* JADX WARN: Code duplicated, block: B:95:0x07ad  */
        /* JADX WARN: Code duplicated, block: B:99:0x07b9 A[ADDED_TO_REGION] */
        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            String str;
            MeasurePolicy measurePolicy$iv;
            int compositeKeyHash$iv$iv;
            Function0<ComposeUiNode> constructor;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            String str2;
            MeasurePolicy measurePolicy$iv2;
            ScheduledTaskDetailModel.Progress progress;
            int i;
            int i2;
            String str3;
            Composer $composer2;
            Composer $composer3;
            int compositeKeyHash$iv$iv2;
            Function0<ComposeUiNode> constructor2;
            Function0<ComposeUiNode> function2;
            Composer $this$Layout_u24lambda_u240$iv$iv2;
            boolean invalid$iv;
            Object it$iv;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C164@7624L2960:ScheduledTaskDetailSheet.kt#6dln9g");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-643765768, $changed, -1, "com.openminis.app.ui.chat.ScheduledTaskDetailSheet.<anonymous> (ScheduledTaskDetailSheet.kt:164)");
            }
            Modifier modifier$iv = SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.92f);
            Function0<Unit> function3 = this.$onDismiss;
            String str4 = this.$name;
            String str5 = this.$trigger;
            ScheduledTaskDetailModel.Status status = this.$status;
            ScheduledTaskDetailModel.Progress progress2 = this.$progress;
            ScheduledTask scheduledTask = this.$task;
            String str6 = this.$hostSessionId;
            final String str7 = this.$prompt;
            List<ScheduledTaskDetailModel.FireRow> list = this.$history;
            MutableLongState mutableLongState = this.$now$delegate;
            final Context context = this.$context;
            final MutableState<Boolean> mutableState = this.$confirmingCancel$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor3;
                $composer.createNode(function0);
            } else {
                function0 = constructor3;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i4 = ((6 >> 6) & 112) | 6;
            ColumnScope $this$invoke_u24lambda_u247 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -920336690, "C166@7749L669,182@8579L21,178@8431L2143:ScheduledTaskDetailSheet.kt#6dln9g");
            Modifier modifier$iv2 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(52)), Dp.m7946constructorimpl(16), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Box = $changed$iv$iv2 << 6;
            int $changed$iv$iv$iv2 = ($i$f$Box & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function1 = constructor4;
                $composer.createNode(function1);
            } else {
                function1 = constructor4;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                str = str6;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i6 = ((6 >> 6) & 112) | 6;
                BoxScope $this$invoke_u24lambda_u247_u24lambda_u240 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1101877758, "C167@7838L248,171@8129L47,175@8363L10,170@8103L301:ScheduledTaskDetailSheet.kt#6dln9g");
                IconButtonKt.IconButton(function3, $this$invoke_u24lambda_u247_u24lambda_u240.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), false, null, null, ComposableSingletons$ScheduledTaskDetailSheetKt.INSTANCE.m10606getLambda1$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_detail_title, $composer, 0), $this$invoke_u24lambda_u247_u24lambda_u240.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), ChatColorsKt.getChatColors($composer, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131024);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                Modifier modifier$iv$iv = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(ColumnScope.weight$default($this$invoke_u24lambda_u247, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    $composer.createNode(constructor);
                } else {
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    measurePolicy$iv2 = measurePolicy$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i8 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1100847039, "C188@8841L59,205@9499L18,207@9535L20,211@9730L830:ScheduledTaskDetailSheet.kt#6dln9g");
                    ScheduledTaskDetailSheetKt.HeaderCard(str4, str5, status, $composer, 0);
                    $composer.startReplaceGroup(934321224);
                    ComposerKt.sourceInformation($composer, "192@9000L54,194@9130L10,191@8970L279");
                    if (status == ScheduledTaskDetailModel.Status.DELETED) {
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_detail_deleted_note, $composer, 0), PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 131056);
                    }
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(934332668);
                    ComposerKt.sourceInformation($composer, "199@9307L27");
                    if (progress2.getVisible()) {
                        long jScheduledTaskDetailSheet$lambda$8 = ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet$lambda$8(mutableLongState);
                        progress = progress2;
                        i = 0;
                        ScheduledTaskDetailSheetKt.ProgressCard(progress, jScheduledTaskDetailSheet$lambda$8, $composer, 0);
                    } else {
                        progress = progress2;
                        i = 0;
                    }
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(934334892);
                    ComposerKt.sourceInformation($composer, "202@9392L71");
                    if (scheduledTask != null) {
                        str3 = str2;
                        $composer2 = $composer;
                        i2 = i;
                        ScheduledTaskDetailSheetKt.ParametersCard(scheduledTask, str4, str5, str, progress.getFiresSoFar(), $composer2, 0);
                    } else {
                        i2 = i;
                        str3 = str2;
                        $composer2 = $composer;
                    }
                    $composer2.endReplaceGroup();
                    $composer3 = $composer2;
                    ScheduledTaskDetailSheetKt.PromptCard(str7, $composer3, i2);
                    ScheduledTaskDetailSheetKt.HistoryCard(list, $composer3, i2);
                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv4 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i10 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1515245526, "C222@10349L53,223@10436L10,224@10494L25,220@10240L302:ScheduledTaskDetailSheet.kt#6dln9g");
                    $composer3.startReplaceGroup(1295804554);
                    ComposerKt.sourceInformation($composer3, "215@10010L46,217@10143L27,213@9895L302");
                    if (scheduledTask == null && scheduledTask.getEnabled()) {
                        ImageVector eventBusy = EventBusyKt.getEventBusy(Icons.Outlined.INSTANCE);
                        String strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_card_cancel, $composer3, 0);
                        long j = ScheduledTaskDetailSheetKt.StatusRed;
                        $composer3.startReplaceGroup(1295814053);
                        ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                        Object value$iv = $composer3.rememberedValue();
                        if (value$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ScheduledTaskDetailSheetKt.AnonymousClass3.invoke$lambda$7$lambda$6$lambda$5$lambda$2$lambda$1(mutableState);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        }
                        $composer3.endReplaceGroup();
                        ScheduledTaskDetailSheetKt.m10788ActionCardButtonFNF3uiM(eventBusy, strStringResource, j, (Function0) value$iv, $composer3, 3456);
                    }
                    $composer3.endReplaceGroup();
                    ImageVector contentCopy = ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE);
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.scheduled_detail_copy_prompt, $composer3, 0);
                    long jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                    $composer3.startReplaceGroup(1295825283);
                    ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                    invalid$iv = $composer3.changedInstance(context) | $composer3.changed(str7);
                    it$iv = $composer3.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ScheduledTaskDetailSheetKt.AnonymousClass3.invoke$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(context, str7);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv2);
                        it$iv = value$iv2;
                    }
                    $composer3.endReplaceGroup();
                    ScheduledTaskDetailSheetKt.m10788ActionCardButtonFNF3uiM(contentCopy, strStringResource2, jM12739getPrimaryText0d7_KjU, (Function0) it$iv, $composer3, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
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
                    }
                }
                str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                measurePolicy$iv2 = measurePolicy$iv;
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i12 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1100847039, "C188@8841L59,205@9499L18,207@9535L20,211@9730L830:ScheduledTaskDetailSheet.kt#6dln9g");
                ScheduledTaskDetailSheetKt.HeaderCard(str4, str5, status, $composer, 0);
                $composer.startReplaceGroup(934321224);
                ComposerKt.sourceInformation($composer, "192@9000L54,194@9130L10,191@8970L279");
                if (status == ScheduledTaskDetailModel.Status.DELETED) {
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_detail_deleted_note, $composer, 0), PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 131056);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(934332668);
                ComposerKt.sourceInformation($composer, "199@9307L27");
                if (progress2.getVisible()) {
                    long jScheduledTaskDetailSheet$lambda$9 = ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet$lambda$8(mutableLongState);
                    progress = progress2;
                    i = 0;
                    ScheduledTaskDetailSheetKt.ProgressCard(progress, jScheduledTaskDetailSheet$lambda$9, $composer, 0);
                } else {
                    progress = progress2;
                    i = 0;
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(934334892);
                ComposerKt.sourceInformation($composer, "202@9392L71");
                if (scheduledTask != null) {
                    str3 = str2;
                    $composer2 = $composer;
                    i2 = i;
                    ScheduledTaskDetailSheetKt.ParametersCard(scheduledTask, str4, str5, str, progress.getFiresSoFar(), $composer2, 0);
                } else {
                    i2 = i;
                    str3 = str2;
                    $composer2 = $composer;
                }
                $composer2.endReplaceGroup();
                $composer3 = $composer2;
                ScheduledTaskDetailSheetKt.PromptCard(str7, $composer3, i2);
                ScheduledTaskDetailSheetKt.HistoryCard(list, $composer3, i2);
                Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv5 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv5 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i14 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1515245526, "C222@10349L53,223@10436L10,224@10494L25,220@10240L302:ScheduledTaskDetailSheet.kt#6dln9g");
                $composer3.startReplaceGroup(1295804554);
                ComposerKt.sourceInformation($composer3, "215@10010L46,217@10143L27,213@9895L302");
                if (scheduledTask == null) {
                }
                $composer3.endReplaceGroup();
                ImageVector contentCopy2 = ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE);
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.scheduled_detail_copy_prompt, $composer3, 0);
                long jM12739getPrimaryText0d7_KjU2 = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                $composer3.startReplaceGroup(1295825283);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(context) | $composer3.changed(str7);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskDetailSheetKt.AnonymousClass3.invoke$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(context, str7);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv = value$iv3;
                $composer3.endReplaceGroup();
                ScheduledTaskDetailSheetKt.m10788ActionCardButtonFNF3uiM(contentCopy2, strStringResource3, jM12739getPrimaryText0d7_KjU2, (Function0) it$iv, $composer3, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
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
                }
            }
            str = str6;
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i16 = ((6 >> 6) & 112) | 6;
            BoxScope $this$invoke_u24lambda_u247_u24lambda_u241 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, -1101877758, "C167@7838L248,171@8129L47,175@8363L10,170@8103L301:ScheduledTaskDetailSheet.kt#6dln9g");
            IconButtonKt.IconButton(function3, $this$invoke_u24lambda_u247_u24lambda_u241.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), false, null, null, ComposableSingletons$ScheduledTaskDetailSheetKt.INSTANCE.m10606getLambda1$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_detail_title, $composer, 0), $this$invoke_u24lambda_u247_u24lambda_u241.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), ChatColorsKt.getChatColors($composer, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131024);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            Modifier modifier$iv$iv2 = PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(ColumnScope.weight$default($this$invoke_u24lambda_u247, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(16), 0.0f, 2, null)), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null);
            Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv6 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor);
            } else {
                $composer.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                measurePolicy$iv2 = measurePolicy$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i18 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1100847039, "C188@8841L59,205@9499L18,207@9535L20,211@9730L830:ScheduledTaskDetailSheet.kt#6dln9g");
                ScheduledTaskDetailSheetKt.HeaderCard(str4, str5, status, $composer, 0);
                $composer.startReplaceGroup(934321224);
                ComposerKt.sourceInformation($composer, "192@9000L54,194@9130L10,191@8970L279");
                if (status == ScheduledTaskDetailModel.Status.DELETED) {
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_detail_deleted_note, $composer, 0), PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 131056);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(934332668);
                ComposerKt.sourceInformation($composer, "199@9307L27");
                if (progress2.getVisible()) {
                    long jScheduledTaskDetailSheet$lambda$10 = ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet$lambda$8(mutableLongState);
                    progress = progress2;
                    i = 0;
                    ScheduledTaskDetailSheetKt.ProgressCard(progress, jScheduledTaskDetailSheet$lambda$10, $composer, 0);
                } else {
                    progress = progress2;
                    i = 0;
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(934334892);
                ComposerKt.sourceInformation($composer, "202@9392L71");
                if (scheduledTask != null) {
                    str3 = str2;
                    $composer2 = $composer;
                    i2 = i;
                    ScheduledTaskDetailSheetKt.ParametersCard(scheduledTask, str4, str5, str, progress.getFiresSoFar(), $composer2, 0);
                } else {
                    i2 = i;
                    str3 = str2;
                    $composer2 = $composer;
                }
                $composer2.endReplaceGroup();
                $composer3 = $composer2;
                ScheduledTaskDetailSheetKt.PromptCard(str7, $composer3, i2);
                ScheduledTaskDetailSheetKt.HistoryCard(list, $composer3, i2);
                Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv7 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i19 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i110 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1515245526, "C222@10349L53,223@10436L10,224@10494L25,220@10240L302:ScheduledTaskDetailSheet.kt#6dln9g");
                $composer3.startReplaceGroup(1295804554);
                ComposerKt.sourceInformation($composer3, "215@10010L46,217@10143L27,213@9895L302");
                if (scheduledTask == null) {
                }
                $composer3.endReplaceGroup();
                ImageVector contentCopy3 = ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE);
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.scheduled_detail_copy_prompt, $composer3, 0);
                long jM12739getPrimaryText0d7_KjU3 = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                $composer3.startReplaceGroup(1295825283);
                ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(context) | $composer3.changed(str7);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$3$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskDetailSheetKt.AnonymousClass3.invoke$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(context, str7);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv = value$iv4;
                $composer3.endReplaceGroup();
                ScheduledTaskDetailSheetKt.m10788ActionCardButtonFNF3uiM(contentCopy3, strStringResource4, jM12739getPrimaryText0d7_KjU3, (Function0) it$iv, $composer3, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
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
                }
            }
            str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            measurePolicy$iv2 = measurePolicy$iv;
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i111 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
            int i112 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1100847039, "C188@8841L59,205@9499L18,207@9535L20,211@9730L830:ScheduledTaskDetailSheet.kt#6dln9g");
            ScheduledTaskDetailSheetKt.HeaderCard(str4, str5, status, $composer, 0);
            $composer.startReplaceGroup(934321224);
            ComposerKt.sourceInformation($composer, "192@9000L54,194@9130L10,191@8970L279");
            if (status == ScheduledTaskDetailModel.Status.DELETED) {
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_detail_deleted_note, $composer, 0), PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(4), 0.0f, 2, null), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 131056);
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(934332668);
            ComposerKt.sourceInformation($composer, "199@9307L27");
            if (progress2.getVisible()) {
                long jScheduledTaskDetailSheet$lambda$11 = ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet$lambda$8(mutableLongState);
                progress = progress2;
                i = 0;
                ScheduledTaskDetailSheetKt.ProgressCard(progress, jScheduledTaskDetailSheet$lambda$11, $composer, 0);
            } else {
                progress = progress2;
                i = 0;
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(934334892);
            ComposerKt.sourceInformation($composer, "202@9392L71");
            if (scheduledTask != null) {
                str3 = str2;
                $composer2 = $composer;
                i2 = i;
                ScheduledTaskDetailSheetKt.ParametersCard(scheduledTask, str4, str5, str, progress.getFiresSoFar(), $composer2, 0);
            } else {
                i2 = i;
                str3 = str2;
                $composer2 = $composer;
            }
            $composer2.endReplaceGroup();
            $composer3 = $composer2;
            ScheduledTaskDetailSheetKt.PromptCard(str7, $composer3, i2);
            ScheduledTaskDetailSheetKt.HistoryCard(list, $composer3, i2);
            Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv7 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv8 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, str3);
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash8);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
            int i113 = ($changed$iv$iv$iv8 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            int i114 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1515245526, "C222@10349L53,223@10436L10,224@10494L25,220@10240L302:ScheduledTaskDetailSheet.kt#6dln9g");
            $composer3.startReplaceGroup(1295804554);
            ComposerKt.sourceInformation($composer3, "215@10010L46,217@10143L27,213@9895L302");
            if (scheduledTask == null) {
            }
            $composer3.endReplaceGroup();
            ImageVector contentCopy4 = ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE);
            String strStringResource5 = StringResources_androidKt.stringResource(R.string.scheduled_detail_copy_prompt, $composer3, 0);
            long jM12739getPrimaryText0d7_KjU4 = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
            $composer3.startReplaceGroup(1295825283);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            invalid$iv = $composer3.changedInstance(context) | $composer3.changed(str7);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ScheduledTaskDetailSheetKt.AnonymousClass3.invoke$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(context, str7);
                }
            };
            $composer3.updateRememberedValue(value$iv5);
            it$iv = value$iv5;
            $composer3.endReplaceGroup();
            ScheduledTaskDetailSheetKt.m10788ActionCardButtonFNF3uiM(contentCopy4, strStringResource5, jM12739getPrimaryText0d7_KjU4, (Function0) it$iv, $composer3, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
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
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$2$lambda$1(MutableState $confirmingCancel$delegate) {
            ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet$lambda$21($confirmingCancel$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6$lambda$5$lambda$4$lambda$3(Context $context, String $prompt) {
            ScheduledTaskDetailSheetKt.copy($context, $prompt);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskDetailSheet$lambda$23$lambda$22(MutableState $confirmingCancel$delegate) {
        ScheduledTaskDetailSheet$lambda$21($confirmingCancel$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$5, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmingCancel$delegate;
        final /* synthetic */ ScheduledTaskManager $manager;
        final /* synthetic */ ScheduledTaskMarker $marker;

        AnonymousClass5(ScheduledTaskManager scheduledTaskManager, ScheduledTaskMarker scheduledTaskMarker, MutableState<Boolean> mutableState) {
            this.$manager = scheduledTaskManager;
            this.$marker = scheduledTaskMarker;
            this.$confirmingCancel$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C237@10957L282,237@10936L372:ScheduledTaskDetailSheet.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(54722094, $changed, -1, "com.openminis.app.ui.chat.ScheduledTaskDetailSheet.<anonymous> (ScheduledTaskDetailSheet.kt:237)");
            }
            $composer.startReplaceGroup(-1108601753);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$manager) | $composer.changed(this.$marker);
            final ScheduledTaskManager scheduledTaskManager = this.$manager;
            final ScheduledTaskMarker scheduledTaskMarker = this.$marker;
            final MutableState<Boolean> mutableState = this.$confirmingCancel$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$5$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskDetailSheetKt.AnonymousClass5.invoke$lambda$1$lambda$0(scheduledTaskManager, scheduledTaskMarker, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ScheduledTaskDetailSheetKt.INSTANCE.m10607getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ScheduledTaskManager $manager, ScheduledTaskMarker $marker, MutableState $confirmingCancel$delegate) {
            $manager.setEnabled($marker.getTaskId(), false);
            ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet$lambda$21($confirmingCancel$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$6, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmingCancel$delegate;

        AnonymousClass6(MutableState<Boolean> mutableState) {
            this.$confirmingCancel$delegate = mutableState;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmingCancel$delegate) {
            ScheduledTaskDetailSheetKt.ScheduledTaskDetailSheet$lambda$21($confirmingCancel$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C245@11391L28,245@11370L156:ScheduledTaskDetailSheet.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(624993900, $changed, -1, "com.openminis.app.ui.chat.ScheduledTaskDetailSheet.<anonymous> (ScheduledTaskDetailSheet.kt:245)");
            }
            $composer.startReplaceGroup(-1108588119);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmingCancel$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ScheduledTaskDetailSheet$6$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskDetailSheetKt.AnonymousClass6.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ScheduledTaskDetailSheetKt.INSTANCE.m10608getLambda3$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ActionCardButton-FNF3uiM, reason: not valid java name */
    public static final void m10788ActionCardButtonFNF3uiM(final ImageVector icon, final String label, final long color, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(1868216516);
        ComposerKt.sourceInformation($composer2, "C(ActionCardButton)P(1,2,0:c#ui.graphics.Color)266@12180L10,262@12022L568:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(color) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1868216516, $dirty2, -1, "com.openminis.app.ui.chat.ActionCardButton (ScheduledTaskDetailSheet.kt:261)");
            }
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), ChatColorsKt.getChatColors($composer2, 0).m12740getSecondaryBg0d7_KjU(), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), 0.0f, Dp.m7946constructorimpl(12), 1, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1502357652, "C272@12410L84,273@12503L28,274@12540L44:ScheduledTaskDetailSheet.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), color, $composer2, ($dirty2 & 14) | 432 | (($dirty2 << 3) & 7168), 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
            TextKt.m3225Text4IGK_g(label, (Modifier) null, color, TextUnitKt.getSp(16), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty2 >> 3) & 14) | 3072 | ($dirty2 & 896), 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.ActionCardButton_FNF3uiM$lambda$26(icon, label, color, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:68:0x0271  */
    /* JADX WARN: Code duplicated, block: B:71:0x027d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0283  */
    /* JADX WARN: Code duplicated, block: B:83:0x037a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0400  */
    /* JADX WARN: Code duplicated, block: B:86:0x041e  */
    /* JADX WARN: Code duplicated, block: B:89:0x045b  */
    private static final void SectionCard(String title, String badge, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        String str;
        String str2;
        String title2;
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        Composer $composer2;
        String badge2;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer3 = $composer.startRestartGroup(199605738);
        ComposerKt.sourceInformation($composer3, "C(SectionCard)P(2)284@12876L10,280@12715L1155:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            str = title;
        } else if (($changed & 6) == 0) {
            str = title;
            $dirty |= $composer3.changed(str) ? 4 : 2;
        } else {
            str = title;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty |= 48;
            str2 = badge;
        } else if (($changed & 48) == 0) {
            str2 = badge;
            $dirty |= $composer3.changed(str2) ? 32 : 16;
        } else {
            str2 = badge;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            title2 = str;
            badge2 = str2;
        } else {
            title2 = i2 != 0 ? null : str;
            String badge3 = i3 != 0 ? null : str2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(199605738, $dirty2, -1, "com.openminis.app.ui.chat.SectionCard (ScheduledTaskDetailSheet.kt:279)");
            }
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), ChatColorsKt.getChatColors($composer3, 0).m12740getSecondaryBg0d7_KjU(), null, 2, null), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                int i4 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i5 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -93410237, "C305@13855L9:ScheduledTaskDetailSheet.kt#6dln9g");
                $composer3.startReplaceGroup(1659554734);
                ComposerKt.sourceInformation($composer3, "289@13067L769");
                if (title2 != null) {
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv2 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv2 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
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
                    int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i7 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1240048151, "C290@13261L10,290@13189L97:ScheduledTaskDetailSheet.kt#6dln9g");
                    $composer2 = $composer3;
                    TextKt.m3225Text4IGK_g(title2, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 199680, 0, 131026);
                    $composer3.startReplaceGroup(-732734680);
                    ComposerKt.sourceInformation($composer3, "292@13344L460");
                    if (badge3 != null) {
                        long sp = TextUnitKt.getSp(11);
                        FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                        long scheduledAccent = ScheduledTaskCardKt.getScheduledAccent();
                        Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                        long scheduledAccent2 = ScheduledTaskCardKt.getScheduledAccent();
                        TextKt.m3225Text4IGK_g(badge3, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(scheduledAccent2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent2) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent2) : 0.0f), null, 2, null), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(1)), scheduledAccent, sp, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 200064, 0, 131024);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                } else {
                    title2 = title2;
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                Composer $composer4 = $composer2;
                function2.invoke($composer4, Integer.valueOf(($dirty2 >> 6) & 14));
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                badge2 = badge3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i9 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -93410237, "C305@13855L9:ScheduledTaskDetailSheet.kt#6dln9g");
            $composer3.startReplaceGroup(1659554734);
            ComposerKt.sourceInformation($composer3, "289@13067L769");
            if (title2 != null) {
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_5, centerVertically2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv3 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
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
                int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i11 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1240048151, "C290@13261L10,290@13189L97:ScheduledTaskDetailSheet.kt#6dln9g");
                $composer2 = $composer3;
                TextKt.m3225Text4IGK_g(title2, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 199680, 0, 131026);
                $composer3.startReplaceGroup(-732734680);
                ComposerKt.sourceInformation($composer3, "292@13344L460");
                if (badge3 != null) {
                    long sp2 = TextUnitKt.getSp(11);
                    FontWeight semiBold2 = FontWeight.INSTANCE.getSemiBold();
                    long scheduledAccent3 = ScheduledTaskCardKt.getScheduledAccent();
                    Modifier modifierClip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long scheduledAccent4 = ScheduledTaskCardKt.getScheduledAccent();
                    TextKt.m3225Text4IGK_g(badge3, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(scheduledAccent4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent4) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent4) : 0.0f), null, 2, null), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(1)), scheduledAccent3, sp2, (FontStyle) null, semiBold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 3) & 14) | 200064, 0, 131024);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
            } else {
                title2 = title2;
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            Composer $composer5 = $composer2;
            function2.invoke($composer5, Integer.valueOf(($dirty2 >> 6) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            badge2 = badge3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str3 = title2;
            final String str4 = badge2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.SectionCard$lambda$29(str3, str4, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HeaderCard(final String name, final String trigger, final ScheduledTaskDetailModel.Status status, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1575730031);
        ComposerKt.sourceInformation($composer2, "C(HeaderCard)P(!1,2)311@13975L1277,311@13963L1289:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(trigger) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(status) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1575730031, $dirty2, -1, "com.openminis.app.ui.chat.HeaderCard (ScheduledTaskDetailSheet.kt:310)");
            }
            SectionCard(null, null, ComposableLambdaKt.rememberComposableLambda(-1534904809, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt.HeaderCard.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:57:0x04a8  */
                /* JADX WARN: Code duplicated, block: B:58:0x04e4  */
                /* JADX WARN: Code duplicated, block: B:61:0x0537  */
                /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
                public final void invoke(Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    CompositionLocalMap localMap$iv$iv;
                    MeasurePolicy measurePolicy$iv;
                    Composer $composer4;
                    int i;
                    ComposerKt.sourceInformation($composer3, "C312@13985L1261:ScheduledTaskDetailSheet.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1534904809, $changed2, -1, "com.openminis.app.ui.chat.HeaderCard.<anonymous> (ScheduledTaskDetailSheet.kt:312)");
                        }
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        ScheduledTaskDetailModel.Status status2 = status;
                        String str = name;
                        String str2 = trigger;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv = (384 << 3) & 112;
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
                            $composer3.createNode(constructor);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i2 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i3 = ((384 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1889633931, "C313@14051L480,323@14544L29,324@14586L578,337@15177L28,338@15218L18:ScheduledTaskDetailSheet.kt#6dln9g");
                        Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(44)), RoundedCornerShapeKt.getCircleShape());
                        long scheduledAccent = ScheduledTaskCardKt.getScheduledAccent();
                        Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(scheduledAccent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent) : 0.0f), null, 2, null);
                        float fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.8d);
                        long scheduledAccent2 = ScheduledTaskCardKt.getScheduledAccent();
                        Modifier modifier$iv2 = BorderKt.m272borderxT4_qwU(modifierM260backgroundbw27NRU$default, fM7946constructorimpl, Color.m5201copywmQWz5c(scheduledAccent2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent2) : 0.25f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent2) : 0.0f), RoundedCornerShapeKt.getCircleShape());
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i5 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1695968423, "C321@14405L112:ScheduledTaskDetailSheet.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(ScheduleKt.getSchedule(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), ScheduledTaskCardKt.getScheduledAccent(), $composer3, 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                        Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                        ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv3 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor3);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            localMap$iv$iv = localMap$iv$iv4;
                            measurePolicy$iv = measurePolicy$iv4;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i7 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1696254243, "C329@14830L10,325@14682L277:ScheduledTaskDetailSheet.kt#6dln9g");
                            TextKt.m3225Text4IGK_g(str, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3120, 120786);
                            $composer3.startReplaceGroup(1440200314);
                            ComposerKt.sourceInformation($composer3, "334@15059L10,334@15019L113");
                            if (str2 != null) {
                                $composer4 = $composer3;
                                i = 0;
                            } else {
                                i = 0;
                                $composer4 = $composer3;
                                TextKt.m3225Text4IGK_g(str2, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 3120, 120818);
                            }
                            $composer4.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            ScheduledTaskDetailSheetKt.StatusPill(status2, $composer3, i);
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
                        localMap$iv$iv = localMap$iv$iv4;
                        measurePolicy$iv = measurePolicy$iv4;
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i9 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1696254243, "C329@14830L10,325@14682L277:ScheduledTaskDetailSheet.kt#6dln9g");
                        TextKt.m3225Text4IGK_g(str, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3120, 120786);
                        $composer3.startReplaceGroup(1440200314);
                        ComposerKt.sourceInformation($composer3, "334@15059L10,334@15019L113");
                        if (str2 != null) {
                            $composer4 = $composer3;
                            i = 0;
                        } else {
                            i = 0;
                            $composer4 = $composer3;
                            TextKt.m3225Text4IGK_g(str2, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 3120, 120818);
                        }
                        $composer4.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        ScheduledTaskDetailSheetKt.StatusPill(status2, $composer3, i);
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
            }, $composer2, 54), $composer2, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.HeaderCard$lambda$30(name, trigger, status, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void StatusPill(final ScheduledTaskDetailModel.Status status, Composer $composer, final int $changed) {
        Pair pair;
        long color;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1519800127);
        ComposerKt.sourceInformation($composer3, "C(StatusPill)353@15942L536:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(status) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1519800127, $dirty, -1, "com.openminis.app.ui.chat.StatusPill (ScheduledTaskDetailSheet.kt:344)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
                case 1:
                    $composer3.startReplaceGroup(1708727969);
                    ComposerKt.sourceInformation($composer3, "346@15376L49");
                    pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.scheduled_status_running, $composer3, 0), Color.m5193boximpl(ScheduledTaskCardKt.getScheduledAccent()));
                    $composer3.endReplaceGroup();
                    break;
                case 2:
                    $composer3.startReplaceGroup(1708731009);
                    ComposerKt.sourceInformation($composer3, "347@15471L49");
                    pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.scheduled_status_waiting, $composer3, 0), Color.m5193boximpl(ScheduledTaskCardKt.getScheduledAccent()));
                    $composer3.endReplaceGroup();
                    break;
                case 3:
                    $composer3.startReplaceGroup(1708734111);
                    ComposerKt.sourceInformation($composer3, "348@15568L51");
                    pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.scheduled_status_completed, $composer3, 0), Color.m5193boximpl(StatusGreen));
                    $composer3.endReplaceGroup();
                    break;
                case 4:
                    $composer3.startReplaceGroup(1708737050);
                    ComposerKt.sourceInformation($composer3, "349@15660L48");
                    pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.scheduled_status_failed, $composer3, 0), Color.m5193boximpl(StatusRed));
                    $composer3.endReplaceGroup();
                    break;
                case 5:
                    $composer3.startReplaceGroup(1708739915);
                    ComposerKt.sourceInformation($composer3, "350@15749L50,350@15803L10");
                    pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.scheduled_status_disabled, $composer3, 0), Color.m5193boximpl(ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU()));
                    $composer3.endReplaceGroup();
                    break;
                case 6:
                    $composer3.startReplaceGroup(1708743274);
                    ComposerKt.sourceInformation($composer3, "351@15854L49,351@15907L10");
                    pair = TuplesKt.to(StringResources_androidKt.stringResource(R.string.scheduled_status_deleted, $composer3, 0), Color.m5193boximpl(ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU()));
                    $composer3.endReplaceGroup();
                    break;
                default:
                    $composer3.startReplaceGroup(1708727160);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            String label = (String) pair.component1();
            long color2 = ((Color) pair.component2()).m5213unboximpl();
            Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.m5201copywmQWz5c(color2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(color2) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(color2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(color2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(color2) : 0.0f), null, 2, null), Dp.m7946constructorimpl(8), Dp.m7946constructorimpl(3));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(5));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -495758767, "C362@16380L92:ScheduledTaskDetailSheet.kt#6dln9g");
            if (status == ScheduledTaskDetailModel.Status.RUNNING) {
                $composer3.startReplaceGroup(399650541);
                ComposerKt.sourceInformation($composer3, "361@16288L17");
                m10789PulsingDotek8zF_U(color2, $composer3, 0);
                $composer3.endReplaceGroup();
                color = color2;
                $composer2 = $composer3;
            } else {
                $composer3.startReplaceGroup(399651320);
                ComposerKt.sourceInformation($composer3, "361@16311L60");
                color = color2;
                $composer2 = $composer3;
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), RoundedCornerShapeKt.getCircleShape()), color2, null, 2, null), $composer2, 0);
                $composer2.endReplaceGroup();
            }
            Composer $composer4 = $composer2;
            TextKt.m3225Text4IGK_g(label, (Modifier) null, color, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199680, 3072, 122834);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.StatusPill$lambda$32(status, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: PulsingDot-ek8zF_U, reason: not valid java name */
    public static final void m10789PulsingDotek8zF_U(final long color, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1537966204);
        ComposerKt.sourceInformation($composer2, "C(PulsingDot)P(0:c#ui.graphics.Color)369@16626L24,373@16728L81,370@16655L223:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(color) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1537966204, $dirty, -1, "com.openminis.app.ui.chat.PulsingDot (ScheduledTaskDetailSheet.kt:368)");
            }
            final State<Long> stateRememberDecorativeTick = DecorativeAnimationKt.rememberDecorativeTick($composer2, 0);
            Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6));
            $composer2.startReplaceGroup(213336246);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(stateRememberDecorativeTick);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduledTaskDetailSheetKt.PulsingDot_ek8zF_U$lambda$34$lambda$33(stateRememberDecorativeTick, (GraphicsLayerScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(GraphicsLayerModifierKt.graphicsLayer(modifierM887size3ABfNKs, (Function1) it$iv), RoundedCornerShapeKt.getCircleShape()), color, null, 2, null), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.PulsingDot_ek8zF_U$lambda$35(color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PulsingDot_ek8zF_U$lambda$34$lambda$33(State $tick, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setAlpha((DecorativeAnimationKt.decorativePingPong(DecorativeAnimationKt.decorativePhase$default(((Number) $tick.getValue()).longValue(), 1400, 0, 4, null)) * 0.65f) + 0.35f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProgressCard(final ScheduledTaskDetailModel.Progress p, final long now, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-259187618);
        ComposerKt.sourceInformation($composer2, "C(ProgressCard)P(1)381@17001L7,382@17025L1755,382@17013L1767:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(p) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(now) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-259187618, $dirty2, -1, "com.openminis.app.ui.chat.ProgressCard (ScheduledTaskDetailSheet.kt:380)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            SectionCard(null, null, ComposableLambdaKt.rememberComposableLambda(688756918, true, new C18481(p, context, now), $composer2, 54), $composer2, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.ProgressCard$lambda$36(p, now, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ProgressCard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18481 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ long $now;
        final /* synthetic */ ScheduledTaskDetailModel.Progress $p;

        C18481(ScheduledTaskDetailModel.Progress progress, Context context, long j) {
            this.$p = progress;
            this.$context = context;
            this.$now = j;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            int i;
            int i2;
            String str;
            String str2;
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C414@18290L50,413@18266L200,418@18499L51,417@18475L299:ScheduledTaskDetailSheet.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(688756918, $changed, -1, "com.openminis.app.ui.chat.ProgressCard.<anonymous> (ScheduledTaskDetailSheet.kt:383)");
                }
                Integer idx = this.$p.getCurrentIndex();
                $composer.startReplaceGroup(586569140);
                ComposerKt.sourceInformation($composer, "385@17099L669");
                if (idx == null) {
                    i = 0;
                } else {
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getBottom();
                    ScheduledTaskDetailModel.Progress progress = this.$p;
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $i$f$Row = $changed$iv$iv << 6;
                    int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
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
                    int i3 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i4 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1543816803, "C387@17185L52,390@17355L10,386@17159L237:ScheduledTaskDetailSheet.kt#6dln9g");
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_detail_run_n, new Object[]{idx}, $composer, 0), (Modifier) null, ChatColorsKt.getChatColors($composer, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(22), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                    $composer.startReplaceGroup(-2028401566);
                    ComposerKt.sourceInformation($composer, "394@17486L59,396@17621L10,393@17456L280");
                    if (progress.getTotal() == null) {
                        i = 0;
                    } else {
                        i = 0;
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_detail_of_total, new Object[]{progress.getTotal()}, $composer, 0), PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(3), 7, null), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 131056);
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                }
                $composer.endReplaceGroup();
                Integer total = this.$p.getTotal();
                $composer.startReplaceGroup(586592744);
                ComposerKt.sourceInformation($composer, "406@17989L8,405@17937L278");
                if (total == null || total.intValue() <= 0) {
                    i2 = i;
                } else {
                    final float done = RangesKt.coerceAtMost(this.$p.getFiresSoFar(), total.intValue()) / total.intValue();
                    $composer.startReplaceGroup(586597910);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(done);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ProgressCard$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(ScheduledTaskDetailSheetKt.C18481.invoke$lambda$2$lambda$1(done));
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    Modifier modifierClip = ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(4)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(2)));
                    long scheduledAccent = ScheduledTaskCardKt.getScheduledAccent();
                    long scheduledAccent2 = ScheduledTaskCardKt.getScheduledAccent();
                    i2 = i;
                    ProgressIndicatorKt.m2903LinearProgressIndicatorGJbTh5U((Function0) it$iv, modifierClip, scheduledAccent, Color.m5201copywmQWz5c(scheduledAccent2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent2) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent2) : 0.0f), 0, 0.0f, null, $composer, 3456, 112);
                }
                $composer.endReplaceGroup();
                Long next = this.$p.getNextFireAt();
                String strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_detail_next_run, $composer, i2);
                if (next == null) {
                    str = "—";
                } else {
                    str = ScheduledTaskDetailSheetKt.formatFireTime(this.$context, next.longValue(), this.$now) + ScheduledTaskDetailModel.CARD_SEPARATOR + ScheduledTaskDetailSheetKt.relative(this.$context, next.longValue() - this.$now);
                }
                ScheduledTaskDetailSheetKt.LabeledRow(strStringResource, str, false, 0, null, $composer, 0, 28);
                String strStringResource2 = StringResources_androidKt.stringResource(R.string.scheduled_detail_remaining, $composer, i2);
                Integer r = this.$p.getRemaining();
                if (r == null) {
                    $composer.startReplaceGroup(586618049);
                    ComposerKt.sourceInformation($composer, "420@18617L51");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.scheduled_detail_unlimited, $composer, i2);
                    $composer.endReplaceGroup();
                    str2 = strStringResource3;
                } else {
                    $composer.startReplaceGroup(586620486);
                    ComposerKt.sourceInformation($composer, "421@18693L56");
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.scheduled_detail_remaining_n, new Object[]{r}, $composer, i2);
                    $composer.endReplaceGroup();
                    str2 = strStringResource4;
                }
                ScheduledTaskDetailSheetKt.LabeledRow(strStringResource2, str2, false, 0, null, $composer, 0, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float invoke$lambda$2$lambda$1(float $done) {
            return $done;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ParametersCard(final ScheduledTask task, final String name, final String trigger, final String hostSessionId, final int firesSoFar, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(442841774);
        ComposerKt.sourceInformation($composer2, "C(ParametersCard)P(3,2,4,1)429@18950L7,430@18982L48,430@19032L901,430@18962L971:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(task) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(name) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(trigger) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(hostSessionId) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changed(firesSoFar) ? 16384 : 8192;
        }
        if (($dirty & 9363) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(442841774, $dirty, -1, "com.openminis.app.ui.chat.ParametersCard (ScheduledTaskDetailSheet.kt:428)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            SectionCard(StringResources_androidKt.stringResource(R.string.scheduled_detail_params, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(-1722693802, true, new C18471(name, trigger, task, hostSessionId, firesSoFar, context), $composer2, 54), $composer2, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.ParametersCard$lambda$37(task, name, trigger, hostSessionId, firesSoFar, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ParametersCard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18471 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ int $firesSoFar;
        final /* synthetic */ String $hostSessionId;
        final /* synthetic */ String $name;
        final /* synthetic */ ScheduledTask $task;
        final /* synthetic */ String $trigger;

        C18471(String str, String str2, ScheduledTask scheduledTask, String str3, int i, Context context) {
            this.$name = str;
            this.$trigger = str2;
            this.$task = scheduledTask;
            this.$hostSessionId = str3;
            this.$firesSoFar = i;
            this.$context = context;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C431@19053L46,431@19042L64,433@19226L50,433@19278L33,433@19215L97,437@19509L53,437@19498L88,438@19606L49,438@19595L130,440@19758L49,443@19890L26,439@19734L193:ScheduledTaskDetailSheet.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1722693802, $changed, -1, "com.openminis.app.ui.chat.ParametersCard.<anonymous> (ScheduledTaskDetailSheet.kt:431)");
                }
                ScheduledTaskDetailSheetKt.LabeledRow(StringResources_androidKt.stringResource(R.string.scheduled_detail_name, $composer, 0), this.$name, false, 0, null, $composer, 0, 28);
                $composer.startReplaceGroup(2104766758);
                ComposerKt.sourceInformation($composer, "432@19147L49,432@19136L70");
                if (this.$trigger != null) {
                    ScheduledTaskDetailSheetKt.LabeledRow(StringResources_androidKt.stringResource(R.string.scheduled_detail_trigger, $composer, 0), this.$trigger, false, 0, null, $composer, 0, 28);
                }
                $composer.endReplaceGroup();
                ScheduledTaskDetailSheetKt.LabeledRow(StringResources_androidKt.stringResource(R.string.scheduled_detail_delivery, $composer, 0), ScheduledTaskDetailSheetKt.deliveryText(this.$task, this.$hostSessionId, $composer, 0), false, 0, null, $composer, 0, 28);
                PrefilledToolCall prefillToolCall = this.$task.getPrefillToolCall();
                String cmd = prefillToolCall != null ? prefillToolCall.getShellCommand() : null;
                $composer.startReplaceGroup(2104774543);
                ComposerKt.sourceInformation($composer, "*435@19393L48,435@19382L97");
                if (cmd != null) {
                    ScheduledTaskDetailSheetKt.LabeledRow(StringResources_androidKt.stringResource(R.string.scheduled_detail_preset, $composer, 0), cmd, true, 3, null, $composer, 3456, 16);
                    Unit unit = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                ScheduledTaskDetailSheetKt.LabeledRow(StringResources_androidKt.stringResource(R.string.scheduled_detail_fired_count, $composer, 0), String.valueOf(this.$firesSoFar), false, 0, null, $composer, 0, 28);
                ScheduledTaskDetailSheetKt.LabeledRow(StringResources_androidKt.stringResource(R.string.scheduled_detail_created, $composer, 0), ScheduledTaskDetailSheetKt.formatFireTime(this.$context, this.$task.getCreatedAt(), System.currentTimeMillis()), false, 0, null, $composer, 0, 28);
                String strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_detail_task_id, $composer, 0);
                String strTake = StringsKt.take(this.$task.getId(), 8);
                $composer.startReplaceGroup(2104791493);
                ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$context) | $composer.changedInstance(this.$task);
                final Context context = this.$context;
                final ScheduledTask scheduledTask = this.$task;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$ParametersCard$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduledTaskDetailSheetKt.C18471.invoke$lambda$2$lambda$1(context, scheduledTask);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                ScheduledTaskDetailSheetKt.LabeledRow(strStringResource, strTake, true, 0, (Function0) it$iv, $composer, 384, 8);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Context $context, ScheduledTask $task) {
            ScheduledTaskDetailSheetKt.copy($context, $task.getId());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String deliveryText(ScheduledTask task, String hostSessionId, Composer $composer, int $changed) {
        String strStringResource;
        $composer.startReplaceGroup(1262175191);
        ComposerKt.sourceInformation($composer, "C(deliveryText)P(1):ScheduledTaskDetailSheet.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1262175191, $changed, -1, "com.openminis.app.ui.chat.deliveryText (ScheduledTaskDetailSheet.kt:450)");
        }
        ScheduledTaskDetailModel.Delivery d = ScheduledTaskDetailModel.INSTANCE.delivery(task.getTargetMode(), hostSessionId);
        if (Intrinsics.areEqual(d, ScheduledTaskDetailModel.Delivery.NewSession.INSTANCE)) {
            $composer.startReplaceGroup(-159803678);
            ComposerKt.sourceInformation($composer, "451@20172L47");
            strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_delivery_new, $composer, 0);
            $composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(d, ScheduledTaskDetailModel.Delivery.ThisChat.INSTANCE)) {
            $composer.startReplaceGroup(-159800408);
            ComposerKt.sourceInformation($composer, "452@20274L53");
            strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_delivery_this_chat, $composer, 0);
            $composer.endReplaceGroup();
        } else if (d instanceof ScheduledTaskDetailModel.Delivery.OtherChat) {
            $composer.startReplaceGroup(-159796412);
            ComposerKt.sourceInformation($composer, "454@20453L25,454@20398L81");
            strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_delivery_other_chat, new Object[]{sessionTitle(((ScheduledTaskDetailModel.Delivery.OtherChat) d).getSessionId(), $composer, 0)}, $composer, 0);
            $composer.endReplaceGroup();
        } else if (d instanceof ScheduledTaskDetailModel.Delivery.Rerun) {
            $composer.startReplaceGroup(-159791585);
            ComposerKt.sourceInformation($composer, "");
            if (((ScheduledTaskDetailModel.Delivery.Rerun) d).getInThisChat()) {
                $composer.startReplaceGroup(-159791127);
                ComposerKt.sourceInformation($composer, "456@20564L54");
                strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_delivery_rerun_this, $composer, 0);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-159788795);
                ComposerKt.sourceInformation($composer, "457@20692L25,457@20636L82");
                strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_delivery_rerun_other, new Object[]{sessionTitle(((ScheduledTaskDetailModel.Delivery.Rerun) d).getSessionId(), $composer, 0)}, $composer, 0);
                $composer.endReplaceGroup();
            }
            $composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(d, ScheduledTaskDetailModel.Delivery.ChildOfThisChat.INSTANCE)) {
            $composer.startReplaceGroup(-159784215);
            ComposerKt.sourceInformation($composer, "458@20780L54");
            strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_delivery_child_this, $composer, 0);
            $composer.endReplaceGroup();
        } else {
            if (!(d instanceof ScheduledTaskDetailModel.Delivery.ChildOfOtherChat)) {
                $composer.startReplaceGroup(-159807206);
                $composer.endReplaceGroup();
                throw new NoWhenBranchMatchedException();
            }
            $composer.startReplaceGroup(-159779963);
            ComposerKt.sourceInformation($composer, "460@20968L25,460@20912L82");
            strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_delivery_child_other, new Object[]{sessionTitle(((ScheduledTaskDetailModel.Delivery.ChildOfOtherChat) d).getSessionId(), $composer, 0)}, $composer, 0);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    private static final String sessionTitle(String sessionId, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-1961723044);
        ComposerKt.sourceInformation($composer, "C(sessionTitle)466@21175L7,467@21258L307,467@21200L365:ScheduledTaskDetailSheet.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1961723044, $changed, -1, "com.openminis.app.ui.chat.sessionTitle (ScheduledTaskDetailSheet.kt:465)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        Context context = (Context) objConsume;
        String strTake = StringsKt.take(sessionId, 8);
        $composer.startReplaceGroup(2081242503);
        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(context) | (((($changed & 14) ^ 6) > 4 && $composer.changed(sessionId)) || ($changed & 6) == 4);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = (Function2) new ScheduledTaskDetailSheetKt$sessionTitle$title$2$1(context, sessionId, null);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        $composer.endReplaceGroup();
        State title$delegate = SnapshotStateKt.produceState(strTake, sessionId, (Function2<? super ProduceStateScope<String>, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer, ($changed << 3) & 112);
        String strSessionTitle$lambda$39 = sessionTitle$lambda$39(title$delegate);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strSessionTitle$lambda$39;
    }

    private static final String sessionTitle$lambda$39(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PromptCard(final String prompt, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(541448055);
        ComposerKt.sourceInformation($composer2, "C(PromptCard)479@21670L7,480@21698L34,481@21754L34,482@21813L48,482@21863L1193,482@21793L1263:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(prompt) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(541448055, $dirty2, -1, "com.openminis.app.ui.chat.PromptCard (ScheduledTaskDetailSheet.kt:478)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(-1979301688);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState expanded$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1979299896);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState overflows$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            SectionCard(StringResources_androidKt.stringResource(R.string.scheduled_detail_prompt, $composer2, 0), null, ComposableLambdaKt.rememberComposableLambda(988780575, true, new C18491(prompt, context, expanded$delegate, overflows$delegate), $composer2, 54), $composer2, 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.PromptCard$lambda$46(prompt, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PromptCard$lambda$41(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PromptCard$lambda$42(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$PromptCard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C18491 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $expanded$delegate;
        final /* synthetic */ MutableState<Boolean> $overflows$delegate;
        final /* synthetic */ String $prompt;

        C18491(String str, Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
            this.$prompt = str;
            this.$context = context;
            this.$expanded$delegate = mutableState;
            this.$overflows$delegate = mutableState2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C483@21873L831,504@22776L102,507@23001L24,503@22754L286:ScheduledTaskDetailSheet.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(988780575, $changed, -1, "com.openminis.app.ui.chat.PromptCard.<anonymous> (ScheduledTaskDetailSheet.kt:483)");
            }
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            final String str = this.$prompt;
            final Context context = this.$context;
            final MutableState<Boolean> mutableState = this.$expanded$delegate;
            final MutableState<Boolean> mutableState2 = this.$overflows$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor);
            } else {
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
            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$invoke_u24lambda_u244 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 1390930143, "C487@22014L10,490@22182L51,484@21926L370,493@22330L25,493@22309L385:ScheduledTaskDetailSheet.kt#6dln9g");
            long sp = TextUnitKt.getSp(14);
            long jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer, 0).m12739getPrimaryText0d7_KjU();
            int i3 = ScheduledTaskDetailSheetKt.PromptCard$lambda$41(mutableState) ? Integer.MAX_VALUE : 6;
            int iM7854getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
            Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceGroup(1984538839);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            Object value$iv = $composer.rememberedValue();
            if (value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$PromptCard$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ScheduledTaskDetailSheetKt.C18491.invoke$lambda$4$lambda$1$lambda$0(mutableState, mutableState2, (TextLayoutResult) obj);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            TextKt.m3225Text4IGK_g(str, modifierWeight$default, jM12739getPrimaryText0d7_KjU, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ8, false, i3, 0, (Function1<? super TextLayoutResult, Unit>) value$iv, (TextStyle) null, $composer, 3072, 196656, 88048);
            $composer.startReplaceGroup(1984543549);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(context) | $composer.changed(str);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$PromptCard$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ScheduledTaskDetailSheetKt.C18491.invoke$lambda$4$lambda$3$lambda$2(context, str);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(32)), false, null, null, ComposableSingletons$ScheduledTaskDetailSheetKt.INSTANCE.m10610getLambda5$app_githubDebug(), $composer, 196656, 28);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ScheduledTaskDetailSheetKt.PromptCard$lambda$44(this.$overflows$delegate) || ScheduledTaskDetailSheetKt.PromptCard$lambda$41(this.$expanded$delegate)) {
                String strStringResource = StringResources_androidKt.stringResource(ScheduledTaskDetailSheetKt.PromptCard$lambda$41(this.$expanded$delegate) ? R.string.scheduled_detail_collapse : R.string.scheduled_detail_expand, $composer, 0);
                long sp2 = TextUnitKt.getSp(13);
                long scheduledAccent = ScheduledTaskCardKt.getScheduledAccent();
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer.startReplaceGroup(-739722083);
                ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                final MutableState<Boolean> mutableState3 = this.$expanded$delegate;
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$PromptCard$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ScheduledTaskDetailSheetKt.C18491.invoke$lambda$6$lambda$5(mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                }
                $composer.endReplaceGroup();
                TextKt.m3225Text4IGK_g(strStringResource, ClickableKt.m300clickableoSLSa3U(companion, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), scheduledAccent, sp2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3456, 0, 131056);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $expanded$delegate, MutableState $overflows$delegate, TextLayoutResult it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!ScheduledTaskDetailSheetKt.PromptCard$lambda$41($expanded$delegate)) {
                ScheduledTaskDetailSheetKt.PromptCard$lambda$45($overflows$delegate, it.getHasVisualOverflow());
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(Context $context, String $prompt) {
            ScheduledTaskDetailSheetKt.copy($context, $prompt);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(MutableState $expanded$delegate) {
            ScheduledTaskDetailSheetKt.PromptCard$lambda$42($expanded$delegate, !ScheduledTaskDetailSheetKt.PromptCard$lambda$41($expanded$delegate));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PromptCard$lambda$44(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PromptCard$lambda$45(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HistoryCard(final List<ScheduledTaskDetailModel.FireRow> list, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-153500944);
        ComposerKt.sourceInformation($composer2, "C(HistoryCard)515@23175L7,518@23257L49,520@23371L2990,517@23228L3133:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-153500944, $dirty2, -1, "com.openminis.app.ui.chat.HistoryCard (ScheduledTaskDetailSheet.kt:514)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            long now = System.currentTimeMillis();
            String strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_detail_history, $composer2, 0);
            Integer numValueOf = Integer.valueOf(list.size());
            int it = numValueOf.intValue();
            if (!(it > 0)) {
                numValueOf = null;
            }
            SectionCard(strStringResource, numValueOf != null ? numValueOf.toString() : null, ComposableLambdaKt.rememberComposableLambda(-1524544184, true, new AnonymousClass2(list, context, now), $composer2, 54), $composer2, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.HistoryCard$lambda$48(list, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$HistoryCard$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ long $now;
        final /* synthetic */ List<ScheduledTaskDetailModel.FireRow> $rows;

        /* JADX INFO: renamed from: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$HistoryCard$2$WhenMappings */
        /* JADX INFO: compiled from: ScheduledTaskDetailSheet.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ScheduledTaskDetailModel.FireState.values().length];
                try {
                    iArr[ScheduledTaskDetailModel.FireState.OK.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[ScheduledTaskDetailModel.FireState.FAILED.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[ScheduledTaskDetailModel.FireState.RUNNING.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        AnonymousClass2(List<ScheduledTaskDetailModel.FireRow> list, Context context, long j) {
            this.$rows = list;
            this.$context = context;
            this.$now = j;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Modifier.Companion companionM300clickableoSLSa3U;
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            int i;
            Function0<ComposeUiNode> function2;
            ComposerKt.sourceInformation($composer, "C*534@23892L2453:ScheduledTaskDetailSheet.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1524544184, $changed, -1, "com.openminis.app.ui.chat.HistoryCard.<anonymous> (ScheduledTaskDetailSheet.kt:521)");
            }
            $composer.startReplaceGroup(550096711);
            ComposerKt.sourceInformation($composer, "523@23437L55,525@23552L10,522@23415L299");
            float f = 0.0f;
            int i2 = 1;
            Object obj = null;
            int i3 = 0;
            if (this.$rows.isEmpty()) {
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_detail_history_empty, $composer, 0), PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(8), 1, null), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 130544);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return;
            }
            $composer.endReplaceGroup();
            Iterable $this$forEach$iv = this.$rows;
            final Context context = this.$context;
            long j = this.$now;
            int $i$f$forEach = 0;
            Iterator it = $this$forEach$iv.iterator();
            while (it.hasNext()) {
                Object element$iv = it.next();
                ScheduledTaskDetailModel.FireRow row = (ScheduledTaskDetailModel.FireRow) element$iv;
                final String sid = row.getSessionId();
                int i4 = (!row.getInOtherSession() || sid == null) ? i3 : i2;
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i2, obj);
                $composer.startReplaceGroup(550116060);
                ComposerKt.sourceInformation($composer, "537@24025L31");
                if (i4 != 0) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    $composer.startReplaceGroup(-1404363025);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(context) | $composer.changed(sid);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$HistoryCard$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ScheduledTaskDetailSheetKt.AnonymousClass2.invoke$lambda$7$lambda$1$lambda$0(context, sid);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(companion, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv);
                } else {
                    $this$forEach$iv = $this$forEach$iv;
                    companionM300clickableoSLSa3U = Modifier.INSTANCE;
                }
                $composer.endReplaceGroup();
                Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(modifierFillMaxWidth$default.then(companionM300clickableoSLSa3U), 0.0f, Dp.m7946constructorimpl(4), 1, null);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                int $i$f$forEach2 = $i$f$forEach;
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                Iterator it2 = it;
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
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((384 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u247_u24lambda_u246 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -666721904, "C546@24654L29,547@24700L674:ScheduledTaskDetailSheet.kt#6dln9g");
                switch (WhenMappings.$EnumSwitchMapping$0[row.getState().ordinal()]) {
                    case 1:
                        $composer.startReplaceGroup(-666730151);
                        ComposerKt.sourceInformation($composer, "542@24270L90");
                        IconKt.m2682Iconww6aTOc(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), ScheduledTaskDetailSheetKt.StatusGreen, $composer, 3504, 0);
                        $composer.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer.startReplaceGroup(-666600447);
                        ComposerKt.sourceInformation($composer, "543@24401L82");
                        IconKt.m2682Iconww6aTOc(ErrorKt.getError(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), ScheduledTaskDetailSheetKt.StatusRed, $composer, 3504, 0);
                        $composer.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    case 3:
                        $composer.startReplaceGroup(1363974061);
                        ComposerKt.sourceInformation($composer, "544@24525L94");
                        Modifier modifier$iv2 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16));
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv2 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer.startReusableNode();
                        if ($composer.getInserting()) {
                            function2 = constructor2;
                            $composer.createNode(function2);
                        } else {
                            function2 = constructor2;
                            $composer.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i8 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 2058784282, "C544@24590L27:ScheduledTaskDetailSheet.kt#6dln9g");
                        ScheduledTaskDetailSheetKt.m10789PulsingDotek8zF_U(ScheduledTaskCardKt.getScheduledAccent(), $composer, 6);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        break;
                    default:
                        $composer.startReplaceGroup(1363964469);
                        $composer.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv3 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $i$f$Column = $changed$iv$iv3 << 6;
                int $changed$iv$iv$iv3 = ($i$f$Column & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor3;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor3;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i10 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 2058960951, "C549@24780L58,552@24970L10,548@24750L265,554@25110L10,554@25036L99:ScheduledTaskDetailSheet.kt#6dln9g");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_detail_run_n, new Object[]{Integer.valueOf(row.getIndex())}, $composer, 0), (Modifier) null, ChatColorsKt.getChatColors($composer, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                TextKt.m3225Text4IGK_g(ScheduledTaskDetailSheetKt.formatFireTime(context, row.getFiredAt(), j), (Modifier) null, ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                String it3 = row.getPreview();
                String it4 = (it3 == null || StringsKt.isBlank(it3)) ? null : it3;
                $composer.startReplaceGroup(1036263277);
                ComposerKt.sourceInformation($composer, "*556@25262L10,556@25227L107");
                if (it4 != null) {
                    TextKt.m3225Text4IGK_g(it4, (Modifier) null, ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 3120, 120818);
                    Unit unit4 = Unit.INSTANCE;
                    Unit unit5 = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.startReplaceGroup(1364002242);
                ComposerKt.sourceInformation($composer, "561@25462L49,560@25432L504");
                if (row.isCurrent()) {
                    String strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_detail_current, $composer, 0);
                    long sp = TextUnitKt.getSp(11);
                    FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                    long scheduledAccent = ScheduledTaskCardKt.getScheduledAccent();
                    Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long scheduledAccent2 = ScheduledTaskCardKt.getScheduledAccent();
                    TextKt.m3225Text4IGK_g(strStringResource, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(scheduledAccent2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(scheduledAccent2) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(scheduledAccent2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(scheduledAccent2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(scheduledAccent2) : 0.0f), null, 2, null), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(1)), scheduledAccent, sp, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 200064, 0, 131024);
                }
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(1364020599);
                ComposerKt.sourceInformation($composer, "574@26125L51,575@26209L10,572@26004L309");
                if (i4 != 0) {
                    i = 0;
                    IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.scheduled_detail_open_chat, $composer, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU(), $composer, 384, 0);
                } else {
                    i = 0;
                }
                $composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                i3 = i;
                $i$f$forEach = $i$f$forEach2;
                $this$forEach$iv = $this$forEach$iv;
                it = it2;
                f = 0.0f;
                i2 = 1;
                obj = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$1$lambda$0(Context $context, String $sid) {
            Intrinsics.checkNotNull($sid);
            ScheduledTaskDetailSheetKt.openSession($context, $sid);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LabeledRow(final String label, final String value, boolean monospace, int maxLines, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        int i2;
        Function0<Unit> function1;
        Function0<Unit> function2;
        boolean monospace2;
        int maxLines2;
        Composer $composer2 = $composer.startRestartGroup(-958855228);
        ComposerKt.sourceInformation($composer2, "C(LabeledRow)P(!1,4,2)592@26537L602:ScheduledTaskDetailSheet.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            z = monospace;
        } else if (($changed & 384) == 0) {
            z = monospace;
            $dirty |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = monospace;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            i2 = maxLines;
        } else if (($changed & 3072) == 0) {
            i2 = maxLines;
            $dirty |= $composer2.changed(i2) ? 2048 : 1024;
        } else {
            i2 = maxLines;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            function1 = function0;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            monospace2 = z;
            function2 = function1;
            maxLines2 = i2;
        } else {
            boolean monospace3 = i3 != 0 ? false : z;
            int maxLines3 = i4 != 0 ? 2 : i2;
            Function0<Unit> function3 = i5 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-958855228, $dirty, -1, "com.openminis.app.ui.chat.LabeledRow (ScheduledTaskDetailSheet.kt:591)");
            }
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null).then(function3 != null ? ClickableKt.m300clickableoSLSa3U(Modifier.INSTANCE, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function3) : Modifier.INSTANCE);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Function0<Unit> function4 = function3;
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
            int i6 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i7 = ((384 >> 6) & 112) | 6;
            RowScope $this$LabeledRow_u24lambda_u2449 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -382081998, "C596@26762L10,596@26724L97,600@26905L10,597@26830L303:ScheduledTaskDetailSheet.kt#6dln9g");
            TextKt.m3225Text4IGK_g(label, SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(96)), ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty & 14) | 3120, 0, 131056);
            TextKt.m3225Text4IGK_g(value, RowScope.weight$default($this$LabeledRow_u24lambda_u2449, Modifier.INSTANCE, 1.0f, false, 2, null), ChatColorsKt.getChatColors($composer2, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) (monospace3 ? FontFamily.INSTANCE.getMonospace() : null), 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, maxLines3, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, (($dirty >> 3) & 14) | 3072, ($dirty & 7168) | 48, 120752);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function4;
            monospace2 = monospace3;
            maxLines2 = maxLines3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = monospace2;
            final int i8 = maxLines2;
            final Function0<Unit> function5 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskDetailSheetKt.LabeledRow$lambda$50(label, value, z2, i8, function5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String scheduledTaskLabel(Context context, String id) {
        Object objM13175constructorimpl;
        String str;
        String label;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(id, "id");
        try {
            Result.Companion companion = Result.INSTANCE;
            ScheduledTask scheduledTask = new ScheduledTaskManager(context).get(id);
            if (scheduledTask == null || (label = scheduledTask.getLabel()) == null) {
                str = null;
            } else {
                String str2 = label;
                if (StringsKt.isBlank(str2)) {
                    str2 = null;
                }
                str = str2;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public static final ScheduledTaskDetailModel.TriggerPhrases triggerPhrases(Composer $composer, int $changed) {
        $composer.startReplaceGroup(71728570);
        ComposerKt.sourceInformation($composer, "C(triggerPhrases)620@27725L60,622@27853L47,623@27918L48,624@27987L51,625@28057L49,626@28131L56,629@28368L47,630@28433L48,631@28500L49,632@28570L51,633@28647L57,634@28729L56:ScheduledTaskDetailSheet.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(71728570, $changed, -1, "com.openminis.app.ui.chat.triggerPhrases (ScheduledTaskDetailSheet.kt:618)");
        }
        Locale locale = Locale.getDefault();
        $composer.startReplaceGroup(-1276004592);
        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskDetailSheet.kt#9igjgp");
        boolean invalid$iv = $composer.changed(locale);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new DateFormatSymbols(locale).getShortWeekdays();
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        String[] shortDays = (String[]) it$iv;
        $composer.endReplaceGroup();
        String strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_trigger_once, $composer, 0);
        String strStringResource2 = StringResources_androidKt.stringResource(R.string.scheduled_trigger_daily, $composer, 0);
        String strStringResource3 = StringResources_androidKt.stringResource(R.string.scheduled_trigger_weekdays, $composer, 0);
        String strStringResource4 = StringResources_androidKt.stringResource(R.string.scheduled_trigger_weekly, $composer, 0);
        String strStringResource5 = StringResources_androidKt.stringResource(R.string.scheduled_trigger_day_separator, $composer, 0);
        Iterable $this$map$iv = new IntRange(1, 7);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(shortDays[item$iv$iv]);
        }
        ScheduledTaskDetailModel.TriggerPhrases triggerPhrases = new ScheduledTaskDetailModel.TriggerPhrases(strStringResource, strStringResource2, strStringResource3, strStringResource4, strStringResource5, (List) destination$iv$iv, StringResources_androidKt.stringResource(R.string.scheduled_trigger_from, $composer, 0), StringResources_androidKt.stringResource(R.string.scheduled_trigger_until, $composer, 0), StringResources_androidKt.stringResource(R.string.scheduled_trigger_window, $composer, 0), StringResources_androidKt.stringResource(R.string.scheduled_trigger_interval, $composer, 0), StringResources_androidKt.stringResource(R.string.scheduled_trigger_interval_count, $composer, 0), StringResources_androidKt.stringResource(R.string.scheduled_trigger_on_completion, $composer, 0));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return triggerPhrases;
    }

    public static final String formatTriggerTime(int hour, int minute) {
        return formatHm(hour, minute);
    }

    public static final String formatTriggerDay(Context context, long ms) {
        Intrinsics.checkNotNullParameter(context, "context");
        return formatDay(context, ms);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatHm(int hour, int minute) {
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(hour), Integer.valueOf(minute)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatDay(Context context, long ms) {
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        int i = Calendar.getInstance().get(1);
        Calendar $this$formatDay_u24lambda_u2455 = Calendar.getInstance();
        $this$formatDay_u24lambda_u2455.setTimeInMillis(ms);
        Unit unit = Unit.INSTANCE;
        boolean sameYear = i == $this$formatDay_u24lambda_u2455.get(1);
        String skeleton = sameYear ? "MMMd" : DatePickerDefaults.YearAbbrMonthDaySkeleton;
        String str = new SimpleDateFormat(DateFormat.getBestDateTimePattern(locale, skeleton), locale).format(new Date(ms));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatFireTime(Context context, long ms, long now) {
        boolean today = false;
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        Calendar a = Calendar.getInstance();
        a.setTimeInMillis(ms);
        Calendar b = Calendar.getInstance();
        b.setTimeInMillis(now);
        if (a.get(1) == b.get(1) && a.get(6) == b.get(6)) {
            today = true;
        }
        if (today) {
            String str = new SimpleDateFormat("HH:mm:ss", locale).format(new Date(ms));
            Intrinsics.checkNotNull(str);
            return str;
        }
        return formatDay(context, ms) + StringUtils.SPACE + new SimpleDateFormat("HH:mm", locale).format(new Date(ms));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String relative(Context context, long deltaMs) {
        String string;
        if (deltaMs <= 0) {
            String string2 = context.getString(R.string.scheduled_detail_now);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        Iterable $this$map$iv = ScheduledTaskDetailModel.INSTANCE.durationParts(deltaMs / ((long) 1000));
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Pair pair = (Pair) item$iv$iv;
            ScheduledTaskDetailModel.DurationUnit unit = (ScheduledTaskDetailModel.DurationUnit) pair.component1();
            int n = ((Number) pair.component2()).intValue();
            switch (WhenMappings.$EnumSwitchMapping$1[unit.ordinal()]) {
                case 1:
                    string = context.getString(R.string.scheduled_unit_day, Integer.valueOf(n));
                    break;
                case 2:
                    string = context.getString(R.string.scheduled_unit_hour, Integer.valueOf(n));
                    break;
                case 3:
                    string = context.getString(R.string.scheduled_unit_min, Integer.valueOf(n));
                    break;
                case 4:
                    string = context.getString(R.string.scheduled_unit_sec, Integer.valueOf(n));
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            destination$iv$iv.add(string);
        }
        List parts = (List) destination$iv$iv;
        String string3 = context.getString(R.string.scheduled_detail_in, CollectionsKt.joinToString$default(parts, StringUtils.SPACE, null, null, 0, null, null, 62, null));
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void copy(Context context, String text) {
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipboardManager cm = (ClipboardManager) systemService;
        cm.setPrimaryClip(ClipData.newPlainText("scheduled task", text));
        Toast.makeText(context, R.string.scheduled_detail_copied, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openSession(Context context, String sessionId) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("minis://session/" + sessionId));
        intent.setPackage(context.getPackageName());
        intent.addFlags(268435456);
        try {
            Result.Companion companion = Result.INSTANCE;
            context.startActivity(intent);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
    }
}
