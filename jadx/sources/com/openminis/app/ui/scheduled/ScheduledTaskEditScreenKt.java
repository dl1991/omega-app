package com.openminis.app.ui.scheduled;

import android.content.Context;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DatePickerColors;
import androidx.compose.material3.DatePickerDialog_androidKt;
import androidx.compose.material3.DatePickerFormatter;
import androidx.compose.material3.DatePickerKt;
import androidx.compose.material3.DatePickerState;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SegmentedButtonKt;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.SelectableChipElevation;
import androidx.compose.material3.SelectableDates;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TimePickerColors;
import androidx.compose.material3.TimePickerKt;
import androidx.compose.material3.TimePickerState;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarScrollBehavior;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.provider.ResponseIdleTimeoutSetting;
import com.openminis.app.scheduled.PrefilledToolCall;
import com.openminis.app.scheduled.ScheduledRepeatMode;
import com.openminis.app.scheduled.ScheduledTargetMode;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.scheduled.ScheduledTriggerKind;
import com.openminis.app.ui.chat.ChatModelPickerSheetKt;
import com.openminis.app.ui.chat.ScheduledTaskDetailSheetKt;
import com.openminis.app.ui.chat.ThinkingLevelLocalizedKt;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import com.openminis.app.usage.UsageReportBuilder;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.json.JSONObject;

/* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001aH\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u000b\u001aµ\u0004\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u0011\u001a\u00020\u00032\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001e2\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u001e\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010 \u001a\u00020!2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00010\u00072\b\u0010#\u001a\u0004\u0018\u00010\u00032\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00192\b\u0010%\u001a\u0004\u0018\u00010\u00032\u0018\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00192\b\u0010'\u001a\u0004\u0018\u00010\u00032\b\u0010(\u001a\u0004\u0018\u00010\u00032\b\u0010)\u001a\u0004\u0018\u00010\u00032:\u0010*\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u00010\u00192\b\u0010-\u001a\u0004\u0018\u00010.2\u0014\u0010/\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010.\u0012\u0004\u0012\u00020\u00010\u00072\b\u00100\u001a\u0004\u0018\u0001012\u0014\u00102\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u00010\u00072\b\u00103\u001a\u0004\u0018\u0001012\u0014\u00104\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u000101\u0012\u0004\u0012\u00020\u00010\u00072\b\u00105\u001a\u0004\u0018\u00010\u00032\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u00142\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010>\u001a\u0015\u0010?\u001a\u00020\u00012\u0006\u0010@\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010A\u001aG\u0010B\u001a\u00020\u00012\u0006\u0010C\u001a\u00020\u00032\u0006\u0010D\u001a\u00020\u00032\b\b\u0002\u0010E\u001a\u00020\u00142\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u0003¢\u0006\u0002\u0010H\u001a[\u0010I\u001a\u00020\u00012\u0006\u00106\u001a\u0002072\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00010\u000526\u0010K\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(L\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(C\u0012\u0004\u0012\u00020\u00010\u0019H\u0003¢\u0006\u0002\u0010M\u001ac\u0010N\u001a\u00020\u00012\u0006\u00106\u001a\u0002072\u0006\u0010\n\u001a\u00020\u00032\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00010\u000526\u0010K\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(L\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(O\u0012\u0004\u0012\u00020\u00010\u0019H\u0003¢\u0006\u0002\u0010P\u001a9\u0010Q\u001a\u00020\u00012\b\u0010R\u001a\u0004\u0018\u0001012\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010S\u001a\u0010\u0010T\u001a\u0002012\u0006\u0010U\u001a\u000201H\u0002\u001a\u0010\u0010V\u001a\u00020\u00032\u0006\u0010W\u001a\u000201H\u0002\u001aë\u0001\u0010X\u001a\u00020Y2\b\u0010L\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001e2\u0006\u0010E\u001a\u00020\u00142\u0006\u0010Z\u001a\u0002012\b\u0010[\u001a\u0004\u0018\u0001012\b\u0010\\\u001a\u0004\u0018\u00010\u00032\b\u0010]\u001a\u0004\u0018\u00010\u00032\u0006\u0010 \u001a\u00020!2\b\u0010'\u001a\u0004\u0018\u00010\u00032\b\u0010^\u001a\u0004\u0018\u00010\u00032\b\u0010_\u001a\u0004\u0018\u00010\u00032\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010`\u001a\u0004\u0018\u00010a2\u0014\u0010b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\b\u00100\u001a\u0004\u0018\u0001012\b\u00103\u001a\u0004\u0018\u0001012\n\b\u0002\u0010c\u001a\u0004\u0018\u00010YH\u0002¢\u0006\u0002\u0010d\u001a+\u0010e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010f\u001a\u00020\u00142\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010g¨\u0006h²\u0006\n\u0010\u000f\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\u0010\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010E\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010i\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010Z\u001a\u000201X\u008a\u008e\u0002²\u0006\f\u0010[\u001a\u0004\u0018\u000101X\u008a\u008e\u0002²\u0006\f\u0010\\\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010]\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010^\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010%\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010_\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010.X\u008a\u008e\u0002²\u0006\f\u0010`\u001a\u0004\u0018\u00010aX\u008a\u008e\u0002²\u0006\f\u00100\u001a\u0004\u0018\u000101X\u008a\u008e\u0002²\u0006\f\u00103\u001a\u0004\u0018\u000101X\u008a\u008e\u0002²\u0006\f\u0010j\u001a\u0004\u0018\u00010YX\u008a\u008e\u0002²\u0006\f\u0010k\u001a\u0004\u0018\u00010lX\u008a\u0084\u0002²\u0006\n\u0010m\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010n\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010o\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010p\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010q\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010r\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010s\u001a\u00020tX\u008a\u0084\u0002²\u0006\u0012\u0010u\u001a\n\u0012\u0004\u0012\u00020w\u0018\u00010vX\u008a\u008e\u0002²\u0006\u0012\u0010x\u001a\n\u0012\u0004\u0012\u00020y\u0018\u00010vX\u008a\u008e\u0002"}, d2 = {"ScheduledTaskEditScreen", UsageReportBuilder.UNKNOWN_MODEL, "taskId", UsageReportBuilder.UNKNOWN_MODEL, "onBack", "Lkotlin/Function0;", "onOpenSession", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "sessionId", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "EditFormBody", "padding", "Landroidx/compose/foundation/layout/PaddingValues;", "label", "onLabelChange", "prompt", "onPromptChange", "needsPrompt", UsageReportBuilder.UNKNOWN_MODEL, "hour", UsageReportBuilder.UNKNOWN_MODEL, "minute", "onTimeChange", "Lkotlin/Function2;", "repeatMode", "Lcom/openminis/app/scheduled/ScheduledRepeatMode;", "onRepeatModeChange", "customDays", UsageReportBuilder.UNKNOWN_MODEL, "onCustomDaysChange", "targetKind", "Lcom/openminis/app/ui/scheduled/TargetKind;", "onTargetKindChange", "targetSessionTitle", "onPickSession", "targetMessagePreview", "onPickMessage", "targetSessionId", "modelBindingForPreselect", "modelDisplay", "onPickModel", "binding", "display", "thinkingLevel", "Lcom/openminis/app/data/model/ThinkingLevel;", "onPickThinking", "startDateMs", UsageReportBuilder.UNKNOWN_MODEL, "onStartDateChange", "endDateMs", "onEndDateChange", "fixedTriggerText", "vm", "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel;", "isNew", "canRunNow", "canSave", "onRunNow", "onSave", "onDelete", "(Landroidx/compose/foundation/layout/PaddingValues;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZIILkotlin/jvm/functions/Function2;Lcom/openminis/app/scheduled/ScheduledRepeatMode;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lcom/openminis/app/ui/scheduled/TargetKind;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lcom/openminis/app/data/model/ThinkingLevel;Lkotlin/jvm/functions/Function1;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel;ZZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;IIII)V", "SectionLabel", "text", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "PickerRow", "title", "value", "enabled", "onClick", "onClear", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SessionPickerDialog", "onDismiss", "onPick", "id", "(Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "MessagePickerDialog", "preview", "(Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DateDialog", "initialMs", "(Ljava/lang/Long;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "startOfLocalDay", "utcMidnightMs", "dateLabel", "ms", "buildTask", "Lcom/openminis/app/scheduled/ScheduledTask;", "createdAt", "lastFiredAt", "lastResultPreview", "lastResultSessionId", "targetMessageId", "modelBinding", "prefillToolCall", "Lcom/openminis/app/scheduled/PrefilledToolCall;", "modelEntryIdLookup", "fixedTrigger", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/openminis/app/scheduled/ScheduledRepeatMode;Ljava/util/Set;ZJLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/ui/scheduled/TargetKind;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/model/ThinkingLevel;Lcom/openminis/app/scheduled/PrefilledToolCall;Lkotlin/jvm/functions/Function1;Ljava/lang/Long;Ljava/lang/Long;Lcom/openminis/app/scheduled/ScheduledTask;)Lcom/openminis/app/scheduled/ScheduledTask;", "ThinkingChoiceRow", "selected", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "loaded", "fixedTriggerTask", "runNowState", "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$RunNowState;", "showSessionPicker", "showMessagePicker", "showModelPicker", "showThinkingPicker", "showStartPicker", "showEndPicker", "cfg", "Lcom/openminis/app/data/model/ProviderConfig;", "sessions", UsageReportBuilder.UNKNOWN_MODEL, "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$SessionOption;", "messages", "Lcom/openminis/app/ui/scheduled/ScheduledTasksViewModel$MessageOption;"}, k = 2, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
public final class ScheduledTaskEditScreenKt {

    /* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TargetKind.values().length];
            try {
                iArr[TargetKind.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TargetKind.FOLLOW_UP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TargetKind.AGENT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[TargetKind.RERUN.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ScheduledTasksViewModel.RunStatus.values().length];
            try {
                iArr2[ScheduledTasksViewModel.RunStatus.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr2[ScheduledTasksViewModel.RunStatus.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[ScheduledTasksViewModel.RunStatus.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DateDialog$lambda$198(Long l, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        DateDialog(l, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$183(PaddingValues paddingValues, String str, Function1 function1, String str2, Function1 function2, boolean z, int i, int i2, Function2 function3, ScheduledRepeatMode scheduledRepeatMode, Function1 function4, Set set, Function1 function5, TargetKind targetKind, Function1 function6, String str3, Function2 function7, String str4, Function2 function8, String str5, String str6, String str7, Function2 function9, ThinkingLevel thinkingLevel, Function1 function10, Long l, Function1 function11, Long l2, Function1 function12, String str8, ScheduledTasksViewModel scheduledTasksViewModel, boolean z2, boolean z3, boolean z4, Function0 function0, Function0 function13, Function0 function14, int i3, int i4, int i5, int i6, Composer composer, int i7) {
        EditFormBody(paddingValues, str, function1, str2, function2, z, i, i2, function3, scheduledRepeatMode, function4, set, function5, targetKind, function6, str3, function7, str4, function8, str5, str6, str7, function9, thinkingLevel, function10, l, function11, l2, function12, str8, scheduledTasksViewModel, z2, z3, z4, function0, function13, function14, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), RecomposeScopeImplKt.updateChangedFlags(i5), RecomposeScopeImplKt.updateChangedFlags(i6));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessagePickerDialog$lambda$197(ScheduledTasksViewModel scheduledTasksViewModel, String str, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        MessagePickerDialog(scheduledTasksViewModel, str, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickerRow$lambda$187(String str, String str2, boolean z, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        PickerRow(str, str2, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit ScheduledTaskEditScreen$lambda$89(String str, Function0 function0, Function1 function1, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        ScheduledTaskEditScreen(str, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionLabel$lambda$184(String str, int i, Composer composer, int i2) {
        SectionLabel(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SessionPickerDialog$lambda$192(ScheduledTasksViewModel scheduledTasksViewModel, Function0 function0, Function2 function2, int i, Composer composer, int i2) {
        SessionPickerDialog(scheduledTasksViewModel, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingChoiceRow$lambda$208(String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        ThinkingChoiceRow(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:218:0x07cb  */
    public static final void ScheduledTaskEditScreen(final String taskId, final Function0<Unit> function0, final Function1<? super String, Unit> function1, Composer $composer, final int $changed) throws NoWhenBranchMatchedException {
        Context context;
        String str;
        final Context context2;
        String fixedTriggerText;
        boolean z;
        boolean canRunNow;
        Composer $composer2;
        Composer $composer3;
        final ScheduledTasksViewModel vm;
        Function2 function2;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Intrinsics.checkNotNullParameter(function1, "onOpenSession");
        Composer $composer4 = $composer.startRestartGroup(-2038690347);
        ComposerKt.sourceInformation($composer4, "C(ScheduledTaskEditScreen)P(2)95@4217L7,96@4300L76,99@4393L24,102@4467L31,103@4517L31,104@4571L54,105@4648L49,106@4714L30,107@4763L30,108@4813L33,109@4865L34,110@4921L55,111@5000L40,112@5070L42,113@5144L42,116@5284L43,117@5355L42,118@5428L42,119@5498L42,120@5573L42,125@5946L42,126@6013L42,129@6235L49,134@6581L81,135@6686L40,136@6748L40,141@7127L49,143@7205L2564,143@7182L2587,202@9809L16,222@10776L16,243@11808L738,264@12554L2358,242@11781L3131:ScheduledTaskEditScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changed(taskId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer4.changedInstance(function1) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            $composer2 = $composer4;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2038690347, $dirty2, -1, "com.openminis.app.ui.scheduled.ScheduledTaskEditScreen (ScheduledTaskEditScreen.kt:94)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Context context3 = (Context) objConsume;
            ViewModelProvider.Factory factory$iv = ScheduledTasksViewModel.INSTANCE.factory(context3);
            ComposerKt.sourceInformationMarkerStart($composer4, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
            HasDefaultViewModelProviderFactory current = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer4, 6);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras extras$iv = current instanceof HasDefaultViewModelProviderFactory ? current.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
            ViewModel viewModel = ViewModelKt.viewModel(Reflection.getOrCreateKotlinClass(ScheduledTasksViewModel.class), current, (String) null, factory$iv, extras$iv, $composer4, ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 7168) | ((0 << 3) & 57344), 0);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final ScheduledTasksViewModel vm2 = (ScheduledTasksViewModel) viewModel;
            ComposerKt.sourceInformationMarkerStart($composer4, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer4, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer4.rememberedValue();
            if (it$iv$iv == Composer.Companion.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer4);
                $composer4.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            final boolean isNew = taskId == null;
            $composer4.startReplaceGroup(1388621762);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv = $composer4.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(UsageReportBuilder.UNKNOWN_MODEL, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv = mutableStateMutableStateOf$default;
            }
            MutableState label$delegate = (MutableState) it$iv;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388623362);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv2 = $composer4.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(UsageReportBuilder.UNKNOWN_MODEL, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            MutableState prompt$delegate = (MutableState) it$iv2;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388625113);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv3 = $composer4.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default(ScheduledRepeatMode.DAILY, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            MutableState repeatMode$delegate = (MutableState) it$iv3;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388627572);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv4 = $composer4.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv3 = SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            MutableState customDays$delegate = (MutableState) it$iv4;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388629665);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv5 = $composer4.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default(9, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            MutableState hour$delegate = (MutableState) it$iv5;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388631233);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv6 = $composer4.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(0, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            MutableState minute$delegate = (MutableState) it$iv6;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388632836);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv7 = $composer4.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            MutableState enabled$delegate = (MutableState) it$iv7;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388634501);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv8 = $composer4.rememberedValue();
            if (it$iv8 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(isNew), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv7);
                it$iv8 = value$iv7;
            }
            MutableState loaded$delegate = (MutableState) it$iv8;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388636314);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv9 = $composer4.rememberedValue();
            if (it$iv9 == Composer.Companion.getEmpty()) {
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default(Long.valueOf(System.currentTimeMillis()), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv8);
                it$iv9 = value$iv8;
            }
            MutableState createdAt$delegate = (MutableState) it$iv9;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388638827);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv10 = $composer4.rememberedValue();
            if (it$iv10 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv9);
                it$iv10 = value$iv9;
            }
            MutableState lastFiredAt$delegate = (MutableState) it$iv10;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388641069);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv11 = $composer4.rememberedValue();
            if (it$iv11 == Composer.Companion.getEmpty()) {
                Object value$iv10 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv10);
                it$iv11 = value$iv10;
            }
            MutableState lastResultPreview$delegate = (MutableState) it$iv11;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388643437);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv12 = $composer4.rememberedValue();
            if (it$iv12 == Composer.Companion.getEmpty()) {
                Object value$iv11 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv11);
                it$iv12 = value$iv11;
            }
            MutableState lastResultSessionId$delegate = (MutableState) it$iv12;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388647918);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv13 = $composer4.rememberedValue();
            if (it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv12 = SnapshotStateKt.mutableStateOf$default(TargetKind.NEW, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv12);
                it$iv13 = value$iv12;
            }
            MutableState targetKind$delegate = (MutableState) it$iv13;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388650189);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv14 = $composer4.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv13 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv13);
                it$iv14 = value$iv13;
            }
            MutableState targetSessionId$delegate = (MutableState) it$iv14;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388652525);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv15 = $composer4.rememberedValue();
            if (it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv14 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv14);
                it$iv15 = value$iv14;
            }
            MutableState targetSessionTitle$delegate = (MutableState) it$iv15;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388654765);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv16 = $composer4.rememberedValue();
            if (it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv15 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv15);
                it$iv16 = value$iv15;
            }
            MutableState targetMessageId$delegate = (MutableState) it$iv16;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388657165);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv17 = $composer4.rememberedValue();
            if (it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv16 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv16);
                it$iv17 = value$iv16;
            }
            MutableState targetMessagePreview$delegate = (MutableState) it$iv17;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388669101);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv18 = $composer4.rememberedValue();
            if (it$iv18 == Composer.Companion.getEmpty()) {
                Object value$iv17 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv17);
                it$iv18 = value$iv17;
            }
            MutableState modelBinding$delegate = (MutableState) it$iv18;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388671245);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv19 = $composer4.rememberedValue();
            if (it$iv19 == Composer.Companion.getEmpty()) {
                Object value$iv18 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv18);
                it$iv19 = value$iv18;
            }
            MutableState modelDisplay$delegate = (MutableState) it$iv19;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388678356);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv20 = $composer4.rememberedValue();
            if (it$iv20 == Composer.Companion.getEmpty()) {
                Object value$iv19 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv19);
                it$iv20 = value$iv19;
            }
            MutableState thinkingLevel$delegate = (MutableState) it$iv20;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388689460);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv21 = $composer4.rememberedValue();
            if (it$iv21 == Composer.Companion.getEmpty()) {
                Object value$iv20 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv20);
                it$iv21 = value$iv20;
            }
            MutableState prefillToolCall$delegate = (MutableState) it$iv21;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388692779);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv22 = $composer4.rememberedValue();
            if (it$iv22 == Composer.Companion.getEmpty()) {
                Object value$iv21 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv21);
                it$iv22 = value$iv21;
            }
            MutableState startDateMs$delegate = (MutableState) it$iv22;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388694763);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv23 = $composer4.rememberedValue();
            if (it$iv23 == Composer.Companion.getEmpty()) {
                Object value$iv22 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv22);
                it$iv23 = value$iv22;
            }
            MutableState endDateMs$delegate = (MutableState) it$iv23;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388706900);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv24 = $composer4.rememberedValue();
            if (it$iv24 == Composer.Companion.getEmpty()) {
                Object value$iv23 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv23);
                it$iv24 = value$iv23;
            }
            MutableState fixedTriggerTask$delegate = (MutableState) it$iv24;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(1388711911);
            ComposerKt.sourceInformation($composer4, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            boolean invalid$iv = $composer4.changedInstance(vm2) | (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
            Object value$iv24 = $composer4.rememberedValue();
            if (invalid$iv || value$iv24 == Composer.Companion.getEmpty()) {
                context = context3;
                value$iv24 = new ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$1$1(taskId, vm2, loaded$delegate, function0, label$delegate, prompt$delegate, repeatMode$delegate, customDays$delegate, hour$delegate, minute$delegate, enabled$delegate, createdAt$delegate, lastFiredAt$delegate, lastResultPreview$delegate, lastResultSessionId$delegate, startDateMs$delegate, endDateMs$delegate, targetKind$delegate, targetSessionId$delegate, targetMessageId$delegate, modelBinding$delegate, modelDisplay$delegate, thinkingLevel$delegate, prefillToolCall$delegate, fixedTriggerTask$delegate, targetSessionTitle$delegate, null);
                $composer4.updateRememberedValue(value$iv24);
            } else {
                context = context3;
            }
            $composer4.endReplaceGroup();
            EffectsKt.LaunchedEffect(taskId, (Function2) value$iv24, $composer4, $dirty2 & 14);
            State runNowState$delegate = SnapshotStateKt.collectAsState(vm2.getRunNowState(), (CoroutineContext) null, $composer4, 0, 1);
            ScheduledTaskDetailModel.TriggerPhrases triggerPhrases = ScheduledTaskDetailSheetKt.triggerPhrases($composer4, 0);
            ScheduledTask t = ScheduledTaskEditScreen$lambda$70(fixedTriggerTask$delegate);
            $composer4.startReplaceGroup(1388825985);
            ComposerKt.sourceInformation($composer4, "*225@10954L61,227@11136L67,226@11042L65");
            if (t == null) {
                fixedTriggerText = null;
                context2 = context;
                str = "CC(remember):ScheduledTaskEditScreen.kt#9igjgp";
            } else {
                ScheduledTaskDetailModel scheduledTaskDetailModel = ScheduledTaskDetailModel.INSTANCE;
                $composer4.startReplaceGroup(406999103);
                str = r7;
                ComposerKt.sourceInformation($composer4, str);
                Object it$iv25 = $composer4.rememberedValue();
                if (it$iv25 == Composer.Companion.getEmpty()) {
                    Object value$iv25 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda28
                        public final Object invoke(Object obj, Object obj2) {
                            return ScheduledTaskDetailSheetKt.formatTriggerTime(((Integer) obj).intValue(), ((Integer) obj2).intValue());
                        }
                    };
                    $composer4.updateRememberedValue(value$iv25);
                    it$iv25 = value$iv25;
                }
                Function2 function3 = (Function2) it$iv25;
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(407004933);
                ComposerKt.sourceInformation($composer4, str);
                context2 = context;
                boolean invalid$iv2 = $composer4.changedInstance(context2);
                Object it$iv26 = $composer4.rememberedValue();
                if (invalid$iv2 || it$iv26 == Composer.Companion.getEmpty()) {
                    Object value$iv26 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda29
                        public final Object invoke(Object obj) {
                            return ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$82$lambda$79$lambda$78(context2, (String) obj);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv26);
                    it$iv26 = value$iv26;
                }
                Function1 function4 = (Function1) it$iv26;
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(407001923);
                ComposerKt.sourceInformation($composer4, str);
                boolean invalid$iv3 = $composer4.changedInstance(context2);
                Object it$iv27 = $composer4.rememberedValue();
                if (invalid$iv3 || it$iv27 == Composer.Companion.getEmpty()) {
                    Object value$iv27 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda30
                        public final Object invoke(Object obj) {
                            return ScheduledTaskDetailSheetKt.formatTriggerDay(context2, ((Long) obj).longValue());
                        }
                    };
                    $composer4.updateRememberedValue(value$iv27);
                    it$iv27 = value$iv27;
                }
                $composer4.endReplaceGroup();
                fixedTriggerText = scheduledTaskDetailModel.triggerText(t, triggerPhrases, function3, function4, (Function1) it$iv27);
            }
            $composer4.endReplaceGroup();
            boolean needsPrompt = ScheduledTaskEditScreen$lambda$37(targetKind$delegate) != TargetKind.RERUN;
            switch (WhenMappings.$EnumSwitchMapping$0[ScheduledTaskEditScreen$lambda$37(targetKind$delegate).ordinal()]) {
                case TextAttributes.BOLD /* 1 */:
                    z = true;
                    break;
                case 2:
                    z = ScheduledTaskEditScreen$lambda$40(targetSessionId$delegate) != null;
                    break;
                case 3:
                    z = ScheduledTaskEditScreen$lambda$40(targetSessionId$delegate) != null;
                    break;
                case TextAttributes.ITALIC /* 4 */:
                    z = ScheduledTaskEditScreen$lambda$40(targetSessionId$delegate) != null && ScheduledTaskEditScreen$lambda$46(targetMessageId$delegate) != null;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            boolean targetOk = z;
            boolean canSave = targetOk && !(needsPrompt && StringsKt.isBlank(ScheduledTaskEditScreen$lambda$4(prompt$delegate)));
            if (canSave) {
                ScheduledTasksViewModel.RunNowState runNowStateScheduledTaskEditScreen$lambda$73 = ScheduledTaskEditScreen$lambda$73(runNowState$delegate);
                if ((runNowStateScheduledTaskEditScreen$lambda$73 != null ? runNowStateScheduledTaskEditScreen$lambda$73.getStatus() : null) != ScheduledTasksViewModel.RunStatus.RUNNING) {
                    canRunNow = true;
                } else {
                    canRunNow = false;
                }
            } else {
                canRunNow = false;
            }
            String str2 = str;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1746169967, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt.ScheduledTaskEditScreen.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer5, int $changed2) {
                    ComposerKt.sourceInformation($composer5, "C245@11875L318,254@12228L293,244@11838L698:ScheduledTaskEditScreen.kt#1z5piv");
                    if (($changed2 & 3) != 2 || !$composer5.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1746169967, $changed2, -1, "com.openminis.app.ui.scheduled.ScheduledTaskEditScreen.<anonymous> (ScheduledTaskEditScreen.kt:244)");
                        }
                        final boolean z2 = isNew;
                        Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1005663945, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt.ScheduledTaskEditScreen.2.1
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer6, int $changed3) {
                                ComposerKt.sourceInformation($composer6, "C247@11927L171,246@11897L278:ScheduledTaskEditScreen.kt#1z5piv");
                                if (($changed3 & 3) != 2 || !$composer6.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1005663945, $changed3, -1, "com.openminis.app.ui.scheduled.ScheduledTaskEditScreen.<anonymous>.<anonymous> (ScheduledTaskEditScreen.kt:246)");
                                    }
                                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(z2 ? R.string.scheduled_task_new : R.string.scheduled_task_edit, $composer6, 0), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer6, 196608, 0, 131038);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer6.skipToGroupEnd();
                            }
                        }, $composer5, 54);
                        final Function0<Unit> function5 = function0;
                        OmegaTokensKt.OmegaAppBar-GHTll3U(function2RememberComposableLambda, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1908584523, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt.ScheduledTaskEditScreen.2.2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer6, int $changed3) {
                                ComposerKt.sourceInformation($composer6, "C255@12250L253:ScheduledTaskEditScreen.kt#1z5piv");
                                if (($changed3 & 3) != 2 || !$composer6.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1908584523, $changed3, -1, "com.openminis.app.ui.scheduled.ScheduledTaskEditScreen.<anonymous>.<anonymous> (ScheduledTaskEditScreen.kt:255)");
                                    }
                                    IconButtonKt.IconButton(function5, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m47getLambda1$app_githubDebug(), $composer6, 196608, 30);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer6.skipToGroupEnd();
                            }
                        }, $composer5, 54), (Function3) null, 0.0f, (WindowInsets) null, (TopAppBarColors) null, (TopAppBarScrollBehavior) null, $composer5, 390, 250);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer5.skipToGroupEnd();
                }
            }, $composer4, 54), (Function2) null, (Function2) null, (Function2) null, 0, 0L, 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(1411587238, true, new C00173(needsPrompt, fixedTriggerText, vm2, isNew, canRunNow, canSave, taskId, scope, function0, loaded$delegate, label$delegate, prompt$delegate, hour$delegate, minute$delegate, repeatMode$delegate, customDays$delegate, targetKind$delegate, targetSessionId$delegate, targetSessionTitle$delegate, targetMessageId$delegate, targetMessagePreview$delegate, modelBinding$delegate, modelDisplay$delegate, thinkingLevel$delegate, startDateMs$delegate, endDateMs$delegate, enabled$delegate, createdAt$delegate, lastFiredAt$delegate, lastResultPreview$delegate, lastResultSessionId$delegate, prefillToolCall$delegate, fixedTriggerTask$delegate), $composer4, 54), $composer4, 805306416, 509);
            ScheduledTasksViewModel.RunNowState state = ScheduledTaskEditScreen$lambda$73(runNowState$delegate);
            if (state != null) {
                switch (WhenMappings.$EnumSwitchMapping$1[state.getStatus().ordinal()]) {
                    case TextAttributes.BOLD /* 1 */:
                        $composer4.startReplaceGroup(108511122);
                        ComposerKt.sourceInformation($composer4, "324@15508L25,333@16064L218,323@15456L845");
                        $composer4.startReplaceGroup(1388975068);
                        ComposerKt.sourceInformation($composer4, str2);
                        boolean invalid$iv4 = $composer4.changedInstance(vm2);
                        Object it$iv28 = $composer4.rememberedValue();
                        if (invalid$iv4 || it$iv28 == Composer.Companion.getEmpty()) {
                            Object value$iv28 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda31
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$84$lambda$83(vm2);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv28);
                            it$iv28 = value$iv28;
                        }
                        $composer4.endReplaceGroup();
                        $composer3 = $composer4;
                        AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv28, ComposableLambdaKt.rememberComposableLambda(-982894166, true, new AnonymousClass5(vm2), $composer4, 54), (Modifier) null, (Function2) null, (Function2) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m67getLambda3$app_githubDebug(), ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m68getLambda4$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, 1769520, 0, 16284);
                        $composer3.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer4.startReplaceGroup(109450050);
                        ComposerKt.sourceInformation($composer4, "342@16443L25,345@16700L586,341@16391L1213");
                        $composer4.startReplaceGroup(1389033416);
                        ComposerKt.sourceInformation($composer4, "358@17379L174");
                        if (state.getSessionId() != null) {
                            vm = vm2;
                            function2 = (Function2) ComposableLambdaKt.rememberComposableLambda(-502927328, true, new AnonymousClass6(vm), $composer4, 54);
                        } else {
                            vm = vm2;
                            function2 = null;
                        }
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(1389004988);
                        ComposerKt.sourceInformation($composer4, str2);
                        boolean invalid$iv5 = $composer4.changedInstance(vm);
                        Object it$iv29 = $composer4.rememberedValue();
                        if (invalid$iv5 || it$iv29 == Composer.Companion.getEmpty()) {
                            Object value$iv29 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda32
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$86$lambda$85(vm);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv29);
                            it$iv29 = value$iv29;
                        }
                        $composer4.endReplaceGroup();
                        $composer3 = $composer4;
                        AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv29, ComposableLambdaKt.rememberComposableLambda(86667809, true, new C00188(state, vm, function1), $composer4, 54), (Modifier) null, function2, (Function2) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m72getLambda8$app_githubDebug(), ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m73getLambda9$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, 1769520, 0, 16276);
                        $composer3.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    case 3:
                        $composer4.startReplaceGroup(110720027);
                        ComposerKt.sourceInformation($composer4, "366@17745L25,369@18000L190,365@17693L516");
                        $composer4.startReplaceGroup(1389046652);
                        ComposerKt.sourceInformation($composer4, str2);
                        boolean invalid$iv6 = $composer4.changedInstance(vm2);
                        Object it$iv30 = $composer4.rememberedValue();
                        if (invalid$iv6 || it$iv30 == Composer.Companion.getEmpty()) {
                            Object value$iv30 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda34
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$88$lambda$87(vm2);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv30);
                            it$iv30 = value$iv30;
                        }
                        $composer4.endReplaceGroup();
                        $composer3 = $composer4;
                        AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv30, ComposableLambdaKt.rememberComposableLambda(-1847538590, true, new AnonymousClass10(vm2), $composer4, 54), (Modifier) null, (Function2) null, (Function2) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m49getLambda11$app_githubDebug(), ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m50getLambda12$app_githubDebug(), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, 1769520, 0, 16284);
                        $composer3.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        break;
                    default:
                        $composer4.startReplaceGroup(1388973149);
                        $composer4.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                $composer2 = $composer3;
            } else {
                $composer2 = $composer4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda35
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$89(taskId, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskEditScreen$lambda$1(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$2(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskEditScreen$lambda$4(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$5(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledRepeatMode ScheduledTaskEditScreen$lambda$7(MutableState<ScheduledRepeatMode> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ScheduledRepeatMode) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$8(MutableState<ScheduledRepeatMode> mutableState, ScheduledRepeatMode scheduledRepeatMode) {
        mutableState.setValue(scheduledRepeatMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<Integer> ScheduledTaskEditScreen$lambda$10(MutableState<Set<Integer>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Set) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$11(MutableState<Set<Integer>> mutableState, Set<Integer> set) {
        mutableState.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ScheduledTaskEditScreen$lambda$13(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$14(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ScheduledTaskEditScreen$lambda$16(MutableState<Integer> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$17(MutableState<Integer> mutableState, int i) {
        Object value$iv = Integer.valueOf(i);
        mutableState.setValue(value$iv);
    }

    private static final boolean ScheduledTaskEditScreen$lambda$19(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ScheduledTaskEditScreen$lambda$22(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final long ScheduledTaskEditScreen$lambda$25(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Number) $this$getValue$iv.getValue()).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$26(MutableState<Long> mutableState, long j) {
        Object value$iv = Long.valueOf(j);
        mutableState.setValue(value$iv);
    }

    private static final Long ScheduledTaskEditScreen$lambda$28(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Long) $this$getValue$iv.getValue();
    }

    private static final String ScheduledTaskEditScreen$lambda$31(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final String ScheduledTaskEditScreen$lambda$34(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TargetKind ScheduledTaskEditScreen$lambda$37(MutableState<TargetKind> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (TargetKind) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$38(MutableState<TargetKind> mutableState, TargetKind targetKind) {
        mutableState.setValue(targetKind);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskEditScreen$lambda$40(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$41(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskEditScreen$lambda$43(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$44(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    private static final String ScheduledTaskEditScreen$lambda$46(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$47(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskEditScreen$lambda$49(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$50(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskEditScreen$lambda$52(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$53(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskEditScreen$lambda$55(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$56(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ThinkingLevel ScheduledTaskEditScreen$lambda$58(MutableState<ThinkingLevel> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ThinkingLevel) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$59(MutableState<ThinkingLevel> mutableState, ThinkingLevel thinkingLevel) {
        mutableState.setValue(thinkingLevel);
    }

    private static final PrefilledToolCall ScheduledTaskEditScreen$lambda$61(MutableState<PrefilledToolCall> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (PrefilledToolCall) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long ScheduledTaskEditScreen$lambda$64(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Long) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$65(MutableState<Long> mutableState, Long l) {
        mutableState.setValue(l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long ScheduledTaskEditScreen$lambda$67(MutableState<Long> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Long) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ScheduledTaskEditScreen$lambda$68(MutableState<Long> mutableState, Long l) {
        mutableState.setValue(l);
    }

    private static final ScheduledTask ScheduledTaskEditScreen$lambda$70(MutableState<ScheduledTask> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (ScheduledTask) $this$getValue$iv.getValue();
    }

    private static final ScheduledTasksViewModel.RunNowState ScheduledTaskEditScreen$lambda$73(State<ScheduledTasksViewModel.RunNowState> state) {
        Object thisObj$iv = state.getValue();
        return (ScheduledTasksViewModel.RunNowState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledTask ScheduledTaskEditScreen$currentTask(String $taskId, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Integer> mutableState3, MutableState<Integer> mutableState4, MutableState<ScheduledRepeatMode> mutableState5, MutableState<Set<Integer>> mutableState6, MutableState<Boolean> mutableState7, MutableState<Long> mutableState8, MutableState<Long> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, MutableState<TargetKind> mutableState12, MutableState<String> mutableState13, MutableState<String> mutableState14, MutableState<String> mutableState15, MutableState<ThinkingLevel> mutableState16, MutableState<PrefilledToolCall> mutableState17, final ScheduledTasksViewModel vm, MutableState<Long> mutableState18, MutableState<Long> mutableState19, MutableState<ScheduledTask> mutableState20) {
        return buildTask($taskId, ScheduledTaskEditScreen$lambda$1(mutableState), ScheduledTaskEditScreen$lambda$4(mutableState2), ScheduledTaskEditScreen$lambda$13(mutableState3), ScheduledTaskEditScreen$lambda$16(mutableState4), ScheduledTaskEditScreen$lambda$7(mutableState5), ScheduledTaskEditScreen$lambda$10(mutableState6), ScheduledTaskEditScreen$lambda$19(mutableState7), ScheduledTaskEditScreen$lambda$25(mutableState8), ScheduledTaskEditScreen$lambda$28(mutableState9), ScheduledTaskEditScreen$lambda$31(mutableState10), ScheduledTaskEditScreen$lambda$34(mutableState11), ScheduledTaskEditScreen$lambda$37(mutableState12), ScheduledTaskEditScreen$lambda$40(mutableState13), ScheduledTaskEditScreen$lambda$46(mutableState14), ScheduledTaskEditScreen$lambda$52(mutableState15), ScheduledTaskEditScreen$lambda$58(mutableState16), ScheduledTaskEditScreen$lambda$61(mutableState17), new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda24
            public final Object invoke(Object obj) {
                return ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$currentTask$lambda$75(vm, (String) obj);
            }
        }, ScheduledTaskEditScreen$lambda$64(mutableState18), ScheduledTaskEditScreen$lambda$67(mutableState19), ScheduledTaskEditScreen$lambda$70(mutableState20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskEditScreen$currentTask$lambda$75(ScheduledTasksViewModel $vm, String eid) {
        Object element$iv;
        ScheduledTasksViewModel.ModelOption it;
        Intrinsics.checkNotNullParameter(eid, "eid");
        Iterable $this$firstOrNull$iv = $vm.listModels();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it2.next();
            it = (ScheduledTasksViewModel.ModelOption) element$iv;
        } while (!Intrinsics.areEqual(it.getEntryId(), eid));
        ScheduledTasksViewModel.ModelOption modelOption = (ScheduledTasksViewModel.ModelOption) element$iv;
        if (modelOption != null) {
            return modelOption.getModelId();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ScheduledTaskEditScreen$lambda$82$lambda$79$lambda$78(Context $context, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return ScheduledTaskDetailSheetKt.scheduledTaskLabel($context, id);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class C00173 implements Function3<PaddingValues, Composer, Integer, Unit> {
        final /* synthetic */ boolean $canRunNow;
        final /* synthetic */ boolean $canSave;
        final /* synthetic */ MutableState<Long> $createdAt$delegate;
        final /* synthetic */ MutableState<Set<Integer>> $customDays$delegate;
        final /* synthetic */ MutableState<Boolean> $enabled$delegate;
        final /* synthetic */ MutableState<Long> $endDateMs$delegate;
        final /* synthetic */ MutableState<ScheduledTask> $fixedTriggerTask$delegate;
        final /* synthetic */ String $fixedTriggerText;
        final /* synthetic */ MutableState<Integer> $hour$delegate;
        final /* synthetic */ boolean $isNew;
        final /* synthetic */ MutableState<String> $label$delegate;
        final /* synthetic */ MutableState<Long> $lastFiredAt$delegate;
        final /* synthetic */ MutableState<String> $lastResultPreview$delegate;
        final /* synthetic */ MutableState<String> $lastResultSessionId$delegate;
        final /* synthetic */ MutableState<Boolean> $loaded$delegate;
        final /* synthetic */ MutableState<Integer> $minute$delegate;
        final /* synthetic */ MutableState<String> $modelBinding$delegate;
        final /* synthetic */ MutableState<String> $modelDisplay$delegate;
        final /* synthetic */ boolean $needsPrompt;
        final /* synthetic */ Function0<Unit> $onBack;
        final /* synthetic */ MutableState<PrefilledToolCall> $prefillToolCall$delegate;
        final /* synthetic */ MutableState<String> $prompt$delegate;
        final /* synthetic */ MutableState<ScheduledRepeatMode> $repeatMode$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Long> $startDateMs$delegate;
        final /* synthetic */ MutableState<TargetKind> $targetKind$delegate;
        final /* synthetic */ MutableState<String> $targetMessageId$delegate;
        final /* synthetic */ MutableState<String> $targetMessagePreview$delegate;
        final /* synthetic */ MutableState<String> $targetSessionId$delegate;
        final /* synthetic */ MutableState<String> $targetSessionTitle$delegate;
        final /* synthetic */ String $taskId;
        final /* synthetic */ MutableState<ThinkingLevel> $thinkingLevel$delegate;
        final /* synthetic */ ScheduledTasksViewModel $vm;

        C00173(boolean z, String str, ScheduledTasksViewModel scheduledTasksViewModel, boolean z2, boolean z3, boolean z4, String str2, CoroutineScope coroutineScope, Function0<Unit> function0, MutableState<Boolean> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Integer> mutableState4, MutableState<Integer> mutableState5, MutableState<ScheduledRepeatMode> mutableState6, MutableState<Set<Integer>> mutableState7, MutableState<TargetKind> mutableState8, MutableState<String> mutableState9, MutableState<String> mutableState10, MutableState<String> mutableState11, MutableState<String> mutableState12, MutableState<String> mutableState13, MutableState<String> mutableState14, MutableState<ThinkingLevel> mutableState15, MutableState<Long> mutableState16, MutableState<Long> mutableState17, MutableState<Boolean> mutableState18, MutableState<Long> mutableState19, MutableState<Long> mutableState20, MutableState<String> mutableState21, MutableState<String> mutableState22, MutableState<PrefilledToolCall> mutableState23, MutableState<ScheduledTask> mutableState24) {
            this.$needsPrompt = z;
            this.$fixedTriggerText = str;
            this.$vm = scheduledTasksViewModel;
            this.$isNew = z2;
            this.$canRunNow = z3;
            this.$canSave = z4;
            this.$taskId = str2;
            this.$scope = coroutineScope;
            this.$onBack = function0;
            this.$loaded$delegate = mutableState;
            this.$label$delegate = mutableState2;
            this.$prompt$delegate = mutableState3;
            this.$hour$delegate = mutableState4;
            this.$minute$delegate = mutableState5;
            this.$repeatMode$delegate = mutableState6;
            this.$customDays$delegate = mutableState7;
            this.$targetKind$delegate = mutableState8;
            this.$targetSessionId$delegate = mutableState9;
            this.$targetSessionTitle$delegate = mutableState10;
            this.$targetMessageId$delegate = mutableState11;
            this.$targetMessagePreview$delegate = mutableState12;
            this.$modelBinding$delegate = mutableState13;
            this.$modelDisplay$delegate = mutableState14;
            this.$thinkingLevel$delegate = mutableState15;
            this.$startDateMs$delegate = mutableState16;
            this.$endDateMs$delegate = mutableState17;
            this.$enabled$delegate = mutableState18;
            this.$createdAt$delegate = mutableState19;
            this.$lastFiredAt$delegate = mutableState20;
            this.$lastResultPreview$delegate = mutableState21;
            this.$lastResultSessionId$delegate = mutableState22;
            this.$prefillToolCall$delegate = mutableState23;
            this.$fixedTriggerTask$delegate = mutableState24;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((PaddingValues) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Intrinsics.checkNotNullParameter(padding, "padding");
            ComposerKt.sourceInformation($composer, "C273@12878L14,274@12940L15,276@13053L32,277@13145L19,278@13224L19,279@13303L243,285@13629L161,290@13877L71,294@14117L70,296@14261L22,297@14344L20,298@14419L18,304@14625L28,305@14676L98,308@14799L96,271@12790L2116:ScheduledTaskEditScreen.kt#1z5piv");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(padding) ? 4 : 2;
            }
            int $dirty2 = $dirty;
            if (($dirty2 & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1411587238, $dirty2, -1, "com.openminis.app.ui.scheduled.ScheduledTaskEditScreen.<anonymous> (ScheduledTaskEditScreen.kt:265)");
                }
                $composer.startReplaceGroup(407051120);
                ComposerKt.sourceInformation($composer, "266@12602L141");
                if (ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$22(this.$loaded$delegate)) {
                    $composer.endReplaceGroup();
                    String strScheduledTaskEditScreen$lambda$1 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$1(this.$label$delegate);
                    $composer.startReplaceGroup(407060624);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<String> mutableState = this.$label$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$2$lambda$1(mutableState, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Function1 function1 = (Function1) it$iv;
                    $composer.endReplaceGroup();
                    String strScheduledTaskEditScreen$lambda$4 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$4(this.$prompt$delegate);
                    $composer.startReplaceGroup(407062609);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<String> mutableState2 = this.$prompt$delegate;
                    Object it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda11
                            public final Object invoke(Object obj) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$4$lambda$3(mutableState2, (String) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    Function1 function2 = (Function1) it$iv2;
                    $composer.endReplaceGroup();
                    boolean z = this.$needsPrompt;
                    int iScheduledTaskEditScreen$lambda$13 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$13(this.$hour$delegate);
                    int iScheduledTaskEditScreen$lambda$16 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$16(this.$minute$delegate);
                    $composer.startReplaceGroup(407066242);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<Integer> mutableState3 = this.$hour$delegate;
                    final MutableState<Integer> mutableState4 = this.$minute$delegate;
                    Object value$iv3 = $composer.rememberedValue();
                    if (value$iv3 == Composer.Companion.getEmpty()) {
                        value$iv3 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda12
                            public final Object invoke(Object obj, Object obj2) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$6$lambda$5(mutableState3, mutableState4, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                    }
                    Function2 function3 = (Function2) value$iv3;
                    $composer.endReplaceGroup();
                    ScheduledRepeatMode scheduledRepeatModeScheduledTaskEditScreen$lambda$7 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$7(this.$repeatMode$delegate);
                    $composer.startReplaceGroup(407069173);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<ScheduledRepeatMode> mutableState5 = this.$repeatMode$delegate;
                    Object value$iv4 = $composer.rememberedValue();
                    if (value$iv4 == Composer.Companion.getEmpty()) {
                        value$iv4 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda13
                            public final Object invoke(Object obj) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$8$lambda$7(mutableState5, (ScheduledRepeatMode) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv4);
                    }
                    Function1 function4 = (Function1) value$iv4;
                    $composer.endReplaceGroup();
                    Set setScheduledTaskEditScreen$lambda$10 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$10(this.$customDays$delegate);
                    $composer.startReplaceGroup(407071701);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<Set<Integer>> mutableState6 = this.$customDays$delegate;
                    Object value$iv5 = $composer.rememberedValue();
                    if (value$iv5 == Composer.Companion.getEmpty()) {
                        value$iv5 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda14
                            public final Object invoke(Object obj) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$10$lambda$9(mutableState6, (Set) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv5);
                    }
                    Function1 function5 = (Function1) value$iv5;
                    $composer.endReplaceGroup();
                    TargetKind targetKindScheduledTaskEditScreen$lambda$37 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$37(this.$targetKind$delegate);
                    $composer.startReplaceGroup(407074453);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<TargetKind> mutableState7 = this.$targetKind$delegate;
                    final MutableState<String> mutableState8 = this.$targetSessionId$delegate;
                    final MutableState<String> mutableState9 = this.$targetSessionTitle$delegate;
                    final MutableState<String> mutableState10 = this.$targetMessageId$delegate;
                    final MutableState<String> mutableState11 = this.$targetMessagePreview$delegate;
                    Object it$iv3 = $composer.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda1
                            public final Object invoke(Object obj) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$12$lambda$11(mutableState7, mutableState8, mutableState9, mutableState10, mutableState11, (TargetKind) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv6);
                        it$iv3 = value$iv6;
                    }
                    Function1 function6 = (Function1) it$iv3;
                    $composer.endReplaceGroup();
                    String strScheduledTaskEditScreen$lambda$43 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$43(this.$targetSessionTitle$delegate);
                    $composer.startReplaceGroup(407084803);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<String> mutableState12 = this.$targetSessionId$delegate;
                    final MutableState<String> mutableState13 = this.$targetSessionTitle$delegate;
                    final MutableState<String> mutableState14 = this.$targetMessageId$delegate;
                    final MutableState<String> mutableState15 = this.$targetMessagePreview$delegate;
                    Object value$iv7 = $composer.rememberedValue();
                    if (value$iv7 == Composer.Companion.getEmpty()) {
                        value$iv7 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda2
                            public final Object invoke(Object obj, Object obj2) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$14$lambda$13(mutableState12, mutableState13, mutableState14, mutableState15, (String) obj, (String) obj2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv7);
                    }
                    Function2 function7 = (Function2) value$iv7;
                    $composer.endReplaceGroup();
                    String strScheduledTaskEditScreen$lambda$49 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$49(this.$targetMessagePreview$delegate);
                    $composer.startReplaceGroup(407092649);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<String> mutableState16 = this.$targetMessageId$delegate;
                    final MutableState<String> mutableState17 = this.$targetMessagePreview$delegate;
                    Object it$iv4 = $composer.rememberedValue();
                    if (it$iv4 == Composer.Companion.getEmpty()) {
                        Object value$iv8 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda3
                            public final Object invoke(Object obj, Object obj2) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$16$lambda$15(mutableState16, mutableState17, (String) obj, (String) obj2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv8);
                        it$iv4 = value$iv8;
                    }
                    Function2 function8 = (Function2) it$iv4;
                    $composer.endReplaceGroup();
                    String strScheduledTaskEditScreen$lambda$40 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$40(this.$targetSessionId$delegate);
                    String strScheduledTaskEditScreen$lambda$52 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$52(this.$modelBinding$delegate);
                    String strScheduledTaskEditScreen$lambda$55 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$55(this.$modelDisplay$delegate);
                    $composer.startReplaceGroup(407100328);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<String> mutableState18 = this.$modelBinding$delegate;
                    final MutableState<String> mutableState19 = this.$modelDisplay$delegate;
                    Object it$iv5 = $composer.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv9 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda4
                            public final Object invoke(Object obj, Object obj2) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$18$lambda$17(mutableState18, mutableState19, (String) obj, (String) obj2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv9);
                        it$iv5 = value$iv9;
                    }
                    Function2 function9 = (Function2) it$iv5;
                    $composer.endReplaceGroup();
                    ThinkingLevel thinkingLevelScheduledTaskEditScreen$lambda$58 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$58(this.$thinkingLevel$delegate);
                    $composer.startReplaceGroup(407104888);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<ThinkingLevel> mutableState20 = this.$thinkingLevel$delegate;
                    Object it$iv6 = $composer.rememberedValue();
                    if (it$iv6 == Composer.Companion.getEmpty()) {
                        Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda5
                            public final Object invoke(Object obj) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$20$lambda$19(mutableState20, (ThinkingLevel) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv10);
                        it$iv6 = value$iv10;
                    }
                    Function1 function10 = (Function1) it$iv6;
                    $composer.endReplaceGroup();
                    Long lScheduledTaskEditScreen$lambda$64 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$64(this.$startDateMs$delegate);
                    $composer.startReplaceGroup(407107542);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<Long> mutableState21 = this.$startDateMs$delegate;
                    Object it$iv7 = $composer.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        Object value$iv11 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$22$lambda$21(mutableState21, (Long) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv11);
                        it$iv7 = value$iv11;
                    }
                    Function1 function11 = (Function1) it$iv7;
                    $composer.endReplaceGroup();
                    Long lScheduledTaskEditScreen$lambda$67 = ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$67(this.$endDateMs$delegate);
                    $composer.startReplaceGroup(407109940);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    final MutableState<Long> mutableState22 = this.$endDateMs$delegate;
                    Object it$iv8 = $composer.rememberedValue();
                    if (it$iv8 == Composer.Companion.getEmpty()) {
                        Object value$iv12 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda7
                            public final Object invoke(Object obj) {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$24$lambda$23(mutableState22, (Long) obj);
                            }
                        };
                        $composer.updateRememberedValue(value$iv12);
                        it$iv8 = value$iv12;
                    }
                    Function1 function12 = (Function1) it$iv8;
                    $composer.endReplaceGroup();
                    String str = this.$fixedTriggerText;
                    ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
                    boolean z2 = this.$isNew;
                    boolean z3 = this.$canRunNow;
                    boolean z4 = this.$canSave;
                    $composer.startReplaceGroup(407116542);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changed(this.$taskId);
                    final ScheduledTasksViewModel scheduledTasksViewModel2 = this.$vm;
                    final String str2 = this.$taskId;
                    final MutableState<String> mutableState23 = this.$label$delegate;
                    final MutableState<String> mutableState24 = this.$prompt$delegate;
                    final MutableState<Integer> mutableState25 = this.$hour$delegate;
                    final MutableState<Integer> mutableState26 = this.$minute$delegate;
                    final MutableState<ScheduledRepeatMode> mutableState27 = this.$repeatMode$delegate;
                    final MutableState<Set<Integer>> mutableState28 = this.$customDays$delegate;
                    final MutableState<Boolean> mutableState29 = this.$enabled$delegate;
                    final MutableState<Long> mutableState30 = this.$createdAt$delegate;
                    final MutableState<Long> mutableState31 = this.$lastFiredAt$delegate;
                    final MutableState<String> mutableState32 = this.$lastResultPreview$delegate;
                    final MutableState<String> mutableState33 = this.$lastResultSessionId$delegate;
                    final MutableState<TargetKind> mutableState34 = this.$targetKind$delegate;
                    final MutableState<String> mutableState35 = this.$targetSessionId$delegate;
                    final MutableState<String> mutableState36 = this.$targetMessageId$delegate;
                    final MutableState<String> mutableState37 = this.$modelBinding$delegate;
                    final MutableState<ThinkingLevel> mutableState38 = this.$thinkingLevel$delegate;
                    final MutableState<PrefilledToolCall> mutableState39 = this.$prefillToolCall$delegate;
                    final MutableState<Long> mutableState40 = this.$startDateMs$delegate;
                    final MutableState<Long> mutableState41 = this.$endDateMs$delegate;
                    final MutableState<ScheduledTask> mutableState42 = this.$fixedTriggerTask$delegate;
                    Object it$iv9 = $composer.rememberedValue();
                    if (invalid$iv || it$iv9 == Composer.Companion.getEmpty()) {
                        Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda8
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$26$lambda$25(scheduledTasksViewModel2, str2, mutableState23, mutableState24, mutableState25, mutableState26, mutableState27, mutableState28, mutableState29, mutableState30, mutableState31, mutableState32, mutableState33, mutableState34, mutableState35, mutableState36, mutableState37, mutableState38, mutableState39, mutableState40, mutableState41, mutableState42);
                            }
                        };
                        $composer.updateRememberedValue(value$iv13);
                        it$iv9 = value$iv13;
                    }
                    Function0 function0 = (Function0) it$iv9;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(407118244);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$vm) | $composer.changed(this.$taskId) | $composer.changed(this.$isNew) | $composer.changed(this.$onBack);
                    final CoroutineScope coroutineScope = this.$scope;
                    final ScheduledTasksViewModel scheduledTasksViewModel3 = this.$vm;
                    final boolean z5 = this.$isNew;
                    final Function0<Unit> function13 = this.$onBack;
                    final String str3 = this.$taskId;
                    final MutableState<String> mutableState43 = this.$label$delegate;
                    final MutableState<String> mutableState44 = this.$prompt$delegate;
                    final MutableState<Integer> mutableState45 = this.$hour$delegate;
                    final MutableState<Integer> mutableState46 = this.$minute$delegate;
                    final MutableState<ScheduledRepeatMode> mutableState47 = this.$repeatMode$delegate;
                    final MutableState<Set<Integer>> mutableState48 = this.$customDays$delegate;
                    final MutableState<Boolean> mutableState49 = this.$enabled$delegate;
                    final MutableState<Long> mutableState50 = this.$createdAt$delegate;
                    final MutableState<Long> mutableState51 = this.$lastFiredAt$delegate;
                    final MutableState<String> mutableState52 = this.$lastResultPreview$delegate;
                    final MutableState<String> mutableState53 = this.$lastResultSessionId$delegate;
                    final MutableState<TargetKind> mutableState54 = this.$targetKind$delegate;
                    final MutableState<String> mutableState55 = this.$targetSessionId$delegate;
                    final MutableState<String> mutableState56 = this.$targetMessageId$delegate;
                    final MutableState<String> mutableState57 = this.$modelBinding$delegate;
                    final MutableState<ThinkingLevel> mutableState58 = this.$thinkingLevel$delegate;
                    final MutableState<PrefilledToolCall> mutableState59 = this.$prefillToolCall$delegate;
                    final MutableState<Long> mutableState60 = this.$startDateMs$delegate;
                    final MutableState<Long> mutableState61 = this.$endDateMs$delegate;
                    final MutableState<ScheduledTask> mutableState62 = this.$fixedTriggerTask$delegate;
                    Object it$iv10 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv10 == Composer.Companion.getEmpty()) {
                        Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda9
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$28$lambda$27(coroutineScope, scheduledTasksViewModel3, z5, function13, str3, mutableState43, mutableState44, mutableState45, mutableState46, mutableState47, mutableState48, mutableState49, mutableState50, mutableState51, mutableState52, mutableState53, mutableState54, mutableState55, mutableState56, mutableState57, mutableState58, mutableState59, mutableState60, mutableState61, mutableState62);
                            }
                        };
                        $composer.updateRememberedValue(value$iv14);
                        it$iv10 = value$iv14;
                    }
                    Function0 function14 = (Function0) it$iv10;
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(407122178);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    boolean invalid$iv3 = $composer.changed(this.$taskId) | $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$vm) | $composer.changed(this.$onBack);
                    final String str4 = this.$taskId;
                    final CoroutineScope coroutineScope2 = this.$scope;
                    final ScheduledTasksViewModel scheduledTasksViewModel4 = this.$vm;
                    final Function0<Unit> function15 = this.$onBack;
                    Object it$iv11 = $composer.rememberedValue();
                    if (invalid$iv3 || it$iv11 == Composer.Companion.getEmpty()) {
                        Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$$ExternalSyntheticLambda10
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.C00173.invoke$lambda$30$lambda$29(str4, coroutineScope2, scheduledTasksViewModel4, function15);
                            }
                        };
                        $composer.updateRememberedValue(value$iv15);
                        it$iv11 = value$iv15;
                    }
                    $composer.endReplaceGroup();
                    ScheduledTaskEditScreenKt.EditFormBody(padding, strScheduledTaskEditScreen$lambda$1, function1, strScheduledTaskEditScreen$lambda$4, function2, z, iScheduledTaskEditScreen$lambda$13, iScheduledTaskEditScreen$lambda$16, function3, scheduledRepeatModeScheduledTaskEditScreen$lambda$7, function4, setScheduledTaskEditScreen$lambda$10, function5, targetKindScheduledTaskEditScreen$lambda$37, function6, strScheduledTaskEditScreen$lambda$43, function7, strScheduledTaskEditScreen$lambda$49, function8, strScheduledTaskEditScreen$lambda$40, strScheduledTaskEditScreen$lambda$52, strScheduledTaskEditScreen$lambda$55, function9, thinkingLevelScheduledTaskEditScreen$lambda$58, function10, lScheduledTaskEditScreen$lambda$64, function11, lScheduledTaskEditScreen$lambda$67, function12, str, scheduledTasksViewModel, z2, z3, z4, function0, function14, (Function0) it$iv11, $composer, ($dirty2 & 14) | 100688256, 102261126, 102261120, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding);
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (48 << 3) & 112;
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
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -887825945, "C267@12702L27:ScheduledTaskEditScreen.kt#1z5piv");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w((Modifier) null, 0L, 0.0f, 0L, 0, $composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MutableState $label$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$2($label$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3(MutableState $prompt$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$5($prompt$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(MutableState $hour$delegate, MutableState $minute$delegate, int h, int m) {
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$14($hour$delegate, h);
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$17($minute$delegate, m);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$8$lambda$7(MutableState $repeatMode$delegate, ScheduledRepeatMode it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$8($repeatMode$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$9(MutableState $customDays$delegate, Set it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$11($customDays$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$12$lambda$11(MutableState $targetKind$delegate, MutableState $targetSessionId$delegate, MutableState $targetSessionTitle$delegate, MutableState $targetMessageId$delegate, MutableState $targetMessagePreview$delegate, TargetKind it) {
            Intrinsics.checkNotNullParameter(it, "it");
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$38($targetKind$delegate, it);
            if (it == TargetKind.NEW) {
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$41($targetSessionId$delegate, null);
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$44($targetSessionTitle$delegate, null);
            }
            if (it != TargetKind.RERUN) {
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$47($targetMessageId$delegate, null);
                ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$50($targetMessagePreview$delegate, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$14$lambda$13(MutableState $targetSessionId$delegate, MutableState $targetSessionTitle$delegate, MutableState $targetMessageId$delegate, MutableState $targetMessagePreview$delegate, String id, String title) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$41($targetSessionId$delegate, id);
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$44($targetSessionTitle$delegate, title);
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$47($targetMessageId$delegate, null);
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$50($targetMessagePreview$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$16$lambda$15(MutableState $targetMessageId$delegate, MutableState $targetMessagePreview$delegate, String id, String preview) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(preview, "preview");
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$47($targetMessageId$delegate, id);
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$50($targetMessagePreview$delegate, preview);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$18$lambda$17(MutableState $modelBinding$delegate, MutableState $modelDisplay$delegate, String binding, String display) {
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$53($modelBinding$delegate, binding);
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$56($modelDisplay$delegate, display);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$20$lambda$19(MutableState $thinkingLevel$delegate, ThinkingLevel it) {
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$59($thinkingLevel$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$22$lambda$21(MutableState $startDateMs$delegate, Long it) {
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$65($startDateMs$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$24$lambda$23(MutableState $endDateMs$delegate, Long it) {
            ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$lambda$68($endDateMs$delegate, it);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$26$lambda$25(ScheduledTasksViewModel $vm, String $taskId, MutableState $label$delegate, MutableState $prompt$delegate, MutableState $hour$delegate, MutableState $minute$delegate, MutableState $repeatMode$delegate, MutableState $customDays$delegate, MutableState $enabled$delegate, MutableState $createdAt$delegate, MutableState $lastFiredAt$delegate, MutableState $lastResultPreview$delegate, MutableState $lastResultSessionId$delegate, MutableState $targetKind$delegate, MutableState $targetSessionId$delegate, MutableState $targetMessageId$delegate, MutableState $modelBinding$delegate, MutableState $thinkingLevel$delegate, MutableState $prefillToolCall$delegate, MutableState $startDateMs$delegate, MutableState $endDateMs$delegate, MutableState $fixedTriggerTask$delegate) {
            $vm.runNow(ScheduledTaskEditScreenKt.ScheduledTaskEditScreen$currentTask($taskId, $label$delegate, $prompt$delegate, $hour$delegate, $minute$delegate, $repeatMode$delegate, $customDays$delegate, $enabled$delegate, $createdAt$delegate, $lastFiredAt$delegate, $lastResultPreview$delegate, $lastResultSessionId$delegate, $targetKind$delegate, $targetSessionId$delegate, $targetMessageId$delegate, $modelBinding$delegate, $thinkingLevel$delegate, $prefillToolCall$delegate, $vm, $startDateMs$delegate, $endDateMs$delegate, $fixedTriggerTask$delegate));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$28$lambda$27(CoroutineScope $scope, ScheduledTasksViewModel $vm, boolean $isNew, Function0 $onBack, String $taskId, MutableState $label$delegate, MutableState $prompt$delegate, MutableState $hour$delegate, MutableState $minute$delegate, MutableState $repeatMode$delegate, MutableState $customDays$delegate, MutableState $enabled$delegate, MutableState $createdAt$delegate, MutableState $lastFiredAt$delegate, MutableState $lastResultPreview$delegate, MutableState $lastResultSessionId$delegate, MutableState $targetKind$delegate, MutableState $targetSessionId$delegate, MutableState $targetMessageId$delegate, MutableState $modelBinding$delegate, MutableState $thinkingLevel$delegate, MutableState $prefillToolCall$delegate, MutableState $startDateMs$delegate, MutableState $endDateMs$delegate, MutableState $fixedTriggerTask$delegate) {
            BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$15$1$1($vm, $isNew, $onBack, $taskId, $label$delegate, $prompt$delegate, $hour$delegate, $minute$delegate, $repeatMode$delegate, $customDays$delegate, $enabled$delegate, $createdAt$delegate, $lastFiredAt$delegate, $lastResultPreview$delegate, $lastResultSessionId$delegate, $targetKind$delegate, $targetSessionId$delegate, $targetMessageId$delegate, $modelBinding$delegate, $thinkingLevel$delegate, $prefillToolCall$delegate, $startDateMs$delegate, $endDateMs$delegate, $fixedTriggerTask$delegate, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$30$lambda$29(String $taskId, CoroutineScope $scope, ScheduledTasksViewModel $vm, Function0 $onBack) {
            if ($taskId != null) {
                BuildersKt.launch$default($scope, (CoroutineContext) null, (CoroutineStart) null, new ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$3$16$1$1($vm, $taskId, $onBack, null), 3, (Object) null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskEditScreen$lambda$84$lambda$83(ScheduledTasksViewModel $vm) {
        $vm.clearRunNowState();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$5, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ScheduledTasksViewModel $vm;

        AnonymousClass5(ScheduledTasksViewModel scheduledTasksViewModel) {
            this.$vm = scheduledTasksViewModel;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ScheduledTasksViewModel $vm) {
            $vm.clearRunNowState();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C334@16116L25,334@16090L170:ScheduledTaskEditScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-982894166, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTaskEditScreen.<anonymous> (ScheduledTaskEditScreen.kt:334)");
            }
            $composer.startReplaceGroup(407164251);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$vm);
            final ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$5$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTaskEditScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(scheduledTasksViewModel);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m58getLambda2$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskEditScreen$lambda$86$lambda$85(ScheduledTasksViewModel $vm) {
        $vm.clearRunNowState();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$8, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class C00188 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onOpenSession;
        final /* synthetic */ ScheduledTasksViewModel.RunNowState $state;
        final /* synthetic */ ScheduledTasksViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        C00188(ScheduledTasksViewModel.RunNowState runNowState, ScheduledTasksViewModel scheduledTasksViewModel, Function1<? super String, Unit> function1) {
            this.$state = runNowState;
            this.$vm = scheduledTasksViewModel;
            this.$onOpenSession = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C:ScheduledTaskEditScreen.kt#1z5piv");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(86667809, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTaskEditScreen.<anonymous> (ScheduledTaskEditScreen.kt:346)");
                }
                final String sid = this.$state.getSessionId();
                if (sid != null) {
                    $composer.startReplaceGroup(-262131267);
                    ComposerKt.sourceInformation($composer, "348@16849L45,348@16823L203");
                    $composer.startReplaceGroup(407187727);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changed(this.$onOpenSession) | $composer.changed(sid);
                    final ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
                    final Function1<String, Unit> function1 = this.$onOpenSession;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$8$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.C00188.invoke$lambda$1$lambda$0(scheduledTasksViewModel, function1, sid);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m70getLambda6$app_githubDebug(), $composer, 805306368, 510);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-261870030);
                    ComposerKt.sourceInformation($composer, "352@17114L25,352@17088L150");
                    $composer.startReplaceGroup(407196187);
                    ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    boolean invalid$iv2 = $composer.changedInstance(this.$vm);
                    final ScheduledTasksViewModel scheduledTasksViewModel2 = this.$vm;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$8$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.C00188.invoke$lambda$3$lambda$2(scheduledTasksViewModel2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    MinisButtonKt.MinisTextButton((Function0) it$iv2, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m71getLambda7$app_githubDebug(), $composer, 805306368, 510);
                    $composer.endReplaceGroup();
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
        public static final Unit invoke$lambda$1$lambda$0(ScheduledTasksViewModel $vm, Function1 $onOpenSession, String $sid) {
            $vm.clearRunNowState();
            $onOpenSession.invoke($sid);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(ScheduledTasksViewModel $vm) {
            $vm.clearRunNowState();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$6, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class AnonymousClass6 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ScheduledTasksViewModel $vm;

        AnonymousClass6(ScheduledTasksViewModel scheduledTasksViewModel) {
            this.$vm = scheduledTasksViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ScheduledTasksViewModel $vm) {
            $vm.clearRunNowState();
            return Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C358@17407L25,358@17381L170:ScheduledTaskEditScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-502927328, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTaskEditScreen.<anonymous> (ScheduledTaskEditScreen.kt:358)");
            }
            $composer.startReplaceGroup(407205563);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$vm);
            final ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$6$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTaskEditScreenKt.AnonymousClass6.invoke$lambda$1$lambda$0(scheduledTasksViewModel);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m69getLambda5$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScheduledTaskEditScreen$lambda$88$lambda$87(ScheduledTasksViewModel $vm) {
        $vm.clearRunNowState();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$10, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class AnonymousClass10 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ ScheduledTasksViewModel $vm;

        AnonymousClass10(ScheduledTasksViewModel scheduledTasksViewModel) {
            this.$vm = scheduledTasksViewModel;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(ScheduledTasksViewModel $vm) {
            $vm.clearRunNowState();
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C370@18052L25,370@18026L142:ScheduledTaskEditScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1847538590, $changed, -1, "com.openminis.app.ui.scheduled.ScheduledTaskEditScreen.<anonymous> (ScheduledTaskEditScreen.kt:370)");
            }
            $composer.startReplaceGroup(407226203);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$vm);
            final ScheduledTasksViewModel scheduledTasksViewModel = this.$vm;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$ScheduledTaskEditScreen$10$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTaskEditScreenKt.AnonymousClass10.invoke$lambda$1$lambda$0(scheduledTasksViewModel);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m48getLambda10$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:354:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:357:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:358:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:361:0x0825  */
    /* JADX WARN: Code duplicated, block: B:364:0x0838  */
    /* JADX WARN: Code duplicated, block: B:365:0x083b  */
    /* JADX WARN: Code duplicated, block: B:369:0x0933  */
    /* JADX WARN: Code duplicated, block: B:371:0x095b  */
    /* JADX WARN: Code duplicated, block: B:372:0x0964  */
    /* JADX WARN: Code duplicated, block: B:375:0x0985  */
    /* JADX WARN: Code duplicated, block: B:376:0x0995  */
    /* JADX WARN: Code duplicated, block: B:378:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:381:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:383:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:384:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:387:0x09fd  */
    /* JADX WARN: Code duplicated, block: B:388:0x0a00  */
    /* JADX WARN: Code duplicated, block: B:391:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:392:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:395:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:399:0x0a31 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:402:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:405:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:407:0x0afc  */
    /* JADX WARN: Code duplicated, block: B:410:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:411:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:414:0x0b41  */
    /* JADX WARN: Code duplicated, block: B:418:0x0b57 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:421:0x0c7a  */
    /* JADX WARN: Code duplicated, block: B:424:0x0c8c  */
    /* JADX WARN: Code duplicated, block: B:426:0x0cfd  */
    /* JADX WARN: Code duplicated, block: B:429:0x0d09  */
    /* JADX WARN: Code duplicated, block: B:430:0x0d0f  */
    /* JADX WARN: Code duplicated, block: B:433:0x0d42  */
    /* JADX WARN: Code duplicated, block: B:437:0x0d58 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:442:0x0e01  */
    /* JADX WARN: Code duplicated, block: B:444:0x0e74  */
    /* JADX WARN: Code duplicated, block: B:447:0x0e80  */
    /* JADX WARN: Code duplicated, block: B:448:0x0e84  */
    /* JADX WARN: Code duplicated, block: B:451:0x0eb3  */
    /* JADX WARN: Code duplicated, block: B:455:0x0ec9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:459:0x0fcc  */
    /* JADX WARN: Code duplicated, block: B:461:0x1065  */
    /* JADX WARN: Code duplicated, block: B:464:0x1071  */
    /* JADX WARN: Code duplicated, block: B:465:0x1077  */
    /* JADX WARN: Code duplicated, block: B:468:0x10aa  */
    /* JADX WARN: Code duplicated, block: B:472:0x10c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:477:0x1198  */
    /* JADX WARN: Code duplicated, block: B:479:0x11e7  */
    /* JADX WARN: Code duplicated, block: B:480:0x11e9  */
    /* JADX WARN: Code duplicated, block: B:483:0x11f7  */
    /* JADX WARN: Code duplicated, block: B:487:0x1206 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:491:0x129e  */
    /* JADX WARN: Code duplicated, block: B:493:0x12c0  */
    /* JADX WARN: Code duplicated, block: B:496:0x12d8  */
    /* JADX WARN: Code duplicated, block: B:498:0x1347  */
    /* JADX WARN: Code duplicated, block: B:501:0x1353  */
    /* JADX WARN: Code duplicated, block: B:502:0x1359  */
    /* JADX WARN: Code duplicated, block: B:505:0x138c  */
    /* JADX WARN: Code duplicated, block: B:509:0x13a2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:513:0x149f  */
    /* JADX WARN: Code duplicated, block: B:516:0x14ab  */
    /* JADX WARN: Code duplicated, block: B:517:0x14b1  */
    /* JADX WARN: Code duplicated, block: B:520:0x14e2  */
    /* JADX WARN: Code duplicated, block: B:524:0x14f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:528:0x15c2  */
    /* JADX WARN: Code duplicated, block: B:531:0x15ce  */
    /* JADX WARN: Code duplicated, block: B:532:0x15d4  */
    /* JADX WARN: Code duplicated, block: B:535:0x1607  */
    /* JADX WARN: Code duplicated, block: B:539:0x161d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:543:0x167c  */
    /* JADX WARN: Code duplicated, block: B:544:0x168c  */
    /* JADX WARN: Code duplicated, block: B:547:0x169d  */
    /* JADX WARN: Code duplicated, block: B:548:0x16a9  */
    /* JADX WARN: Code duplicated, block: B:551:0x16d0  */
    /* JADX WARN: Code duplicated, block: B:552:0x16e2  */
    /* JADX WARN: Code duplicated, block: B:555:0x16fb  */
    /* JADX WARN: Code duplicated, block: B:557:0x170c  */
    /* JADX WARN: Code duplicated, block: B:558:0x170e  */
    /* JADX WARN: Code duplicated, block: B:561:0x171c  */
    /* JADX WARN: Code duplicated, block: B:565:0x1728 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:568:0x1741  */
    /* JADX WARN: Code duplicated, block: B:571:0x17de  */
    /* JADX WARN: Code duplicated, block: B:574:0x17ea  */
    /* JADX WARN: Code duplicated, block: B:575:0x17f0  */
    /* JADX WARN: Code duplicated, block: B:578:0x1821  */
    /* JADX WARN: Code duplicated, block: B:582:0x1837 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:586:0x1896  */
    /* JADX WARN: Code duplicated, block: B:587:0x18a6  */
    /* JADX WARN: Code duplicated, block: B:590:0x18b7  */
    /* JADX WARN: Code duplicated, block: B:591:0x18c3  */
    /* JADX WARN: Code duplicated, block: B:594:0x18ea  */
    /* JADX WARN: Code duplicated, block: B:595:0x18fc  */
    /* JADX WARN: Code duplicated, block: B:598:0x1915  */
    /* JADX WARN: Code duplicated, block: B:600:0x1926  */
    /* JADX WARN: Code duplicated, block: B:601:0x1928  */
    /* JADX WARN: Code duplicated, block: B:604:0x1936  */
    /* JADX WARN: Code duplicated, block: B:608:0x1942 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:611:0x195b  */
    /* JADX WARN: Code duplicated, block: B:613:0x19b2  */
    /* JADX WARN: Code duplicated, block: B:616:0x19c5  */
    /* JADX WARN: Code duplicated, block: B:617:0x1a2f  */
    /* JADX WARN: Code duplicated, block: B:620:0x1a97  */
    /* JADX WARN: Code duplicated, block: B:621:0x1aa0  */
    /* JADX WARN: Code duplicated, block: B:624:0x1abe  */
    /* JADX WARN: Code duplicated, block: B:625:0x1ace  */
    /* JADX WARN: Code duplicated, block: B:628:0x1ae7  */
    /* JADX WARN: Code duplicated, block: B:630:0x1af8  */
    /* JADX WARN: Code duplicated, block: B:631:0x1afa  */
    /* JADX WARN: Code duplicated, block: B:634:0x1b04  */
    /* JADX WARN: Code duplicated, block: B:638:0x1b0e  */
    /* JADX WARN: Code duplicated, block: B:640:0x1b25  */
    /* JADX WARN: Code duplicated, block: B:643:0x1b4f  */
    /* JADX WARN: Code duplicated, block: B:644:0x1b51  */
    /* JADX WARN: Code duplicated, block: B:647:0x1b80  */
    /* JADX WARN: Code duplicated, block: B:648:0x1b8a  */
    /* JADX WARN: Code duplicated, block: B:651:0x1bac  */
    /* JADX WARN: Code duplicated, block: B:652:0x1bbe  */
    /* JADX WARN: Code duplicated, block: B:655:0x1bd7  */
    /* JADX WARN: Code duplicated, block: B:657:0x1be8  */
    /* JADX WARN: Code duplicated, block: B:658:0x1bea  */
    /* JADX WARN: Code duplicated, block: B:661:0x1bf7  */
    /* JADX WARN: Code duplicated, block: B:665:0x1c03 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:668:0x1c1c  */
    /* JADX WARN: Code duplicated, block: B:671:0x1ca4  */
    /* JADX WARN: Code duplicated, block: B:674:0x1d20  */
    /* JADX WARN: Code duplicated, block: B:676:0x1d3c  */
    /* JADX WARN: Code duplicated, block: B:677:0x1d4e  */
    /* JADX WARN: Code duplicated, block: B:680:0x1d69  */
    /* JADX WARN: Code duplicated, block: B:681:0x1d6b  */
    /* JADX WARN: Code duplicated, block: B:684:0x1d79  */
    /* JADX WARN: Code duplicated, block: B:688:0x1d88 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:691:0x1dad  */
    /* JADX WARN: Code duplicated, block: B:694:0x1dc7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:712:0x1e67  */
    /* JADX WARN: Code duplicated, block: B:715:0x1e83  */
    /* JADX WARN: Code duplicated, block: B:717:0x1ea3  */
    /* JADX WARN: Code duplicated, block: B:718:0x1eb1  */
    /* JADX WARN: Code duplicated, block: B:720:0x1ef0  */
    /* JADX WARN: Code duplicated, block: B:723:0x1f0a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:824:0x218c  */
    /* JADX WARN: Code duplicated, block: B:827:0x21a4  */
    /* JADX WARN: Code duplicated, block: B:829:0x21bd  */
    /* JADX WARN: Code duplicated, block: B:833:0x21e0  */
    /* JADX WARN: Code duplicated, block: B:834:0x21e2  */
    /* JADX WARN: Code duplicated, block: B:837:0x21ec  */
    /* JADX WARN: Code duplicated, block: B:841:0x21f8  */
    /* JADX WARN: Code duplicated, block: B:843:0x2218  */
    /* JADX WARN: Code duplicated, block: B:846:0x2223  */
    /* JADX WARN: Code duplicated, block: B:848:0x223c  */
    /* JADX WARN: Code duplicated, block: B:849:0x224c  */
    /* JADX WARN: Code duplicated, block: B:852:0x2266  */
    /* JADX WARN: Code duplicated, block: B:853:0x2268  */
    /* JADX WARN: Code duplicated, block: B:856:0x2273  */
    /* JADX WARN: Code duplicated, block: B:860:0x2281  */
    /* JADX WARN: Code duplicated, block: B:862:0x22a3  */
    /* JADX WARN: Code duplicated, block: B:865:0x22af  */
    public static final void EditFormBody(final PaddingValues padding, final String label, final Function1<? super String, Unit> function1, final String prompt, final Function1<? super String, Unit> function2, final boolean needsPrompt, final int hour, final int minute, final Function2<? super Integer, ? super Integer, Unit> function3, final ScheduledRepeatMode repeatMode, final Function1<? super ScheduledRepeatMode, Unit> function4, final Set<Integer> set, final Function1<? super Set<Integer>, Unit> function5, final TargetKind targetKind, final Function1<? super TargetKind, Unit> function6, final String targetSessionTitle, final Function2<? super String, ? super String, Unit> function7, final String targetMessagePreview, final Function2<? super String, ? super String, Unit> function8, final String targetSessionId, final String modelBindingForPreselect, final String modelDisplay, final Function2<? super String, ? super String, Unit> function9, final ThinkingLevel thinkingLevel, final Function1<? super ThinkingLevel, Unit> function10, final Long startDateMs, final Function1<? super Long, Unit> function11, final Long endDateMs, final Function1<? super Long, Unit> function12, final String fixedTriggerText, final ScheduledTasksViewModel vm, final boolean isNew, final boolean canRunNow, final boolean canSave, final Function0<Unit> function0, final Function0<Unit> function13, final Function0<Unit> function14, Composer $composer, final int $changed, final int $changed1, final int $changed2, final int $changed3) {
        int i;
        Function0 factory$iv$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Composer $composer$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        final MutableState showSessionPicker$delegate;
        final MutableState showMessagePicker$delegate;
        final Function1<? super Long, Unit> function15;
        final MutableState showEndPicker$delegate;
        final MutableState showStartPicker$delegate;
        String strStringResource;
        Object it$iv;
        final MutableState showModelPicker$delegate;
        int $dirty2;
        Function0 function16;
        String strLocalizedName;
        boolean z;
        String strStringResource2;
        Object it$iv2;
        final MutableState showThinkingPicker$delegate;
        Function0 function17;
        int $dirty3;
        final MutableState showSessionPicker$delegate2;
        final MutableState showMessagePicker$delegate2;
        Object it$iv3;
        final MutableState showEndPicker$delegate2;
        boolean z2;
        boolean invalid$iv;
        Object it$iv4;
        Object it$iv5;
        boolean invalid$iv2;
        Object it$iv6;
        JSONObject parsed;
        String it;
        String it2;
        Object obj;
        Object value$iv;
        Object value$iv2;
        Object it$iv7;
        boolean invalid$iv3;
        Object value$iv3;
        boolean invalid$iv4;
        Object it$iv8;
        boolean invalid$iv5;
        Object it$iv9;
        int compositeKeyHash$iv$iv2;
        Function0 factory$iv$iv$iv4;
        Function0 factory$iv$iv$iv5;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        int compositeKeyHash$iv$iv3;
        Function0 factory$iv$iv$iv6;
        Function0 factory$iv$iv$iv7;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        int compositeKeyHash$iv$iv4;
        Function0 factory$iv$iv$iv8;
        Function0 factory$iv$iv$iv9;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        String strDateLabel;
        int $changed$iv$iv$iv;
        String strStringResource3;
        Object value$iv4;
        Function0 function18;
        int compositeKeyHash$iv$iv5;
        Function0 factory$iv$iv$iv10;
        Function0 factory$iv$iv$iv11;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        String strDateLabel2;
        int i2;
        String strStringResource4;
        Object value$iv5;
        Function0 function19;
        boolean invalid$iv6;
        Object it$iv10;
        boolean invalid$iv7;
        Object it$iv11;
        int compositeKeyHash$iv$iv6;
        Function0 factory$iv$iv$iv12;
        Composer $this$Layout_u24lambda_u240$iv$iv6;
        int compositeKeyHash$iv$iv7;
        Function0 factory$iv$iv$iv13;
        int $changed$iv$iv$iv2;
        Function0 factory$iv$iv$iv14;
        Composer $this$Layout_u24lambda_u240$iv$iv7;
        int $changed4;
        RowScope $this$EditFormBody_u24lambda_u24144_u24lambda_u24121_u24lambda_u24120;
        List days;
        List $this$forEach$iv;
        int $i$f$forEach;
        boolean z3;
        boolean invalid$iv8;
        Object value$iv6;
        int compositeKeyHash$iv$iv8;
        Function0 factory$iv$iv$iv15;
        Function0 factory$iv$iv$iv16;
        Composer $this$Layout_u24lambda_u240$iv$iv8;
        int compositeKeyHash$iv$iv9;
        Function0 factory$iv$iv$iv17;
        Function0 factory$iv$iv$iv18;
        Composer $this$Layout_u24lambda_u240$iv$iv9;
        String strStringResource5;
        boolean z4;
        boolean invalid$iv9;
        Object value$iv7;
        String strStringResource6;
        Object it$iv12;
        Composer $composer2 = $composer.startRestartGroup(1610390815);
        ComposerKt.sourceInformation($composer2, "C(EditFormBody)P(27,7,15,28,20,11,5,8,26,29,21,2,12,31,25,34,18,32,16,33,9,10,17,35,19,30,24,3,14,4,36,6!2,22,23)411@19730L84,412@19868L50,412@19819L99,414@19949L34,415@20013L34,416@20075L34,417@20140L34,418@20202L34,419@20262L34,425@20423L21,421@20302L9726,752@36439L25,752@36466L66,752@36393L139:ScheduledTaskEditScreen.kt#1z5piv");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        int $dirty4 = $changed2;
        int $dirty5 = $changed3;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(padding) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(prompt) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer2.changed(needsPrompt) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changed(hour) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty |= $composer2.changed(minute) ? 8388608 : 4194304;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer2.changed(repeatMode) ? 536870912 : 268435456;
        }
        int $dirty6 = $dirty;
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer2.changedInstance(function4) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= $composer2.changedInstance(set) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer2.changedInstance(function5) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer2.changed(targetKind) ? 2048 : 1024;
        }
        if (($changed1 & 24576) == 0) {
            $dirty1 |= $composer2.changedInstance(function6) ? 16384 : 8192;
        }
        if ((196608 & $changed1) == 0) {
            $dirty1 |= $composer2.changed(targetSessionTitle) ? 131072 : 65536;
        }
        if ((1572864 & $changed1) == 0) {
            $dirty1 |= $composer2.changedInstance(function7) ? 1048576 : 524288;
        }
        if ((12582912 & $changed1) == 0) {
            i = 4;
            $dirty1 |= $composer2.changed(targetMessagePreview) ? 8388608 : 4194304;
        } else {
            i = 4;
        }
        if (($changed1 & 100663296) == 0) {
            $dirty1 |= $composer2.changedInstance(function8) ? 67108864 : 33554432;
        }
        if (($changed1 & 805306368) == 0) {
            $dirty1 |= $composer2.changed(targetSessionId) ? 536870912 : 268435456;
        }
        int $dirty7 = $dirty1;
        if (($changed2 & 6) == 0) {
            $dirty4 |= $composer2.changed(modelBindingForPreselect) ? i : 2;
        }
        if (($changed2 & 48) == 0) {
            $dirty4 |= $composer2.changed(modelDisplay) ? 32 : 16;
        }
        if (($changed2 & 384) == 0) {
            $dirty4 |= $composer2.changedInstance(function9) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        if (($changed2 & 3072) == 0) {
            $dirty4 |= $composer2.changed(thinkingLevel) ? 2048 : 1024;
        }
        if (($changed2 & 24576) == 0) {
            $dirty4 |= $composer2.changedInstance(function10) ? 16384 : 8192;
        }
        if ((196608 & $changed2) == 0) {
            $dirty4 |= $composer2.changed(startDateMs) ? 131072 : 65536;
        }
        if ((1572864 & $changed2) == 0) {
            $dirty4 |= $composer2.changedInstance(function11) ? 1048576 : 524288;
        }
        if ((12582912 & $changed2) == 0) {
            $dirty4 |= $composer2.changed(endDateMs) ? 8388608 : 4194304;
        }
        if ((100663296 & $changed2) == 0) {
            $dirty4 |= $composer2.changedInstance(function12) ? 67108864 : 33554432;
        }
        if ((805306368 & $changed2) == 0) {
            $dirty4 |= $composer2.changed(fixedTriggerText) ? 536870912 : 268435456;
        }
        int $dirty8 = $dirty4;
        if (($changed3 & 6) == 0) {
            $dirty5 |= $composer2.changedInstance(vm) ? 4 : 2;
        }
        if (($changed3 & 48) == 0) {
            $dirty5 |= $composer2.changed(isNew) ? 32 : 16;
        }
        if (($changed3 & 384) == 0) {
            $dirty5 |= $composer2.changed(canRunNow) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        if (($changed3 & 3072) == 0) {
            $dirty5 |= $composer2.changed(canSave) ? 2048 : 1024;
        }
        if (($changed3 & 24576) == 0) {
            $dirty5 |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed3) == 0) {
            $dirty5 |= $composer2.changedInstance(function13) ? 131072 : 65536;
        }
        if ((1572864 & $changed3) == 0) {
            $dirty5 |= $composer2.changedInstance(function14) ? 1048576 : 524288;
        }
        int $dirty9 = $dirty5;
        if ((306783379 & $dirty6) == 306783378 && (306783379 & $dirty7) == 306783378 && (306783379 & $dirty8) == 306783378 && (599187 & $dirty9) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            $dirty6 = $dirty6;
            $dirty2 = $dirty8;
            $dirty3 = $dirty9;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1610390815, $dirty6, $dirty7, "com.openminis.app.ui.scheduled.EditFormBody (ScheduledTaskEditScreen.kt:408)");
            }
            TimePickerState timeState = TimePickerKt.rememberTimePickerState(hour, minute, true, $composer2, (($dirty6 >> 18) & 14) | 384 | (($dirty6 >> 18) & 112), 0);
            Integer numValueOf = Integer.valueOf(timeState.getHour());
            Integer numValueOf2 = Integer.valueOf(timeState.getMinute());
            $composer2.startReplaceGroup(242909319);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            boolean invalid$iv10 = (($dirty6 & 234881024) == 67108864) | $composer2.changedInstance(timeState);
            Object it$iv13 = $composer2.rememberedValue();
            if (invalid$iv10 || it$iv13 == Composer.Companion.getEmpty()) {
                Object value$iv8 = (Function2) new ScheduledTaskEditScreenKt$EditFormBody$1$1(function3, timeState, null);
                $composer2.updateRememberedValue(value$iv8);
                it$iv13 = value$iv8;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, numValueOf2, (Function2) it$iv13, $composer2, 0);
            $composer2.startReplaceGroup(242911895);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv14 = $composer2.rememberedValue();
            if (it$iv14 == Composer.Companion.getEmpty()) {
                Object value$iv9 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv9);
                it$iv14 = value$iv9;
            }
            MutableState showSessionPicker$delegate3 = (MutableState) it$iv14;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(242913943);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv15 = $composer2.rememberedValue();
            if (it$iv15 == Composer.Companion.getEmpty()) {
                Object value$iv10 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv10);
                it$iv15 = value$iv10;
            }
            MutableState showMessagePicker$delegate3 = (MutableState) it$iv15;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(242915927);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv16 = $composer2.rememberedValue();
            if (it$iv16 == Composer.Companion.getEmpty()) {
                Object value$iv11 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv11);
                it$iv16 = value$iv11;
            }
            MutableState mutableState = (MutableState) it$iv16;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(242918007);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv17 = $composer2.rememberedValue();
            if (it$iv17 == Composer.Companion.getEmpty()) {
                Object value$iv12 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv12);
                it$iv17 = value$iv12;
            }
            MutableState mutableState2 = (MutableState) it$iv17;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(242919991);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object value$iv13 = $composer2.rememberedValue();
            if (value$iv13 == Composer.Companion.getEmpty()) {
                value$iv13 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv13);
            }
            MutableState showStartPicker$delegate2 = (MutableState) value$iv13;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(242921911);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object value$iv14 = $composer2.rememberedValue();
            if (value$iv14 == Composer.Companion.getEmpty()) {
                value$iv14 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv14);
            }
            MutableState showEndPicker$delegate3 = (MutableState) value$iv14;
            $composer2.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(ScrollKt.verticalScroll$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, (FlingBehavior) null, false, 14, (Object) null), Dp.constructor-impl(16));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(20));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv19 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv19;
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv19;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv10 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv10.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv10.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv10))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv3 >> 6) & 14;
                $composer$iv = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -365036177, "C429@20550L260,438@20849L1897,593@28219L51,595@28385L26,592@28188L323,604@28815L54,607@29038L29,603@28784L381,611@29175L19,613@29204L316,618@29529L159:ScheduledTaskEditScreen.kt#1z5piv");
                OutlinedTextFieldKt.OutlinedTextField(label, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m51getLambda13$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer$iv, (($dirty6 >> 3) & 14) | 1573248 | (($dirty6 >> 3) & 112), 12582912, 0, 8257464);
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                localMap$iv$iv = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv2);
                factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer$iv.createNode(factory$iv$iv$iv3);
                } else {
                    factory$iv$iv$iv3 = factory$iv$iv$iv2;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
                    int i6 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1460742074, "C439@20883L52,439@20870L66,440@20949L29,447@21408L416,447@21341L483:ScheduledTaskEditScreen.kt#1z5piv");
                    SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_target, $composer$iv, 0), $composer$iv, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    List targetOpts = CollectionsKt.listOf(new Pair[]{TuplesKt.to(TargetKind.NEW, Integer.valueOf(R.string.scheduled_task_target_new)), TuplesKt.to(TargetKind.FOLLOW_UP, Integer.valueOf(R.string.scheduled_task_target_followup)), TuplesKt.to(TargetKind.RERUN, Integer.valueOf(R.string.scheduled_task_target_rerun)), TuplesKt.to(TargetKind.AGENT, Integer.valueOf(R.string.scheduled_task_target_agent))});
                    SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(-1811990368, true, new ScheduledTaskEditScreenKt$EditFormBody$2$1$1(targetOpts, targetKind, function6), $composer$iv, 54), $composer$iv, 390, 2);
                    $composer$iv.startReplaceGroup(1199834742);
                    ComposerKt.sourceInformation($composer$iv, "457@21889L29,459@21974L53,461@22163L28,458@21935L275");
                    if (targetKind != TargetKind.NEW) {
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                        String strStringResource7 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_session, $composer$iv, 0);
                        $composer$iv.startReplaceGroup(1199841469);
                        ComposerKt.sourceInformation($composer$iv, "460@22079L52");
                        if (targetSessionTitle == null) {
                            strStringResource6 = StringResources_androidKt.stringResource(R.string.scheduled_task_pick_session, $composer$iv, 0);
                        } else {
                            strStringResource6 = targetSessionTitle;
                        }
                        $composer$iv.endReplaceGroup();
                        $composer$iv.startReplaceGroup(1199844815);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        it$iv12 = $composer$iv.rememberedValue();
                        if (it$iv12 == Composer.Companion.getEmpty()) {
                            showSessionPicker$delegate = showSessionPicker$delegate3;
                            Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda0
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$113$lambda$110$lambda$109(showSessionPicker$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv15);
                            it$iv12 = value$iv15;
                        } else {
                            showSessionPicker$delegate = showSessionPicker$delegate3;
                        }
                        $composer$iv.endReplaceGroup();
                        PickerRow(strStringResource7, strStringResource6, false, (Function0) it$iv12, null, $composer$iv, 3072, 20);
                    } else {
                        showSessionPicker$delegate = showSessionPicker$delegate3;
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(1199847654);
                    ComposerKt.sourceInformation($composer$iv, "465@22291L29,467@22376L53,471@22646L57,466@22337L385");
                    if (targetKind == TargetKind.RERUN) {
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                        String strStringResource8 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_message, $composer$iv, 0);
                        $composer$iv.startReplaceGroup(1199854359);
                        ComposerKt.sourceInformation($composer$iv, "469@22507L52");
                        if (targetMessagePreview == null) {
                            strStringResource5 = StringResources_androidKt.stringResource(R.string.scheduled_task_pick_message, $composer$iv, 0);
                        } else {
                            strStringResource5 = targetMessagePreview;
                        }
                        $composer$iv.endReplaceGroup();
                        if (targetSessionId != null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        $composer$iv.startReplaceGroup(1199860300);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        if (($dirty7 & 1879048192) == 536870912) {
                            invalid$iv9 = true;
                        } else {
                            invalid$iv9 = false;
                        }
                        Object it$iv18 = $composer$iv.rememberedValue();
                        if (!invalid$iv9 || it$iv18 == Composer.Companion.getEmpty()) {
                            showMessagePicker$delegate = showMessagePicker$delegate3;
                            value$iv7 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda2
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$113$lambda$112$lambda$111(targetSessionId, showMessagePicker$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv7);
                        } else {
                            value$iv7 = it$iv18;
                            showMessagePicker$delegate = showMessagePicker$delegate3;
                        }
                        $composer$iv.endReplaceGroup();
                        PickerRow(strStringResource8, strStringResource5, z4, (Function0) value$iv7, null, $composer$iv, 0, 16);
                    } else {
                        showMessagePicker$delegate = showMessagePicker$delegate3;
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.startReplaceGroup(681028038);
                    ComposerKt.sourceInformation($composer$iv, "479@22957L540");
                    if (fixedTriggerText != null) {
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv3 = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv3);
                        factory$iv$iv$iv17 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv3 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv18 = factory$iv$iv$iv17;
                            $composer$iv.createNode(factory$iv$iv$iv18);
                        } else {
                            factory$iv$iv$iv18 = factory$iv$iv$iv17;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv9.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv9))) {
                            $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                            $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv3);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                        int i7 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
                        int i8 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1458689285, "C480@22995L53,480@22982L67,481@23066L29,482@23157L10,482@23112L66,483@23195L29,485@23267L61,486@23372L10,487@23436L11,484@23241L242:ScheduledTaskEditScreen.kt#1z5piv");
                        SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_trigger, $composer$iv, 0), $composer$iv, 0);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                        TextKt.Text--4IGK_g(fixedTriggerText, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyLarge(), $composer$iv, ($dirty8 >> 27) & 14, 0, 65534);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer$iv, 6);
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_trigger_readonly_note, $composer$iv, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(681048004);
                    ComposerKt.sourceInformation($composer$iv, "493@23579L178");
                    if (fixedTriggerText == null) {
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv4 = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv4 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv4 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv4);
                        factory$iv$iv$iv15 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv16 = factory$iv$iv$iv15;
                            $composer$iv.createNode(factory$iv$iv$iv16);
                        } else {
                            factory$iv$iv$iv16 = factory$iv$iv$iv15;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv5, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                            $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                            $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv4);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv4, ComposeUiNode.Companion.getSetModifier());
                        int i9 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
                        int i10 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1458087203, "C494@23613L50,494@23600L64,495@23677L29,496@23719L28:ScheduledTaskEditScreen.kt#1z5piv");
                        SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_time, $composer$iv, 0), $composer$iv, 0);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                        TimePickerKt.TimeInput(timeState, (Modifier) null, (TimePickerColors) null, $composer$iv, 0, 6);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(681057880);
                    ComposerKt.sourceInformation($composer$iv, "500@23821L2310");
                    if (fixedTriggerText == null) {
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv5 = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv5 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv5);
                        factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            $composer$iv.createNode(factory$iv$iv$iv12);
                        } else {
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv5);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv5, ComposeUiNode.Companion.getSetModifier());
                        int i11 = ($changed$iv$iv$iv7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
                        int i12 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1457781047, "C501@23855L52,501@23842L66,502@23921L29,509@24416L410,509@24349L477:ScheduledTaskEditScreen.kt#1z5piv");
                        SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_repeat, $composer$iv, 0), $composer$iv, 0);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                        List options = CollectionsKt.listOf(new Pair[]{TuplesKt.to(ScheduledRepeatMode.ONCE, Integer.valueOf(R.string.scheduled_task_repeat_once)), TuplesKt.to(ScheduledRepeatMode.DAILY, Integer.valueOf(R.string.scheduled_task_repeat_daily)), TuplesKt.to(ScheduledRepeatMode.WEEKDAYS, Integer.valueOf(R.string.scheduled_task_repeat_weekdays)), TuplesKt.to(ScheduledRepeatMode.CUSTOM, Integer.valueOf(R.string.scheduled_task_repeat_custom))});
                        SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(1232374259, true, new ScheduledTaskEditScreenKt$EditFormBody$2$4$1(options, repeatMode, function4), $composer$iv, 54), $composer$iv, 390, 2);
                        $composer$iv.startReplaceGroup(1199931701);
                        ComposerKt.sourceInformation($composer$iv, "519@24903L30,520@24950L1157");
                        if (repeatMode == ScheduledRepeatMode.CUSTOM) {
                            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer$iv, 6);
                            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                            Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                            MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontal, verticalAlignment$iv, $composer$iv, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                            int $changed$iv$iv6 = (54 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                            CompositionLocalMap localMap$iv$iv7 = $composer$iv.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv);
                            factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
                            $changed$iv$iv$iv2 = (($changed$iv$iv6 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                            if (!($composer$iv.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer$iv.startReusableNode();
                            if ($composer$iv.getInserting()) {
                                factory$iv$iv$iv14 = factory$iv$iv$iv13;
                                $composer$iv.createNode(factory$iv$iv$iv14);
                            } else {
                                factory$iv$iv$iv14 = factory$iv$iv$iv13;
                                $composer$iv.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer$iv);
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.Companion.getSetMeasurePolicy());
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                            Function2 block$iv$iv$iv6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                                $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                                $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv6);
                            }
                            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv6, ComposeUiNode.Companion.getSetModifier());
                            int i13 = ($changed$iv$iv$iv2 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            $changed4 = ((54 >> 6) & 112) | 6;
                            $this$EditFormBody_u24lambda_u24144_u24lambda_u24121_u24lambda_u24120 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -814309877, "C:ScheduledTaskEditScreen.kt#1z5piv");
                            days = CollectionsKt.listOf(new Pair[]{TuplesKt.to(2, "Mon"), TuplesKt.to(3, "Tue"), TuplesKt.to(4, "Wed"), TuplesKt.to(5, "Thu"), TuplesKt.to(6, "Fri"), TuplesKt.to(7, "Sat"), TuplesKt.to(1, "Sun")});
                            $composer$iv.startReplaceGroup(666479512);
                            ComposerKt.sourceInformation($composer$iv, "*533@25632L278,539@25948L32,531@25524L543");
                            $this$forEach$iv = days;
                            $i$f$forEach = 0;
                            for (Object element$iv : $this$forEach$iv) {
                                Pair pair = (Pair) element$iv;
                                List days2 = days;
                                final int dow = ((Number) pair.component1()).intValue();
                                Iterable $this$forEach$iv2 = $this$forEach$iv;
                                final String name = (String) pair.component2();
                                int $i$f$forEach2 = $i$f$forEach;
                                int $changed5 = $changed4;
                                int $changed$iv$iv$iv8 = $changed$iv$iv$iv2;
                                boolean zContains = set.contains(Integer.valueOf(dow));
                                $composer$iv.startReplaceGroup(-1022733081);
                                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                                boolean zChangedInstance = $composer2.changedInstance(set) | $composer2.changed(dow);
                                int compositeKeyHash$iv$iv11 = compositeKeyHash$iv$iv7;
                                if (($dirty7 & 896) == 256) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                invalid$iv8 = zChangedInstance | z3;
                                Object it$iv19 = $composer$iv.rememberedValue();
                                if (!invalid$iv8 || it$iv19 == Composer.Companion.getEmpty()) {
                                    value$iv6 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda10
                                        public final Object invoke() {
                                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117(set, function5, dow);
                                        }
                                    };
                                    $composer$iv.updateRememberedValue(value$iv6);
                                } else {
                                    value$iv6 = it$iv19;
                                }
                                $composer$iv.endReplaceGroup();
                                ChipKt.FilterChip(zContains, (Function0) value$iv6, ComposableLambdaKt.rememberComposableLambda(-1655039837, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$2$4$2$1$2
                                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                        invoke((Composer) p1, ((Number) p2).intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer $composer3, int $changed6) {
                                        ComposerKt.sourceInformation($composer3, "C539@25950L28:ScheduledTaskEditScreen.kt#1z5piv");
                                        if (($changed6 & 3) == 2 && $composer3.getSkipping()) {
                                            $composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1655039837, $changed6, -1, "com.openminis.app.ui.scheduled.EditFormBody.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduledTaskEditScreen.kt:539)");
                                        }
                                        TextKt.Text--4IGK_g(name, (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131062);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, $composer$iv, 54), RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24121_u24lambda_u24120, Modifier.Companion, 1.0f, false, 2, (Object) null), false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer$iv, 384, 0, 4080);
                                days = days2;
                                $i$f$forEach = $i$f$forEach2;
                                $this$forEach$iv = $this$forEach$iv2;
                                $changed$iv$iv$iv2 = $changed$iv$iv$iv8;
                                $changed4 = $changed5;
                                compositeKeyHash$iv$iv7 = compositeKeyHash$iv$iv11;
                            }
                            $composer$iv.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer$iv.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        }
                        $composer$iv.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    } else {
                        $composer$iv = $composer$iv;
                        showSessionPicker$delegate = showSessionPicker$delegate;
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(681133618);
                    ComposerKt.sourceInformation($composer$iv, "548@26221L1248");
                    if (fixedTriggerText == null) {
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Modifier modifier$iv6 = Modifier.Companion;
                        Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv6 = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv7 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv6);
                        factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv7 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer$iv.createNode(factory$iv$iv$iv5);
                        } else {
                            factory$iv$iv$iv5 = factory$iv$iv$iv4;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv7 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv7);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.Companion.getSetModifier());
                        int i14 = ($changed$iv$iv$iv9 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope6 = ColumnScopeInstance.INSTANCE;
                        int i15 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1455433169, "C549@26255L59,549@26242L73,550@26328L29,551@26370L1089:ScheduledTaskEditScreen.kt#1z5piv");
                        SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_active_window, $composer$iv, 0), $composer$iv, 0);
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv7 = Modifier.Companion;
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv2, $composer$iv, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv8 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv9 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv7);
                        factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv10 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer$iv.createNode(factory$iv$iv$iv7);
                        } else {
                            factory$iv$iv$iv7 = factory$iv$iv$iv6;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv8 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv8);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.Companion.getSetModifier());
                        int i16 = ($changed$iv$iv$iv10 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        int i17 = ((48 >> 6) & 112) | 6;
                        RowScope $this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24134 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -812998360, "C552@26444L497,561@26958L487:ScheduledTaskEditScreen.kt#1z5piv");
                        Modifier modifier$iv8 = RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24134, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv9 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv8);
                        factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv11 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv9 = factory$iv$iv$iv8;
                            $composer$iv.createNode(factory$iv$iv$iv9);
                        } else {
                            factory$iv$iv$iv9 = factory$iv$iv$iv8;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv10, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv10, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv9 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv9);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv9, ComposeUiNode.Companion.getSetModifier());
                        int i18 = ($changed$iv$iv$iv11 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope = BoxScopeInstance.INSTANCE;
                        int i19 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1639097534, "C554@26534L56,557@26774L26,553@26491L432:ScheduledTaskEditScreen.kt#1z5piv");
                        String strStringResource9 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_start_date, $composer$iv, 0);
                        function15 = function11;
                        if (startDateMs != null) {
                            long it3 = startDateMs.longValue();
                            strDateLabel = dateLabel(it3);
                        } else {
                            strDateLabel = null;
                        }
                        $composer$iv.startReplaceGroup(-1022701501);
                        ComposerKt.sourceInformation($composer$iv, "556@26690L48");
                        if (strDateLabel == null) {
                            $changed$iv$iv$iv = 0;
                            strStringResource3 = StringResources_androidKt.stringResource(R.string.scheduled_task_date_any, $composer$iv, 0);
                        } else {
                            $changed$iv$iv$iv = 0;
                            strStringResource3 = strDateLabel;
                        }
                        $composer$iv.endReplaceGroup();
                        $composer$iv.startReplaceGroup(-1022696789);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        value$iv4 = $composer$iv.rememberedValue();
                        if (value$iv4 == Composer.Companion.getEmpty()) {
                            showStartPicker$delegate = showStartPicker$delegate2;
                            value$iv4 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda12
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$127$lambda$124$lambda$123(showStartPicker$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv4);
                        } else {
                            showStartPicker$delegate = showStartPicker$delegate2;
                        }
                        Function0 function20 = (Function0) value$iv4;
                        $composer$iv.endReplaceGroup();
                        $composer$iv.startReplaceGroup(-1022694767);
                        ComposerKt.sourceInformation($composer$iv, "558@26862L27");
                        if (startDateMs != null) {
                            $composer$iv.startReplaceGroup(-1022693972);
                            ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                            if (($dirty8 & 3670016) == 1048576) {
                                invalid$iv7 = true;
                            } else {
                                invalid$iv7 = false;
                            }
                            it$iv11 = $composer$iv.rememberedValue();
                            if (!invalid$iv7 || it$iv11 == Composer.Companion.getEmpty()) {
                                Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda13
                                    public final Object invoke() {
                                        return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$127$lambda$126$lambda$125(function15);
                                    }
                                };
                                $composer$iv.updateRememberedValue(value$iv16);
                                it$iv11 = value$iv16;
                            }
                            $composer$iv.endReplaceGroup();
                            function18 = (Function0) it$iv11;
                        } else {
                            function18 = null;
                        }
                        $composer$iv.endReplaceGroup();
                        PickerRow(strStringResource9, strStringResource3, false, function20, function18, $composer$iv, 3072, 4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        Modifier modifier$iv9 = RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24134, Modifier.Companion, 1.0f, false, 2, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv2 = Alignment.Companion.getTopStart();
                        MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                        int $changed$iv$iv10 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv11 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv9);
                        factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$iv12 = (($changed$iv$iv10 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv11 = factory$iv$iv$iv10;
                            $composer$iv.createNode(factory$iv$iv$iv11);
                        } else {
                            factory$iv$iv$iv11 = factory$iv$iv$iv10;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv11, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv11, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv10 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv10);
                        }
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv10, ComposeUiNode.Companion.getSetModifier());
                        int i20 = ($changed$iv$iv$iv12 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScope boxScope2 = BoxScopeInstance.INSTANCE;
                        int i21 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1638587956, "C563@27048L54,566@27284L24,562@27005L422:ScheduledTaskEditScreen.kt#1z5piv");
                        String strStringResource10 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_end_date, $composer$iv, 0);
                        if (endDateMs != null) {
                            long it4 = endDateMs.longValue();
                            strDateLabel2 = dateLabel(it4);
                        } else {
                            strDateLabel2 = null;
                        }
                        $composer$iv.startReplaceGroup(-1022685119);
                        ComposerKt.sourceInformation($composer$iv, "565@27200L48");
                        if (strDateLabel2 == null) {
                            i2 = 0;
                            strStringResource4 = StringResources_androidKt.stringResource(R.string.scheduled_task_date_any, $composer$iv, 0);
                        } else {
                            i2 = 0;
                            strStringResource4 = strDateLabel2;
                        }
                        $composer$iv.endReplaceGroup();
                        $composer$iv.startReplaceGroup(-1022680471);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        value$iv5 = $composer$iv.rememberedValue();
                        if (value$iv5 == Composer.Companion.getEmpty()) {
                            showEndPicker$delegate = showEndPicker$delegate3;
                            value$iv5 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda14
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129(showEndPicker$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv5);
                        } else {
                            showEndPicker$delegate = showEndPicker$delegate3;
                        }
                        Function0 function21 = (Function0) value$iv5;
                        $composer$iv.endReplaceGroup();
                        $composer$iv.startReplaceGroup(-1022678515);
                        ComposerKt.sourceInformation($composer$iv, "567@27368L25");
                        if (endDateMs != null) {
                            $composer$iv.startReplaceGroup(-1022677782);
                            ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                            if (($dirty8 & 234881024) == 67108864) {
                                invalid$iv6 = true;
                            } else {
                                invalid$iv6 = false;
                            }
                            it$iv10 = $composer$iv.rememberedValue();
                            if (!invalid$iv6 || it$iv10 == Composer.Companion.getEmpty()) {
                                Object value$iv17 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda15
                                    public final Object invoke() {
                                        return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$133$lambda$132$lambda$131(function12);
                                    }
                                };
                                $composer$iv.updateRememberedValue(value$iv17);
                                it$iv10 = value$iv17;
                            }
                            $composer$iv.endReplaceGroup();
                            function19 = (Function0) it$iv10;
                        } else {
                            function19 = null;
                        }
                        $composer$iv.endReplaceGroup();
                        PickerRow(strStringResource10, strStringResource4, false, function21, function19, $composer$iv, 3072, 4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    } else {
                        function15 = function11;
                        showEndPicker$delegate = showEndPicker$delegate3;
                        showStartPicker$delegate = showStartPicker$delegate2;
                    }
                    $composer$iv.endReplaceGroup();
                    if (needsPrompt) {
                        $composer$iv.startReplaceGroup(-358403015);
                        ComposerKt.sourceInformation($composer$iv, "575@27534L381");
                        OutlinedTextFieldKt.OutlinedTextField(prompt, function2, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m52getLambda14$app_githubDebug(), ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m53getLambda15$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 4, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer$iv, (($dirty6 >> 9) & 14) | 14156160 | (($dirty6 >> 9) & 112), 805306368, 0, 7864120);
                        $composer$iv.endReplaceGroup();
                    } else {
                        $composer$iv.startReplaceGroup(-358001255);
                        ComposerKt.sourceInformation($composer$iv, "585@27967L50,587@28091L11,584@27945L189");
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_rerun_note, $composer$iv, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv, 3072, 0, 131058);
                        $composer$iv.endReplaceGroup();
                    }
                    String strStringResource11 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_model, $composer$iv, 0);
                    $composer$iv.startReplaceGroup(681199641);
                    ComposerKt.sourceInformation($composer$iv, "594@28308L53");
                    if (modelDisplay == null) {
                        strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_task_model_default, $composer$iv, 0);
                    } else {
                        strStringResource = modelDisplay;
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(681202574);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    it$iv = $composer$iv.rememberedValue();
                    if (it$iv == Composer.Companion.getEmpty()) {
                        showModelPicker$delegate = mutableState;
                        Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda16
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$137$lambda$136(showModelPicker$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv18);
                        it$iv = value$iv18;
                    } else {
                        showModelPicker$delegate = mutableState;
                    }
                    Function0 function22 = (Function0) it$iv;
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(681204213);
                    ComposerKt.sourceInformation($composer$iv, "596@28462L27");
                    if (modelDisplay != null) {
                        $composer$iv.startReplaceGroup(681205039);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        $dirty2 = $dirty8;
                        if (($dirty2 & 896) == 256) {
                            invalid$iv5 = true;
                        } else {
                            invalid$iv5 = false;
                        }
                        it$iv9 = $composer$iv.rememberedValue();
                        if (invalid$iv5 || it$iv9 == Composer.Companion.getEmpty()) {
                            Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda17
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$139$lambda$138(function9);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv19);
                            it$iv9 = value$iv19;
                        }
                        $composer$iv.endReplaceGroup();
                        function16 = (Function0) it$iv9;
                    } else {
                        $dirty2 = $dirty8;
                        function16 = null;
                    }
                    $composer$iv.endReplaceGroup();
                    PickerRow(strStringResource11, strStringResource, false, function22, function16, $composer$iv, 3072, 4);
                    String strStringResource12 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_thinking, $composer$iv, 0);
                    $composer$iv.startReplaceGroup(681219255);
                    ComposerKt.sourceInformation($composer$iv, "605@28933L7");
                    if (thinkingLevel == null) {
                        strLocalizedName = null;
                    } else {
                        CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                        Object objConsume = $composer$iv.consume(this_$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        strLocalizedName = ThinkingLevelLocalizedKt.localizedName(thinkingLevel, (Context) objConsume);
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(681218863);
                    ComposerKt.sourceInformation($composer$iv, "606@28961L53");
                    if (strLocalizedName == null) {
                        z = false;
                        strStringResource2 = StringResources_androidKt.stringResource(R.string.scheduled_task_model_default, $composer$iv, 0);
                    } else {
                        z = false;
                        strStringResource2 = strLocalizedName;
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(681223473);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    it$iv2 = $composer$iv.rememberedValue();
                    if (it$iv2 == Composer.Companion.getEmpty()) {
                        showThinkingPicker$delegate = mutableState2;
                        Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda18
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$141$lambda$140(showThinkingPicker$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv20);
                        it$iv2 = value$iv20;
                    } else {
                        showThinkingPicker$delegate = mutableState2;
                    }
                    Function0 function23 = (Function0) it$iv2;
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(681225203);
                    ComposerKt.sourceInformation($composer$iv, "608@29119L24");
                    if (thinkingLevel != null) {
                        $composer$iv.startReplaceGroup(681226060);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        if ((57344 & $dirty2) == 16384) {
                            invalid$iv4 = true;
                        } else {
                            invalid$iv4 = false;
                        }
                        it$iv8 = $composer$iv.rememberedValue();
                        if (!invalid$iv4 || it$iv8 == Composer.Companion.getEmpty()) {
                            Object value$iv21 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda11
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$143$lambda$142(function10);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv21);
                            it$iv8 = value$iv21;
                        }
                        $composer$iv.endReplaceGroup();
                        function17 = (Function0) it$iv8;
                    } else {
                        function17 = null;
                    }
                    $composer$iv.endReplaceGroup();
                    PickerRow(strStringResource12, strStringResource2, false, function23, function17, $composer$iv, 3072, 4);
                    DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer$iv, 0, 7);
                    $dirty3 = $dirty9;
                    MinisButtonKt.MinisOutlinedButton(function0, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), canRunNow, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m54getLambda16$app_githubDebug(), $composer$iv, (($dirty9 >> 12) & 14) | 805306416 | ($dirty3 & 896), 504);
                    MinisButtonKt.MinisButton(function13, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), canSave, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m55getLambda17$app_githubDebug(), $composer$iv, (($dirty3 >> 15) & 14) | 805306416 | (($dirty3 >> 3) & 896), 504);
                    $composer$iv.startReplaceGroup(681244857);
                    ComposerKt.sourceInformation($composer$iv, "624@29870L11,624@29820L68,622@29723L289");
                    if (!isNew) {
                        MinisButtonKt.MinisOutlinedButton(function14, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getError-0d7_KjU(), 0L, 0L, $composer$iv, ButtonDefaults.$stable << 12, 13), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m56getLambda18$app_githubDebug(), $composer$iv, (($dirty3 >> 18) & 14) | 805306416, 492);
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2 = $composer2;
                    $composer2.startReplaceGroup(243234780);
                    ComposerKt.sourceInformation($composer2, "631@30108L29,631@30139L88,631@30067L160");
                    if (EditFormBody$lambda$92(showSessionPicker$delegate)) {
                        $composer2.startReplaceGroup(243236978);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        it$iv7 = $composer2.rememberedValue();
                        if (it$iv7 == Composer.Companion.getEmpty()) {
                            showSessionPicker$delegate2 = showSessionPicker$delegate;
                            Object value$iv22 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda22
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$146$lambda$145(showSessionPicker$delegate2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv22);
                            it$iv7 = value$iv22;
                        } else {
                            showSessionPicker$delegate2 = showSessionPicker$delegate;
                        }
                        Function0 function24 = (Function0) it$iv7;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(243238029);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        if (($dirty7 & 3670016) == 1048576) {
                            invalid$iv3 = true;
                        } else {
                            invalid$iv3 = false;
                        }
                        Object it$iv20 = $composer2.rememberedValue();
                        if (!invalid$iv3 || it$iv20 == Composer.Companion.getEmpty()) {
                            value$iv3 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda33
                                public final Object invoke(Object obj2, Object obj3) {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$148$lambda$147(function7, showSessionPicker$delegate2, (String) obj2, (String) obj3);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv3);
                        } else {
                            value$iv3 = it$iv20;
                        }
                        $composer2.endReplaceGroup();
                        SessionPickerDialog(vm, function24, (Function2) value$iv3, $composer2, ($dirty3 & 14) | 48);
                    } else {
                        showSessionPicker$delegate2 = showSessionPicker$delegate;
                    }
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(243241368);
                    ComposerKt.sourceInformation($composer2, "636@30368L29,636@30399L92,636@30298L193");
                    if (EditFormBody$lambda$95(showMessagePicker$delegate) || targetSessionId == null) {
                        showMessagePicker$delegate2 = showMessagePicker$delegate;
                    } else {
                        $composer2.startReplaceGroup(243245298);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        Object value$iv23 = $composer2.rememberedValue();
                        if (value$iv23 == Composer.Companion.getEmpty()) {
                            showMessagePicker$delegate2 = showMessagePicker$delegate;
                            value$iv23 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda36
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$150$lambda$149(showMessagePicker$delegate2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv23);
                        } else {
                            showMessagePicker$delegate2 = showMessagePicker$delegate;
                        }
                        Function0 function25 = (Function0) value$iv23;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(243246353);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        boolean invalid$iv11 = ($dirty7 & 234881024) == 67108864;
                        Object it$iv21 = $composer2.rememberedValue();
                        if (invalid$iv11 || it$iv21 == Composer.Companion.getEmpty()) {
                            value$iv2 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda37
                                public final Object invoke(Object obj2, Object obj3) {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$152$lambda$151(function8, showMessagePicker$delegate2, (String) obj2, (String) obj3);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = it$iv21;
                        }
                        $composer2.endReplaceGroup();
                        MessagePickerDialog(vm, targetSessionId, function25, (Function2) value$iv2, $composer2, ($dirty3 & 14) | 384 | (($dirty7 >> 24) & 112));
                    }
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(243264690);
                    ComposerKt.sourceInformation($composer2, "654@31533L30,654@31565L1044,654@31497L1112");
                    if (EditFormBody$lambda$101(showThinkingPicker$delegate)) {
                        $composer2.startReplaceGroup(243282579);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        value$iv = $composer2.rememberedValue();
                        if (value$iv == Composer.Companion.getEmpty()) {
                            value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda38
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$154$lambda$153(showThinkingPicker$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv);
                        }
                        $composer2.endReplaceGroup();
                        ModalBottomSheetKt.ModalBottomSheet-dYc4hso((Function0) value$iv, (Modifier) null, (SheetState) null, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-761527409, true, new AnonymousClass8(thinkingLevel, function10, showThinkingPicker$delegate), $composer2, 54), $composer2, 6, 384, 4094);
                    }
                    $composer2.endReplaceGroup();
                    ProviderRepository providerRepo = vm.getProviderRepository();
                    $composer2.startReplaceGroup(243322278);
                    ComposerKt.sourceInformation($composer2, "686@33265L16,687@33360L74,690@33513L73,723@35068L225,728@35328L469,737@35827L273,743@36126L27,716@34754L1410");
                    if (!EditFormBody$lambda$98(showModelPicker$delegate) && providerRepo != null) {
                        final State cfg$delegate = SnapshotStateKt.collectAsState(providerRepo.getConfig(), (CoroutineContext) null, $composer2, 0, 1);
                        $composer2.startReplaceGroup(243341087);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        boolean invalid$iv12 = $composer2.changed(cfg$delegate);
                        Object it$iv22 = $composer2.rememberedValue();
                        if (invalid$iv12 || it$iv22 == Composer.Companion.getEmpty()) {
                            Object value$iv24 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda39
                                public final Object invoke(Object obj2) {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$158$lambda$157(cfg$delegate, (String) obj2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv24);
                            it$iv22 = value$iv24;
                        }
                        final Function1 entryById = (Function1) it$iv22;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(243345982);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        boolean invalid$iv13 = $composer2.changed(cfg$delegate);
                        Object it$iv23 = $composer2.rememberedValue();
                        if (invalid$iv13 || it$iv23 == Composer.Companion.getEmpty()) {
                            Object value$iv25 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda40
                                public final Object invoke(Object obj2) {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$161$lambda$160(cfg$delegate, (String) obj2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv25);
                            it$iv23 = value$iv25;
                        }
                        final Function1 groupById = (Function1) it$iv23;
                        $composer2.endReplaceGroup();
                        Ref.ObjectRef preselectGroupId = new Ref.ObjectRef();
                        Ref.ObjectRef preselectEntryId = new Ref.ObjectRef();
                        if (modelBindingForPreselect != null) {
                            try {
                                Result.Companion companion = Result.Companion;
                                try {
                                    obj = Result.constructor-impl(new JSONObject(modelBindingForPreselect));
                                } catch (Throwable th) {
                                    th = th;
                                    Result.Companion companion2 = Result.Companion;
                                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            if (Result.isFailure-impl(obj)) {
                                obj = null;
                            }
                            parsed = (JSONObject) obj;
                        } else {
                            parsed = null;
                        }
                        String ptype = parsed != null ? parsed.optString("type") : null;
                        if (Intrinsics.areEqual(ptype, "group")) {
                            it = parsed.optString("groupId");
                            Intrinsics.checkNotNull(it);
                            if (!Boolean.valueOf(it.length() > 0).booleanValue()) {
                                it = null;
                            }
                        } else {
                            it = modelBindingForPreselect == null ? EditFormBody$lambda$155(cfg$delegate).getDefaultPrimaryGroupId() : null;
                        }
                        preselectGroupId.element = it;
                        if (Intrinsics.areEqual(ptype, "entry")) {
                            it2 = parsed.optString("entryId");
                            Intrinsics.checkNotNull(it2);
                            if (!Boolean.valueOf(it2.length() > 0).booleanValue()) {
                                it2 = null;
                            }
                        } else {
                            it2 = null;
                        }
                        preselectEntryId.element = it2;
                        Unit unit = Unit.INSTANCE;
                        List modelGroups = EditFormBody$lambda$155(cfg$delegate).getModelGroups();
                        String str = (String) preselectGroupId.element;
                        String str2 = (String) preselectEntryId.element;
                        String defaultPrimaryGroupId = EditFormBody$lambda$155(cfg$delegate).getDefaultPrimaryGroupId();
                        ProviderConfig providerConfigEditFormBody$lambda$155 = EditFormBody$lambda$155(cfg$delegate);
                        $composer2.startReplaceGroup(243395894);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        boolean invalid$iv14 = $composer2.changed(groupById) | (($dirty2 & 896) == 256);
                        Object it$iv24 = $composer2.rememberedValue();
                        if (invalid$iv14 || it$iv24 == Composer.Companion.getEmpty()) {
                            Object value$iv26 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda41
                                public final Object invoke(Object obj2) {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$168$lambda$167(groupById, function9, showModelPicker$delegate, (String) obj2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv26);
                            it$iv24 = value$iv26;
                        }
                        Function1 function26 = (Function1) it$iv24;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(243404458);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        boolean invalid$iv15 = $composer2.changed(entryById) | (($dirty2 & 896) == 256);
                        Object it$iv25 = $composer2.rememberedValue();
                        if (invalid$iv15 || it$iv25 == Composer.Companion.getEmpty()) {
                            Object value$iv27 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda1
                                public final Object invoke(Object obj2, Object obj3) {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$170$lambda$169(entryById, function9, showModelPicker$delegate, (String) obj2, (String) obj3);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv27);
                            it$iv25 = value$iv27;
                        }
                        Function2 function27 = (Function2) it$iv25;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(243420230);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        boolean invalid$iv16 = $composer2.changed(entryById) | (($dirty2 & 896) == 256);
                        Object it$iv26 = $composer2.rememberedValue();
                        if (invalid$iv16 || it$iv26 == Composer.Companion.getEmpty()) {
                            Object value$iv28 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda3
                                public final Object invoke(Object obj2) {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$172$lambda$171(entryById, function9, showModelPicker$delegate, (String) obj2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv28);
                            it$iv26 = value$iv28;
                        }
                        Function1 function28 = (Function1) it$iv26;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(243429552);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        Object it$iv27 = $composer2.rememberedValue();
                        if (it$iv27 == Composer.Companion.getEmpty()) {
                            Object value$iv29 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda4
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$174$lambda$173(showModelPicker$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv29);
                            it$iv27 = value$iv29;
                        }
                        $composer2.endReplaceGroup();
                        ChatModelPickerSheetKt.ModelPickerSheet(modelGroups, str, str2, defaultPrimaryGroupId, providerConfigEditFormBody$lambda$155, providerRepo, function26, function27, function28, (Function0) it$iv27, (Function0) null, (Function1) null, $composer2, 805306368, 0, 3072);
                    }
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(243431277);
                    ComposerKt.sourceInformation($composer2, "747@36254L27,747@36283L70,747@36206L147");
                    if (EditFormBody$lambda$104(showStartPicker$delegate)) {
                        $composer2.startReplaceGroup(243433648);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        it$iv5 = $composer2.rememberedValue();
                        if (it$iv5 == Composer.Companion.getEmpty()) {
                            Object value$iv30 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda5
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$176$lambda$175(showStartPicker$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv30);
                            it$iv5 = value$iv30;
                        }
                        Function0 function29 = (Function0) it$iv5;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(243434619);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        if ((3670016 & $dirty2) == 1048576) {
                            invalid$iv2 = true;
                        } else {
                            invalid$iv2 = false;
                        }
                        it$iv6 = $composer2.rememberedValue();
                        if (invalid$iv2 || it$iv6 == Composer.Companion.getEmpty()) {
                            Object value$iv31 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda6
                                public final Object invoke(Object obj2) {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$178$lambda$177(function15, showStartPicker$delegate, ((Long) obj2).longValue());
                                }
                            };
                            $composer2.updateRememberedValue(value$iv31);
                            it$iv6 = value$iv31;
                        }
                        $composer2.endReplaceGroup();
                        DateDialog(startDateMs, function29, (Function1) it$iv6, $composer2, (($dirty2 >> 15) & 14) | 48);
                    }
                    $composer2.endReplaceGroup();
                    if (EditFormBody$lambda$107(showEndPicker$delegate)) {
                        $composer2.startReplaceGroup(243439566);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.Companion.getEmpty()) {
                            showEndPicker$delegate2 = showEndPicker$delegate;
                            Object value$iv32 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda7
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$180$lambda$179(showEndPicker$delegate2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv32);
                            it$iv3 = value$iv32;
                        } else {
                            showEndPicker$delegate2 = showEndPicker$delegate;
                        }
                        Function0 function30 = (Function0) it$iv3;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(243440471);
                        ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        if ((234881024 & $dirty2) == 67108864) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv = z2;
                        it$iv4 = $composer2.rememberedValue();
                        if (invalid$iv || it$iv4 == Composer.Companion.getEmpty()) {
                            Object value$iv33 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda8
                                public final Object invoke(Object obj2) {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$182$lambda$181(function12, showEndPicker$delegate2, ((Long) obj2).longValue());
                                }
                            };
                            $composer2.updateRememberedValue(value$iv33);
                            it$iv4 = value$iv33;
                        }
                        $composer2.endReplaceGroup();
                        DateDialog(endDateMs, function30, (Function1) it$iv4, $composer2, (($dirty2 >> 21) & 14) | 48);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i22 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope7 = ColumnScopeInstance.INSTANCE;
                int i23 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1460742074, "C439@20883L52,439@20870L66,440@20949L29,447@21408L416,447@21341L483:ScheduledTaskEditScreen.kt#1z5piv");
                SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_target, $composer$iv, 0), $composer$iv, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                List targetOpts2 = CollectionsKt.listOf(new Pair[]{TuplesKt.to(TargetKind.NEW, Integer.valueOf(R.string.scheduled_task_target_new)), TuplesKt.to(TargetKind.FOLLOW_UP, Integer.valueOf(R.string.scheduled_task_target_followup)), TuplesKt.to(TargetKind.RERUN, Integer.valueOf(R.string.scheduled_task_target_rerun)), TuplesKt.to(TargetKind.AGENT, Integer.valueOf(R.string.scheduled_task_target_agent))});
                SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(-1811990368, true, new ScheduledTaskEditScreenKt$EditFormBody$2$1$1(targetOpts2, targetKind, function6), $composer$iv, 54), $composer$iv, 390, 2);
                $composer$iv.startReplaceGroup(1199834742);
                ComposerKt.sourceInformation($composer$iv, "457@21889L29,459@21974L53,461@22163L28,458@21935L275");
                if (targetKind != TargetKind.NEW) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    String strStringResource13 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_session, $composer$iv, 0);
                    $composer$iv.startReplaceGroup(1199841469);
                    ComposerKt.sourceInformation($composer$iv, "460@22079L52");
                    if (targetSessionTitle == null) {
                        strStringResource6 = StringResources_androidKt.stringResource(R.string.scheduled_task_pick_session, $composer$iv, 0);
                    } else {
                        strStringResource6 = targetSessionTitle;
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(1199844815);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    it$iv12 = $composer$iv.rememberedValue();
                    if (it$iv12 == Composer.Companion.getEmpty()) {
                        showSessionPicker$delegate = showSessionPicker$delegate3;
                        Object value$iv110 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$113$lambda$110$lambda$109(showSessionPicker$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv110);
                        it$iv12 = value$iv110;
                    } else {
                        showSessionPicker$delegate = showSessionPicker$delegate3;
                    }
                    $composer$iv.endReplaceGroup();
                    PickerRow(strStringResource13, strStringResource6, false, (Function0) it$iv12, null, $composer$iv, 3072, 20);
                } else {
                    showSessionPicker$delegate = showSessionPicker$delegate3;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(1199847654);
                ComposerKt.sourceInformation($composer$iv, "465@22291L29,467@22376L53,471@22646L57,466@22337L385");
                if (targetKind == TargetKind.RERUN) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    String strStringResource14 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_message, $composer$iv, 0);
                    $composer$iv.startReplaceGroup(1199854359);
                    ComposerKt.sourceInformation($composer$iv, "469@22507L52");
                    if (targetMessagePreview == null) {
                        strStringResource5 = StringResources_androidKt.stringResource(R.string.scheduled_task_pick_message, $composer$iv, 0);
                    } else {
                        strStringResource5 = targetMessagePreview;
                    }
                    $composer$iv.endReplaceGroup();
                    if (targetSessionId != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    $composer$iv.startReplaceGroup(1199860300);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if (($dirty7 & 1879048192) == 536870912) {
                        invalid$iv9 = true;
                    } else {
                        invalid$iv9 = false;
                    }
                    Object it$iv110 = $composer$iv.rememberedValue();
                    if (invalid$iv9) {
                    }
                    showMessagePicker$delegate = showMessagePicker$delegate3;
                    value$iv7 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$113$lambda$112$lambda$111(targetSessionId, showMessagePicker$delegate);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv7);
                    $composer$iv.endReplaceGroup();
                    PickerRow(strStringResource14, strStringResource5, z4, (Function0) value$iv7, null, $composer$iv, 0, 16);
                } else {
                    showMessagePicker$delegate = showMessagePicker$delegate3;
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.startReplaceGroup(681028038);
                ComposerKt.sourceInformation($composer$iv, "479@22957L540");
                if (fixedTriggerText != null) {
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv10 = Modifier.Companion;
                    Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv7 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv12 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv11 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv10);
                    factory$iv$iv$iv17 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv13 = (($changed$iv$iv11 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv18 = factory$iv$iv$iv17;
                        $composer$iv.createNode(factory$iv$iv$iv18);
                    } else {
                        factory$iv$iv$iv18 = factory$iv$iv$iv17;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv12, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv12, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv11 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                    $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv11);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv11, ComposeUiNode.Companion.getSetModifier());
                    int i24 = ($changed$iv$iv$iv13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope8 = ColumnScopeInstance.INSTANCE;
                    int i25 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1458689285, "C480@22995L53,480@22982L67,481@23066L29,482@23157L10,482@23112L66,483@23195L29,485@23267L61,486@23372L10,487@23436L11,484@23241L242:ScheduledTaskEditScreen.kt#1z5piv");
                    SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_trigger, $composer$iv, 0), $composer$iv, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    TextKt.Text--4IGK_g(fixedTriggerText, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyLarge(), $composer$iv, ($dirty8 >> 27) & 14, 0, 65534);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer$iv, 6);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_trigger_readonly_note, $composer$iv, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681048004);
                ComposerKt.sourceInformation($composer$iv, "493@23579L178");
                if (fixedTriggerText == null) {
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv11 = Modifier.Companion;
                    Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv8 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv12 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv13 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv11);
                    factory$iv$iv$iv15 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv14 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv16 = factory$iv$iv$iv15;
                        $composer$iv.createNode(factory$iv$iv$iv16);
                    } else {
                        factory$iv$iv$iv16 = factory$iv$iv$iv15;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv13, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv13, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv12 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                    $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv12);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv12, ComposeUiNode.Companion.getSetModifier());
                    int i26 = ($changed$iv$iv$iv14 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope9 = ColumnScopeInstance.INSTANCE;
                    int i110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1458087203, "C494@23613L50,494@23600L64,495@23677L29,496@23719L28:ScheduledTaskEditScreen.kt#1z5piv");
                    SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_time, $composer$iv, 0), $composer$iv, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    TimePickerKt.TimeInput(timeState, (Modifier) null, (TimePickerColors) null, $composer$iv, 0, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681057880);
                ComposerKt.sourceInformation($composer$iv, "500@23821L2310");
                if (fixedTriggerText == null) {
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv12 = Modifier.Companion;
                    Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv9 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv13 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv14 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv12);
                    factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv15 = (($changed$iv$iv13 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        $composer$iv.createNode(factory$iv$iv$iv12);
                    } else {
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv14, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv14, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv13 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv13);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv13, ComposeUiNode.Companion.getSetModifier());
                    int i111 = ($changed$iv$iv$iv15 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope10 = ColumnScopeInstance.INSTANCE;
                    int i112 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1457781047, "C501@23855L52,501@23842L66,502@23921L29,509@24416L410,509@24349L477:ScheduledTaskEditScreen.kt#1z5piv");
                    SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_repeat, $composer$iv, 0), $composer$iv, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    List options2 = CollectionsKt.listOf(new Pair[]{TuplesKt.to(ScheduledRepeatMode.ONCE, Integer.valueOf(R.string.scheduled_task_repeat_once)), TuplesKt.to(ScheduledRepeatMode.DAILY, Integer.valueOf(R.string.scheduled_task_repeat_daily)), TuplesKt.to(ScheduledRepeatMode.WEEKDAYS, Integer.valueOf(R.string.scheduled_task_repeat_weekdays)), TuplesKt.to(ScheduledRepeatMode.CUSTOM, Integer.valueOf(R.string.scheduled_task_repeat_custom))});
                    SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(1232374259, true, new ScheduledTaskEditScreenKt$EditFormBody$2$4$1(options2, repeatMode, function4), $composer$iv, 54), $composer$iv, 390, 2);
                    $composer$iv.startReplaceGroup(1199931701);
                    ComposerKt.sourceInformation($composer$iv, "519@24903L30,520@24950L1157");
                    if (repeatMode == ScheduledRepeatMode.CUSTOM) {
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer$iv, 6);
                        Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                        Modifier modifier$iv$iv2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv3 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontal2, verticalAlignment$iv3, $composer$iv, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv14 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv15 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv2);
                        factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
                        $changed$iv$iv$iv2 = (($changed$iv$iv14 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv14 = factory$iv$iv$iv13;
                            $composer$iv.createNode(factory$iv$iv$iv14);
                        } else {
                            factory$iv$iv$iv14 = factory$iv$iv$iv13;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv15, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv15, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv14 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                        $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv14);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv14, ComposeUiNode.Companion.getSetModifier());
                        int i113 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        $changed4 = ((54 >> 6) & 112) | 6;
                        $this$EditFormBody_u24lambda_u24144_u24lambda_u24121_u24lambda_u24120 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -814309877, "C:ScheduledTaskEditScreen.kt#1z5piv");
                        days = CollectionsKt.listOf(new Pair[]{TuplesKt.to(2, "Mon"), TuplesKt.to(3, "Tue"), TuplesKt.to(4, "Wed"), TuplesKt.to(5, "Thu"), TuplesKt.to(6, "Fri"), TuplesKt.to(7, "Sat"), TuplesKt.to(1, "Sun")});
                        $composer$iv.startReplaceGroup(666479512);
                        ComposerKt.sourceInformation($composer$iv, "*533@25632L278,539@25948L32,531@25524L543");
                        $this$forEach$iv = days;
                        $i$f$forEach = 0;
                        while (r47.hasNext()) {
                            Pair pair2 = (Pair) element$iv;
                            List days3 = days;
                            final int dow2 = ((Number) pair2.component1()).intValue();
                            Iterable $this$forEach$iv3 = $this$forEach$iv;
                            final String name2 = (String) pair2.component2();
                            int $i$f$forEach3 = $i$f$forEach;
                            int $changed6 = $changed4;
                            int $changed$iv$iv$iv16 = $changed$iv$iv$iv2;
                            boolean zContains2 = set.contains(Integer.valueOf(dow2));
                            $composer$iv.startReplaceGroup(-1022733081);
                            ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                            boolean zChangedInstance2 = $composer2.changedInstance(set) | $composer2.changed(dow2);
                            int compositeKeyHash$iv$iv12 = compositeKeyHash$iv$iv7;
                            if (($dirty7 & 896) == 256) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            invalid$iv8 = zChangedInstance2 | z3;
                            Object it$iv111 = $composer$iv.rememberedValue();
                            if (invalid$iv8) {
                            }
                            value$iv6 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda10
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117(set, function5, dow2);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv6);
                            $composer$iv.endReplaceGroup();
                            ChipKt.FilterChip(zContains2, (Function0) value$iv6, ComposableLambdaKt.rememberComposableLambda(-1655039837, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$2$4$2$1$2
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed7) {
                                    ComposerKt.sourceInformation($composer3, "C539@25950L28:ScheduledTaskEditScreen.kt#1z5piv");
                                    if (($changed7 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1655039837, $changed7, -1, "com.openminis.app.ui.scheduled.EditFormBody.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduledTaskEditScreen.kt:539)");
                                    }
                                    TextKt.Text--4IGK_g(name2, (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131062);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer$iv, 54), RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24121_u24lambda_u24120, Modifier.Companion, 1.0f, false, 2, (Object) null), false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer$iv, 384, 0, 4080);
                            days = days3;
                            $i$f$forEach = $i$f$forEach3;
                            $this$forEach$iv = $this$forEach$iv3;
                            $changed$iv$iv$iv2 = $changed$iv$iv$iv16;
                            $changed4 = $changed6;
                            compositeKeyHash$iv$iv7 = compositeKeyHash$iv$iv12;
                        }
                        $composer$iv.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                } else {
                    $composer$iv = $composer$iv;
                    showSessionPicker$delegate = showSessionPicker$delegate;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681133618);
                ComposerKt.sourceInformation($composer$iv, "548@26221L1248");
                if (fixedTriggerText == null) {
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv13 = Modifier.Companion;
                    Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv10 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv16 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv15 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv16 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv13);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv17 = (($changed$iv$iv15 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer$iv.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv16, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv16, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv15 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv15);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv15, ComposeUiNode.Companion.getSetModifier());
                    int i114 = ($changed$iv$iv$iv17 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope11 = ColumnScopeInstance.INSTANCE;
                    int i115 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1455433169, "C549@26255L59,549@26242L73,550@26328L29,551@26370L1089:ScheduledTaskEditScreen.kt#1z5piv");
                    SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_active_window, $composer$iv, 0), $composer$iv, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv14 = Modifier.Companion;
                    Alignment.Vertical verticalAlignment$iv4 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv4, $composer$iv, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv16 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv17 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv14);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv18 = (($changed$iv$iv16 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer$iv.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv17, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv17, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv16 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv16);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv16, ComposeUiNode.Companion.getSetModifier());
                    int i116 = ($changed$iv$iv$iv18 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i117 = ((48 >> 6) & 112) | 6;
                    RowScope $this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24135 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -812998360, "C552@26444L497,561@26958L487:ScheduledTaskEditScreen.kt#1z5piv");
                    Modifier modifier$iv15 = RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24135, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv3 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv18 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv17 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv18 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv15);
                    factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv19 = (($changed$iv$iv17 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer$iv.createNode(factory$iv$iv$iv9);
                    } else {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv18, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv18, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv17 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv17);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv17, ComposeUiNode.Companion.getSetModifier());
                    int i118 = ($changed$iv$iv$iv19 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope3 = BoxScopeInstance.INSTANCE;
                    int i119 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1639097534, "C554@26534L56,557@26774L26,553@26491L432:ScheduledTaskEditScreen.kt#1z5piv");
                    String strStringResource15 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_start_date, $composer$iv, 0);
                    function15 = function11;
                    if (startDateMs != null) {
                        long it5 = startDateMs.longValue();
                        strDateLabel = dateLabel(it5);
                    } else {
                        strDateLabel = null;
                    }
                    $composer$iv.startReplaceGroup(-1022701501);
                    ComposerKt.sourceInformation($composer$iv, "556@26690L48");
                    if (strDateLabel == null) {
                        $changed$iv$iv$iv = 0;
                        strStringResource3 = StringResources_androidKt.stringResource(R.string.scheduled_task_date_any, $composer$iv, 0);
                    } else {
                        $changed$iv$iv$iv = 0;
                        strStringResource3 = strDateLabel;
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(-1022696789);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    value$iv4 = $composer$iv.rememberedValue();
                    if (value$iv4 == Composer.Companion.getEmpty()) {
                        showStartPicker$delegate = showStartPicker$delegate2;
                        value$iv4 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda12
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$127$lambda$124$lambda$123(showStartPicker$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv4);
                    } else {
                        showStartPicker$delegate = showStartPicker$delegate2;
                    }
                    Function0 function210 = (Function0) value$iv4;
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(-1022694767);
                    ComposerKt.sourceInformation($composer$iv, "558@26862L27");
                    if (startDateMs != null) {
                        $composer$iv.startReplaceGroup(-1022693972);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        if (($dirty8 & 3670016) == 1048576) {
                            invalid$iv7 = true;
                        } else {
                            invalid$iv7 = false;
                        }
                        it$iv11 = $composer$iv.rememberedValue();
                        if (!invalid$iv7) {
                        }
                        Object value$iv111 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda13
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$127$lambda$126$lambda$125(function15);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv111);
                        it$iv11 = value$iv111;
                        $composer$iv.endReplaceGroup();
                        function18 = (Function0) it$iv11;
                    } else {
                        function18 = null;
                    }
                    $composer$iv.endReplaceGroup();
                    PickerRow(strStringResource15, strStringResource3, false, function210, function18, $composer$iv, 3072, 4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    Modifier modifier$iv16 = RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24135, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv4 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv19 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                    int $changed$iv$iv18 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv19 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv16);
                    factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv110 = (($changed$iv$iv18 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv11 = factory$iv$iv$iv10;
                        $composer$iv.createNode(factory$iv$iv$iv11);
                    } else {
                        factory$iv$iv$iv11 = factory$iv$iv$iv10;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv19, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv19, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv18 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv18);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv18, ComposeUiNode.Companion.getSetModifier());
                    int i27 = ($changed$iv$iv$iv110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope4 = BoxScopeInstance.INSTANCE;
                    int i28 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1638587956, "C563@27048L54,566@27284L24,562@27005L422:ScheduledTaskEditScreen.kt#1z5piv");
                    String strStringResource16 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_end_date, $composer$iv, 0);
                    if (endDateMs != null) {
                        long it6 = endDateMs.longValue();
                        strDateLabel2 = dateLabel(it6);
                    } else {
                        strDateLabel2 = null;
                    }
                    $composer$iv.startReplaceGroup(-1022685119);
                    ComposerKt.sourceInformation($composer$iv, "565@27200L48");
                    if (strDateLabel2 == null) {
                        i2 = 0;
                        strStringResource4 = StringResources_androidKt.stringResource(R.string.scheduled_task_date_any, $composer$iv, 0);
                    } else {
                        i2 = 0;
                        strStringResource4 = strDateLabel2;
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(-1022680471);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    value$iv5 = $composer$iv.rememberedValue();
                    if (value$iv5 == Composer.Companion.getEmpty()) {
                        showEndPicker$delegate = showEndPicker$delegate3;
                        value$iv5 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda14
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129(showEndPicker$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv5);
                    } else {
                        showEndPicker$delegate = showEndPicker$delegate3;
                    }
                    Function0 function211 = (Function0) value$iv5;
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(-1022678515);
                    ComposerKt.sourceInformation($composer$iv, "567@27368L25");
                    if (endDateMs != null) {
                        $composer$iv.startReplaceGroup(-1022677782);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        if (($dirty8 & 234881024) == 67108864) {
                            invalid$iv6 = true;
                        } else {
                            invalid$iv6 = false;
                        }
                        it$iv10 = $composer$iv.rememberedValue();
                        if (!invalid$iv6) {
                        }
                        Object value$iv112 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda15
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$133$lambda$132$lambda$131(function12);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv112);
                        it$iv10 = value$iv112;
                        $composer$iv.endReplaceGroup();
                        function19 = (Function0) it$iv10;
                    } else {
                        function19 = null;
                    }
                    $composer$iv.endReplaceGroup();
                    PickerRow(strStringResource16, strStringResource4, false, function211, function19, $composer$iv, 3072, 4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                } else {
                    function15 = function11;
                    showEndPicker$delegate = showEndPicker$delegate3;
                    showStartPicker$delegate = showStartPicker$delegate2;
                }
                $composer$iv.endReplaceGroup();
                if (needsPrompt) {
                    $composer$iv.startReplaceGroup(-358403015);
                    ComposerKt.sourceInformation($composer$iv, "575@27534L381");
                    OutlinedTextFieldKt.OutlinedTextField(prompt, function2, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m52getLambda14$app_githubDebug(), ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m53getLambda15$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 4, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer$iv, (($dirty6 >> 9) & 14) | 14156160 | (($dirty6 >> 9) & 112), 805306368, 0, 7864120);
                    $composer$iv.endReplaceGroup();
                } else {
                    $composer$iv.startReplaceGroup(-358001255);
                    ComposerKt.sourceInformation($composer$iv, "585@27967L50,587@28091L11,584@27945L189");
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_rerun_note, $composer$iv, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv, 3072, 0, 131058);
                    $composer$iv.endReplaceGroup();
                }
                String strStringResource17 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_model, $composer$iv, 0);
                $composer$iv.startReplaceGroup(681199641);
                ComposerKt.sourceInformation($composer$iv, "594@28308L53");
                if (modelDisplay == null) {
                    strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_task_model_default, $composer$iv, 0);
                } else {
                    strStringResource = modelDisplay;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681202574);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                it$iv = $composer$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    showModelPicker$delegate = mutableState;
                    Object value$iv113 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$137$lambda$136(showModelPicker$delegate);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv113);
                    it$iv = value$iv113;
                } else {
                    showModelPicker$delegate = mutableState;
                }
                Function0 function212 = (Function0) it$iv;
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681204213);
                ComposerKt.sourceInformation($composer$iv, "596@28462L27");
                if (modelDisplay != null) {
                    $composer$iv.startReplaceGroup(681205039);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    $dirty2 = $dirty8;
                    if (($dirty2 & 896) == 256) {
                        invalid$iv5 = true;
                    } else {
                        invalid$iv5 = false;
                    }
                    it$iv9 = $composer$iv.rememberedValue();
                    if (invalid$iv5) {
                        Object value$iv114 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda17
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$139$lambda$138(function9);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv114);
                        it$iv9 = value$iv114;
                    } else {
                        Object value$iv115 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda17
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$139$lambda$138(function9);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv115);
                        it$iv9 = value$iv115;
                    }
                    $composer$iv.endReplaceGroup();
                    function16 = (Function0) it$iv9;
                } else {
                    $dirty2 = $dirty8;
                    function16 = null;
                }
                $composer$iv.endReplaceGroup();
                PickerRow(strStringResource17, strStringResource, false, function212, function16, $composer$iv, 3072, 4);
                String strStringResource18 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_thinking, $composer$iv, 0);
                $composer$iv.startReplaceGroup(681219255);
                ComposerKt.sourceInformation($composer$iv, "605@28933L7");
                if (thinkingLevel == null) {
                    strLocalizedName = null;
                } else {
                    CompositionLocal this_$iv2 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = $composer$iv.consume(this_$iv2);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    strLocalizedName = ThinkingLevelLocalizedKt.localizedName(thinkingLevel, (Context) objConsume2);
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681218863);
                ComposerKt.sourceInformation($composer$iv, "606@28961L53");
                if (strLocalizedName == null) {
                    z = false;
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.scheduled_task_model_default, $composer$iv, 0);
                } else {
                    z = false;
                    strStringResource2 = strLocalizedName;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681223473);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                it$iv2 = $composer$iv.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    showThinkingPicker$delegate = mutableState2;
                    Object value$iv210 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda18
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$141$lambda$140(showThinkingPicker$delegate);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv210);
                    it$iv2 = value$iv210;
                } else {
                    showThinkingPicker$delegate = mutableState2;
                }
                Function0 function213 = (Function0) it$iv2;
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681225203);
                ComposerKt.sourceInformation($composer$iv, "608@29119L24");
                if (thinkingLevel != null) {
                    $composer$iv.startReplaceGroup(681226060);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if ((57344 & $dirty2) == 16384) {
                        invalid$iv4 = true;
                    } else {
                        invalid$iv4 = false;
                    }
                    it$iv8 = $composer$iv.rememberedValue();
                    if (!invalid$iv4) {
                    }
                    Object value$iv211 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$143$lambda$142(function10);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv211);
                    it$iv8 = value$iv211;
                    $composer$iv.endReplaceGroup();
                    function17 = (Function0) it$iv8;
                } else {
                    function17 = null;
                }
                $composer$iv.endReplaceGroup();
                PickerRow(strStringResource18, strStringResource2, false, function213, function17, $composer$iv, 3072, 4);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer$iv, 0, 7);
                $dirty3 = $dirty9;
                MinisButtonKt.MinisOutlinedButton(function0, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), canRunNow, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m54getLambda16$app_githubDebug(), $composer$iv, (($dirty9 >> 12) & 14) | 805306416 | ($dirty3 & 896), 504);
                MinisButtonKt.MinisButton(function13, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), canSave, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m55getLambda17$app_githubDebug(), $composer$iv, (($dirty3 >> 15) & 14) | 805306416 | (($dirty3 >> 3) & 896), 504);
                $composer$iv.startReplaceGroup(681244857);
                ComposerKt.sourceInformation($composer$iv, "624@29870L11,624@29820L68,622@29723L289");
                if (!isNew) {
                    MinisButtonKt.MinisOutlinedButton(function14, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getError-0d7_KjU(), 0L, 0L, $composer$iv, ButtonDefaults.$stable << 12, 13), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m56getLambda18$app_githubDebug(), $composer$iv, (($dirty3 >> 18) & 14) | 805306416, 492);
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2 = $composer2;
                $composer2.startReplaceGroup(243234780);
                ComposerKt.sourceInformation($composer2, "631@30108L29,631@30139L88,631@30067L160");
                if (EditFormBody$lambda$92(showSessionPicker$delegate)) {
                    $composer2.startReplaceGroup(243236978);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        showSessionPicker$delegate2 = showSessionPicker$delegate;
                        Object value$iv212 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda22
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$146$lambda$145(showSessionPicker$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv212);
                        it$iv7 = value$iv212;
                    } else {
                        showSessionPicker$delegate2 = showSessionPicker$delegate;
                    }
                    Function0 function214 = (Function0) it$iv7;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(243238029);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if (($dirty7 & 3670016) == 1048576) {
                        invalid$iv3 = true;
                    } else {
                        invalid$iv3 = false;
                    }
                    Object it$iv28 = $composer2.rememberedValue();
                    if (invalid$iv3) {
                    }
                    value$iv3 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda33
                        public final Object invoke(Object obj2, Object obj3) {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$148$lambda$147(function7, showSessionPicker$delegate2, (String) obj2, (String) obj3);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    $composer2.endReplaceGroup();
                    SessionPickerDialog(vm, function214, (Function2) value$iv3, $composer2, ($dirty3 & 14) | 48);
                } else {
                    showSessionPicker$delegate2 = showSessionPicker$delegate;
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(243241368);
                ComposerKt.sourceInformation($composer2, "636@30368L29,636@30399L92,636@30298L193");
                if (EditFormBody$lambda$95(showMessagePicker$delegate)) {
                    showMessagePicker$delegate2 = showMessagePicker$delegate;
                } else {
                    showMessagePicker$delegate2 = showMessagePicker$delegate;
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(243264690);
                ComposerKt.sourceInformation($composer2, "654@31533L30,654@31565L1044,654@31497L1112");
                if (EditFormBody$lambda$101(showThinkingPicker$delegate)) {
                    $composer2.startReplaceGroup(243282579);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    value$iv = $composer2.rememberedValue();
                    if (value$iv == Composer.Companion.getEmpty()) {
                        value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda38
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$154$lambda$153(showThinkingPicker$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                    }
                    $composer2.endReplaceGroup();
                    ModalBottomSheetKt.ModalBottomSheet-dYc4hso((Function0) value$iv, (Modifier) null, (SheetState) null, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-761527409, true, new AnonymousClass8(thinkingLevel, function10, showThinkingPicker$delegate), $composer2, 54), $composer2, 6, 384, 4094);
                }
                $composer2.endReplaceGroup();
                ProviderRepository providerRepo2 = vm.getProviderRepository();
                $composer2.startReplaceGroup(243322278);
                ComposerKt.sourceInformation($composer2, "686@33265L16,687@33360L74,690@33513L73,723@35068L225,728@35328L469,737@35827L273,743@36126L27,716@34754L1410");
                if (!EditFormBody$lambda$98(showModelPicker$delegate)) {
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(243431277);
                ComposerKt.sourceInformation($composer2, "747@36254L27,747@36283L70,747@36206L147");
                if (EditFormBody$lambda$104(showStartPicker$delegate)) {
                    $composer2.startReplaceGroup(243433648);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv34 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$176$lambda$175(showStartPicker$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv34);
                        it$iv5 = value$iv34;
                    }
                    Function0 function215 = (Function0) it$iv5;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(243434619);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if ((3670016 & $dirty2) == 1048576) {
                        invalid$iv2 = true;
                    } else {
                        invalid$iv2 = false;
                    }
                    it$iv6 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv35 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj2) {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$178$lambda$177(function15, showStartPicker$delegate, ((Long) obj2).longValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv35);
                        it$iv6 = value$iv35;
                    } else {
                        Object value$iv36 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj2) {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$178$lambda$177(function15, showStartPicker$delegate, ((Long) obj2).longValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv36);
                        it$iv6 = value$iv36;
                    }
                    $composer2.endReplaceGroup();
                    DateDialog(startDateMs, function215, (Function1) it$iv6, $composer2, (($dirty2 >> 15) & 14) | 48);
                }
                $composer2.endReplaceGroup();
                if (EditFormBody$lambda$107(showEndPicker$delegate)) {
                    $composer2.startReplaceGroup(243439566);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        showEndPicker$delegate2 = showEndPicker$delegate;
                        Object value$iv37 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda7
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$180$lambda$179(showEndPicker$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv37);
                        it$iv3 = value$iv37;
                    } else {
                        showEndPicker$delegate2 = showEndPicker$delegate;
                    }
                    Function0 function31 = (Function0) it$iv3;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(243440471);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if ((234881024 & $dirty2) == 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv38 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda8
                            public final Object invoke(Object obj2) {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$182$lambda$181(function12, showEndPicker$delegate2, ((Long) obj2).longValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv38);
                        it$iv4 = value$iv38;
                    } else {
                        Object value$iv39 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda8
                            public final Object invoke(Object obj2) {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$182$lambda$181(function12, showEndPicker$delegate2, ((Long) obj2).longValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv39);
                        it$iv4 = value$iv39;
                    }
                    $composer2.endReplaceGroup();
                    DateDialog(endDateMs, function31, (Function1) it$iv4, $composer2, (($dirty2 >> 21) & 14) | 48);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv10.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv10));
            $this$Layout_u24lambda_u240$iv$iv10.apply(Integer.valueOf(compositeKeyHash$iv$iv10), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv10, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i29 = ($changed$iv$iv$iv3 >> 6) & 14;
            $composer$iv = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope12 = ColumnScopeInstance.INSTANCE;
            int i30 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -365036177, "C429@20550L260,438@20849L1897,593@28219L51,595@28385L26,592@28188L323,604@28815L54,607@29038L29,603@28784L381,611@29175L19,613@29204L316,618@29529L159:ScheduledTaskEditScreen.kt#1z5piv");
            OutlinedTextFieldKt.OutlinedTextField(label, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m51getLambda13$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer$iv, (($dirty6 >> 3) & 14) | 1573248 | (($dirty6 >> 3) & 112), 12582912, 0, 8257464);
            ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv17 = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv11 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv20 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv19 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
            localMap$iv$iv = $composer$iv.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv17);
            factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv20 = (($changed$iv$iv19 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer$iv.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer$iv.startReusableNode();
            if ($composer$iv.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer$iv.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv2;
                $composer$iv.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv20, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv19 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
                int i210 = ($changed$iv$iv$iv20 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope13 = ColumnScopeInstance.INSTANCE;
                int i211 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1460742074, "C439@20883L52,439@20870L66,440@20949L29,447@21408L416,447@21341L483:ScheduledTaskEditScreen.kt#1z5piv");
                SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_target, $composer$iv, 0), $composer$iv, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                List targetOpts3 = CollectionsKt.listOf(new Pair[]{TuplesKt.to(TargetKind.NEW, Integer.valueOf(R.string.scheduled_task_target_new)), TuplesKt.to(TargetKind.FOLLOW_UP, Integer.valueOf(R.string.scheduled_task_target_followup)), TuplesKt.to(TargetKind.RERUN, Integer.valueOf(R.string.scheduled_task_target_rerun)), TuplesKt.to(TargetKind.AGENT, Integer.valueOf(R.string.scheduled_task_target_agent))});
                SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(-1811990368, true, new ScheduledTaskEditScreenKt$EditFormBody$2$1$1(targetOpts3, targetKind, function6), $composer$iv, 54), $composer$iv, 390, 2);
                $composer$iv.startReplaceGroup(1199834742);
                ComposerKt.sourceInformation($composer$iv, "457@21889L29,459@21974L53,461@22163L28,458@21935L275");
                if (targetKind != TargetKind.NEW) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    String strStringResource19 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_session, $composer$iv, 0);
                    $composer$iv.startReplaceGroup(1199841469);
                    ComposerKt.sourceInformation($composer$iv, "460@22079L52");
                    if (targetSessionTitle == null) {
                        strStringResource6 = StringResources_androidKt.stringResource(R.string.scheduled_task_pick_session, $composer$iv, 0);
                    } else {
                        strStringResource6 = targetSessionTitle;
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(1199844815);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    it$iv12 = $composer$iv.rememberedValue();
                    if (it$iv12 == Composer.Companion.getEmpty()) {
                        showSessionPicker$delegate = showSessionPicker$delegate3;
                        Object value$iv116 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda0
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$113$lambda$110$lambda$109(showSessionPicker$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv116);
                        it$iv12 = value$iv116;
                    } else {
                        showSessionPicker$delegate = showSessionPicker$delegate3;
                    }
                    $composer$iv.endReplaceGroup();
                    PickerRow(strStringResource19, strStringResource6, false, (Function0) it$iv12, null, $composer$iv, 3072, 20);
                } else {
                    showSessionPicker$delegate = showSessionPicker$delegate3;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(1199847654);
                ComposerKt.sourceInformation($composer$iv, "465@22291L29,467@22376L53,471@22646L57,466@22337L385");
                if (targetKind == TargetKind.RERUN) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    String strStringResource110 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_message, $composer$iv, 0);
                    $composer$iv.startReplaceGroup(1199854359);
                    ComposerKt.sourceInformation($composer$iv, "469@22507L52");
                    if (targetMessagePreview == null) {
                        strStringResource5 = StringResources_androidKt.stringResource(R.string.scheduled_task_pick_message, $composer$iv, 0);
                    } else {
                        strStringResource5 = targetMessagePreview;
                    }
                    $composer$iv.endReplaceGroup();
                    if (targetSessionId != null) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    $composer$iv.startReplaceGroup(1199860300);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if (($dirty7 & 1879048192) == 536870912) {
                        invalid$iv9 = true;
                    } else {
                        invalid$iv9 = false;
                    }
                    Object it$iv112 = $composer$iv.rememberedValue();
                    if (invalid$iv9) {
                    }
                    showMessagePicker$delegate = showMessagePicker$delegate3;
                    value$iv7 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$113$lambda$112$lambda$111(targetSessionId, showMessagePicker$delegate);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv7);
                    $composer$iv.endReplaceGroup();
                    PickerRow(strStringResource110, strStringResource5, z4, (Function0) value$iv7, null, $composer$iv, 0, 16);
                } else {
                    showMessagePicker$delegate = showMessagePicker$delegate3;
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.startReplaceGroup(681028038);
                ComposerKt.sourceInformation($composer$iv, "479@22957L540");
                if (fixedTriggerText != null) {
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv18 = Modifier.Companion;
                    Arrangement.Vertical verticalArrangement$iv12 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv12 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv12, horizontalAlignment$iv12, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv110 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv110 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv18);
                    factory$iv$iv$iv17 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv111 = (($changed$iv$iv110 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv18 = factory$iv$iv$iv17;
                        $composer$iv.createNode(factory$iv$iv$iv18);
                    } else {
                        factory$iv$iv$iv18 = factory$iv$iv$iv17;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv110, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                    $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv110);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv110, ComposeUiNode.Companion.getSetModifier());
                    int i212 = ($changed$iv$iv$iv111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope14 = ColumnScopeInstance.INSTANCE;
                    int i213 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1458689285, "C480@22995L53,480@22982L67,481@23066L29,482@23157L10,482@23112L66,483@23195L29,485@23267L61,486@23372L10,487@23436L11,484@23241L242:ScheduledTaskEditScreen.kt#1z5piv");
                    SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_trigger, $composer$iv, 0), $composer$iv, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    TextKt.Text--4IGK_g(fixedTriggerText, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyLarge(), $composer$iv, ($dirty8 >> 27) & 14, 0, 65534);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer$iv, 6);
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_trigger_readonly_note, $composer$iv, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681048004);
                ComposerKt.sourceInformation($composer$iv, "493@23579L178");
                if (fixedTriggerText == null) {
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv19 = Modifier.Companion;
                    Arrangement.Vertical verticalArrangement$iv13 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv13 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv13, horizontalAlignment$iv13, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv111 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv111 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv19);
                    factory$iv$iv$iv15 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv112 = (($changed$iv$iv111 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv16 = factory$iv$iv$iv15;
                        $composer$iv.createNode(factory$iv$iv$iv16);
                    } else {
                        factory$iv$iv$iv16 = factory$iv$iv$iv15;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                    $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv111);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv111, ComposeUiNode.Companion.getSetModifier());
                    int i214 = ($changed$iv$iv$iv112 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope15 = ColumnScopeInstance.INSTANCE;
                    int i1110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1458087203, "C494@23613L50,494@23600L64,495@23677L29,496@23719L28:ScheduledTaskEditScreen.kt#1z5piv");
                    SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_time, $composer$iv, 0), $composer$iv, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    TimePickerKt.TimeInput(timeState, (Modifier) null, (TimePickerColors) null, $composer$iv, 0, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681057880);
                ComposerKt.sourceInformation($composer$iv, "500@23821L2310");
                if (fixedTriggerText == null) {
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv110 = Modifier.Companion;
                    Arrangement.Vertical verticalArrangement$iv14 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv14 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv14, horizontalAlignment$iv14, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv112 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv112 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv110);
                    factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv113 = (($changed$iv$iv112 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        $composer$iv.createNode(factory$iv$iv$iv12);
                    } else {
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv112, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv112);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv112, ComposeUiNode.Companion.getSetModifier());
                    int i1111 = ($changed$iv$iv$iv113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope16 = ColumnScopeInstance.INSTANCE;
                    int i1112 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1457781047, "C501@23855L52,501@23842L66,502@23921L29,509@24416L410,509@24349L477:ScheduledTaskEditScreen.kt#1z5piv");
                    SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_repeat, $composer$iv, 0), $composer$iv, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    List options3 = CollectionsKt.listOf(new Pair[]{TuplesKt.to(ScheduledRepeatMode.ONCE, Integer.valueOf(R.string.scheduled_task_repeat_once)), TuplesKt.to(ScheduledRepeatMode.DAILY, Integer.valueOf(R.string.scheduled_task_repeat_daily)), TuplesKt.to(ScheduledRepeatMode.WEEKDAYS, Integer.valueOf(R.string.scheduled_task_repeat_weekdays)), TuplesKt.to(ScheduledRepeatMode.CUSTOM, Integer.valueOf(R.string.scheduled_task_repeat_custom))});
                    SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(1232374259, true, new ScheduledTaskEditScreenKt$EditFormBody$2$4$1(options3, repeatMode, function4), $composer$iv, 54), $composer$iv, 390, 2);
                    $composer$iv.startReplaceGroup(1199931701);
                    ComposerKt.sourceInformation($composer$iv, "519@24903L30,520@24950L1157");
                    if (repeatMode == ScheduledRepeatMode.CUSTOM) {
                        SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer$iv, 6);
                        Arrangement.Horizontal horizontal3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                        Modifier modifier$iv$iv3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv5 = Alignment.Companion.getTop();
                        MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(horizontal3, verticalAlignment$iv5, $composer$iv, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv113 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                        CompositionLocalMap localMap$iv$iv113 = $composer$iv.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv3);
                        factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
                        $changed$iv$iv$iv2 = (($changed$iv$iv113 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                        if (!($composer$iv.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer$iv.startReusableNode();
                        if ($composer$iv.getInserting()) {
                            factory$iv$iv$iv14 = factory$iv$iv$iv13;
                            $composer$iv.createNode(factory$iv$iv$iv14);
                        } else {
                            factory$iv$iv$iv14 = factory$iv$iv$iv13;
                            $composer$iv.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer$iv);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv113, ComposeUiNode.Companion.getSetMeasurePolicy());
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                        Function2 block$iv$iv$iv113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                        $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv113);
                        Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv113, ComposeUiNode.Companion.getSetModifier());
                        int i1113 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        $changed4 = ((54 >> 6) & 112) | 6;
                        $this$EditFormBody_u24lambda_u24144_u24lambda_u24121_u24lambda_u24120 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -814309877, "C:ScheduledTaskEditScreen.kt#1z5piv");
                        days = CollectionsKt.listOf(new Pair[]{TuplesKt.to(2, "Mon"), TuplesKt.to(3, "Tue"), TuplesKt.to(4, "Wed"), TuplesKt.to(5, "Thu"), TuplesKt.to(6, "Fri"), TuplesKt.to(7, "Sat"), TuplesKt.to(1, "Sun")});
                        $composer$iv.startReplaceGroup(666479512);
                        ComposerKt.sourceInformation($composer$iv, "*533@25632L278,539@25948L32,531@25524L543");
                        $this$forEach$iv = days;
                        $i$f$forEach = 0;
                        while (r47.hasNext()) {
                            Pair pair3 = (Pair) element$iv;
                            List days4 = days;
                            final int dow3 = ((Number) pair3.component1()).intValue();
                            Iterable $this$forEach$iv4 = $this$forEach$iv;
                            final String name3 = (String) pair3.component2();
                            int $i$f$forEach4 = $i$f$forEach;
                            int $changed7 = $changed4;
                            int $changed$iv$iv$iv114 = $changed$iv$iv$iv2;
                            boolean zContains3 = set.contains(Integer.valueOf(dow3));
                            $composer$iv.startReplaceGroup(-1022733081);
                            ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                            boolean zChangedInstance3 = $composer2.changedInstance(set) | $composer2.changed(dow3);
                            int compositeKeyHash$iv$iv13 = compositeKeyHash$iv$iv7;
                            if (($dirty7 & 896) == 256) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            invalid$iv8 = zChangedInstance3 | z3;
                            Object it$iv113 = $composer$iv.rememberedValue();
                            if (invalid$iv8) {
                            }
                            value$iv6 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda10
                                public final Object invoke() {
                                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117(set, function5, dow3);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv6);
                            $composer$iv.endReplaceGroup();
                            ChipKt.FilterChip(zContains3, (Function0) value$iv6, ComposableLambdaKt.rememberComposableLambda(-1655039837, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$2$4$2$1$2
                                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                    invoke((Composer) p1, ((Number) p2).intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed8) {
                                    ComposerKt.sourceInformation($composer3, "C539@25950L28:ScheduledTaskEditScreen.kt#1z5piv");
                                    if (($changed8 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1655039837, $changed8, -1, "com.openminis.app.ui.scheduled.EditFormBody.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduledTaskEditScreen.kt:539)");
                                    }
                                    TextKt.Text--4IGK_g(name3, (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131062);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, $composer$iv, 54), RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24121_u24lambda_u24120, Modifier.Companion, 1.0f, false, 2, (Object) null), false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer$iv, 384, 0, 4080);
                            days = days4;
                            $i$f$forEach = $i$f$forEach4;
                            $this$forEach$iv = $this$forEach$iv4;
                            $changed$iv$iv$iv2 = $changed$iv$iv$iv114;
                            $changed4 = $changed7;
                            compositeKeyHash$iv$iv7 = compositeKeyHash$iv$iv13;
                        }
                        $composer$iv.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer$iv.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                } else {
                    $composer$iv = $composer$iv;
                    showSessionPicker$delegate = showSessionPicker$delegate;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681133618);
                ComposerKt.sourceInformation($composer$iv, "548@26221L1248");
                if (fixedTriggerText == null) {
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv111 = Modifier.Companion;
                    Arrangement.Vertical verticalArrangement$iv15 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv15 = Alignment.Companion.getStart();
                    MeasurePolicy measurePolicy$iv114 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv15, horizontalAlignment$iv15, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv114 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv114 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv111);
                    factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv115 = (($changed$iv$iv114 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer$iv.createNode(factory$iv$iv$iv5);
                    } else {
                        factory$iv$iv$iv5 = factory$iv$iv$iv4;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv114, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv114);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv114, ComposeUiNode.Companion.getSetModifier());
                    int i1114 = ($changed$iv$iv$iv115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScope columnScope17 = ColumnScopeInstance.INSTANCE;
                    int i1115 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1455433169, "C549@26255L59,549@26242L73,550@26328L29,551@26370L1089:ScheduledTaskEditScreen.kt#1z5piv");
                    SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_active_window, $composer$iv, 0), $composer$iv, 0);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv112 = Modifier.Companion;
                    Alignment.Vertical verticalAlignment$iv6 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv6, $composer$iv, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv115 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv115 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv112);
                    factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv116 = (($changed$iv$iv115 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer$iv.createNode(factory$iv$iv$iv7);
                    } else {
                        factory$iv$iv$iv7 = factory$iv$iv$iv6;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv115, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv115);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv115, ComposeUiNode.Companion.getSetModifier());
                    int i1116 = ($changed$iv$iv$iv116 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i1117 = ((48 >> 6) & 112) | 6;
                    RowScope $this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24136 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -812998360, "C552@26444L497,561@26958L487:ScheduledTaskEditScreen.kt#1z5piv");
                    Modifier modifier$iv113 = RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24136, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv5 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                    int $changed$iv$iv116 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv116 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv113);
                    factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv117 = (($changed$iv$iv116 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer$iv.createNode(factory$iv$iv$iv9);
                    } else {
                        factory$iv$iv$iv9 = factory$iv$iv$iv8;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv116, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv116, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv116 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv116);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv116, ComposeUiNode.Companion.getSetModifier());
                    int i1118 = ($changed$iv$iv$iv117 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope5 = BoxScopeInstance.INSTANCE;
                    int i1119 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1639097534, "C554@26534L56,557@26774L26,553@26491L432:ScheduledTaskEditScreen.kt#1z5piv");
                    String strStringResource111 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_start_date, $composer$iv, 0);
                    function15 = function11;
                    if (startDateMs != null) {
                        long it7 = startDateMs.longValue();
                        strDateLabel = dateLabel(it7);
                    } else {
                        strDateLabel = null;
                    }
                    $composer$iv.startReplaceGroup(-1022701501);
                    ComposerKt.sourceInformation($composer$iv, "556@26690L48");
                    if (strDateLabel == null) {
                        $changed$iv$iv$iv = 0;
                        strStringResource3 = StringResources_androidKt.stringResource(R.string.scheduled_task_date_any, $composer$iv, 0);
                    } else {
                        $changed$iv$iv$iv = 0;
                        strStringResource3 = strDateLabel;
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(-1022696789);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    value$iv4 = $composer$iv.rememberedValue();
                    if (value$iv4 == Composer.Companion.getEmpty()) {
                        showStartPicker$delegate = showStartPicker$delegate2;
                        value$iv4 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda12
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$127$lambda$124$lambda$123(showStartPicker$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv4);
                    } else {
                        showStartPicker$delegate = showStartPicker$delegate2;
                    }
                    Function0 function216 = (Function0) value$iv4;
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(-1022694767);
                    ComposerKt.sourceInformation($composer$iv, "558@26862L27");
                    if (startDateMs != null) {
                        $composer$iv.startReplaceGroup(-1022693972);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        if (($dirty8 & 3670016) == 1048576) {
                            invalid$iv7 = true;
                        } else {
                            invalid$iv7 = false;
                        }
                        it$iv11 = $composer$iv.rememberedValue();
                        if (!invalid$iv7) {
                        }
                        Object value$iv117 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda13
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$127$lambda$126$lambda$125(function15);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv117);
                        it$iv11 = value$iv117;
                        $composer$iv.endReplaceGroup();
                        function18 = (Function0) it$iv11;
                    } else {
                        function18 = null;
                    }
                    $composer$iv.endReplaceGroup();
                    PickerRow(strStringResource111, strStringResource3, false, function216, function18, $composer$iv, 3072, 4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    Modifier modifier$iv114 = RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24136, Modifier.Companion, 1.0f, false, 2, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv6 = Alignment.Companion.getTopStart();
                    MeasurePolicy measurePolicy$iv117 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                    int $changed$iv$iv117 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv117 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv114);
                    factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                    int $changed$iv$iv$iv118 = (($changed$iv$iv117 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv11 = factory$iv$iv$iv10;
                        $composer$iv.createNode(factory$iv$iv$iv11);
                    } else {
                        factory$iv$iv$iv11 = factory$iv$iv$iv10;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv117, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv117, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv117 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv117);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv117, ComposeUiNode.Companion.getSetModifier());
                    int i215 = ($changed$iv$iv$iv118 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScope boxScope6 = BoxScopeInstance.INSTANCE;
                    int i216 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1638587956, "C563@27048L54,566@27284L24,562@27005L422:ScheduledTaskEditScreen.kt#1z5piv");
                    String strStringResource112 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_end_date, $composer$iv, 0);
                    if (endDateMs != null) {
                        long it8 = endDateMs.longValue();
                        strDateLabel2 = dateLabel(it8);
                    } else {
                        strDateLabel2 = null;
                    }
                    $composer$iv.startReplaceGroup(-1022685119);
                    ComposerKt.sourceInformation($composer$iv, "565@27200L48");
                    if (strDateLabel2 == null) {
                        i2 = 0;
                        strStringResource4 = StringResources_androidKt.stringResource(R.string.scheduled_task_date_any, $composer$iv, 0);
                    } else {
                        i2 = 0;
                        strStringResource4 = strDateLabel2;
                    }
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(-1022680471);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    value$iv5 = $composer$iv.rememberedValue();
                    if (value$iv5 == Composer.Companion.getEmpty()) {
                        showEndPicker$delegate = showEndPicker$delegate3;
                        value$iv5 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda14
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129(showEndPicker$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv5);
                    } else {
                        showEndPicker$delegate = showEndPicker$delegate3;
                    }
                    Function0 function217 = (Function0) value$iv5;
                    $composer$iv.endReplaceGroup();
                    $composer$iv.startReplaceGroup(-1022678515);
                    ComposerKt.sourceInformation($composer$iv, "567@27368L25");
                    if (endDateMs != null) {
                        $composer$iv.startReplaceGroup(-1022677782);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        if (($dirty8 & 234881024) == 67108864) {
                            invalid$iv6 = true;
                        } else {
                            invalid$iv6 = false;
                        }
                        it$iv10 = $composer$iv.rememberedValue();
                        if (!invalid$iv6) {
                        }
                        Object value$iv118 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda15
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$133$lambda$132$lambda$131(function12);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv118);
                        it$iv10 = value$iv118;
                        $composer$iv.endReplaceGroup();
                        function19 = (Function0) it$iv10;
                    } else {
                        function19 = null;
                    }
                    $composer$iv.endReplaceGroup();
                    PickerRow(strStringResource112, strStringResource4, false, function217, function19, $composer$iv, 3072, 4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                } else {
                    function15 = function11;
                    showEndPicker$delegate = showEndPicker$delegate3;
                    showStartPicker$delegate = showStartPicker$delegate2;
                }
                $composer$iv.endReplaceGroup();
                if (needsPrompt) {
                    $composer$iv.startReplaceGroup(-358403015);
                    ComposerKt.sourceInformation($composer$iv, "575@27534L381");
                    OutlinedTextFieldKt.OutlinedTextField(prompt, function2, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m52getLambda14$app_githubDebug(), ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m53getLambda15$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 4, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer$iv, (($dirty6 >> 9) & 14) | 14156160 | (($dirty6 >> 9) & 112), 805306368, 0, 7864120);
                    $composer$iv.endReplaceGroup();
                } else {
                    $composer$iv.startReplaceGroup(-358001255);
                    ComposerKt.sourceInformation($composer$iv, "585@27967L50,587@28091L11,584@27945L189");
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_rerun_note, $composer$iv, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv, 3072, 0, 131058);
                    $composer$iv.endReplaceGroup();
                }
                String strStringResource113 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_model, $composer$iv, 0);
                $composer$iv.startReplaceGroup(681199641);
                ComposerKt.sourceInformation($composer$iv, "594@28308L53");
                if (modelDisplay == null) {
                    strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_task_model_default, $composer$iv, 0);
                } else {
                    strStringResource = modelDisplay;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681202574);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                it$iv = $composer$iv.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    showModelPicker$delegate = mutableState;
                    Object value$iv119 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$137$lambda$136(showModelPicker$delegate);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv119);
                    it$iv = value$iv119;
                } else {
                    showModelPicker$delegate = mutableState;
                }
                Function0 function218 = (Function0) it$iv;
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681204213);
                ComposerKt.sourceInformation($composer$iv, "596@28462L27");
                if (modelDisplay != null) {
                    $composer$iv.startReplaceGroup(681205039);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    $dirty2 = $dirty8;
                    if (($dirty2 & 896) == 256) {
                        invalid$iv5 = true;
                    } else {
                        invalid$iv5 = false;
                    }
                    it$iv9 = $composer$iv.rememberedValue();
                    if (invalid$iv5) {
                        Object value$iv1110 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda17
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$139$lambda$138(function9);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv1110);
                        it$iv9 = value$iv1110;
                    } else {
                        Object value$iv1111 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda17
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$139$lambda$138(function9);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv1111);
                        it$iv9 = value$iv1111;
                    }
                    $composer$iv.endReplaceGroup();
                    function16 = (Function0) it$iv9;
                } else {
                    $dirty2 = $dirty8;
                    function16 = null;
                }
                $composer$iv.endReplaceGroup();
                PickerRow(strStringResource113, strStringResource, false, function218, function16, $composer$iv, 3072, 4);
                String strStringResource114 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_thinking, $composer$iv, 0);
                $composer$iv.startReplaceGroup(681219255);
                ComposerKt.sourceInformation($composer$iv, "605@28933L7");
                if (thinkingLevel == null) {
                    strLocalizedName = null;
                } else {
                    CompositionLocal this_$iv3 = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume3 = $composer$iv.consume(this_$iv3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    strLocalizedName = ThinkingLevelLocalizedKt.localizedName(thinkingLevel, (Context) objConsume3);
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681218863);
                ComposerKt.sourceInformation($composer$iv, "606@28961L53");
                if (strLocalizedName == null) {
                    z = false;
                    strStringResource2 = StringResources_androidKt.stringResource(R.string.scheduled_task_model_default, $composer$iv, 0);
                } else {
                    z = false;
                    strStringResource2 = strLocalizedName;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681223473);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                it$iv2 = $composer$iv.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    showThinkingPicker$delegate = mutableState2;
                    Object value$iv213 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda18
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$141$lambda$140(showThinkingPicker$delegate);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv213);
                    it$iv2 = value$iv213;
                } else {
                    showThinkingPicker$delegate = mutableState2;
                }
                Function0 function219 = (Function0) it$iv2;
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(681225203);
                ComposerKt.sourceInformation($composer$iv, "608@29119L24");
                if (thinkingLevel != null) {
                    $composer$iv.startReplaceGroup(681226060);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if ((57344 & $dirty2) == 16384) {
                        invalid$iv4 = true;
                    } else {
                        invalid$iv4 = false;
                    }
                    it$iv8 = $composer$iv.rememberedValue();
                    if (!invalid$iv4) {
                    }
                    Object value$iv214 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda11
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$143$lambda$142(function10);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv214);
                    it$iv8 = value$iv214;
                    $composer$iv.endReplaceGroup();
                    function17 = (Function0) it$iv8;
                } else {
                    function17 = null;
                }
                $composer$iv.endReplaceGroup();
                PickerRow(strStringResource114, strStringResource2, false, function219, function17, $composer$iv, 3072, 4);
                DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer$iv, 0, 7);
                $dirty3 = $dirty9;
                MinisButtonKt.MinisOutlinedButton(function0, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), canRunNow, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m54getLambda16$app_githubDebug(), $composer$iv, (($dirty9 >> 12) & 14) | 805306416 | ($dirty3 & 896), 504);
                MinisButtonKt.MinisButton(function13, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), canSave, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m55getLambda17$app_githubDebug(), $composer$iv, (($dirty3 >> 15) & 14) | 805306416 | (($dirty3 >> 3) & 896), 504);
                $composer$iv.startReplaceGroup(681244857);
                ComposerKt.sourceInformation($composer$iv, "624@29870L11,624@29820L68,622@29723L289");
                if (!isNew) {
                    MinisButtonKt.MinisOutlinedButton(function14, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getError-0d7_KjU(), 0L, 0L, $composer$iv, ButtonDefaults.$stable << 12, 13), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m56getLambda18$app_githubDebug(), $composer$iv, (($dirty3 >> 18) & 14) | 805306416, 492);
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2 = $composer2;
                $composer2.startReplaceGroup(243234780);
                ComposerKt.sourceInformation($composer2, "631@30108L29,631@30139L88,631@30067L160");
                if (EditFormBody$lambda$92(showSessionPicker$delegate)) {
                    $composer2.startReplaceGroup(243236978);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    it$iv7 = $composer2.rememberedValue();
                    if (it$iv7 == Composer.Companion.getEmpty()) {
                        showSessionPicker$delegate2 = showSessionPicker$delegate;
                        Object value$iv215 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda22
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$146$lambda$145(showSessionPicker$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv215);
                        it$iv7 = value$iv215;
                    } else {
                        showSessionPicker$delegate2 = showSessionPicker$delegate;
                    }
                    Function0 function2110 = (Function0) it$iv7;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(243238029);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if (($dirty7 & 3670016) == 1048576) {
                        invalid$iv3 = true;
                    } else {
                        invalid$iv3 = false;
                    }
                    Object it$iv29 = $composer2.rememberedValue();
                    if (invalid$iv3) {
                    }
                    value$iv3 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda33
                        public final Object invoke(Object obj2, Object obj3) {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$148$lambda$147(function7, showSessionPicker$delegate2, (String) obj2, (String) obj3);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    $composer2.endReplaceGroup();
                    SessionPickerDialog(vm, function2110, (Function2) value$iv3, $composer2, ($dirty3 & 14) | 48);
                } else {
                    showSessionPicker$delegate2 = showSessionPicker$delegate;
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(243241368);
                ComposerKt.sourceInformation($composer2, "636@30368L29,636@30399L92,636@30298L193");
                if (EditFormBody$lambda$95(showMessagePicker$delegate)) {
                    showMessagePicker$delegate2 = showMessagePicker$delegate;
                } else {
                    showMessagePicker$delegate2 = showMessagePicker$delegate;
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(243264690);
                ComposerKt.sourceInformation($composer2, "654@31533L30,654@31565L1044,654@31497L1112");
                if (EditFormBody$lambda$101(showThinkingPicker$delegate)) {
                    $composer2.startReplaceGroup(243282579);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    value$iv = $composer2.rememberedValue();
                    if (value$iv == Composer.Companion.getEmpty()) {
                        value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda38
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$154$lambda$153(showThinkingPicker$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                    }
                    $composer2.endReplaceGroup();
                    ModalBottomSheetKt.ModalBottomSheet-dYc4hso((Function0) value$iv, (Modifier) null, (SheetState) null, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-761527409, true, new AnonymousClass8(thinkingLevel, function10, showThinkingPicker$delegate), $composer2, 54), $composer2, 6, 384, 4094);
                }
                $composer2.endReplaceGroup();
                ProviderRepository providerRepo3 = vm.getProviderRepository();
                $composer2.startReplaceGroup(243322278);
                ComposerKt.sourceInformation($composer2, "686@33265L16,687@33360L74,690@33513L73,723@35068L225,728@35328L469,737@35827L273,743@36126L27,716@34754L1410");
                if (!EditFormBody$lambda$98(showModelPicker$delegate)) {
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(243431277);
                ComposerKt.sourceInformation($composer2, "747@36254L27,747@36283L70,747@36206L147");
                if (EditFormBody$lambda$104(showStartPicker$delegate)) {
                    $composer2.startReplaceGroup(243433648);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    it$iv5 = $composer2.rememberedValue();
                    if (it$iv5 == Composer.Companion.getEmpty()) {
                        Object value$iv310 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda5
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$176$lambda$175(showStartPicker$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv310);
                        it$iv5 = value$iv310;
                    }
                    Function0 function2111 = (Function0) it$iv5;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(243434619);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if ((3670016 & $dirty2) == 1048576) {
                        invalid$iv2 = true;
                    } else {
                        invalid$iv2 = false;
                    }
                    it$iv6 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv311 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj2) {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$178$lambda$177(function15, showStartPicker$delegate, ((Long) obj2).longValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv311);
                        it$iv6 = value$iv311;
                    } else {
                        Object value$iv312 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda6
                            public final Object invoke(Object obj2) {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$178$lambda$177(function15, showStartPicker$delegate, ((Long) obj2).longValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv312);
                        it$iv6 = value$iv312;
                    }
                    $composer2.endReplaceGroup();
                    DateDialog(startDateMs, function2111, (Function1) it$iv6, $composer2, (($dirty2 >> 15) & 14) | 48);
                }
                $composer2.endReplaceGroup();
                if (EditFormBody$lambda$107(showEndPicker$delegate)) {
                    $composer2.startReplaceGroup(243439566);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.Companion.getEmpty()) {
                        showEndPicker$delegate2 = showEndPicker$delegate;
                        Object value$iv313 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda7
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$180$lambda$179(showEndPicker$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv313);
                        it$iv3 = value$iv313;
                    } else {
                        showEndPicker$delegate2 = showEndPicker$delegate;
                    }
                    Function0 function32 = (Function0) it$iv3;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(243440471);
                    ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if ((234881024 & $dirty2) == 67108864) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv = z2;
                    it$iv4 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv314 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda8
                            public final Object invoke(Object obj2) {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$182$lambda$181(function12, showEndPicker$delegate2, ((Long) obj2).longValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv314);
                        it$iv4 = value$iv314;
                    } else {
                        Object value$iv315 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda8
                            public final Object invoke(Object obj2) {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$182$lambda$181(function12, showEndPicker$delegate2, ((Long) obj2).longValue());
                            }
                        };
                        $composer2.updateRememberedValue(value$iv315);
                        it$iv4 = value$iv315;
                    }
                    $composer2.endReplaceGroup();
                    DateDialog(endDateMs, function32, (Function1) it$iv4, $composer2, (($dirty2 >> 21) & 14) | 48);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv19);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv19, ComposeUiNode.Companion.getSetModifier());
            int i217 = ($changed$iv$iv$iv20 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope18 = ColumnScopeInstance.INSTANCE;
            int i218 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv, -1460742074, "C439@20883L52,439@20870L66,440@20949L29,447@21408L416,447@21341L483:ScheduledTaskEditScreen.kt#1z5piv");
            SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_target, $composer$iv, 0), $composer$iv, 0);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
            List targetOpts4 = CollectionsKt.listOf(new Pair[]{TuplesKt.to(TargetKind.NEW, Integer.valueOf(R.string.scheduled_task_target_new)), TuplesKt.to(TargetKind.FOLLOW_UP, Integer.valueOf(R.string.scheduled_task_target_followup)), TuplesKt.to(TargetKind.RERUN, Integer.valueOf(R.string.scheduled_task_target_rerun)), TuplesKt.to(TargetKind.AGENT, Integer.valueOf(R.string.scheduled_task_target_agent))});
            SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(-1811990368, true, new ScheduledTaskEditScreenKt$EditFormBody$2$1$1(targetOpts4, targetKind, function6), $composer$iv, 54), $composer$iv, 390, 2);
            $composer$iv.startReplaceGroup(1199834742);
            ComposerKt.sourceInformation($composer$iv, "457@21889L29,459@21974L53,461@22163L28,458@21935L275");
            if (targetKind != TargetKind.NEW) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                String strStringResource115 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_session, $composer$iv, 0);
                $composer$iv.startReplaceGroup(1199841469);
                ComposerKt.sourceInformation($composer$iv, "460@22079L52");
                if (targetSessionTitle == null) {
                    strStringResource6 = StringResources_androidKt.stringResource(R.string.scheduled_task_pick_session, $composer$iv, 0);
                } else {
                    strStringResource6 = targetSessionTitle;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(1199844815);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                it$iv12 = $composer$iv.rememberedValue();
                if (it$iv12 == Composer.Companion.getEmpty()) {
                    showSessionPicker$delegate = showSessionPicker$delegate3;
                    Object value$iv1112 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$113$lambda$110$lambda$109(showSessionPicker$delegate);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv1112);
                    it$iv12 = value$iv1112;
                } else {
                    showSessionPicker$delegate = showSessionPicker$delegate3;
                }
                $composer$iv.endReplaceGroup();
                PickerRow(strStringResource115, strStringResource6, false, (Function0) it$iv12, null, $composer$iv, 3072, 20);
            } else {
                showSessionPicker$delegate = showSessionPicker$delegate3;
            }
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(1199847654);
            ComposerKt.sourceInformation($composer$iv, "465@22291L29,467@22376L53,471@22646L57,466@22337L385");
            if (targetKind == TargetKind.RERUN) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                String strStringResource116 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_message, $composer$iv, 0);
                $composer$iv.startReplaceGroup(1199854359);
                ComposerKt.sourceInformation($composer$iv, "469@22507L52");
                if (targetMessagePreview == null) {
                    strStringResource5 = StringResources_androidKt.stringResource(R.string.scheduled_task_pick_message, $composer$iv, 0);
                } else {
                    strStringResource5 = targetMessagePreview;
                }
                $composer$iv.endReplaceGroup();
                if (targetSessionId != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                $composer$iv.startReplaceGroup(1199860300);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                if (($dirty7 & 1879048192) == 536870912) {
                    invalid$iv9 = true;
                } else {
                    invalid$iv9 = false;
                }
                Object it$iv114 = $composer$iv.rememberedValue();
                if (invalid$iv9) {
                }
                showMessagePicker$delegate = showMessagePicker$delegate3;
                value$iv7 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$113$lambda$112$lambda$111(targetSessionId, showMessagePicker$delegate);
                    }
                };
                $composer$iv.updateRememberedValue(value$iv7);
                $composer$iv.endReplaceGroup();
                PickerRow(strStringResource116, strStringResource5, z4, (Function0) value$iv7, null, $composer$iv, 0, 16);
            } else {
                showMessagePicker$delegate = showMessagePicker$delegate3;
            }
            $composer$iv.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer$iv.startReplaceGroup(681028038);
            ComposerKt.sourceInformation($composer$iv, "479@22957L540");
            if (fixedTriggerText != null) {
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv115 = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv16 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv16 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv118 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv16, horizontalAlignment$iv16, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv118 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv118 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv115);
                factory$iv$iv$iv17 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv119 = (($changed$iv$iv118 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv18 = factory$iv$iv$iv17;
                    $composer$iv.createNode(factory$iv$iv$iv18);
                } else {
                    factory$iv$iv$iv18 = factory$iv$iv$iv17;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv9 = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, measurePolicy$iv118, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, localMap$iv$iv118, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv118 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv9.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv9.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv9));
                $this$Layout_u24lambda_u240$iv$iv9.apply(Integer.valueOf(compositeKeyHash$iv$iv9), block$iv$iv$iv118);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv9, materialized$iv$iv118, ComposeUiNode.Companion.getSetModifier());
                int i219 = ($changed$iv$iv$iv119 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope19 = ColumnScopeInstance.INSTANCE;
                int i2110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1458689285, "C480@22995L53,480@22982L67,481@23066L29,482@23157L10,482@23112L66,483@23195L29,485@23267L61,486@23372L10,487@23436L11,484@23241L242:ScheduledTaskEditScreen.kt#1z5piv");
                SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_trigger, $composer$iv, 0), $composer$iv, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                TextKt.Text--4IGK_g(fixedTriggerText, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodyLarge(), $composer$iv, ($dirty8 >> 27) & 14, 0, 65534);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer$iv, 6);
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_trigger_readonly_note, $composer$iv, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer$iv, MaterialTheme.$stable).getBodySmall(), $composer$iv, 0, 0, 65530);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
            }
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(681048004);
            ComposerKt.sourceInformation($composer$iv, "493@23579L178");
            if (fixedTriggerText == null) {
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv116 = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv17 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv17 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv17, horizontalAlignment$iv17, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv119 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv119 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv116);
                factory$iv$iv$iv15 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1110 = (($changed$iv$iv119 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv16 = factory$iv$iv$iv15;
                    $composer$iv.createNode(factory$iv$iv$iv16);
                } else {
                    factory$iv$iv$iv16 = factory$iv$iv$iv15;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv8 = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv119, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv119, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv119 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv8.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), block$iv$iv$iv119);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv8, materialized$iv$iv119, ComposeUiNode.Companion.getSetModifier());
                int i2111 = ($changed$iv$iv$iv1110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope110 = ColumnScopeInstance.INSTANCE;
                int i11110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1458087203, "C494@23613L50,494@23600L64,495@23677L29,496@23719L28:ScheduledTaskEditScreen.kt#1z5piv");
                SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_time, $composer$iv, 0), $composer$iv, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                TimePickerKt.TimeInput(timeState, (Modifier) null, (TimePickerColors) null, $composer$iv, 0, 6);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
            }
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(681057880);
            ComposerKt.sourceInformation($composer$iv, "500@23821L2310");
            if (fixedTriggerText == null) {
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv117 = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv18 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv18 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv1110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv18, horizontalAlignment$iv18, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv1110 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv1110 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv117);
                factory$iv$iv$iv12 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1111 = (($changed$iv$iv1110 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    $composer$iv.createNode(factory$iv$iv$iv12);
                } else {
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv6 = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv1110, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv1110, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1110 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv6.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), block$iv$iv$iv1110);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv1110, ComposeUiNode.Companion.getSetModifier());
                int i11111 = ($changed$iv$iv$iv1111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope111 = ColumnScopeInstance.INSTANCE;
                int i11112 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1457781047, "C501@23855L52,501@23842L66,502@23921L29,509@24416L410,509@24349L477:ScheduledTaskEditScreen.kt#1z5piv");
                SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_repeat, $composer$iv, 0), $composer$iv, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                List options4 = CollectionsKt.listOf(new Pair[]{TuplesKt.to(ScheduledRepeatMode.ONCE, Integer.valueOf(R.string.scheduled_task_repeat_once)), TuplesKt.to(ScheduledRepeatMode.DAILY, Integer.valueOf(R.string.scheduled_task_repeat_daily)), TuplesKt.to(ScheduledRepeatMode.WEEKDAYS, Integer.valueOf(R.string.scheduled_task_repeat_weekdays)), TuplesKt.to(ScheduledRepeatMode.CUSTOM, Integer.valueOf(R.string.scheduled_task_repeat_custom))});
                SegmentedButtonKt.SingleChoiceSegmentedButtonRow-uFdPcIQ(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, ComposableLambdaKt.rememberComposableLambda(1232374259, true, new ScheduledTaskEditScreenKt$EditFormBody$2$4$1(options4, repeatMode, function4), $composer$iv, 54), $composer$iv, 390, 2);
                $composer$iv.startReplaceGroup(1199931701);
                ComposerKt.sourceInformation($composer$iv, "519@24903L30,520@24950L1157");
                if (repeatMode == ScheduledRepeatMode.CUSTOM) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer$iv, 6);
                    Arrangement.Horizontal horizontal4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6));
                    Modifier modifier$iv$iv4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv7 = Alignment.Companion.getTop();
                    MeasurePolicy measurePolicy$iv1111 = RowKt.rowMeasurePolicy(horizontal4, verticalAlignment$iv7, $composer$iv, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv1111 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                    CompositionLocalMap localMap$iv$iv1111 = $composer$iv.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv$iv4);
                    factory$iv$iv$iv13 = ComposeUiNode.Companion.getConstructor();
                    $changed$iv$iv$iv2 = (($changed$iv$iv1111 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        factory$iv$iv$iv14 = factory$iv$iv$iv13;
                        $composer$iv.createNode(factory$iv$iv$iv14);
                    } else {
                        factory$iv$iv$iv14 = factory$iv$iv$iv13;
                        $composer$iv.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv7 = Updater.constructor-impl($composer$iv);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv1111, ComposeUiNode.Companion.getSetMeasurePolicy());
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv1111, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                    Function2 block$iv$iv$iv1111 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                    $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), block$iv$iv$iv1111);
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv1111, ComposeUiNode.Companion.getSetModifier());
                    int i11113 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    $changed4 = ((54 >> 6) & 112) | 6;
                    $this$EditFormBody_u24lambda_u24144_u24lambda_u24121_u24lambda_u24120 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -814309877, "C:ScheduledTaskEditScreen.kt#1z5piv");
                    days = CollectionsKt.listOf(new Pair[]{TuplesKt.to(2, "Mon"), TuplesKt.to(3, "Tue"), TuplesKt.to(4, "Wed"), TuplesKt.to(5, "Thu"), TuplesKt.to(6, "Fri"), TuplesKt.to(7, "Sat"), TuplesKt.to(1, "Sun")});
                    $composer$iv.startReplaceGroup(666479512);
                    ComposerKt.sourceInformation($composer$iv, "*533@25632L278,539@25948L32,531@25524L543");
                    $this$forEach$iv = days;
                    $i$f$forEach = 0;
                    while (r47.hasNext()) {
                        Pair pair4 = (Pair) element$iv;
                        List days5 = days;
                        final int dow4 = ((Number) pair4.component1()).intValue();
                        Iterable $this$forEach$iv5 = $this$forEach$iv;
                        final String name4 = (String) pair4.component2();
                        int $i$f$forEach5 = $i$f$forEach;
                        int $changed8 = $changed4;
                        int $changed$iv$iv$iv1112 = $changed$iv$iv$iv2;
                        boolean zContains4 = set.contains(Integer.valueOf(dow4));
                        $composer$iv.startReplaceGroup(-1022733081);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        boolean zChangedInstance4 = $composer2.changedInstance(set) | $composer2.changed(dow4);
                        int compositeKeyHash$iv$iv14 = compositeKeyHash$iv$iv7;
                        if (($dirty7 & 896) == 256) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv8 = zChangedInstance4 | z3;
                        Object it$iv115 = $composer$iv.rememberedValue();
                        if (invalid$iv8) {
                        }
                        value$iv6 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda10
                            public final Object invoke() {
                                return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117(set, function5, dow4);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv6);
                        $composer$iv.endReplaceGroup();
                        ChipKt.FilterChip(zContains4, (Function0) value$iv6, ComposableLambdaKt.rememberComposableLambda(-1655039837, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$2$4$2$1$2
                            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                                invoke((Composer) p1, ((Number) p2).intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed9) {
                                ComposerKt.sourceInformation($composer3, "C539@25950L28:ScheduledTaskEditScreen.kt#1z5piv");
                                if (($changed9 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1655039837, $changed9, -1, "com.openminis.app.ui.scheduled.EditFormBody.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ScheduledTaskEditScreen.kt:539)");
                                }
                                TextKt.Text--4IGK_g(name4, (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 3072, 0, 131062);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer$iv, 54), RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24121_u24lambda_u24120, Modifier.Companion, 1.0f, false, 2, (Object) null), false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer$iv, 384, 0, 4080);
                        days = days5;
                        $i$f$forEach = $i$f$forEach5;
                        $this$forEach$iv = $this$forEach$iv5;
                        $changed$iv$iv$iv2 = $changed$iv$iv$iv1112;
                        $changed4 = $changed8;
                        compositeKeyHash$iv$iv7 = compositeKeyHash$iv$iv14;
                    }
                    $composer$iv.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                }
                $composer$iv.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
            } else {
                $composer$iv = $composer$iv;
                showSessionPicker$delegate = showSessionPicker$delegate;
            }
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(681133618);
            ComposerKt.sourceInformation($composer$iv, "548@26221L1248");
            if (fixedTriggerText == null) {
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv118 = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv19 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv19 = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv1112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv19, horizontalAlignment$iv19, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv1112 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv1112 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv118);
                factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1113 = (($changed$iv$iv1112 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer$iv.createNode(factory$iv$iv$iv5);
                } else {
                    factory$iv$iv$iv5 = factory$iv$iv$iv4;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1112, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1112, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1112 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv1112);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1112, ComposeUiNode.Companion.getSetModifier());
                int i11114 = ($changed$iv$iv$iv1113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope112 = ColumnScopeInstance.INSTANCE;
                int i11115 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1455433169, "C549@26255L59,549@26242L73,550@26328L29,551@26370L1089:ScheduledTaskEditScreen.kt#1z5piv");
                SectionLabel(StringResources_androidKt.stringResource(R.string.scheduled_task_field_active_window, $composer$iv, 0), $composer$iv, 0);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer$iv, 6);
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8));
                ComposerKt.sourceInformationMarkerStart($composer$iv, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv119 = Modifier.Companion;
                Alignment.Vertical verticalAlignment$iv8 = Alignment.Companion.getTop();
                MeasurePolicy measurePolicy$iv1113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv8, $composer$iv, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv1113 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv1113 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv119);
                factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1114 = (($changed$iv$iv1113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer$iv.createNode(factory$iv$iv$iv7);
                } else {
                    factory$iv$iv$iv7 = factory$iv$iv$iv6;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1113, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1113, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1113 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv1113);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1113, ComposeUiNode.Companion.getSetModifier());
                int i11116 = ($changed$iv$iv$iv1114 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i11117 = ((48 >> 6) & 112) | 6;
                RowScope $this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24137 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -812998360, "C552@26444L497,561@26958L487:ScheduledTaskEditScreen.kt#1z5piv");
                Modifier modifier$iv1110 = RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24137, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv7 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv1114 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                int $changed$iv$iv1114 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv1114 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv1110);
                factory$iv$iv$iv8 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1115 = (($changed$iv$iv1114 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer$iv.createNode(factory$iv$iv$iv9);
                } else {
                    factory$iv$iv$iv9 = factory$iv$iv$iv8;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1114, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1114, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1114 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), block$iv$iv$iv1114);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1114, ComposeUiNode.Companion.getSetModifier());
                int i11118 = ($changed$iv$iv$iv1115 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope7 = BoxScopeInstance.INSTANCE;
                int i11119 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1639097534, "C554@26534L56,557@26774L26,553@26491L432:ScheduledTaskEditScreen.kt#1z5piv");
                String strStringResource117 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_start_date, $composer$iv, 0);
                function15 = function11;
                if (startDateMs != null) {
                    long it9 = startDateMs.longValue();
                    strDateLabel = dateLabel(it9);
                } else {
                    strDateLabel = null;
                }
                $composer$iv.startReplaceGroup(-1022701501);
                ComposerKt.sourceInformation($composer$iv, "556@26690L48");
                if (strDateLabel == null) {
                    $changed$iv$iv$iv = 0;
                    strStringResource3 = StringResources_androidKt.stringResource(R.string.scheduled_task_date_any, $composer$iv, 0);
                } else {
                    $changed$iv$iv$iv = 0;
                    strStringResource3 = strDateLabel;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(-1022696789);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                value$iv4 = $composer$iv.rememberedValue();
                if (value$iv4 == Composer.Companion.getEmpty()) {
                    showStartPicker$delegate = showStartPicker$delegate2;
                    value$iv4 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$127$lambda$124$lambda$123(showStartPicker$delegate);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv4);
                } else {
                    showStartPicker$delegate = showStartPicker$delegate2;
                }
                Function0 function2112 = (Function0) value$iv4;
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(-1022694767);
                ComposerKt.sourceInformation($composer$iv, "558@26862L27");
                if (startDateMs != null) {
                    $composer$iv.startReplaceGroup(-1022693972);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if (($dirty8 & 3670016) == 1048576) {
                        invalid$iv7 = true;
                    } else {
                        invalid$iv7 = false;
                    }
                    it$iv11 = $composer$iv.rememberedValue();
                    if (!invalid$iv7) {
                    }
                    Object value$iv1113 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$127$lambda$126$lambda$125(function15);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv1113);
                    it$iv11 = value$iv1113;
                    $composer$iv.endReplaceGroup();
                    function18 = (Function0) it$iv11;
                } else {
                    function18 = null;
                }
                $composer$iv.endReplaceGroup();
                PickerRow(strStringResource117, strStringResource3, false, function2112, function18, $composer$iv, 3072, 4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                Modifier modifier$iv1111 = RowScope.weight$default($this$EditFormBody_u24lambda_u24144_u24lambda_u24135_u24lambda_u24137, Modifier.Companion, 1.0f, false, 2, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv8 = Alignment.Companion.getTopStart();
                MeasurePolicy measurePolicy$iv1115 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                int $changed$iv$iv1115 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer$iv, 0));
                CompositionLocalMap localMap$iv$iv1115 = $composer$iv.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer$iv, modifier$iv1111);
                factory$iv$iv$iv10 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv1116 = (($changed$iv$iv1115 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -553112988, (String) r30);
                if (!($composer$iv.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv.startReusableNode();
                if ($composer$iv.getInserting()) {
                    factory$iv$iv$iv11 = factory$iv$iv$iv10;
                    $composer$iv.createNode(factory$iv$iv$iv11);
                } else {
                    factory$iv$iv$iv11 = factory$iv$iv$iv10;
                    $composer$iv.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.constructor-impl($composer$iv);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv1115, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv1115, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv1115 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), block$iv$iv$iv1115);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv1115, ComposeUiNode.Companion.getSetModifier());
                int i2112 = ($changed$iv$iv$iv1116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScope boxScope8 = BoxScopeInstance.INSTANCE;
                int i2113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, -1638587956, "C563@27048L54,566@27284L24,562@27005L422:ScheduledTaskEditScreen.kt#1z5piv");
                String strStringResource118 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_end_date, $composer$iv, 0);
                if (endDateMs != null) {
                    long it10 = endDateMs.longValue();
                    strDateLabel2 = dateLabel(it10);
                } else {
                    strDateLabel2 = null;
                }
                $composer$iv.startReplaceGroup(-1022685119);
                ComposerKt.sourceInformation($composer$iv, "565@27200L48");
                if (strDateLabel2 == null) {
                    i2 = 0;
                    strStringResource4 = StringResources_androidKt.stringResource(R.string.scheduled_task_date_any, $composer$iv, 0);
                } else {
                    i2 = 0;
                    strStringResource4 = strDateLabel2;
                }
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(-1022680471);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                value$iv5 = $composer$iv.rememberedValue();
                if (value$iv5 == Composer.Companion.getEmpty()) {
                    showEndPicker$delegate = showEndPicker$delegate3;
                    value$iv5 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda14
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129(showEndPicker$delegate);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv5);
                } else {
                    showEndPicker$delegate = showEndPicker$delegate3;
                }
                Function0 function2113 = (Function0) value$iv5;
                $composer$iv.endReplaceGroup();
                $composer$iv.startReplaceGroup(-1022678515);
                ComposerKt.sourceInformation($composer$iv, "567@27368L25");
                if (endDateMs != null) {
                    $composer$iv.startReplaceGroup(-1022677782);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                    if (($dirty8 & 234881024) == 67108864) {
                        invalid$iv6 = true;
                    } else {
                        invalid$iv6 = false;
                    }
                    it$iv10 = $composer$iv.rememberedValue();
                    if (!invalid$iv6) {
                    }
                    Object value$iv1114 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda15
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$135$lambda$134$lambda$133$lambda$132$lambda$131(function12);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv1114);
                    it$iv10 = value$iv1114;
                    $composer$iv.endReplaceGroup();
                    function19 = (Function0) it$iv10;
                } else {
                    function19 = null;
                }
                $composer$iv.endReplaceGroup();
                PickerRow(strStringResource118, strStringResource4, false, function2113, function19, $composer$iv, 3072, 4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer$iv.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
            } else {
                function15 = function11;
                showEndPicker$delegate = showEndPicker$delegate3;
                showStartPicker$delegate = showStartPicker$delegate2;
            }
            $composer$iv.endReplaceGroup();
            if (needsPrompt) {
                $composer$iv.startReplaceGroup(-358403015);
                ComposerKt.sourceInformation($composer$iv, "575@27534L381");
                OutlinedTextFieldKt.OutlinedTextField(prompt, function2, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, false, (TextStyle) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m52getLambda14$app_githubDebug(), ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m53getLambda15$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 4, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer$iv, (($dirty6 >> 9) & 14) | 14156160 | (($dirty6 >> 9) & 112), 805306368, 0, 7864120);
                $composer$iv.endReplaceGroup();
            } else {
                $composer$iv.startReplaceGroup(-358001255);
                ComposerKt.sourceInformation($composer$iv, "585@27967L50,587@28091L11,584@27945L189");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_rerun_note, $composer$iv, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer$iv, 3072, 0, 131058);
                $composer$iv.endReplaceGroup();
            }
            String strStringResource119 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_model, $composer$iv, 0);
            $composer$iv.startReplaceGroup(681199641);
            ComposerKt.sourceInformation($composer$iv, "594@28308L53");
            if (modelDisplay == null) {
                strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_task_model_default, $composer$iv, 0);
            } else {
                strStringResource = modelDisplay;
            }
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(681202574);
            ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            it$iv = $composer$iv.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                showModelPicker$delegate = mutableState;
                Object value$iv1115 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$137$lambda$136(showModelPicker$delegate);
                    }
                };
                $composer$iv.updateRememberedValue(value$iv1115);
                it$iv = value$iv1115;
            } else {
                showModelPicker$delegate = mutableState;
            }
            Function0 function2114 = (Function0) it$iv;
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(681204213);
            ComposerKt.sourceInformation($composer$iv, "596@28462L27");
            if (modelDisplay != null) {
                $composer$iv.startReplaceGroup(681205039);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                $dirty2 = $dirty8;
                if (($dirty2 & 896) == 256) {
                    invalid$iv5 = true;
                } else {
                    invalid$iv5 = false;
                }
                it$iv9 = $composer$iv.rememberedValue();
                if (invalid$iv5) {
                    Object value$iv1116 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda17
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$139$lambda$138(function9);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv1116);
                    it$iv9 = value$iv1116;
                } else {
                    Object value$iv1117 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda17
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$139$lambda$138(function9);
                        }
                    };
                    $composer$iv.updateRememberedValue(value$iv1117);
                    it$iv9 = value$iv1117;
                }
                $composer$iv.endReplaceGroup();
                function16 = (Function0) it$iv9;
            } else {
                $dirty2 = $dirty8;
                function16 = null;
            }
            $composer$iv.endReplaceGroup();
            PickerRow(strStringResource119, strStringResource, false, function2114, function16, $composer$iv, 3072, 4);
            String strStringResource1110 = StringResources_androidKt.stringResource(R.string.scheduled_task_field_thinking, $composer$iv, 0);
            $composer$iv.startReplaceGroup(681219255);
            ComposerKt.sourceInformation($composer$iv, "605@28933L7");
            if (thinkingLevel == null) {
                strLocalizedName = null;
            } else {
                CompositionLocal this_$iv4 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer$iv, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = $composer$iv.consume(this_$iv4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                strLocalizedName = ThinkingLevelLocalizedKt.localizedName(thinkingLevel, (Context) objConsume4);
            }
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(681218863);
            ComposerKt.sourceInformation($composer$iv, "606@28961L53");
            if (strLocalizedName == null) {
                z = false;
                strStringResource2 = StringResources_androidKt.stringResource(R.string.scheduled_task_model_default, $composer$iv, 0);
            } else {
                z = false;
                strStringResource2 = strLocalizedName;
            }
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(681223473);
            ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            it$iv2 = $composer$iv.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                showThinkingPicker$delegate = mutableState2;
                Object value$iv216 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda18
                    public final Object invoke() {
                        return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$141$lambda$140(showThinkingPicker$delegate);
                    }
                };
                $composer$iv.updateRememberedValue(value$iv216);
                it$iv2 = value$iv216;
            } else {
                showThinkingPicker$delegate = mutableState2;
            }
            Function0 function2115 = (Function0) it$iv2;
            $composer$iv.endReplaceGroup();
            $composer$iv.startReplaceGroup(681225203);
            ComposerKt.sourceInformation($composer$iv, "608@29119L24");
            if (thinkingLevel != null) {
                $composer$iv.startReplaceGroup(681226060);
                ComposerKt.sourceInformation($composer$iv, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                if ((57344 & $dirty2) == 16384) {
                    invalid$iv4 = true;
                } else {
                    invalid$iv4 = false;
                }
                it$iv8 = $composer$iv.rememberedValue();
                if (!invalid$iv4) {
                }
                Object value$iv217 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda11
                    public final Object invoke() {
                        return ScheduledTaskEditScreenKt.EditFormBody$lambda$144$lambda$143$lambda$142(function10);
                    }
                };
                $composer$iv.updateRememberedValue(value$iv217);
                it$iv8 = value$iv217;
                $composer$iv.endReplaceGroup();
                function17 = (Function0) it$iv8;
            } else {
                function17 = null;
            }
            $composer$iv.endReplaceGroup();
            PickerRow(strStringResource1110, strStringResource2, false, function2115, function17, $composer$iv, 3072, 4);
            DividerKt.HorizontalDivider-9IZ8Weo((Modifier) null, 0.0f, 0L, $composer$iv, 0, 7);
            $dirty3 = $dirty9;
            MinisButtonKt.MinisOutlinedButton(function0, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), canRunNow, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m54getLambda16$app_githubDebug(), $composer$iv, (($dirty9 >> 12) & 14) | 805306416 | ($dirty3 & 896), 504);
            MinisButtonKt.MinisButton(function13, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), canSave, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m55getLambda17$app_githubDebug(), $composer$iv, (($dirty3 >> 15) & 14) | 805306416 | (($dirty3 >> 3) & 896), 504);
            $composer$iv.startReplaceGroup(681244857);
            ComposerKt.sourceInformation($composer$iv, "624@29870L11,624@29820L68,622@29723L289");
            if (!isNew) {
                MinisButtonKt.MinisOutlinedButton(function14, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme($composer$iv, MaterialTheme.$stable).getError-0d7_KjU(), 0L, 0L, $composer$iv, ButtonDefaults.$stable << 12, 13), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m56getLambda18$app_githubDebug(), $composer$iv, (($dirty3 >> 18) & 14) | 805306416, 492);
            }
            $composer$iv.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2 = $composer2;
            $composer2.startReplaceGroup(243234780);
            ComposerKt.sourceInformation($composer2, "631@30108L29,631@30139L88,631@30067L160");
            if (EditFormBody$lambda$92(showSessionPicker$delegate)) {
                $composer2.startReplaceGroup(243236978);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    showSessionPicker$delegate2 = showSessionPicker$delegate;
                    Object value$iv218 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$146$lambda$145(showSessionPicker$delegate2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv218);
                    it$iv7 = value$iv218;
                } else {
                    showSessionPicker$delegate2 = showSessionPicker$delegate;
                }
                Function0 function2116 = (Function0) it$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(243238029);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                if (($dirty7 & 3670016) == 1048576) {
                    invalid$iv3 = true;
                } else {
                    invalid$iv3 = false;
                }
                Object it$iv210 = $composer2.rememberedValue();
                if (invalid$iv3) {
                }
                value$iv3 = new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda33
                    public final Object invoke(Object obj2, Object obj3) {
                        return ScheduledTaskEditScreenKt.EditFormBody$lambda$148$lambda$147(function7, showSessionPicker$delegate2, (String) obj2, (String) obj3);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                $composer2.endReplaceGroup();
                SessionPickerDialog(vm, function2116, (Function2) value$iv3, $composer2, ($dirty3 & 14) | 48);
            } else {
                showSessionPicker$delegate2 = showSessionPicker$delegate;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(243241368);
            ComposerKt.sourceInformation($composer2, "636@30368L29,636@30399L92,636@30298L193");
            if (EditFormBody$lambda$95(showMessagePicker$delegate)) {
                showMessagePicker$delegate2 = showMessagePicker$delegate;
            } else {
                showMessagePicker$delegate2 = showMessagePicker$delegate;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(243264690);
            ComposerKt.sourceInformation($composer2, "654@31533L30,654@31565L1044,654@31497L1112");
            if (EditFormBody$lambda$101(showThinkingPicker$delegate)) {
                $composer2.startReplaceGroup(243282579);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                value$iv = $composer2.rememberedValue();
                if (value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda38
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$154$lambda$153(showThinkingPicker$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                }
                $composer2.endReplaceGroup();
                ModalBottomSheetKt.ModalBottomSheet-dYc4hso((Function0) value$iv, (Modifier) null, (SheetState) null, 0.0f, (Shape) null, 0L, 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(-761527409, true, new AnonymousClass8(thinkingLevel, function10, showThinkingPicker$delegate), $composer2, 54), $composer2, 6, 384, 4094);
            }
            $composer2.endReplaceGroup();
            ProviderRepository providerRepo4 = vm.getProviderRepository();
            $composer2.startReplaceGroup(243322278);
            ComposerKt.sourceInformation($composer2, "686@33265L16,687@33360L74,690@33513L73,723@35068L225,728@35328L469,737@35827L273,743@36126L27,716@34754L1410");
            if (!EditFormBody$lambda$98(showModelPicker$delegate)) {
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(243431277);
            ComposerKt.sourceInformation($composer2, "747@36254L27,747@36283L70,747@36206L147");
            if (EditFormBody$lambda$104(showStartPicker$delegate)) {
                $composer2.startReplaceGroup(243433648);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                it$iv5 = $composer2.rememberedValue();
                if (it$iv5 == Composer.Companion.getEmpty()) {
                    Object value$iv316 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$176$lambda$175(showStartPicker$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv316);
                    it$iv5 = value$iv316;
                }
                Function0 function2117 = (Function0) it$iv5;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(243434619);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                if ((3670016 & $dirty2) == 1048576) {
                    invalid$iv2 = true;
                } else {
                    invalid$iv2 = false;
                }
                it$iv6 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv317 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj2) {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$178$lambda$177(function15, showStartPicker$delegate, ((Long) obj2).longValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv317);
                    it$iv6 = value$iv317;
                } else {
                    Object value$iv318 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj2) {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$178$lambda$177(function15, showStartPicker$delegate, ((Long) obj2).longValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv318);
                    it$iv6 = value$iv318;
                }
                $composer2.endReplaceGroup();
                DateDialog(startDateMs, function2117, (Function1) it$iv6, $composer2, (($dirty2 >> 15) & 14) | 48);
            }
            $composer2.endReplaceGroup();
            if (EditFormBody$lambda$107(showEndPicker$delegate)) {
                $composer2.startReplaceGroup(243439566);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    showEndPicker$delegate2 = showEndPicker$delegate;
                    Object value$iv319 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$180$lambda$179(showEndPicker$delegate2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv319);
                    it$iv3 = value$iv319;
                } else {
                    showEndPicker$delegate2 = showEndPicker$delegate;
                }
                Function0 function33 = (Function0) it$iv3;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(243440471);
                ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                if ((234881024 & $dirty2) == 67108864) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv = z2;
                it$iv4 = $composer2.rememberedValue();
                if (invalid$iv) {
                    Object value$iv3110 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj2) {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$182$lambda$181(function12, showEndPicker$delegate2, ((Long) obj2).longValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3110);
                    it$iv4 = value$iv3110;
                } else {
                    Object value$iv3111 = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda8
                        public final Object invoke(Object obj2) {
                            return ScheduledTaskEditScreenKt.EditFormBody$lambda$182$lambda$181(function12, showEndPicker$delegate2, ((Long) obj2).longValue());
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3111);
                    it$iv4 = value$iv3111;
                }
                $composer2.endReplaceGroup();
                DateDialog(endDateMs, function33, (Function1) it$iv4, $composer2, (($dirty2 >> 21) & 14) | 48);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj2, Object obj3) {
                    return ScheduledTaskEditScreenKt.EditFormBody$lambda$183(padding, label, function1, prompt, function2, needsPrompt, hour, minute, function3, repeatMode, function4, set, function5, targetKind, function6, targetSessionTitle, function7, targetMessagePreview, function8, targetSessionId, modelBindingForPreselect, modelDisplay, function9, thinkingLevel, function10, startDateMs, function11, endDateMs, function12, fixedTriggerText, vm, isNew, canRunNow, canSave, function0, function13, function14, $changed, $changed1, $changed2, $changed3, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean EditFormBody$lambda$92(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void EditFormBody$lambda$93(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean EditFormBody$lambda$95(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void EditFormBody$lambda$96(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean EditFormBody$lambda$98(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void EditFormBody$lambda$99(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean EditFormBody$lambda$101(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void EditFormBody$lambda$102(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean EditFormBody$lambda$104(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void EditFormBody$lambda$105(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean EditFormBody$lambda$107(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void EditFormBody$lambda$108(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$113$lambda$110$lambda$109(MutableState $showSessionPicker$delegate) {
        EditFormBody$lambda$93($showSessionPicker$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$113$lambda$112$lambda$111(String $targetSessionId, MutableState $showMessagePicker$delegate) {
        if ($targetSessionId != null) {
            EditFormBody$lambda$96($showMessagePicker$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$121$lambda$120$lambda$119$lambda$118$lambda$117(Set $customDays, Function1 $onCustomDaysChange, int $dow) {
        Set next = CollectionsKt.toMutableSet($customDays);
        if (next.contains(Integer.valueOf($dow))) {
            next.remove(Integer.valueOf($dow));
        } else {
            next.add(Integer.valueOf($dow));
        }
        $onCustomDaysChange.invoke(next);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$135$lambda$134$lambda$127$lambda$124$lambda$123(MutableState $showStartPicker$delegate) {
        EditFormBody$lambda$105($showStartPicker$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$135$lambda$134$lambda$127$lambda$126$lambda$125(Function1 $onStartDateChange) {
        $onStartDateChange.invoke((Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$135$lambda$134$lambda$133$lambda$130$lambda$129(MutableState $showEndPicker$delegate) {
        EditFormBody$lambda$108($showEndPicker$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$135$lambda$134$lambda$133$lambda$132$lambda$131(Function1 $onEndDateChange) {
        $onEndDateChange.invoke((Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$137$lambda$136(MutableState $showModelPicker$delegate) {
        EditFormBody$lambda$99($showModelPicker$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$139$lambda$138(Function2 $onPickModel) {
        $onPickModel.invoke((Object) null, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$141$lambda$140(MutableState $showThinkingPicker$delegate) {
        EditFormBody$lambda$102($showThinkingPicker$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$144$lambda$143$lambda$142(Function1 $onPickThinking) {
        $onPickThinking.invoke((Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$146$lambda$145(MutableState $showSessionPicker$delegate) {
        EditFormBody$lambda$93($showSessionPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$148$lambda$147(Function2 $onPickSession, MutableState $showSessionPicker$delegate, String id, String title) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        $onPickSession.invoke(id, title);
        EditFormBody$lambda$93($showSessionPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$150$lambda$149(MutableState $showMessagePicker$delegate) {
        EditFormBody$lambda$96($showMessagePicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$152$lambda$151(Function2 $onPickMessage, MutableState $showMessagePicker$delegate, String id, String preview) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(preview, "preview");
        $onPickMessage.invoke(id, preview);
        EditFormBody$lambda$96($showMessagePicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$8, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class AnonymousClass8 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Function1<ThinkingLevel, Unit> $onPickThinking;
        final /* synthetic */ MutableState<Boolean> $showThinkingPicker$delegate;
        final /* synthetic */ ThinkingLevel $thinkingLevel;

        AnonymousClass8(ThinkingLevel thinkingLevel, Function1<? super ThinkingLevel, Unit> function1, MutableState<Boolean> mutableState) {
            this.$thinkingLevel = thinkingLevel;
            this.$onPickThinking = function1;
            this.$showThinkingPicker$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$ModalBottomSheet, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            String str;
            Intrinsics.checkNotNullParameter($this$ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C655@31579L1020:ScheduledTaskEditScreen.kt#1z5piv");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-761527409, $changed, -1, "com.openminis.app.ui.scheduled.EditFormBody.<anonymous> (ScheduledTaskEditScreen.kt:655)");
            }
            Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.constructor-impl(24), 7, (Object) null);
            ThinkingLevel thinkingLevel = this.$thinkingLevel;
            final Function1<ThinkingLevel, Unit> function1 = this.$onPickThinking;
            final MutableState<Boolean> mutableState = this.$showThinkingPicker$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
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
            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1450078136, "C657@31675L54,658@31773L10,656@31649L252,663@32018L53,665@32157L52,662@31971L257:ScheduledTaskEditScreen.kt#1z5piv");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_field_thinking, $composer, 0), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(20), Dp.constructor-impl(12)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 48, 0, 65532);
            String strStringResource = StringResources_androidKt.stringResource(R.string.scheduled_task_model_default, $composer, 0);
            boolean z = thinkingLevel == null;
            $composer.startReplaceGroup(1200164647);
            String str2 = "CC(remember):ScheduledTaskEditScreen.kt#9igjgp";
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(function1);
            Object value$iv = $composer.rememberedValue();
            if (invalid$iv || value$iv == Composer.Companion.getEmpty()) {
                value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$8$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTaskEditScreenKt.AnonymousClass8.invoke$lambda$4$lambda$1$lambda$0(function1, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            }
            $composer.endReplaceGroup();
            ScheduledTaskEditScreenKt.ThinkingChoiceRow(strStringResource, z, (Function0) value$iv, $composer, 0);
            $composer.startReplaceGroup(1200167751);
            ComposerKt.sourceInformation($composer, "*669@32388L7,671@32491L53,668@32304L263");
            Iterator it = ThinkingLevel.getEntries().iterator();
            while (it.hasNext()) {
                final ThinkingLevel level = (ThinkingLevel) it.next();
                CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
                Iterator it2 = it;
                ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = $composer.consume(this_$iv);
                ComposerKt.sourceInformationMarkerEnd($composer);
                String strLocalizedName = ThinkingLevelLocalizedKt.localizedName(level, (Context) objConsume);
                boolean z2 = thinkingLevel == level;
                $composer.startReplaceGroup(1200175336);
                ComposerKt.sourceInformation($composer, str2);
                boolean invalid$iv2 = $composer.changed(function1) | $composer.changed(level);
                ThinkingLevel thinkingLevel2 = thinkingLevel;
                Object value$iv2 = $composer.rememberedValue();
                if (invalid$iv2) {
                    str = str2;
                } else {
                    str = str2;
                    if (value$iv2 == Composer.Companion.getEmpty()) {
                    }
                    $composer.endReplaceGroup();
                    ScheduledTaskEditScreenKt.ThinkingChoiceRow(strLocalizedName, z2, (Function0) value$iv2, $composer, 0);
                    it = it2;
                    thinkingLevel = thinkingLevel2;
                    str2 = str;
                }
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$EditFormBody$8$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return ScheduledTaskEditScreenKt.AnonymousClass8.invoke$lambda$4$lambda$3$lambda$2(function1, level, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
                $composer.endReplaceGroup();
                ScheduledTaskEditScreenKt.ThinkingChoiceRow(strLocalizedName, z2, (Function0) value$iv2, $composer, 0);
                it = it2;
                thinkingLevel = thinkingLevel2;
                str2 = str;
            }
            $composer.endReplaceGroup();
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
        public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function1 $onPickThinking, MutableState $showThinkingPicker$delegate) {
            $onPickThinking.invoke((Object) null);
            ScheduledTaskEditScreenKt.EditFormBody$lambda$102($showThinkingPicker$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$4$lambda$3$lambda$2(Function1 $onPickThinking, ThinkingLevel $level, MutableState $showThinkingPicker$delegate) {
            $onPickThinking.invoke($level);
            ScheduledTaskEditScreenKt.EditFormBody$lambda$102($showThinkingPicker$delegate, false);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$154$lambda$153(MutableState $showThinkingPicker$delegate) {
        EditFormBody$lambda$102($showThinkingPicker$delegate, false);
        return Unit.INSTANCE;
    }

    private static final ProviderConfig EditFormBody$lambda$155(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelEntry EditFormBody$lambda$158$lambda$157(State $cfg$delegate, String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = EditFormBody$lambda$155($cfg$delegate).getModelEntries();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ModelEntry it2 = (ModelEntry) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ModelEntry) element$iv;
            }
        }
        element$iv = null;
        return (ModelEntry) element$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ModelGroup EditFormBody$lambda$161$lambda$160(State $cfg$delegate, String id) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$firstOrNull$iv = EditFormBody$lambda$155($cfg$delegate).getModelGroups();
        Iterator it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            ModelGroup it2 = (ModelGroup) element$iv;
            if (Intrinsics.areEqual(it2.getId(), id)) {
                return (ModelGroup) element$iv;
            }
        }
        element$iv = null;
        return (ModelGroup) element$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$168$lambda$167(Function1 $groupById, Function2 $onPickModel, MutableState $showModelPicker$delegate, String groupId) {
        String name;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        ModelGroup modelGroup = (ModelGroup) $groupById.invoke(groupId);
        if (modelGroup == null || (name = modelGroup.getName()) == null) {
            name = "Group";
        }
        String json = "{\"type\":\"group\",\"groupId\":\"" + groupId + "\"}";
        $onPickModel.invoke(json, name);
        EditFormBody$lambda$99($showModelPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$170$lambda$169(Function1 $entryById, Function2 $onPickModel, MutableState $showModelPicker$delegate, String str, String entryId) {
        String name;
        LLMModel model;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        ModelEntry entry = (ModelEntry) $entryById.invoke(entryId);
        if (entry == null || (model = entry.getModel()) == null || (name = model.getDisplayName()) == null) {
            name = "Model";
        }
        String json = "{\"type\":\"entry\",\"entryId\":\"" + entryId + "\"}";
        $onPickModel.invoke(json, name);
        EditFormBody$lambda$99($showModelPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$172$lambda$171(Function1 $entryById, Function2 $onPickModel, MutableState $showModelPicker$delegate, String entryId) {
        String name;
        LLMModel model;
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        ModelEntry entry = (ModelEntry) $entryById.invoke(entryId);
        if (entry == null || (model = entry.getModel()) == null || (name = model.getDisplayName()) == null) {
            name = "Model";
        }
        String json = "{\"type\":\"entry\",\"entryId\":\"" + entryId + "\"}";
        $onPickModel.invoke(json, name);
        EditFormBody$lambda$99($showModelPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$174$lambda$173(MutableState $showModelPicker$delegate) {
        EditFormBody$lambda$99($showModelPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$176$lambda$175(MutableState $showStartPicker$delegate) {
        EditFormBody$lambda$105($showStartPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$178$lambda$177(Function1 $onStartDateChange, MutableState $showStartPicker$delegate, long it) {
        $onStartDateChange.invoke(Long.valueOf(it));
        EditFormBody$lambda$105($showStartPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$180$lambda$179(MutableState $showEndPicker$delegate) {
        EditFormBody$lambda$108($showEndPicker$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EditFormBody$lambda$182$lambda$181(Function1 $onEndDateChange, MutableState $showEndPicker$delegate, long it) {
        $onEndDateChange.invoke(Long.valueOf(it));
        EditFormBody$lambda$108($showEndPicker$delegate, false);
        return Unit.INSTANCE;
    }

    private static final void SectionLabel(final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1773314361);
        ComposerKt.sourceInformation($composer3, "C(SectionLabel)760@36664L11,760@36599L87:ScheduledTaskEditScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1773314361, $dirty2, -1, "com.openminis.app.ui.scheduled.SectionLabel (ScheduledTaskEditScreen.kt:759)");
            }
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(text, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, FontWeight.Companion.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 196608, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda23
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskEditScreenKt.SectionLabel$lambda$184(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void PickerRow(final String title, final String value, boolean enabled, final Function0<Unit> function0, Function0<Unit> function1, Composer $composer, final int $changed, final int i) {
        boolean z;
        Function0<Unit> function2;
        boolean enabled2;
        Function0<Unit> function3;
        Composer $composer2 = $composer.startRestartGroup(-1906801261);
        ComposerKt.sourceInformation($composer2, "C(PickerRow)P(3,4!1,2)773@36926L2,776@36996L15,771@36860L650:ScheduledTaskEditScreen.kt#1z5piv");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            z = enabled;
        } else if (($changed & 384) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 256 : TextAttributes.STRIKETHROUGH;
        } else {
            z = enabled;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int i3 = i & 16;
        if (i3 != 0) {
            $dirty |= 24576;
            function2 = function1;
        } else if (($changed & 24576) == 0) {
            function2 = function1;
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        } else {
            function2 = function1;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function3 = function2;
            enabled2 = z;
        } else {
            boolean enabled3 = i2 != 0 ? true : z;
            final Function0<Unit> function4 = i3 != 0 ? null : function2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1906801261, $dirty, -1, "com.openminis.app.ui.scheduled.PickerRow (ScheduledTaskEditScreen.kt:770)");
            }
            $composer2.startReplaceGroup(-1441655763);
            ComposerKt.sourceInformation($composer2, "778@37071L271");
            Function2 function5 = function4 != null ? (Function2) ComposableLambdaKt.rememberComposableLambda(-372495631, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt.PickerRow.1
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C779@37089L239:ScheduledTaskEditScreen.kt#1z5piv");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-372495631, $changed2, -1, "com.openminis.app.ui.scheduled.PickerRow.<anonymous> (ScheduledTaskEditScreen.kt:779)");
                        }
                        IconButtonKt.IconButton(function4, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m57getLambda19$app_githubDebug(), $composer3, 196608, 30);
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
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Modifier modifier = Modifier.Companion;
            if (enabled3) {
                modifier = ClickableKt.clickable-oSLSa3U$default(modifier, false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null);
            }
            Modifier modifierThen = modifierFillMaxWidth$default.then(modifier);
            $composer2.startReplaceGroup(-1441659607);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda25
                    public final Object invoke(Object obj) {
                        return ScheduledTaskEditScreenKt.PickerRow$lambda$186$lambda$185((String) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(value, (Function1) it$iv, modifierThen, false, true, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(285367341, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt.PickerRow.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C776@36998L11:ScheduledTaskEditScreen.kt#1z5piv");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(285367341, $changed2, -1, "com.openminis.app.ui.scheduled.PickerRow.<anonymous> (ScheduledTaskEditScreen.kt:776)");
                    }
                    TextKt.Text--4IGK_g(title, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), (Function2) null, (Function2) null, function5, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer2, (($dirty >> 3) & 14) | 1600560, 0, 0, 8388000);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            enabled2 = enabled3;
            function3 = function4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = enabled2;
            final Function0<Unit> function6 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda26
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskEditScreenKt.PickerRow$lambda$187(title, value, z2, function0, function6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PickerRow$lambda$186$lambda$185(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void SessionPickerDialog(final ScheduledTasksViewModel vm, final Function0<Unit> function0, final Function2<? super String, ? super String, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1731229456);
        ComposerKt.sourceInformation($composer3, "C(SessionPickerDialog)P(2)798@37732L79,799@37837L32,799@37816L53,825@38957L82,803@38020L883,800@37874L1172:ScheduledTaskEditScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(vm) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1731229456, $dirty2, -1, "com.openminis.app.ui.scheduled.SessionPickerDialog (ScheduledTaskEditScreen.kt:797)");
            }
            $composer3.startReplaceGroup(-1979094218);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState sessions$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-1979090905);
            ComposerKt.sourceInformation($composer3, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(vm);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new ScheduledTaskEditScreenKt$SessionPickerDialog$1$1(vm, sessions$delegate, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2) it$iv2, $composer3, 6);
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function0, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m59getLambda20$app_githubDebug(), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(2018334438, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt.SessionPickerDialog.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C825@38959L78:ScheduledTaskEditScreen.kt#1z5piv");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2018334438, $changed2, -1, "com.openminis.app.ui.scheduled.SessionPickerDialog.<anonymous> (ScheduledTaskEditScreen.kt:825)");
                    }
                    MinisButtonKt.MinisTextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m60getLambda21$app_githubDebug(), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), (Function2) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m61getLambda22$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(872974787, true, new C00203(function2, sessions$delegate), $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, (($dirty2 >> 3) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda27
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskEditScreenKt.SessionPickerDialog$lambda$192(vm, function0, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ScheduledTasksViewModel.SessionOption> SessionPickerDialog$lambda$189(MutableState<List<ScheduledTasksViewModel.SessionOption>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$SessionPickerDialog$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class C00203 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function2<String, String, Unit> $onPick;
        final /* synthetic */ MutableState<List<ScheduledTasksViewModel.SessionOption>> $sessions$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C00203(Function2<? super String, ? super String, Unit> function2, MutableState<List<ScheduledTasksViewModel.SessionOption>> mutableState) {
            this.$onPick = function2;
            this.$sessions$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            ComposerKt.sourceInformation($composer, "C:ScheduledTaskEditScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(872974787, $changed, -1, "com.openminis.app.ui.scheduled.SessionPickerDialog.<anonymous> (ScheduledTaskEditScreen.kt:804)");
            }
            final List list = ScheduledTaskEditScreenKt.SessionPickerDialog$lambda$189(this.$sessions$delegate);
            if (list == null) {
                $composer.startReplaceGroup(496069672);
                ComposerKt.sourceInformation($composer, "806@38102L148");
                Modifier modifier$iv = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(ResponseIdleTimeoutSetting.DEFAULT_SECONDS));
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (54 << 3) & 112;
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
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1207388829, "C807@38205L27:ScheduledTaskEditScreen.kt#1z5piv");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w((Modifier) null, 0L, 0.0f, 0L, 0, $composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceGroup();
            } else if (list.isEmpty()) {
                $composer.startReplaceGroup(496271203);
                ComposerKt.sourceInformation($composer, "810@38313L51,810@38308L57");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_no_sessions, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(496378432);
                ComposerKt.sourceInformation($composer, "812@38458L421,812@38403L476");
                Modifier modifier = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(360), 1, (Object) null);
                $composer.startReplaceGroup(-1508006197);
                ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(list) | $composer.changed(this.$onPick);
                final Function2<String, String, Unit> function2 = this.$onPick;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$SessionPickerDialog$3$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ScheduledTaskEditScreenKt.C00203.invoke$lambda$6$lambda$5(list, function2, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifier, (LazyListState) null, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 6, 510);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(final List $list, final Function2 $onPick, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$SessionPickerDialog$3$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return ScheduledTaskEditScreenKt.C00203.invoke$lambda$6$lambda$5$lambda$1((ScheduledTasksViewModel.SessionOption) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$SessionPickerDialog$3$invoke$lambda$6$lambda$5$$inlined$items$default$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return m110invoke((ScheduledTasksViewModel.SessionOption) p1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m110invoke(ScheduledTasksViewModel.SessionOption sessionOption) {
                    return null;
                }
            };
            $this$LazyColumn.items($list.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$SessionPickerDialog$3$invoke$lambda$6$lambda$5$$inlined$items$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke($list.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$SessionPickerDialog$3$invoke$lambda$6$lambda$5$$inlined$items$default$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke($list.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$SessionPickerDialog$3$invoke$lambda$6$lambda$5$$inlined$items$default$4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                    invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                    Function0 factory$iv$iv$iv;
                    ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it) ? 32 : 16;
                    }
                    if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                        }
                        int $changed2 = $dirty & 14;
                        final ScheduledTasksViewModel.SessionOption s = (ScheduledTasksViewModel.SessionOption) $list.get(it);
                        $composer.startReplaceGroup(-1010148939);
                        ComposerKt.sourceInformation($composer, "C*815@38610L25,814@38540L299:ScheduledTaskEditScreen.kt#1z5piv");
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer.startReplaceGroup(-309678148);
                        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        boolean invalid$iv = (((($changed2 & 112) ^ 48) > 32 && $composer.changed(s)) || ($changed2 & 48) == 32) | $composer.changed($onPick);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            final Function2 function2 = $onPick;
                            Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$SessionPickerDialog$3$2$1$2$1$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m109invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m109invoke() {
                                    function2.invoke(s.getId(), s.getTitle());
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), 0.0f, Dp.constructor-impl(10), 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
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
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, 653843652, "C818@38752L61:ScheduledTaskEditScreen.kt#1z5piv");
                        TextKt.Text--4IGK_g(s.getTitle(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, (TextStyle) null, $composer, 0, 3120, 120830);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$6$lambda$5$lambda$1(ScheduledTasksViewModel.SessionOption it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }
    }

    private static final void MessagePickerDialog(final ScheduledTasksViewModel vm, final String sessionId, final Function0<Unit> function0, final Function2<? super String, ? super String, Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1659986710);
        ComposerKt.sourceInformation($composer2, "C(MessagePickerDialog)P(3,2)837@39293L79,838@39403L45,838@39377L71,864@40569L82,842@39599L916,839@39453L1205:ScheduledTaskEditScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(vm) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(sessionId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        if (($dirty & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1659986710, $dirty, -1, "com.openminis.app.ui.scheduled.MessagePickerDialog (ScheduledTaskEditScreen.kt:836)");
            }
            $composer2.startReplaceGroup(-2082483705);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState messages$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-2082480219);
            ComposerKt.sourceInformation($composer2, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(vm) | (($dirty & 112) == 32);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = (Function2) new ScheduledTaskEditScreenKt$MessagePickerDialog$1$1(vm, sessionId, messages$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(sessionId, (Function2) it$iv2, $composer2, ($dirty >> 3) & 14);
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function0, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m62getLambda23$app_githubDebug(), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-364818892, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt.MessagePickerDialog.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C864@40571L78:ScheduledTaskEditScreen.kt#1z5piv");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-364818892, $changed2, -1, "com.openminis.app.ui.scheduled.MessagePickerDialog.<anonymous> (ScheduledTaskEditScreen.kt:864)");
                    }
                    MinisButtonKt.MinisTextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m63getLambda24$app_githubDebug(), $composer3, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), (Function2) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m64getLambda25$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1045272759, true, new C00133(function2, messages$delegate), $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, (($dirty >> 6) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskEditScreenKt.MessagePickerDialog$lambda$197(vm, sessionId, function0, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ScheduledTasksViewModel.MessageOption> MessagePickerDialog$lambda$194(MutableState<List<ScheduledTasksViewModel.MessageOption>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (List) $this$getValue$iv.getValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$MessagePickerDialog$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class C00133 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<List<ScheduledTasksViewModel.MessageOption>> $messages$delegate;
        final /* synthetic */ Function2<String, String, Unit> $onPick;

        /* JADX WARN: Multi-variable type inference failed */
        C00133(Function2<? super String, ? super String, Unit> function2, MutableState<List<ScheduledTasksViewModel.MessageOption>> mutableState) {
            this.$onPick = function2;
            this.$messages$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            ComposerKt.sourceInformation($composer, "C:ScheduledTaskEditScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1045272759, $changed, -1, "com.openminis.app.ui.scheduled.MessagePickerDialog.<anonymous> (ScheduledTaskEditScreen.kt:843)");
            }
            final List list = ScheduledTaskEditScreenKt.MessagePickerDialog$lambda$194(this.$messages$delegate);
            if (list == null) {
                $composer.startReplaceGroup(-408095049);
                ComposerKt.sourceInformation($composer, "845@39681L148");
                Modifier modifier$iv = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(ResponseIdleTimeoutSetting.DEFAULT_SECONDS));
                Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv = (54 << 3) & 112;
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
                int i2 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -1357196942, "C846@39784L27:ScheduledTaskEditScreen.kt#1z5piv");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w((Modifier) null, 0L, 0.0f, 0L, 0, $composer, 0, 31);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceGroup();
            } else if (list.isEmpty()) {
                $composer.startReplaceGroup(-407893177);
                ComposerKt.sourceInformation($composer, "849@39892L62,849@39887L68");
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.scheduled_task_no_messages_in_session, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(-407774695);
                ComposerKt.sourceInformation($composer, "851@40048L443,851@39993L498");
                Modifier modifier = SizeKt.heightIn-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(360), 1, (Object) null);
                $composer.startReplaceGroup(-567341102);
                ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(list) | $composer.changed(this.$onPick);
                final Function2<String, String, Unit> function2 = this.$onPick;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$MessagePickerDialog$3$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return ScheduledTaskEditScreenKt.C00133.invoke$lambda$6$lambda$5(list, function2, (LazyListScope) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                LazyDslKt.LazyColumn(modifier, (LazyListState) null, (PaddingValues) null, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) it$iv, $composer, 6, 510);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(final List $list, final Function2 $onPick, LazyListScope $this$LazyColumn) {
            Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
            final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$MessagePickerDialog$3$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return ScheduledTaskEditScreenKt.C00133.invoke$lambda$6$lambda$5$lambda$1((ScheduledTasksViewModel.MessageOption) obj);
                }
            };
            final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$MessagePickerDialog$3$invoke$lambda$6$lambda$5$$inlined$items$default$1
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return m101invoke((ScheduledTasksViewModel.MessageOption) p1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final Void m101invoke(ScheduledTasksViewModel.MessageOption messageOption) {
                    return null;
                }
            };
            $this$LazyColumn.items($list.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$MessagePickerDialog$3$invoke$lambda$6$lambda$5$$inlined$items$default$2
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return key$iv.invoke($list.get(index));
                }
            }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$MessagePickerDialog$3$invoke$lambda$6$lambda$5$$inlined$items$default$3
                public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                    return invoke(((Number) p1).intValue());
                }

                public final Object invoke(int index) {
                    return contentType$iv.invoke($list.get(index));
                }
            }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$MessagePickerDialog$3$invoke$lambda$6$lambda$5$$inlined$items$default$4
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                    invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                    Function0 factory$iv$iv$iv;
                    ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                    int $dirty = $changed;
                    if (($changed & 6) == 0) {
                        $dirty |= $composer.changed($this$items) ? 4 : 2;
                    }
                    if (($changed & 48) == 0) {
                        $dirty |= $composer.changed(it) ? 32 : 16;
                    }
                    if ($composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                        }
                        int $changed2 = $dirty & 14;
                        final ScheduledTasksViewModel.MessageOption m = (ScheduledTasksViewModel.MessageOption) $list.get(it);
                        $composer.startReplaceGroup(1035929102);
                        ComposerKt.sourceInformation($composer, "C*854@40200L27,853@40130L321:ScheduledTaskEditScreen.kt#1z5piv");
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                        $composer.startReplaceGroup(1418892335);
                        ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
                        boolean invalid$iv = (((($changed2 & 112) ^ 48) > 32 && $composer.changed(m)) || ($changed2 & 48) == 32) | $composer.changed($onPick);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                            final Function2 function2 = $onPick;
                            Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$MessagePickerDialog$3$2$1$2$1$1
                                public /* bridge */ /* synthetic */ Object invoke() {
                                    m100invoke();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                public final void m100invoke() {
                                    function2.invoke(m.getId(), m.getPreview());
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        Modifier modifier$iv$iv = PaddingKt.padding-VpY3zN4$default(ClickableKt.clickable-oSLSa3U$default(modifierFillMaxWidth$default, false, (String) null, (Role) null, (MutableInteractionSource) null, (Function0) it$iv, 15, (Object) null), 0.0f, Dp.constructor-impl(10), 1, (Object) null);
                        ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
                        ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                        int i2 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -308714977, "C857@40344L81:ScheduledTaskEditScreen.kt#1z5piv");
                        TextKt.Text--4IGK_g(m.getPreview(), (Modifier) null, 0L, TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, (TextStyle) null, $composer, 3072, 3120, 120822);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer.skipToGroupEnd();
                }
            }));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Object invoke$lambda$6$lambda$5$lambda$1(ScheduledTasksViewModel.MessageOption it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getId();
        }
    }

    private static final void DateDialog(final Long initialMs, final Function0<Unit> function0, Function1<? super Long, Unit> function1, Composer $composer, int $changed) {
        Composer $composer2;
        final int i;
        final Function1<? super Long, Unit> function2;
        final Function0<Unit> function3;
        Composer $composer3 = $composer.startRestartGroup(1220252886);
        ComposerKt.sourceInformation($composer3, "C(DateDialog)871@40820L62,874@40967L182,879@41175L82,880@41265L41,872@40887L419:ScheduledTaskEditScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(initialMs) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1220252886, $dirty2, -1, "com.openminis.app.ui.scheduled.DateDialog (ScheduledTaskEditScreen.kt:870)");
            }
            final DatePickerState state = DatePickerKt.rememberDatePickerState-EU0dCGE(initialMs, (Long) null, (IntRange) null, 0, (SelectableDates) null, $composer3, $dirty2 & 14, 30);
            $composer2 = $composer3;
            i = $changed;
            function2 = function1;
            function3 = function0;
            DatePickerDialog_androidKt.DatePickerDialog-GmEhDVc(function0, ComposableLambdaKt.rememberComposableLambda(-122417176, true, new AnonymousClass1(state, function1), $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1276536426, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt.DateDialog.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C879@41177L78:ScheduledTaskEditScreen.kt#1z5piv");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1276536426, $changed2, -1, "com.openminis.app.ui.scheduled.DateDialog.<anonymous> (ScheduledTaskEditScreen.kt:879)");
                    }
                    MinisButtonKt.MinisTextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m66getLambda27$app_githubDebug(), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), (Shape) null, 0.0f, (DatePickerColors) null, (DialogProperties) null, ComposableLambdaKt.rememberComposableLambda(254128703, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt.DateDialog.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope $this$DatePickerDialog, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter($this$DatePickerDialog, "$this$DatePickerDialog");
                    ComposerKt.sourceInformation($composer4, "C881@41275L25:ScheduledTaskEditScreen.kt#1z5piv");
                    if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(254128703, $changed2, -1, "com.openminis.app.ui.scheduled.DateDialog.<anonymous> (ScheduledTaskEditScreen.kt:881)");
                    }
                    DatePickerKt.DatePicker(state, (Modifier) null, (DatePickerFormatter) null, (Function2) null, (Function2) null, false, (DatePickerColors) null, $composer4, 0, 126);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), $composer2, (($dirty2 >> 3) & 14) | 100666416, 244);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i = $changed;
            function2 = function1;
            function3 = function0;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda20
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskEditScreenKt.DateDialog$lambda$198(initialMs, function3, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$DateDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: ScheduledTaskEditScreen.kt */
    @Metadata(k = 3, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<Long, Unit> $onPick;
        final /* synthetic */ DatePickerState $state;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(DatePickerState datePickerState, Function1<? super Long, Unit> function1) {
            this.$state = datePickerState;
            this.$onPick = function1;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C875@41007L93,875@40981L158:ScheduledTaskEditScreen.kt#1z5piv");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-122417176, $changed, -1, "com.openminis.app.ui.scheduled.DateDialog.<anonymous> (ScheduledTaskEditScreen.kt:875)");
            }
            $composer.startReplaceGroup(1526076983);
            ComposerKt.sourceInformation($composer, "CC(remember):ScheduledTaskEditScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$state) | $composer.changed(this.$onPick);
            final DatePickerState datePickerState = this.$state;
            final Function1<Long, Unit> function1 = this.$onPick;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$DateDialog$1$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return ScheduledTaskEditScreenKt.AnonymousClass1.invoke$lambda$2$lambda$1(datePickerState, function1);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$ScheduledTaskEditScreenKt.INSTANCE.m65getLambda26$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(DatePickerState $state, Function1 $onPick) {
            Long selectedDateMillis = $state.getSelectedDateMillis();
            if (selectedDateMillis != null) {
                long it = selectedDateMillis.longValue();
                $onPick.invoke(Long.valueOf(ScheduledTaskEditScreenKt.startOfLocalDay(it)));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long startOfLocalDay(long utcMidnightMs) {
        Calendar utc = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        utc.setTimeInMillis(utcMidnightMs);
        Calendar $this$startOfLocalDay_u24lambda_u24200 = Calendar.getInstance();
        $this$startOfLocalDay_u24lambda_u24200.clear();
        $this$startOfLocalDay_u24lambda_u24200.set(utc.get(1), utc.get(2), utc.get(5), 0, 0, 0);
        return $this$startOfLocalDay_u24lambda_u24200.getTimeInMillis();
    }

    private static final String dateLabel(long ms) {
        String str = new SimpleDateFormat("MMM d", Locale.getDefault()).format(new Date(ms));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    static /* synthetic */ ScheduledTask buildTask$default(String str, String str2, String str3, int i, int i2, ScheduledRepeatMode scheduledRepeatMode, Set set, boolean z, long j, Long l, String str4, String str5, TargetKind targetKind, String str6, String str7, String str8, ThinkingLevel thinkingLevel, PrefilledToolCall prefilledToolCall, Function1 function1, Long l2, Long l3, ScheduledTask scheduledTask, int i3, Object obj) {
        ScheduledTask scheduledTask2;
        if ((i3 & 2097152) == 0) {
            scheduledTask2 = scheduledTask;
        } else {
            scheduledTask2 = null;
        }
        return buildTask(str, str2, str3, i, i2, scheduledRepeatMode, set, z, j, l, str4, str5, targetKind, str6, str7, str8, thinkingLevel, prefilledToolCall, function1, l2, l3, scheduledTask2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final ScheduledTask buildTask(String id, String label, String prompt, int hour, int minute, ScheduledRepeatMode repeatMode, Set<Integer> set, boolean enabled, long createdAt, Long lastFiredAt, String lastResultPreview, String lastResultSessionId, TargetKind targetKind, String targetSessionId, String targetMessageId, String modelBinding, ThinkingLevel thinkingLevel, PrefilledToolCall prefillToolCall, Function1<? super String, String> function1, Long startDateMs, Long endDateMs, ScheduledTask fixedTrigger) throws NoWhenBranchMatchedException {
        ScheduledTargetMode scheduledTargetMode;
        String derivedModelId;
        String str;
        ScheduledTriggerKind triggerKind;
        Object obj;
        String str2;
        switch (WhenMappings.$EnumSwitchMapping$0[targetKind.ordinal()]) {
            case TextAttributes.BOLD /* 1 */:
                scheduledTargetMode = ScheduledTargetMode.NewSession.INSTANCE;
                break;
            case 2:
                scheduledTargetMode = targetSessionId == null ? (ScheduledTargetMode) ScheduledTargetMode.NewSession.INSTANCE : (ScheduledTargetMode) new ScheduledTargetMode.AppendToSession(targetSessionId);
                break;
            case 3:
                scheduledTargetMode = targetSessionId == null ? (ScheduledTargetMode) ScheduledTargetMode.NewSession.INSTANCE : (ScheduledTargetMode) new ScheduledTargetMode.ChildOfCurrent(targetSessionId);
                break;
            case TextAttributes.ITALIC /* 4 */:
                scheduledTargetMode = (targetSessionId != null && targetMessageId != null) ? (ScheduledTargetMode) new ScheduledTargetMode.RerunMessage(targetSessionId, targetMessageId) : (ScheduledTargetMode) ScheduledTargetMode.NewSession.INSTANCE;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        ScheduledTargetMode targetMode = scheduledTargetMode;
        if (modelBinding != null) {
            try {
                Result.Companion companion = Result.Companion;
                JSONObject o = new JSONObject(modelBinding);
                if (Intrinsics.areEqual(o.optString("type"), "entry")) {
                    String it = o.optString("entryId");
                    Intrinsics.checkNotNull(it);
                    if (!(it.length() > 0)) {
                        it = null;
                    }
                    if (it != null) {
                        try {
                            str2 = (String) function1.invoke(it);
                        } catch (Throwable th) {
                            th = th;
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
                obj = Result.constructor-impl(str2);
            } catch (Throwable th2) {
                th = th2;
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            derivedModelId = (String) obj;
        } else {
            derivedModelId = null;
        }
        if (id == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str = string;
        } else {
            str = id;
        }
        String string2 = StringsKt.trim(label).toString();
        Set<Integer> setEmptySet = repeatMode == ScheduledRepeatMode.CUSTOM ? set : SetsKt.emptySet();
        String string3 = StringsKt.trim(prompt).toString();
        PrefilledToolCall prefilledToolCall = !(targetMode instanceof ScheduledTargetMode.RerunMessage) ? prefillToolCall : null;
        if (fixedTrigger == null || (triggerKind = fixedTrigger.getTriggerKind()) == null) {
            triggerKind = ScheduledTriggerKind.CALENDAR;
        }
        return new ScheduledTask(str, string2, hour, minute, repeatMode, setEmptySet, string3, targetMode, derivedModelId, modelBinding, thinkingLevel, prefilledToolCall, enabled, createdAt, startDateMs, endDateMs, lastFiredAt, lastResultPreview, lastResultSessionId, (List) null, (Integer) null, triggerKind, fixedTrigger != null ? fixedTrigger.getDelaySec() : null, fixedTrigger != null ? fixedTrigger.getIntervalSec() : null, fixedTrigger != null ? fixedTrigger.getMaxFires() : null, fixedTrigger != null ? fixedTrigger.getOnCompletionOf() : null, fixedTrigger != null ? fixedTrigger.getAnchorMs() : null, fixedTrigger != null ? fixedTrigger.getTriggeredCount() : null, (String) null, (Long) null, 806879232, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingChoiceRow(final String label, boolean selected, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        final boolean z;
        Composer $composer3 = $composer.startRestartGroup(-1247345949);
        ComposerKt.sourceInformation($composer3, "C(ThinkingChoiceRow)P(!1,2)992@45988L487:ScheduledTaskEditScreen.kt#1z5piv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : TextAttributes.STRIKETHROUGH;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1247345949, $dirty2, -1, "com.openminis.app.ui.scheduled.ThinkingChoiceRow (ScheduledTaskEditScreen.kt:991)");
            }
            Modifier modifier$iv = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (String) null, (Role) null, (MutableInteractionSource) null, function0, 15, (Object) null), Dp.constructor-impl(20), Dp.constructor-impl(14));
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            int i2 = ((384 >> 6) & 112) | 6;
            RowScope $this$ThinkingChoiceRow_u24lambda_u24207 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1287105814, "C999@46223L43:ScheduledTaskEditScreen.kt#1z5piv");
            $composer2 = $composer3;
            TextKt.Text--4IGK_g(label, RowScope.weight$default($this$ThinkingChoiceRow_u24lambda_u24207, Modifier.Companion, 1.0f, false, 2, (Object) null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, $dirty2 & 14, 0, 131068);
            $composer3.startReplaceGroup(-595707259);
            ComposerKt.sourceInformation($composer3, "1004@46425L11,1001@46303L156");
            z = selected;
            if (z) {
                IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.Filled.INSTANCE), (String) null, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer3, 48, 4);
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
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            z = selected;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.scheduled.ScheduledTaskEditScreenKt$$ExternalSyntheticLambda21
                public final Object invoke(Object obj, Object obj2) {
                    return ScheduledTaskEditScreenKt.ThinkingChoiceRow$lambda$208(label, z, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
