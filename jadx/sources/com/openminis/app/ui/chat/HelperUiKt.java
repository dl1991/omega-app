package com.openminis.app.ui.chat;

import android.content.Context;
import android.content.res.Resources;
import androidx.autofill.HintConstants;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.HelpOutlineKt;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.automirrored.filled.SendKt;
import androidx.compose.material.icons.filled.CancelKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.GroupsKt;
import androidx.compose.material.icons.filled.PauseKt;
import androidx.compose.material.icons.filled.PriorityHighKt;
import androidx.compose.material.icons.filled.PsychologyKt;
import androidx.compose.material.icons.filled.ScheduleKt;
import androidx.compose.material.icons.filled.SyncKt;
import androidx.compose.material.icons.filled.TuneKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableLongState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotLongStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.remote.RemoteStatus;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.omegabot.ui.OmegaTokensKt;
import com.openminis.app.R;
import com.openminis.app.agent.jobs.AgentCallback;
import com.openminis.app.agent.jobs.AgentCallbackLabels;
import com.openminis.app.agent.jobs.AgentJob;
import com.openminis.app.agent.jobs.AgentJobRegistry;
import com.openminis.app.agent.jobs.HelperConfig;
import com.openminis.app.agent.jobs.HelperRunner;
import com.openminis.app.backup.BackupHistory;
import com.openminis.app.data.model.ThinkingLevel;
import com.openminis.app.debug.HeadlessChatRunner;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.scheduled.ScriptedToolTurn;
import com.openminis.app.ui.chat.search.ChatSearchHighlightsKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.DecorativeAnimationKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: HelperUi.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0001¢\u0006\u0002\u0010\b\u001a\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0003¢\u0006\u0002\u0010\u0015\u001a\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0000\u001a\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u0012H\u0002\u001a\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0000\u001a\u001f\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00122\b\b\u0002\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\u0010$\u001a\u0012\u0010%\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0000\u001a\u0017\u0010&\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\u0010'\u001aL\u0010(\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u001e28\u0010)\u001a4\u0012\u0013\u0012\u00110+¢\u0006\f\b,\u0012\b\b\u0017\u0012\u0004\b\b(-\u0012\u0015\u0012\u0013\u0018\u00010+¢\u0006\f\b,\u0012\b\b\u0017\u0012\u0004\b\b(.\u0012\u0004\u0012\u00020\u00120*H\u0000\u001a\u0015\u0010/\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0001¢\u0006\u0002\u0010\u0015\u001a\u0015\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0012H\u0001¢\u0006\u0002\u00101\u001a\u0015\u00102\u001a\u00020\u00012\u0006\u00100\u001a\u00020\u0012H\u0001¢\u0006\u0002\u00103\u001a\u0010\u00104\u001a\u0002052\u0006\u00100\u001a\u00020\u0012H\u0000\u001a\u0010\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020+H\u0000\u001a\u0012\u00108\u001a\u0002052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0000\u001a\u001f\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020+2\b\b\u0002\u0010;\u001a\u00020<H\u0003¢\u0006\u0002\u0010=\u001ai\u0010>\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020 0@2\u0010\b\u0002\u0010A\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010B2\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010B2\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010B2\b\b\u0002\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\u0010F\u001a\u0015\u0010G\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010H\u001a\u001f\u0010I\u001a\u00020 2\u0006\u0010J\u001a\u00020\u00122\b\b\u0002\u0010K\u001a\u00020EH\u0003¢\u0006\u0002\u0010L\u001a\u0015\u0010M\u001a\u00020 2\u0006\u0010N\u001a\u00020OH\u0003¢\u0006\u0002\u0010P\u001a\u0015\u0010Q\u001a\u00020 2\u0006\u0010R\u001a\u00020\u001cH\u0003¢\u0006\u0002\u0010S\u001a\u0015\u0010T\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\u0010U\u001aW\u0010V\u001a\u00020 2\u0006\u0010W\u001a\u00020\u00122\u0006\u0010X\u001a\u0002052\b\b\u0002\u0010Y\u001a\u00020\u00012\u0015\b\u0002\u0010Z\u001a\u000f\u0012\u0004\u0012\u00020 \u0018\u00010B¢\u0006\u0002\b[2\u0015\b\u0002\u0010\\\u001a\u000f\u0012\u0004\u0012\u00020 \u0018\u00010B¢\u0006\u0002\b[H\u0001¢\u0006\u0004\b]\u0010^\u001a\u001d\u0010_\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010`\u001a\u00020\u0012H\u0003¢\u0006\u0002\u0010a\u001a\u0015\u0010b\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001eH\u0001¢\u0006\u0002\u0010U\u001a\f\u0010c\u001a\u00020\u001e*\u00020dH\u0000\u001a-\u0010e\u001a\u00020 2\u0006\u0010f\u001a\u00020d2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020 0B2\b\b\u0002\u0010\"\u001a\u00020#H\u0001¢\u0006\u0002\u0010h\u001a#\u0010i\u001a\u00020 2\u0006\u0010j\u001a\u00020\u00122\f\u0010k\u001a\b\u0012\u0004\u0012\u00020 0BH\u0007¢\u0006\u0002\u0010l\u001aK\u0010m\u001a\u00020 2\u0006\u0010n\u001a\u00020o2\u0006\u0010p\u001a\u00020\u00012\u0014\b\u0002\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020 0@2\u0014\b\u0002\u0010q\u001a\u000e\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020 0@H\u0001¢\u0006\u0004\br\u0010s\"\u0013\u0010\u0000\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0013\u0010\u0005\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0013\u0010\t\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\"\u0016\u0010\u000b\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\f\u0010\u0003\"\u0016\u0010\r\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u0003\"\u0016\u0010\u000f\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0010\u0010\u0003¨\u0006t²\u0006\n\u0010u\u001a\u00020EX\u008a\u008e\u0002²\u0006\f\u0010v\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\f\u0010w\u001a\u0004\u0018\u00010xX\u008a\u008e\u0002²\u0006\n\u0010y\u001a\u00020zX\u008a\u008e\u0002²\u0006\n\u0010{\u001a\u00020|X\u008a\u008e\u0002²\u0006\n\u0010}\u001a\u00020EX\u008a\u0084\u0002²\u0006\u0017\u0010~\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0005\u0012\u00030\u0080\u00010\u007fX\u008a\u0084\u0002²\u0006\u000b\u0010\u0081\u0001\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\u000b\u0010\u0082\u0001\u001a\u00020|X\u008a\u008e\u0002²\u0006\r\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u001eX\u008a\u008e\u0002²\u0006\r\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0012X\u008a\u0084\u0002²\u0006\u0013\u0010\u0085\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u0086\u0001X\u008a\u0084\u0002²\u0006\u0018\u0010\u0088\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0005\u0012\u00030\u0089\u00010\u007fX\u008a\u0084\u0002²\u0006\u0013\u0010\u008a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u0086\u0001X\u008a\u0084\u0002²\u0006\u0018\u0010\u008b\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0012\u0005\u0012\u00030\u0089\u00010\u007fX\u008a\u0084\u0002²\u0006\u0012\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u008d\u0001X\u008a\u0084\u0002"}, d2 = {"HelperAccentLight", "Landroidx/compose/ui/graphics/Color;", "getHelperAccentLight", "()J", "J", "HelperAccentDark", "getHelperAccentDark", "helperAccent", "(Landroidx/compose/runtime/Composer;I)J", "HelperAccentStatic", "getHelperAccentStatic", "HelperStatusGreen", "getHelperStatusGreen", "HelperStatusYellow", "getHelperStatusYellow", "HelperStatusRed", "getHelperStatusRed", "helperModelStrategyLabel", "", "f", "Lcom/openminis/app/ui/chat/HelperPhase$Finished;", "(Lcom/openminis/app/ui/chat/HelperPhase$Finished;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "helperToolLabel", HintConstants.AUTOFILL_HINT_NAME, "parseJson", "Lorg/json/JSONObject;", "content", "parseHelperBlock", "Lcom/openminis/app/ui/chat/HelperBlockInfo;", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "HelperControlRow", "", "text", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "helperControlPayload", "helperControlSummary", "(Lcom/openminis/app/ui/chat/AssistantBlock;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "helperControlSummaryText", "string", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "id", "count", "helperStatusLabel", NotificationCompat.CATEGORY_STATUS, "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "helperStatusColor", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)J", "helperStatusGlyph", "Landroidx/compose/ui/graphics/vector/ImageVector;", "helperElapsedLabel", "s", "helperToolIcon", "HelperSpinner", "size", "stroke", "", "(IFLandroidx/compose/runtime/Composer;II)V", "HelperToolBlock", "onOpenDetail", "Lkotlin/Function1;", "onStop", "Lkotlin/Function0;", "onStart", "onResume", "", "(Lcom/openminis/app/ui/chat/AssistantBlock;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "AgentChip", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "TierChip", "tier", "tinted", "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "ThinkingLevelPill", "level", "Lcom/openminis/app/data/model/ThinkingLevel;", "(Lcom/openminis/app/data/model/ThinkingLevel;Landroidx/compose/runtime/Composer;I)V", "HelperSecondLine", "info", "(Lcom/openminis/app/ui/chat/HelperBlockInfo;Landroidx/compose/runtime/Composer;I)V", "HelperThumbContent", "(Lcom/openminis/app/ui/chat/AssistantBlock;Landroidx/compose/runtime/Composer;I)V", "AgentDetailCard", ChatSearchUnits.TITLE, "icon", "iconTint", "trailing", "Landroidx/compose/runtime/Composable;", ChatSearchUnits.BODY, "AgentDetailCard-T042LqI", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "HelperControlDetailContent", ShellService.KEY_COPY_SUMMARY, "(Lcom/openminis/app/ui/chat/AssistantBlock;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "HelperDetailContent", "syntheticBlock", "Lcom/openminis/app/agent/jobs/AgentCallback;", "AgentCallbackCard", "callback", "onTap", "(Lcom/openminis/app/agent/jobs/AgentCallback;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "AgentTranscriptScreen", "sessionId", "onBack", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "HelperTranscript", "vm", "Lcom/openminis/app/ui/chat/ChatViewModel;", "accent", "onOpenCallback", "HelperTranscript-sW7UJKQ", "(Lcom/openminis/app/ui/chat/ChatViewModel;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "app_githubDebug", "resuming", "latestImagePath", "digest", "Lcom/openminis/app/ui/chat/SubAgentRunDigest;", "clock", "Lcom/openminis/app/ui/chat/SubAgentRunClock;", "nowMs", "", "isStreaming", "jobs", "", "Lcom/openminis/app/agent/jobs/AgentJob;", "sessionTitle", MainScreenWatch.KEY_NOW, "callbackDetailBlock", "selectedId", "transcriptMessages", "", "Lcom/openminis/app/ui/chat/ChatMessage;", "transcriptStreaming", "Lcom/openminis/app/ui/chat/StreamingDelta;", "messages", "streaming", "revealedUsage", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HelperUiKt {
    private static final long HelperAccentLight = ColorKt.Color(4286336475L);
    private static final long HelperAccentDark = ColorKt.Color(4291406069L);
    private static final long HelperAccentStatic = ColorKt.Color(4288379887L);
    private static final long HelperStatusGreen = OmegaTokens.INSTANCE.m9415getOk0d7_KjU();
    private static final long HelperStatusYellow = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
    private static final long HelperStatusRed = OmegaTokens.INSTANCE.m9411getBad0d7_KjU();

    /* JADX INFO: compiled from: HelperUi.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HelperRunner.SubAgentCall.values().length];
            try {
                iArr[HelperRunner.SubAgentCall.STATUS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[HelperRunner.SubAgentCall.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[HelperRunner.SubAgentCall.STEER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[HelperRunner.SubAgentCall.CANCEL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentCallbackCard$lambda$156(AgentCallback agentCallback, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        AgentCallbackCard(agentCallback, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentChip$lambda$50(String str, int i, Composer composer, int i2) {
        AgentChip(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentDetailCard_T042LqI$lambda$75(String str, ImageVector imageVector, long j, Function2 function2, Function2 function3, int i, int i2, Composer composer, int i3) {
        m10680AgentDetailCardT042LqI(str, imageVector, j, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentTranscriptScreen$lambda$176(String str, Function0 function0, int i, Composer composer, int i2) {
        AgentTranscriptScreen(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperControlDetailContent$lambda$80(AssistantBlock assistantBlock, String str, int i, Composer composer, int i2) {
        HelperControlDetailContent(assistantBlock, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperControlRow$lambda$23(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        HelperControlRow(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperDetailContent$lambda$136(AssistantBlock assistantBlock, int i, Composer composer, int i2) {
        HelperDetailContent(assistantBlock, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperDetailContent$lambda$81(AssistantBlock assistantBlock, int i, Composer composer, int i2) {
        HelperDetailContent(assistantBlock, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperSecondLine$lambda$60(HelperBlockInfo helperBlockInfo, int i, Composer composer, int i2) {
        HelperSecondLine(helperBlockInfo, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperSpinner$lambda$42(int i, float f, int i2, int i3, Composer composer, int i4) {
        HelperSpinner(i, f, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperThumbContent$lambda$71(AssistantBlock assistantBlock, int i, Composer composer, int i2) {
        HelperThumbContent(assistantBlock, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperToolBlock$lambda$49(AssistantBlock assistantBlock, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Modifier modifier, int i, int i2, Composer composer, int i3) {
        HelperToolBlock(assistantBlock, function1, function0, function2, function3, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperTranscript_sW7UJKQ$lambda$194(ChatViewModel chatViewModel, long j, Function1 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        m10681HelperTranscriptsW7UJKQ(chatViewModel, j, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ThinkingLevelPill$lambda$53(ThinkingLevel thinkingLevel, int i, Composer composer, int i2) {
        ThinkingLevelPill(thinkingLevel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TierChip$lambda$51(String str, boolean z, int i, int i2, Composer composer, int i3) {
        TierChip(str, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final long getHelperAccentLight() {
        return HelperAccentLight;
    }

    public static final long getHelperAccentDark() {
        return HelperAccentDark;
    }

    public static final long helperAccent(Composer $composer, int $changed) {
        $composer.startReplaceGroup(1172840779);
        ComposerKt.sourceInformation($composer, "C(helperAccent)115@5818L10:HelperUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1172840779, $changed, -1, "com.openminis.app.ui.chat.helperAccent (HelperUi.kt:115)");
        }
        long j = ChatColorsKt.getChatColors($composer, 0).isDark() ? HelperAccentDark : HelperAccentLight;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return j;
    }

    public static final long getHelperAccentStatic() {
        return HelperAccentStatic;
    }

    public static final long getHelperStatusGreen() {
        return HelperStatusGreen;
    }

    public static final long getHelperStatusYellow() {
        return HelperStatusYellow;
    }

    public static final long getHelperStatusRed() {
        return HelperStatusRed;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x00c5  */
    private static final String helperModelStrategyLabel(HelperPhase.Finished f, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-139974733);
        ComposerKt.sourceInformation($composer, "C(helperModelStrategyLabel):HelperUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-139974733, $changed, -1, "com.openminis.app.ui.chat.helperModelStrategyLabel (HelperUi.kt:175)");
        }
        String group = f.getModelGroupName();
        String modelOrigin = f.getModelOrigin();
        String strStringResource = null;
        if (modelOrigin != null) {
            switch (modelOrigin) {
                case "inherited":
                    $composer.startReplaceGroup(-610316439);
                    ComposerKt.sourceInformation($composer, "178@9013L49");
                    strStringResource = StringResources_androidKt.stringResource(R.string.agent_strategy_inherited, $composer, 0);
                    $composer.endReplaceGroup();
                    break;
                case "pinned":
                    $composer.startReplaceGroup(-1739673296);
                    ComposerKt.sourceInformation($composer, "*181@9288L50");
                    if (group != null) {
                        String it = StringResources_androidKt.stringResource(R.string.agent_strategy_pinned, new Object[]{group}, $composer, 0);
                        strStringResource = it;
                    }
                    $composer.endReplaceGroup();
                    break;
                case "sub_group":
                    $composer.startReplaceGroup(-1739761491);
                    ComposerKt.sourceInformation($composer, "*180@9199L53");
                    if (group != null) {
                        String it2 = StringResources_androidKt.stringResource(R.string.agent_strategy_sub_group, new Object[]{group}, $composer, 0);
                        strStringResource = it2;
                    }
                    $composer.endReplaceGroup();
                    break;
                case "default_group":
                    $composer.startReplaceGroup(-1739856599);
                    ComposerKt.sourceInformation($composer, "*179@9103L57");
                    if (group != null) {
                        String it3 = StringResources_androidKt.stringResource(R.string.agent_strategy_default_group, new Object[]{group}, $composer, 0);
                        strStringResource = it3;
                    }
                    $composer.endReplaceGroup();
                    break;
                default:
                    $composer.startReplaceGroup(-1739600571);
                    $composer.endReplaceGroup();
                    break;
            }
        } else {
            $composer.startReplaceGroup(-1739600571);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    public static final String helperToolLabel(String name) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(name, "name");
        String spaced = StringsKt.replace$default(StringsKt.replace$default(name, '_', ' ', false, 4, (Object) null), Soundex.SILENT_MARKER, ' ', false, 4, (Object) null);
        if (!(spaced.length() > 0)) {
            return spaced;
        }
        StringBuilder sb = new StringBuilder();
        char it = spaced.charAt(0);
        if (Character.isLowerCase(it)) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            strValueOf = CharsKt.titlecase(it, US);
        } else {
            strValueOf = String.valueOf(it);
        }
        StringBuilder sbAppend = sb.append((Object) strValueOf);
        String strSubstring = spaced.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return sbAppend.append(strSubstring).toString();
    }

    private static final JSONObject parseJson(String content) {
        Object objM13175constructorimpl;
        String c = StringsKt.trim((CharSequence) content).toString();
        if (!StringsKt.startsWith$default(c, "{", false, 2, (Object) null)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(c));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (JSONObject) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    public static final HelperBlockInfo parseHelperBlock(AssistantBlock block) {
        Intrinsics.checkNotNullParameter(block, "block");
        String toolTitle = block.getToolTitle();
        if (toolTitle.length() == 0) {
            toolTitle = block.getToolName();
        }
        String title = toolTitle;
        JSONObject o = parseJson(block.getContent());
        if (o == null) {
            return new HelperBlockInfo(title, HelperPhase.Starting.INSTANCE, null, null, null, null, 32, null);
        }
        String strOptString = o.optString("child_session_id", "");
        String str = null;
        if (strOptString.length() == 0) {
            strOptString = null;
        }
        String childId = strOptString;
        String strOptString2 = o.optString(ShellService.KEY_COPY_SUMMARY, "");
        if (strOptString2.length() == 0) {
            strOptString2 = null;
        }
        String str2 = strOptString2;
        String summaryLine = str2 != null ? StringsKt.removePrefix(str2, (CharSequence) "Summary: ") : null;
        String status = o.optString(NotificationCompat.CATEGORY_STATUS, "");
        boolean liveRunning = block.getToolStatus() == ToolBlockStatus.RUNNING || block.getToolStatus() == ToolBlockStatus.PENDING || block.getToolStatus() == ToolBlockStatus.STREAMING;
        if (Intrinsics.areEqual(status, "queued")) {
            HelperRunner helperRunner = HelperRunner.INSTANCE;
            String toolArgs = block.getToolArgs();
            if (toolArgs.length() == 0) {
                toolArgs = null;
            }
            String str3 = toolArgs;
            String content = block.getContent();
            if (!(content.length() == 0)) {
                str = content;
            }
            if (helperRunner.isControlOnly(str3, str)) {
                return new HelperBlockInfo(title, new HelperPhase.Queued(o.optInt("queued_behind", 0)), childId, null, summaryLine, null, 32, null);
            }
            return HelperRunner.INSTANCE.isQueuedLive(block.getId()) ? new HelperBlockInfo(title, new HelperPhase.Queued(o.optInt("queued_behind", 0)), childId, null, summaryLine, null, 32, null) : new HelperBlockInfo(title, HelperPhase.NeverStarted.INSTANCE, childId, null, summaryLine, null, 32, null);
        }
        String status2 = status;
        if (Intrinsics.areEqual(status2, "running")) {
            if (liveRunning) {
                String strOptString3 = o.optString("tool", "");
                if (strOptString3.length() == 0) {
                    strOptString3 = null;
                }
                String tool = strOptString3;
                String strOptString4 = o.optString(MainScreenWatch.KEY_ACTIVITY, "");
                if (strOptString4.length() == 0) {
                    strOptString4 = o.optString("tool_status", "");
                }
                String activity = strOptString4;
                long elapsed = o.optLong("elapsed_s", -1L);
                String clock = (elapsed < 0 || !o.has("elapsed_s")) ? "" : HelperRunner.INSTANCE.formatClock(((long) 1000) * elapsed);
                String strOptString5 = o.optString("last_message", "");
                if (!(strOptString5.length() == 0)) {
                    str = strOptString5;
                }
                String last = str;
                Intrinsics.checkNotNull(activity);
                return new HelperBlockInfo(title, new HelperPhase.Running(tool, activity, clock), childId, last, summaryLine, null, 32, null);
            }
            status2 = BackupHistory.INTERRUPTED_MARKER;
        }
        String strOptString6 = o.optString("result", "");
        if (strOptString6.length() == 0) {
            strOptString6 = o.optString("detail", "");
        }
        String result = strOptString6;
        Intrinsics.checkNotNull(result);
        String str4 = (String) SequencesKt.firstOrNull(StringsKt.lineSequence(result));
        if (str4 == null) {
            str4 = "";
        }
        String firstLine = str4;
        String summary = firstLine.length() > 140 ? StringsKt.take(firstLine, 140) + ToolTextTail.ELLIPSIS : firstLine;
        Intrinsics.checkNotNull(status2);
        String strOptString7 = o.optString("tier_used", "");
        if (strOptString7.length() == 0) {
            strOptString7 = null;
        }
        String str5 = strOptString7;
        String strOptString8 = o.optString("model_used", "");
        if (strOptString8.length() == 0) {
            strOptString8 = null;
        }
        String str6 = strOptString8;
        String strOptString9 = o.optString("model_origin", "");
        if (strOptString9.length() == 0) {
            strOptString9 = null;
        }
        String str7 = strOptString9;
        String strOptString10 = o.optString("model_group_name", "");
        if (strOptString10.length() == 0) {
            strOptString10 = null;
        }
        String str8 = strOptString10;
        Integer numValueOf = o.has("elapsed_s") ? Integer.valueOf(o.optInt("elapsed_s")) : null;
        boolean zOptBoolean = o.optBoolean("escalation_requested", false);
        boolean zHas = o.has("delivered_as");
        boolean zOptBoolean2 = o.optBoolean("model_group_unavailable", false);
        HelperRunner.ErrorKind.Companion companion = HelperRunner.ErrorKind.INSTANCE;
        String strOptString11 = o.optString("error_kind", "");
        if (strOptString11.length() == 0) {
            strOptString11 = null;
        }
        HelperRunner.ErrorKind errorKindFromWire = companion.fromWire(strOptString11);
        String strOptString12 = o.optString("error_detail", "");
        if (strOptString12.length() == 0) {
            strOptString12 = null;
        }
        HelperPhase.Finished finished = new HelperPhase.Finished(status2, str5, str6, numValueOf, summary, zOptBoolean, zHas, childId, zOptBoolean2, str7, str8, errorKindFromWire, strOptString12);
        String str9 = result;
        if (str9.length() == 0) {
            str9 = null;
        }
        String str10 = str9;
        String strOptString13 = o.optString("agent", "");
        Intrinsics.checkNotNullExpressionValue(strOptString13, "optString(...)");
        String string = StringsKt.trim((CharSequence) strOptString13).toString();
        if (!(string.length() == 0)) {
            str = string;
        }
        return new HelperBlockInfo(title, finished, childId, str10, summaryLine, str);
    }

    public static final void HelperControlRow(final String text, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer $composer3 = $composer.startRestartGroup(-435807235);
        ComposerKt.sourceInformation($composer3, "C(HelperControlRow)P(1)346@17941L578:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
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
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-435807235, $dirty2, -1, "com.openminis.app.ui.chat.HelperControlRow (HelperUi.kt:345)");
            }
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(2), 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i4 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1410328359, "C354@18245L10,351@18147L177,360@18407L10,357@18333L180:HelperUi.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(11)), ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), $composer3, 432, 0);
            Modifier modifier4 = modifier3;
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 3072, 3120, 120818);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.HelperControlRow$lambda$23(text, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final String helperControlPayload(AssistantBlock block) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(block, "block");
        HelperRunner helperRunner = HelperRunner.INSTANCE;
        String toolArgs = block.getToolArgs();
        if (toolArgs.length() == 0) {
            toolArgs = null;
        }
        String str = toolArgs;
        String content = block.getContent();
        if (content.length() == 0) {
            content = null;
        }
        if (!helperRunner.isControlOnly(str, content)) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(block.getToolArgs()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject args = (JSONObject) objM13175constructorimpl;
        if (args == null) {
            return null;
        }
        String strOptString = args.optString("message");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String it = StringsKt.trim((CharSequence) strOptString).toString();
        if (!(it.length() > 0)) {
            it = null;
        }
        if (it != null) {
            return it;
        }
        JSONArray arr = args.optJSONArray("child_session_ids");
        if (arr != null) {
            Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
            Collection destination$iv$iv = new ArrayList();
            Iterator<Integer> it2 = $this$mapNotNull$iv.iterator();
            while (it2.hasNext()) {
                int element$iv$iv$iv = ((IntIterator) it2).nextInt();
                String p0 = arr.optString(element$iv$iv$iv);
                if (!(p0.length() > 0)) {
                    p0 = null;
                }
                if (p0 != null) {
                    destination$iv$iv.add(p0);
                }
            }
            List ids = (List) destination$iv$iv;
            if (!ids.isEmpty()) {
                return CollectionsKt.joinToString$default(ids, StringUtils.LF, null, null, 0, null, new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HelperUiKt.helperControlPayload$lambda$31$lambda$30((String) obj);
                    }
                }, 30, null);
            }
        }
        String it3 = args.optString("child_session_id");
        Intrinsics.checkNotNull(it3);
        if (!(it3.length() > 0)) {
            it3 = null;
        }
        if (it3 != null) {
            return StringsKt.take(it3, 8);
        }
        String it4 = args.optString("job_id");
        Intrinsics.checkNotNull(it4);
        if (!(it4.length() > 0)) {
            it4 = null;
        }
        if (it4 != null) {
            return StringsKt.take(it4, 8);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence helperControlPayload$lambda$31$lambda$30(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.take(it, 8);
    }

    public static final String helperControlSummary(AssistantBlock block, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(block, "block");
        $composer.startReplaceGroup(659294335);
        ComposerKt.sourceInformation($composer, "C(helperControlSummary)395@20045L7,396@20074L196:HelperUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(659294335, $changed, -1, "com.openminis.app.ui.chat.helperControlSummary (HelperUi.kt:394)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = $composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd($composer);
        final Resources res = ((Context) objConsume).getResources();
        Object toolArgs = block.getToolArgs();
        Object content = block.getContent();
        $composer.startReplaceGroup(-1281340595);
        ComposerKt.sourceInformation($composer, "CC(remember):HelperUi.kt#9igjgp");
        boolean invalid$iv = $composer.changed(toolArgs) | $composer.changed(content) | $composer.changed(res);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = helperControlSummaryText(block, new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.helperControlSummary$lambda$37$lambda$36(res, ((Integer) obj).intValue(), (Integer) obj2);
                }
            });
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        String str = (String) it$iv;
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String helperControlSummary$lambda$37$lambda$36(Resources $res, int id, Integer count) {
        String string = count == null ? $res.getString(id) : $res.getString(id, count);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final String helperControlSummaryText(AssistantBlock block, Function2<? super Integer, ? super Integer, String> string) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(string, "string");
        HelperRunner helperRunner = HelperRunner.INSTANCE;
        String toolArgs = block.getToolArgs();
        if (toolArgs.length() == 0) {
            toolArgs = null;
        }
        String str = toolArgs;
        String content = block.getContent();
        if (content.length() == 0) {
            content = null;
        }
        HelperRunner.SubAgentCall call = helperRunner.classifyCall(str, content);
        if (call == HelperRunner.SubAgentCall.DELEGATE) {
            return null;
        }
        HelperRunner helperRunner2 = HelperRunner.INSTANCE;
        String content2 = block.getContent();
        if (content2.length() == 0) {
            content2 = null;
        }
        Integer count = helperRunner2.controlCount(call, content2);
        switch (WhenMappings.$EnumSwitchMapping$0[call.ordinal()]) {
            case 1:
                return count != null ? string.invoke(Integer.valueOf(R.string.agent_control_checked_n), count) : string.invoke(Integer.valueOf(R.string.agent_control_checked), null);
            case 2:
                return count != null ? string.invoke(Integer.valueOf(R.string.agent_control_resumed_n), count) : string.invoke(Integer.valueOf(R.string.agent_control_resumed), null);
            case 3:
                return string.invoke(Integer.valueOf(R.string.agent_control_steered), null);
            case 4:
                return string.invoke(Integer.valueOf(R.string.agent_control_stopped), null);
            default:
                return string.invoke(Integer.valueOf(R.string.agent_control_generic), null);
        }
    }

    public static final String helperStatusLabel(HelperPhase.Finished f, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(f, "f");
        $composer.startReplaceGroup(2105279521);
        ComposerKt.sourceInformation($composer, "C(helperStatusLabel)438@22209L27:HelperUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2105279521, $changed, -1, "com.openminis.app.ui.chat.helperStatusLabel (HelperUi.kt:438)");
        }
        HelperRunner.ErrorKind it = f.getErrorKind();
        $composer.startReplaceGroup(-2036169312);
        ComposerKt.sourceInformation($composer, "*438@22181L22");
        String strStringResource = it == null ? null : StringResources_androidKt.stringResource(it.getRes(), $composer, 0);
        $composer.endReplaceGroup();
        if (strStringResource == null) {
            strStringResource = helperStatusLabel(f.getStatus(), $composer, 0);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x00ff  */
    public static final String helperStatusLabel(String status, Composer $composer, int $changed) {
        String strStringResource;
        Intrinsics.checkNotNullParameter(status, "status");
        $composer.startReplaceGroup(1532141312);
        ComposerKt.sourceInformation($composer, "C(helperStatusLabel):HelperUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1532141312, $changed, -1, "com.openminis.app.ui.chat.helperStatusLabel (HelperUi.kt:441)");
        }
        switch (status) {
            case "interrupted":
                $composer.startReplaceGroup(-2036153388);
                ComposerKt.sourceInformation($composer, "447@22672L50");
                strStringResource = StringResources_androidKt.stringResource(R.string.helper_status_interrupted, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case "completed":
                $composer.startReplaceGroup(-2036163950);
                ComposerKt.sourceInformation($composer, "442@22342L48");
                strStringResource = StringResources_androidKt.stringResource(R.string.helper_status_completed, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case "timeout":
                $composer.startReplaceGroup(-2036159664);
                ComposerKt.sourceInformation($composer, "444@22476L46");
                strStringResource = StringResources_androidKt.stringResource(R.string.helper_status_timeout, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case "failed":
                $composer.startReplaceGroup(-2036157649);
                ComposerKt.sourceInformation($composer, "445@22539L45");
                strStringResource = StringResources_androidKt.stringResource(R.string.helper_status_failed, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case "rejected":
                $composer.startReplaceGroup(-2036155599);
                ComposerKt.sourceInformation($composer, "446@22603L47");
                strStringResource = StringResources_androidKt.stringResource(R.string.helper_status_rejected, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case "no_deliverable":
                $composer.startReplaceGroup(-2036146953);
                ComposerKt.sourceInformation($composer, "450@22873L53");
                strStringResource = StringResources_androidKt.stringResource(R.string.helper_status_no_deliverable, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case "cancelled":
                $composer.startReplaceGroup(-2036161774);
                ComposerKt.sourceInformation($composer, "443@22410L48");
                strStringResource = StringResources_androidKt.stringResource(R.string.helper_status_cancelled, $composer, 0);
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(-2036134960);
                ComposerKt.sourceInformation($composer, "455@23248L46");
                strStringResource = StringResources_androidKt.stringResource(R.string.helper_status_unknown, $composer, 0);
                $composer.endReplaceGroup();
                break;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    public static final long helperStatusColor(String status, Composer $composer, int $changed) {
        long jM12741getSecondaryText0d7_KjU;
        Intrinsics.checkNotNullParameter(status, "status");
        $composer.startReplaceGroup(427069513);
        ComposerKt.sourceInformation($composer, "C(helperStatusColor)476@24478L10:HelperUi.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(427069513, $changed, -1, "com.openminis.app.ui.chat.helperStatusColor (HelperUi.kt:463)");
        }
        switch (status) {
            case "interrupted":
                jM12741getSecondaryText0d7_KjU = HelperStatusYellow;
                break;
            case "completed":
                jM12741getSecondaryText0d7_KjU = HelperStatusGreen;
                break;
            case "timeout":
                jM12741getSecondaryText0d7_KjU = HelperStatusYellow;
                break;
            case "failed":
            case "rejected":
                jM12741getSecondaryText0d7_KjU = HelperStatusRed;
                break;
            case "no_deliverable":
            case "cancelled":
                jM12741getSecondaryText0d7_KjU = HelperStatusYellow;
                break;
            default:
                jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer, 0).m12741getSecondaryText0d7_KjU();
                break;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return jM12741getSecondaryText0d7_KjU;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (r1.equals("rejected") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
    
        if (r1.equals("failed") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        if (r1.equals("timeout") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
    
        if (r1.equals(com.openminis.app.backup.BackupHistory.INTERRUPTED_MARKER) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r1.equals(com.mibot.core.remote.RemoteStatus.CANCELLED) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r1.equals(com.openminis.app.agent.jobs.HelperRunner.NO_DELIVERABLE) == false) goto L28;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImageVector helperStatusGlyph(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        switch (status.hashCode()) {
            case -1947652542:
                break;
            case -1402931637:
                if (status.equals("completed")) {
                    return CheckKt.getCheck(Icons.INSTANCE.getDefault());
                }
                return HelpOutlineKt.getHelpOutline(Icons.AutoMirrored.Filled.INSTANCE);
            case -1313911455:
                break;
            case -1281977283:
                break;
            case -608496514:
                break;
            case 444552833:
                break;
            case 476588369:
                break;
            default:
                return HelpOutlineKt.getHelpOutline(Icons.AutoMirrored.Filled.INSTANCE);
        }
        return PriorityHighKt.getPriorityHigh(Icons.INSTANCE.getDefault());
    }

    public static final String helperElapsedLabel(int s) {
        StringBuilder sbAppend;
        if (s >= 60) {
            sbAppend = new StringBuilder().append(s / 60).append("m ").append(s % 60);
        } else {
            sbAppend = new StringBuilder().append(s);
        }
        return sbAppend.append("s").toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        if (r1.equals("subagent_task") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r1.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_TOOL_NAME) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r1.equals("") == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r1.equals(com.openminis.app.agent.jobs.HelperRunner.LEGACY_STATUS_TOOL_NAME) == false) goto L18;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImageVector helperToolIcon(String name) {
        if (name != null) {
            switch (name.hashCode()) {
                case 0:
                    break;
                case 330415103:
                    break;
                case 1646048447:
                    break;
                case 1727728236:
                    break;
                default:
                    return ChatToolFormattingKt.toolIconFor(name);
            }
        }
        return GroupsKt.getGroups(Icons.INSTANCE.getDefault());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HelperSpinner(final int size, final float stroke, Composer $composer, final int $changed, final int i) {
        Composer $composer2 = $composer.startRestartGroup(1967484846);
        ComposerKt.sourceInformation($composer2, "C(HelperSpinner)507@25840L14,507@25814L101:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(size) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(stroke) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (i2 != 0) {
                stroke = 2.0f;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1967484846, $dirty2, -1, "com.openminis.app.ui.chat.HelperSpinner (HelperUi.kt:505)");
            }
            float $this$dp$iv = stroke;
            DecorativeAnimationKt.m11092DecorativeSpinnereYu_1M(helperAccent($composer2, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(size)), Dp.m7946constructorimpl($this$dp$iv), 0.0f, 0, $composer2, 0, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.HelperSpinner$lambda$42(size, stroke, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void HelperToolBlock(final AssistantBlock block, final Function1<? super String, Unit> onOpenDetail, Function0<Unit> function0, Function0<Unit> function1, Function0<Boolean> function2, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function3;
        Function0<Unit> function4;
        Function0<Boolean> function5;
        Modifier.Companion modifier2;
        Function0<Unit> function6;
        Function2 action;
        Function0<Unit> function7;
        Modifier modifier3;
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(onOpenDetail, "onOpenDetail");
        Composer $composer2 = $composer.startRestartGroup(-1361948722);
        ComposerKt.sourceInformation($composer2, "C(HelperToolBlock)P(!1,2,5,4,3)541@27319L86,545@27665L44,546@27727L14,609@30813L26,610@30864L42,612@30952L1572,639@32557L477,607@30755L2279:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onOpenDetail) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function3 = function0;
        } else if (($changed & 384) == 0) {
            function3 = function0;
            $dirty |= $composer2.changedInstance(function3) ? 256 : 128;
        } else {
            function3 = function0;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function4 = function1;
        } else if (($changed & 3072) == 0) {
            function4 = function1;
            $dirty |= $composer2.changedInstance(function4) ? 2048 : 1024;
        } else {
            function4 = function1;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            function5 = function2;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            function5 = function2;
            $dirty |= $composer2.changedInstance(function5) ? 16384 : 8192;
        } else {
            function5 = function2;
        }
        int i5 = i & 32;
        if (i5 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            modifier2 = modifier;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 131072 : 65536;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 74899) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function7 = function3;
            function6 = function4;
            modifier3 = modifier2;
        } else {
            Function0<Unit> function8 = i2 != 0 ? null : function3;
            Function0<Unit> function9 = i3 != 0 ? null : function4;
            Function0<Boolean> function10 = i4 != 0 ? null : function5;
            if (i5 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1361948722, $dirty, -1, "com.openminis.app.ui.chat.HelperToolBlock (HelperUi.kt:540)");
            }
            String content = block.getContent();
            ToolBlockStatus toolStatus = block.getToolStatus();
            String toolTitle = block.getToolTitle();
            $composer2.startReplaceGroup(1238756267);
            ComposerKt.sourceInformation($composer2, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(content) | $composer2.changed(toolStatus) | $composer2.changed(toolTitle);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = parseHelperBlock(block);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final HelperBlockInfo info = (HelperBlockInfo) it$iv;
            $composer2.endReplaceGroup();
            String id = block.getId();
            $composer2.startReplaceGroup(1238767297);
            ComposerKt.sourceInformation($composer2, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(id);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState resuming$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            final long accent = helperAccent($composer2, 0);
            if (!(info.getPhase() instanceof HelperPhase.NeverStarted) || function9 == null) {
                function6 = function9;
                HelperPhase.Finished finished = info.getFinished();
                if (Intrinsics.areEqual(finished != null ? finished.getStatus() : null, BackupHistory.INTERRUPTED_MARKER) && function10 != null) {
                    $composer2.startReplaceGroup(-251616277);
                    ComposerKt.sourceInformation($composer2, "571@28959L1098");
                    Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-431833283, true, new HelperUiKt$HelperToolBlock$action$2(resuming$delegate, function10), $composer2, 54);
                    $composer2.endReplaceGroup();
                    action = function2RememberComposableLambda;
                } else if (!info.isRunning() || function8 == null) {
                    $composer2.startReplaceGroup(-249870296);
                    $composer2.endReplaceGroup();
                    action = null;
                } else {
                    $composer2.startReplaceGroup(-250474454);
                    ComposerKt.sourceInformation($composer2, "594@30126L587");
                    Function2 function2RememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1134429122, true, new HelperUiKt$HelperToolBlock$action$3(function8), $composer2, 54);
                    $composer2.endReplaceGroup();
                    action = function2RememberComposableLambda2;
                }
            } else {
                $composer2.startReplaceGroup(-252550834);
                ComposerKt.sourceInformation($composer2, "551@28025L839");
                function6 = function9;
                Function2 function2RememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(385388742, true, new HelperUiKt$HelperToolBlock$action$1(function9), $composer2, 54);
                $composer2.endReplaceGroup();
                action = function2RememberComposableLambda3;
            }
            $composer2.startReplaceGroup(1238868015);
            ComposerKt.sourceInformation($composer2, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv3 = (($dirty & 112) == 32) | (($dirty & 14) == 4);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HelperUiKt.HelperToolBlock$lambda$48$lambda$47(onOpenDetail, block);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            TaskCardFrameKt.m10894TaskCardFrameAnklqjM(accent, (Function0) it$iv3, StringResources_androidKt.stringResource(R.string.agent_open_detail, $composer2, 0), modifier2, false, ComposableLambdaKt.rememberComposableLambda(1400058294, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt.HelperToolBlock.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C:HelperUi.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1400058294, $changed2, -1, "com.openminis.app.ui.chat.HelperToolBlock.<anonymous> (HelperUi.kt:613)");
                        }
                        HelperPhase.Finished f = info.getFinished();
                        if (info.isRunning() && (info.getPhase() instanceof HelperPhase.Running)) {
                            $composer3.startReplaceGroup(90516421);
                            ComposerKt.sourceInformation($composer3, "620@31462L17");
                            HelperUiKt.HelperSpinner(13, 0.0f, $composer3, 6, 2);
                            $composer3.endReplaceGroup();
                        } else if (f != null) {
                            $composer3.startReplaceGroup(-1488906318);
                            ComposerKt.sourceInformation($composer3, "623@31618L27,621@31509L188");
                            IconKt.m2682Iconww6aTOc(HelperUiKt.helperStatusGlyph(f.getStatus()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(13)), HelperUiKt.helperStatusColor(f.getStatus(), $composer3, 0), $composer3, 432, 0);
                            $composer3.endReplaceGroup();
                        } else if (info.getPhase() instanceof HelperPhase.Queued) {
                            $composer3.startReplaceGroup(-1488206865);
                            ComposerKt.sourceInformation($composer3, "631@32215L159");
                            IconKt.m2682Iconww6aTOc(PauseKt.getPause(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(13)), accent, $composer3, 432, 0);
                            $composer3.endReplaceGroup();
                        } else {
                            $composer3.startReplaceGroup(-1488026135);
                            ComposerKt.sourceInformation($composer3, "635@32399L101");
                            IconKt.m2682Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(13)), accent, $composer3, 432, 0);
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
            }, $composer2, 54), action, null, ComposableLambdaKt.rememberComposableLambda(1077730883, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt.HelperToolBlock.3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope TaskCardFrame, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(TaskCardFrame, "$this$TaskCardFrame");
                    ComposerKt.sourceInformation($composer3, "C640@32584L391,640@32567L408,648@33002L26,648@32984L44:HelperUi.kt#6dln9g");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1077730883, $changed2, -1, "com.openminis.app.ui.chat.HelperToolBlock.<anonymous> (HelperUi.kt:640)");
                        }
                        final HelperBlockInfo helperBlockInfo = info;
                        TaskCardFrameKt.TaskCardTitleRow(ComposableLambdaKt.rememberComposableLambda(297025495, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt.HelperToolBlock.3.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope TaskCardTitleRow, Composer $composer4, int $changed3) {
                                Intrinsics.checkNotNullParameter(TaskCardTitleRow, "$this$TaskCardTitleRow");
                                ComposerKt.sourceInformation($composer4, "C645@32865L62,646@32940L25:HelperUi.kt#6dln9g");
                                if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(297025495, $changed3, -1, "com.openminis.app.ui.chat.HelperToolBlock.<anonymous>.<anonymous> (HelperUi.kt:645)");
                                    }
                                    String agent = helperBlockInfo.getAgent();
                                    $composer4.startReplaceGroup(-672378746);
                                    ComposerKt.sourceInformation($composer4, "645@32889L37");
                                    if (agent == null) {
                                        agent = StringResources_androidKt.stringResource(R.string.helper_label, $composer4, 0);
                                    }
                                    $composer4.endReplaceGroup();
                                    HelperUiKt.AgentChip(agent, $composer4, 0);
                                    TaskCardFrameKt.TaskCardTitle(helperBlockInfo.getTitle(), $composer4, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }, $composer3, 54), $composer3, 6);
                        final HelperBlockInfo helperBlockInfo2 = info;
                        TaskCardFrameKt.TaskCardStatusRow(ComposableLambdaKt.rememberComposableLambda(380141891, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt.HelperToolBlock.3.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope TaskCardStatusRow, Composer $composer4, int $changed3) {
                                Intrinsics.checkNotNullParameter(TaskCardStatusRow, "$this$TaskCardStatusRow");
                                ComposerKt.sourceInformation($composer4, "C648@33004L22:HelperUi.kt#6dln9g");
                                if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                    $composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(380141891, $changed3, -1, "com.openminis.app.ui.chat.HelperToolBlock.<anonymous>.<anonymous> (HelperUi.kt:648)");
                                }
                                HelperUiKt.HelperSecondLine(helperBlockInfo2, $composer4, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer3, 54), $composer3, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty >> 6) & 7168) | 100859904, 144);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function7 = function8;
            modifier3 = modifier2;
            function5 = function10;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0<Unit> function11 = function7;
            final Function0<Unit> function12 = function6;
            final Function0<Boolean> function13 = function5;
            final Modifier modifier4 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.HelperToolBlock$lambda$49(block, onOpenDetail, function11, function12, function13, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HelperToolBlock$lambda$45(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HelperToolBlock$lambda$46(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperToolBlock$lambda$48$lambda$47(Function1 $onOpenDetail, AssistantBlock $block) {
        $onOpenDetail.invoke($block.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentChip(final String text, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(351688784);
        ComposerKt.sourceInformation($composer2, "C(AgentChip)654@33111L14,654@33092L34:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(351688784, $dirty, -1, "com.openminis.app.ui.chat.AgentChip (HelperUi.kt:653)");
            }
            TaskCardFrameKt.m10893TaskCardChipRPmYEkk(text, helperAccent($composer2, 0), $composer2, $dirty & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.AgentChip$lambda$50(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TierChip(final String tier, boolean tinted, Composer $composer, final int $changed, final int i) {
        final boolean tinted2;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1905699859);
        ComposerKt.sourceInformation($composer3, "C(TierChip)659@33221L14,660@33240L378:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(tier) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            tinted2 = tinted;
        } else if (($changed & 48) == 0) {
            tinted2 = tinted;
            $dirty |= $composer3.changed(tinted2) ? 32 : 16;
        } else {
            tinted2 = tinted;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            boolean tinted3 = i2 != 0 ? false : tinted2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1905699859, $dirty2, -1, "com.openminis.app.ui.chat.TierChip (HelperUi.kt:658)");
            }
            long accent = helperAccent($composer3, 0);
            long sp = TextUnitKt.getSp(9);
            long sp2 = TextUnitKt.getSp(10);
            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
            GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
            $composer3.startReplaceGroup(1419140624);
            ComposerKt.sourceInformation($composer3, "662@33406L10");
            long jM12741getSecondaryText0d7_KjU = tinted3 ? accent : ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
            $composer3.endReplaceGroup();
            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
            $composer3.startReplaceGroup(1419144418);
            ComposerKt.sourceInformation($composer3, "663@33544L10");
            long jM5201copywmQWz5c = tinted3 ? Color.m5201copywmQWz5c(accent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(accent) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(accent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(accent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(accent) : 0.0f) : ChatColorsKt.getChatColors($composer3, 0).m12740getSecondaryBg0d7_KjU();
            $composer3.endReplaceGroup();
            long j = jM12741getSecondaryText0d7_KjU;
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(tier, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, jM5201copywmQWz5c, null, 2, null), Dp.m7946constructorimpl(5), Dp.m7946constructorimpl(1)), j, sp, (FontStyle) null, semiBold, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, sp2, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 14) | 199680, 6, 129936);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            tinted2 = tinted3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.TierChip$lambda$51(tier, tinted2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ThinkingLevelPill(final ThinkingLevel level, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(214486309);
        ComposerKt.sourceInformation($composer2, "C(ThinkingLevelPill)682@34239L10,677@34024L646:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(level) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(214486309, $dirty, -1, "com.openminis.app.ui.chat.ThinkingLevelPill (HelperUi.kt:676)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
            Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), ChatColorsKt.getChatColors($composer2, 0).m12740getSecondaryBg0d7_KjU(), null, 2, null), Dp.m7946constructorimpl(5), Dp.m7946constructorimpl(1));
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -615476094, "C687@34427L10,685@34337L157,691@34629L10,689@34503L161:HelperUi.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(PsychologyKt.getPsychology(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(9)), ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU(), $composer2, 432, 0);
            TextKt.m3225Text4IGK_g(level.getDisplayName(), (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(9), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(10), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 6, 130002);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.ThinkingLevelPill$lambda$53(level, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x029a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0311  */
    /* JADX WARN: Code duplicated, block: B:51:0x031d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0321  */
    /* JADX WARN: Code duplicated, block: B:62:0x044c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0478  */
    /* JADX WARN: Code duplicated, block: B:66:0x047a  */
    /* JADX WARN: Code duplicated, block: B:68:0x047d  */
    /* JADX WARN: Code duplicated, block: B:72:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:74:0x04f7  */
    public static final void HelperSecondLine(final HelperBlockInfo info, Composer $composer, final int $changed) {
        Composer $composer2;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> function2;
        RowScope $this$HelperSecondLine_u24lambda_u2456;
        Composer $composer3;
        RowScope $this$HelperSecondLine_u24lambda_u2457;
        Composer $composer$iv;
        Composer $composer4;
        String activity;
        boolean z;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Composer $composer5 = $composer.startRestartGroup(-272503069);
        ComposerKt.sourceInformation($composer5, "C(HelperSecondLine)698@34757L14:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer5.changed(info) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer5.getSkipping()) {
            $composer5.skipToGroupEnd();
            $composer2 = $composer5;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-272503069, $dirty2, -1, "com.openminis.app.ui.chat.HelperSecondLine (HelperUi.kt:697)");
            }
            long accent = helperAccent($composer5, 0);
            HelperPhase p = info.getPhase();
            if (p instanceof HelperPhase.Starting) {
                $composer5.startReplaceGroup(-1366687184);
                ComposerKt.sourceInformation($composer5, "700@34844L46,700@34938L10,700@34839L138");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.agent_status_starting, $composer5, 0), (Modifier) null, ChatColorsKt.getChatColors($composer5, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 3078, 121842);
                $composer5.endReplaceGroup();
                $composer2 = $composer5;
            } else if (p instanceof HelperPhase.Queued) {
                $composer5.startReplaceGroup(-1366074655);
                ComposerKt.sourceInformation($composer5, "708@35474L44,707@35456L153");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.agent_status_queued, $composer5, 0), (Modifier) null, accent, TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 3078, 121842);
                $composer5.endReplaceGroup();
                $composer2 = $composer5;
            } else if (p instanceof HelperPhase.NeverStarted) {
                $composer5.startReplaceGroup(-1365882455);
                ComposerKt.sourceInformation($composer5, "712@35667L51,713@35778L10,711@35649L177");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.agent_status_never_started, $composer5, 0), (Modifier) null, ChatColorsKt.getChatColors($composer5, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 3078, 121842);
                $composer5.endReplaceGroup();
                $composer2 = $composer5;
            } else if (p instanceof HelperPhase.Running) {
                $composer2 = $composer5;
                $composer2.startReplaceGroup(-1365645274);
                ComposerKt.sourceInformation($composer2, "715@35861L1044");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    localMap$iv$iv = localMap$iv$iv2;
                    function2 = function1;
                } else {
                    localMap$iv$iv = localMap$iv$iv2;
                    function2 = function1;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i2 = ((432 >> 6) & 112) | 6;
                    $this$HelperSecondLine_u24lambda_u2456 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, -406791224, "C723@36574L10,722@36443L280:HelperUi.kt#6dln9g");
                    $composer2.startReplaceGroup(679613898);
                    ComposerKt.sourceInformation($composer2, "717@36017L399");
                    if (((HelperPhase.Running) p).getTool() != null) {
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
                        ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_5, centerVertically2, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv2 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i4 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1594062750, "C718@36143L103,719@36267L131:HelperUi.kt#6dln9g");
                        $composer3 = $composer2;
                        $this$HelperSecondLine_u24lambda_u2457 = $this$HelperSecondLine_u24lambda_u2456;
                        $composer$iv = $composer2;
                        IconKt.m2682Iconww6aTOc(helperToolIcon(((HelperPhase.Running) p).getTool()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(11)), accent, $composer2, 432, 0);
                        TextKt.m3225Text4IGK_g(helperToolLabel(((HelperPhase.Running) p).getTool()), (Modifier) null, accent, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    } else {
                        $composer3 = $composer2;
                        $this$HelperSecondLine_u24lambda_u2457 = $this$HelperSecondLine_u24lambda_u2456;
                        $composer$iv = $composer2;
                    }
                    $composer3.endReplaceGroup();
                    $composer4 = $composer3;
                    $composer4.startReplaceGroup(679629401);
                    ComposerKt.sourceInformation($composer4, "*723@36486L38");
                    activity = ((HelperPhase.Running) p).getActivity();
                    if (activity.length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        activity = StringResources_androidKt.stringResource(R.string.agent_working, $composer4, 0);
                    }
                    $composer4.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(activity, $this$HelperSecondLine_u24lambda_u2457.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 3126, 119792);
                    $composer4.startReplaceGroup(679637830);
                    ComposerKt.sourceInformation($composer4, "726@36857L10,726@36762L133");
                    if (((HelperPhase.Running) p).getClock().length() > 0) {
                        TextKt.m3225Text4IGK_g(((HelperPhase.Running) p).getClock(), (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 3078, 121778);
                    }
                    $composer4.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceGroup();
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i6 = ((432 >> 6) & 112) | 6;
                $this$HelperSecondLine_u24lambda_u2456 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -406791224, "C723@36574L10,722@36443L280:HelperUi.kt#6dln9g");
                $composer2.startReplaceGroup(679613898);
                ComposerKt.sourceInformation($composer2, "717@36017L399");
                if (((HelperPhase.Running) p).getTool() != null) {
                    Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_6 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv3 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_6, centerVertically3, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv3 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    int i8 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1594062750, "C718@36143L103,719@36267L131:HelperUi.kt#6dln9g");
                    $composer3 = $composer2;
                    $this$HelperSecondLine_u24lambda_u2457 = $this$HelperSecondLine_u24lambda_u2456;
                    $composer$iv = $composer2;
                    IconKt.m2682Iconww6aTOc(helperToolIcon(((HelperPhase.Running) p).getTool()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(11)), accent, $composer2, 432, 0);
                    TextKt.m3225Text4IGK_g(helperToolLabel(((HelperPhase.Running) p).getTool()), (Modifier) null, accent, TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3078, 121810);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    $composer3 = $composer2;
                    $this$HelperSecondLine_u24lambda_u2457 = $this$HelperSecondLine_u24lambda_u2456;
                    $composer$iv = $composer2;
                }
                $composer3.endReplaceGroup();
                $composer4 = $composer3;
                $composer4.startReplaceGroup(679629401);
                ComposerKt.sourceInformation($composer4, "*723@36486L38");
                activity = ((HelperPhase.Running) p).getActivity();
                if (activity.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    activity = StringResources_androidKt.stringResource(R.string.agent_working, $composer4, 0);
                }
                $composer4.endReplaceGroup();
                TextKt.m3225Text4IGK_g(activity, $this$HelperSecondLine_u24lambda_u2457.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 3126, 119792);
                $composer4.startReplaceGroup(679637830);
                ComposerKt.sourceInformation($composer4, "726@36857L10,726@36762L133");
                if (((HelperPhase.Running) p).getClock().length() > 0) {
                    TextKt.m3225Text4IGK_g(((HelperPhase.Running) p).getClock(), (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 3078, 121778);
                }
                $composer4.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
            } else {
                $composer2 = $composer5;
                if (!(p instanceof HelperPhase.Finished)) {
                    $composer2.startReplaceGroup(1479935657);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                $composer2.startReplaceGroup(-1364554508);
                ComposerKt.sourceInformation($composer2, "728@36941L1670");
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_7 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv4 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_7, centerVertically4, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv4 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $i$f$Row = $changed$iv$iv4 << 6;
                int $changed$iv$iv$iv4 = ($i$f$Row & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function0 = constructor3;
                    $composer2.createNode(function0);
                } else {
                    function0 = constructor3;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i10 = ((432 >> 6) & 112) | 6;
                RowScope $this$HelperSecondLine_u24lambda_u2459 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -405700458, "C729@37064L20,729@37166L27,729@37059L149:HelperUi.kt#6dln9g");
                TextKt.m3225Text4IGK_g(helperStatusLabel((HelperPhase.Finished) p, $composer2, 0), (Modifier) null, helperStatusColor(((HelperPhase.Finished) p).getStatus(), $composer2, 0), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 3078, 121810);
                $composer2.startReplaceGroup(679664570);
                ComposerKt.sourceInformation($composer2, "738@37703L55,736@37613L278");
                if (((HelperPhase.Finished) p).getModelGroupUnavailable()) {
                    IconKt.m2682Iconww6aTOc(WarningKt.getWarning(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.agent_pinned_group_unavailable, $composer2, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(11)), OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), $composer2, 384, 0);
                }
                $composer2.endReplaceGroup();
                String it = ((HelperPhase.Finished) p).getModel();
                $composer2.startReplaceGroup(679676106);
                ComposerKt.sourceInformation($composer2, "*746@38080L10,744@37949L287");
                if (it != null) {
                    TextKt.m3225Text4IGK_g(it, $this$HelperSecondLine_u24lambda_u2459.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer2, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3126, 119728);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                Integer elapsedSeconds = ((HelperPhase.Finished) p).getElapsedSeconds();
                $composer2.startReplaceGroup(679687267);
                ComposerKt.sourceInformation($composer2, "*750@38397L10,750@38287L148");
                if (elapsedSeconds != null) {
                    TextKt.m3225Text4IGK_g(helperElapsedLabel(elapsedSeconds.intValue()), (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(12), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3078, 121778);
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(679692670);
                ComposerKt.sourceInformation($composer2, "751@38468L133");
                if (((HelperPhase.Finished) p).getEscalation()) {
                    IconKt.m2682Iconww6aTOc(PriorityHighKt.getPriorityHigh(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(11)), OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), $composer2, 432, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.HelperSecondLine$lambda$60(info, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0795  */
    /* JADX WARN: Code duplicated, block: B:103:0x07be  */
    /* JADX WARN: Code duplicated, block: B:106:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:107:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:110:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:114:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:116:0x0813  */
    /* JADX WARN: Code duplicated, block: B:117:0x0816  */
    /* JADX WARN: Code duplicated, block: B:119:0x081a  */
    /* JADX WARN: Code duplicated, block: B:123:0x087a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0886 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x08f9  */
    /* JADX WARN: Code duplicated, block: B:134:0x0905  */
    /* JADX WARN: Code duplicated, block: B:135:0x0909  */
    /* JADX WARN: Code duplicated, block: B:138:0x0937  */
    /* JADX WARN: Code duplicated, block: B:142:0x094d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:147:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:151:0x0a7b  */
    /* JADX WARN: Code duplicated, block: B:157:0x0a96  */
    /* JADX WARN: Code duplicated, block: B:160:0x070f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x06f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x081d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x0246  */
    /* JADX WARN: Code duplicated, block: B:45:0x0252  */
    /* JADX WARN: Code duplicated, block: B:46:0x0258  */
    /* JADX WARN: Code duplicated, block: B:49:0x028b  */
    /* JADX WARN: Code duplicated, block: B:52:0x029e  */
    /* JADX WARN: Code duplicated, block: B:53:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x0401  */
    /* JADX WARN: Code duplicated, block: B:58:0x045d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0461  */
    /* JADX WARN: Code duplicated, block: B:61:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x050a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0510  */
    /* JADX WARN: Code duplicated, block: B:68:0x052f  */
    /* JADX WARN: Code duplicated, block: B:70:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:73:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:74:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:77:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:81:0x05f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:88:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x070a  */
    /* JADX WARN: Code duplicated, block: B:91:0x070c  */
    /* JADX WARN: Code duplicated, block: B:96:0x074f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0752  */
    /* JADX WARN: Code duplicated, block: B:99:0x0786  */
    /* JADX WARN: Instruction removed from duplicated block: B:101:0x0795, please report this as an issue */
    public static final void HelperThumbContent(final AssistantBlock block, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Composer $composer2;
        final HelperPhase p;
        String model;
        Integer elapsedSeconds;
        String strHelperElapsedLabel;
        Collection destination$iv$iv;
        boolean invalid$iv;
        Object value$iv;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        String it;
        boolean z;
        Collection destination$iv$iv2;
        int i;
        String it2;
        boolean z2;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Intrinsics.checkNotNullParameter(block, "block");
        Composer $composer3 = $composer.startRestartGroup(2124238162);
        ComposerKt.sourceInformation($composer3, "C(HelperThumbContent)761@38854L86,762@38958L14,779@40078L4079:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(block) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2124238162, $dirty, -1, "com.openminis.app.ui.chat.HelperThumbContent (HelperUi.kt:760)");
            }
            String content = block.getContent();
            ToolBlockStatus toolStatus = block.getToolStatus();
            String toolTitle = block.getToolTitle();
            $composer3.startReplaceGroup(-1485047239);
            ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changed(content) | $composer3.changed(toolStatus) | $composer3.changed(toolTitle);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = parseHelperBlock(block);
                $composer3.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            HelperBlockInfo info = (HelperBlockInfo) it$iv;
            $composer3.endReplaceGroup();
            long accent = helperAccent($composer3, 0);
            Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(5));
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor4;
                $composer3.createNode(function0);
            } else {
                function0 = constructor4;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i2 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i3 = ((54 >> 6) & 112) | 6;
                ColumnScope $this$HelperThumbContent_u24lambda_u2470 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -2081131380, "C780@40194L380,784@40583L155,785@40747L27:HelperUi.kt#6dln9g");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv2 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i4 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i5 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1295384070, "C781@40312L100,782@40430L37,782@40425L139:HelperUi.kt#6dln9g");
                    $composer2 = $composer3;
                    IconKt.m2682Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), accent, $composer3, 432, 0);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.helper_label, $composer3, 0), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3078, 121810);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    TextKt.m3225Text4IGK_g(info.getTitle(), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(7), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(8), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200064, 3126, 119762);
                    SpacerKt.Spacer(ColumnScope.weight$default($this$HelperThumbContent_u24lambda_u2470, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                    p = info.getPhase();
                    if (p instanceof HelperPhase.Starting) {
                        $composer3.startReplaceGroup(-2080598894);
                        ComposerKt.sourceInformation($composer3, "787@40855L46,787@40850L142");
                        String strStringResource = StringResources_androidKt.stringResource(R.string.agent_status_starting, $composer3, 0);
                        long sp = TextUnitKt.getSp(6);
                        long sp2 = TextUnitKt.getSp(7);
                        long jM5240getWhite0d7_KjU = Color.INSTANCE.m5240getWhite0d7_KjU();
                        TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU) : 0.0f), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp2, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 3078, 121842);
                        $composer3.endReplaceGroup();
                    } else if (p instanceof HelperPhase.Queued) {
                        $composer3.startReplaceGroup(-2080128500);
                        ComposerKt.sourceInformation($composer3, "792@41330L44,792@41325L116");
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.agent_status_queued, $composer3, 0), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 3078, 121842);
                        $composer3.endReplaceGroup();
                    } else if (p instanceof HelperPhase.NeverStarted) {
                        $composer3.startReplaceGroup(-2079968788);
                        ComposerKt.sourceInformation($composer3, "793@41490L51,793@41485L148");
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.agent_status_never_started, $composer3, 0);
                        long sp3 = TextUnitKt.getSp(6);
                        long sp4 = TextUnitKt.getSp(7);
                        long jM5240getWhite0d7_KjU2 = Color.INSTANCE.m5240getWhite0d7_KjU();
                        TextKt.m3225Text4IGK_g(strStringResource2, (Modifier) null, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU2) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU2) : 0.0f), sp3, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp4, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 3078, 121842);
                        $composer3.endReplaceGroup();
                    } else if (p instanceof HelperPhase.Running) {
                        $composer3.startReplaceGroup(-2079763847);
                        ComposerKt.sourceInformation($composer3, "799@42123L310");
                        $composer3.startReplaceGroup(1456931714);
                        ComposerKt.sourceInformation($composer3, "795@41710L396");
                        if (((HelperPhase.Running) p).getTool() != null) {
                            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Modifier modifier$iv3 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_5, centerVertically2, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                            int $changed$iv$iv3 = (432 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            int i7 = ((432 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1296895878, "C796@41836L102,797@41959L129:HelperUi.kt#6dln9g");
                            IconKt.m2682Iconww6aTOc(helperToolIcon(((HelperPhase.Running) p).getTool()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), accent, $composer3, 432, 0);
                            TextKt.m3225Text4IGK_g(helperToolLabel(((HelperPhase.Running) p).getTool()), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3078, 121810);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                        }
                        $composer3.endReplaceGroup();
                        Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{((HelperPhase.Running) p).getActivity(), ((HelperPhase.Running) p).getClock()});
                        destination$iv$iv2 = new ArrayList();
                        for (Object element$iv$iv : $this$filter$iv) {
                            it2 = (String) element$iv$iv;
                            if (it2.length() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv2.add(element$iv$iv);
                            }
                        }
                        String strJoinToString$default = CollectionsKt.joinToString$default((List) destination$iv$iv2, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                        long sp5 = TextUnitKt.getSp(6);
                        long sp6 = TextUnitKt.getSp(7);
                        long jM5240getWhite0d7_KjU3 = Color.INSTANCE.m5240getWhite0d7_KjU();
                        long jM5201copywmQWz5c = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU3) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU3) : 0.0f);
                        if (((HelperPhase.Running) p).getTool() == null) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                        TextKt.m3225Text4IGK_g(strJoinToString$default, (Modifier) null, jM5201copywmQWz5c, sp5, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp6, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, i, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 54, 119794);
                        $composer3.endReplaceGroup();
                    } else {
                        if (p instanceof HelperPhase.Finished) {
                            $composer3.startReplaceGroup(1456905642);
                            $composer3.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        $composer3.startReplaceGroup(-2078655194);
                        ComposerKt.sourceInformation($composer3, "810@42800L55,*812@42911L20,819@43323L123,816@43128L999");
                        final String warn = StringResources_androidKt.stringResource(R.string.agent_pinned_group_unavailable, $composer3, 0);
                        String[] strArr = new String[3];
                        strArr[0] = helperStatusLabel((HelperPhase.Finished) p, $composer3, 0);
                        model = ((HelperPhase.Finished) p).getModel();
                        if (model == null) {
                            model = "";
                        }
                        strArr[1] = model;
                        elapsedSeconds = ((HelperPhase.Finished) p).getElapsedSeconds();
                        if (elapsedSeconds != null) {
                            int p0 = elapsedSeconds.intValue();
                            strHelperElapsedLabel = helperElapsedLabel(p0);
                        } else {
                            strHelperElapsedLabel = null;
                        }
                        strArr[2] = strHelperElapsedLabel != null ? strHelperElapsedLabel : "";
                        Iterable $this$filter$iv2 = CollectionsKt.listOf((Object[]) strArr);
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv2 : $this$filter$iv2) {
                            it = (String) element$iv$iv2;
                            if (it.length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv.add(element$iv$iv2);
                            }
                        }
                        final String line = CollectionsKt.joinToString$default((List) destination$iv$iv, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_6 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                        Modifier.Companion companion = Modifier.INSTANCE;
                        $composer3.startReplaceGroup(1456983677);
                        ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
                        invalid$iv = $composer3.changed(p) | $composer3.changed(line) | $composer3.changed(warn);
                        value$iv = $composer3.rememberedValue();
                        if (!invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HelperUiKt.HelperThumbContent$lambda$70$lambda$68$lambda$67(p, line, warn, (SemanticsPropertyReceiver) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifier$iv$iv = SemanticsModifierKt.semantics$default(companion, false, (Function1) value$iv, 1, null);
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_6, centerVertically3, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv4 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i8 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        int i9 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1298546101, "C832@43981L27,830@43843L266:HelperUi.kt#6dln9g");
                        $composer3.startReplaceGroup(-1897774353);
                        ComposerKt.sourceInformation($composer3, "824@43543L257");
                        if (((HelperPhase.Finished) p).getModelGroupUnavailable()) {
                            ImageVector warning = WarningKt.getWarning(Icons.INSTANCE.getDefault());
                            long jM9419getWarn0d7_KjU = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            IconKt.m2682Iconww6aTOc(warning, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU) : 0.9f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU) : 0.0f), $composer3, 432, 0);
                        }
                        $composer3.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(line, (Modifier) null, helperStatusColor(((HelperPhase.Finished) p).getStatus(), $composer3, 0), TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), TextOverflow.INSTANCE.m7855getMiddleEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3126, 119762);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceGroup();
                    }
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
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i10 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                int i11 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1295384070, "C781@40312L100,782@40430L37,782@40425L139:HelperUi.kt#6dln9g");
                $composer2 = $composer3;
                IconKt.m2682Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), accent, $composer3, 432, 0);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.helper_label, $composer3, 0), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3078, 121810);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.m3225Text4IGK_g(info.getTitle(), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(7), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(8), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200064, 3126, 119762);
                SpacerKt.Spacer(ColumnScope.weight$default($this$HelperThumbContent_u24lambda_u2470, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                p = info.getPhase();
                if (p instanceof HelperPhase.Starting) {
                    $composer3.startReplaceGroup(-2080598894);
                    ComposerKt.sourceInformation($composer3, "787@40855L46,787@40850L142");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.agent_status_starting, $composer3, 0);
                    long sp7 = TextUnitKt.getSp(6);
                    long sp8 = TextUnitKt.getSp(7);
                    long jM5240getWhite0d7_KjU4 = Color.INSTANCE.m5240getWhite0d7_KjU();
                    TextKt.m3225Text4IGK_g(strStringResource3, (Modifier) null, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU4) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU4) : 0.0f), sp7, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp8, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 3078, 121842);
                    $composer3.endReplaceGroup();
                } else if (p instanceof HelperPhase.Queued) {
                    $composer3.startReplaceGroup(-2080128500);
                    ComposerKt.sourceInformation($composer3, "792@41330L44,792@41325L116");
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.agent_status_queued, $composer3, 0), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 3078, 121842);
                    $composer3.endReplaceGroup();
                } else if (p instanceof HelperPhase.NeverStarted) {
                    $composer3.startReplaceGroup(-2079968788);
                    ComposerKt.sourceInformation($composer3, "793@41490L51,793@41485L148");
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.agent_status_never_started, $composer3, 0);
                    long sp9 = TextUnitKt.getSp(6);
                    long sp10 = TextUnitKt.getSp(7);
                    long jM5240getWhite0d7_KjU5 = Color.INSTANCE.m5240getWhite0d7_KjU();
                    TextKt.m3225Text4IGK_g(strStringResource4, (Modifier) null, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU5, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU5) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU5) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU5) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU5) : 0.0f), sp9, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp10, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 3078, 121842);
                    $composer3.endReplaceGroup();
                } else if (p instanceof HelperPhase.Running) {
                    $composer3.startReplaceGroup(-2079763847);
                    ComposerKt.sourceInformation($composer3, "799@42123L310");
                    $composer3.startReplaceGroup(1456931714);
                    ComposerKt.sourceInformation($composer3, "795@41710L396");
                    if (((HelperPhase.Running) p).getTool() != null) {
                        Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_7 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv4 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_7, centerVertically4, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv5 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i12 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                        int i13 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1296895878, "C796@41836L102,797@41959L129:HelperUi.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(helperToolIcon(((HelperPhase.Running) p).getTool()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), accent, $composer3, 432, 0);
                        TextKt.m3225Text4IGK_g(helperToolLabel(((HelperPhase.Running) p).getTool()), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    }
                    $composer3.endReplaceGroup();
                    Iterable $this$filter$iv3 = CollectionsKt.listOf((Object[]) new String[]{((HelperPhase.Running) p).getActivity(), ((HelperPhase.Running) p).getClock()});
                    destination$iv$iv2 = new ArrayList();
                    while (r10.hasNext()) {
                        it2 = (String) element$iv$iv;
                        if (it2.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    String strJoinToString$default2 = CollectionsKt.joinToString$default((List) destination$iv$iv2, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                    long sp11 = TextUnitKt.getSp(6);
                    long sp12 = TextUnitKt.getSp(7);
                    long jM5240getWhite0d7_KjU6 = Color.INSTANCE.m5240getWhite0d7_KjU();
                    long jM5201copywmQWz5c2 = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU6, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU6) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU6) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU6) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU6) : 0.0f);
                    if (((HelperPhase.Running) p).getTool() == null) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    TextKt.m3225Text4IGK_g(strJoinToString$default2, (Modifier) null, jM5201copywmQWz5c2, sp11, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp12, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, i, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 54, 119794);
                    $composer3.endReplaceGroup();
                } else {
                    if (p instanceof HelperPhase.Finished) {
                        $composer3.startReplaceGroup(1456905642);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    $composer3.startReplaceGroup(-2078655194);
                    ComposerKt.sourceInformation($composer3, "810@42800L55,*812@42911L20,819@43323L123,816@43128L999");
                    final String warn2 = StringResources_androidKt.stringResource(R.string.agent_pinned_group_unavailable, $composer3, 0);
                    String[] strArr2 = new String[3];
                    strArr2[0] = helperStatusLabel((HelperPhase.Finished) p, $composer3, 0);
                    model = ((HelperPhase.Finished) p).getModel();
                    if (model == null) {
                        model = "";
                    }
                    strArr2[1] = model;
                    elapsedSeconds = ((HelperPhase.Finished) p).getElapsedSeconds();
                    if (elapsedSeconds != null) {
                        int p1 = elapsedSeconds.intValue();
                        strHelperElapsedLabel = helperElapsedLabel(p1);
                    } else {
                        strHelperElapsedLabel = null;
                    }
                    strArr2[2] = strHelperElapsedLabel != null ? strHelperElapsedLabel : "";
                    Iterable $this$filter$iv4 = CollectionsKt.listOf((Object[]) strArr2);
                    destination$iv$iv = new ArrayList();
                    while (r18.hasNext()) {
                        it = (String) element$iv$iv2;
                        if (it.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                    }
                    final String line2 = CollectionsKt.joinToString$default((List) destination$iv$iv, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_8 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    $composer3.startReplaceGroup(1456983677);
                    ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
                    invalid$iv = $composer3.changed(p) | $composer3.changed(line2) | $composer3.changed(warn2);
                    value$iv = $composer3.rememberedValue();
                    if (!invalid$iv) {
                    }
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HelperUiKt.HelperThumbContent$lambda$70$lambda$68$lambda$67(p, line2, warn2, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv$iv2 = SemanticsModifierKt.semantics$default(companion2, false, (Function1) value$iv, 1, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_8, centerVertically5, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv6 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i14 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                    int i15 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1298546101, "C832@43981L27,830@43843L266:HelperUi.kt#6dln9g");
                    $composer3.startReplaceGroup(-1897774353);
                    ComposerKt.sourceInformation($composer3, "824@43543L257");
                    if (((HelperPhase.Finished) p).getModelGroupUnavailable()) {
                        ImageVector warning2 = WarningKt.getWarning(Icons.INSTANCE.getDefault());
                        long jM9419getWarn0d7_KjU2 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        IconKt.m2682Iconww6aTOc(warning2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU2) : 0.9f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU2) : 0.0f), $composer3, 432, 0);
                    }
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(line2, (Modifier) null, helperStatusColor(((HelperPhase.Finished) p).getStatus(), $composer3, 0), TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), TextOverflow.INSTANCE.m7855getMiddleEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3126, 119762);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                }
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
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i16 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            int i17 = ((54 >> 6) & 112) | 6;
            ColumnScope $this$HelperThumbContent_u24lambda_u2471 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -2081131380, "C780@40194L380,784@40583L155,785@40747L27:HelperUi.kt#6dln9g");
            Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_9 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv5 = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_9, centerVertically6, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv7 = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i18 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                int i19 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1295384070, "C781@40312L100,782@40430L37,782@40425L139:HelperUi.kt#6dln9g");
                $composer2 = $composer3;
                IconKt.m2682Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), accent, $composer3, 432, 0);
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.helper_label, $composer3, 0), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3078, 121810);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                TextKt.m3225Text4IGK_g(info.getTitle(), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(7), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(8), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200064, 3126, 119762);
                SpacerKt.Spacer(ColumnScope.weight$default($this$HelperThumbContent_u24lambda_u2471, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                p = info.getPhase();
                if (p instanceof HelperPhase.Starting) {
                    $composer3.startReplaceGroup(-2080598894);
                    ComposerKt.sourceInformation($composer3, "787@40855L46,787@40850L142");
                    String strStringResource5 = StringResources_androidKt.stringResource(R.string.agent_status_starting, $composer3, 0);
                    long sp13 = TextUnitKt.getSp(6);
                    long sp14 = TextUnitKt.getSp(7);
                    long jM5240getWhite0d7_KjU7 = Color.INSTANCE.m5240getWhite0d7_KjU();
                    TextKt.m3225Text4IGK_g(strStringResource5, (Modifier) null, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU7, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU7) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU7) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU7) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU7) : 0.0f), sp13, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp14, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 3078, 121842);
                    $composer3.endReplaceGroup();
                } else if (p instanceof HelperPhase.Queued) {
                    $composer3.startReplaceGroup(-2080128500);
                    ComposerKt.sourceInformation($composer3, "792@41330L44,792@41325L116");
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.agent_status_queued, $composer3, 0), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 3078, 121842);
                    $composer3.endReplaceGroup();
                } else if (p instanceof HelperPhase.NeverStarted) {
                    $composer3.startReplaceGroup(-2079968788);
                    ComposerKt.sourceInformation($composer3, "793@41490L51,793@41485L148");
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.agent_status_never_started, $composer3, 0);
                    long sp15 = TextUnitKt.getSp(6);
                    long sp16 = TextUnitKt.getSp(7);
                    long jM5240getWhite0d7_KjU8 = Color.INSTANCE.m5240getWhite0d7_KjU();
                    TextKt.m3225Text4IGK_g(strStringResource6, (Modifier) null, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU8, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU8) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU8) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU8) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU8) : 0.0f), sp15, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp16, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 3078, 121842);
                    $composer3.endReplaceGroup();
                } else if (p instanceof HelperPhase.Running) {
                    $composer3.startReplaceGroup(-2079763847);
                    ComposerKt.sourceInformation($composer3, "799@42123L310");
                    $composer3.startReplaceGroup(1456931714);
                    ComposerKt.sourceInformation($composer3, "795@41710L396");
                    if (((HelperPhase.Running) p).getTool() != null) {
                        Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_10 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv6 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_10, centerVertically7, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv8 = (432 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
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
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                        int i110 = ($changed$iv$iv$iv8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                        int i111 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1296895878, "C796@41836L102,797@41959L129:HelperUi.kt#6dln9g");
                        IconKt.m2682Iconww6aTOc(helperToolIcon(((HelperPhase.Running) p).getTool()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), accent, $composer3, 432, 0);
                        TextKt.m3225Text4IGK_g(helperToolLabel(((HelperPhase.Running) p).getTool()), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3078, 121810);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    }
                    $composer3.endReplaceGroup();
                    Iterable $this$filter$iv5 = CollectionsKt.listOf((Object[]) new String[]{((HelperPhase.Running) p).getActivity(), ((HelperPhase.Running) p).getClock()});
                    destination$iv$iv2 = new ArrayList();
                    while (r10.hasNext()) {
                        it2 = (String) element$iv$iv;
                        if (it2.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    String strJoinToString$default3 = CollectionsKt.joinToString$default((List) destination$iv$iv2, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                    long sp17 = TextUnitKt.getSp(6);
                    long sp18 = TextUnitKt.getSp(7);
                    long jM5240getWhite0d7_KjU9 = Color.INSTANCE.m5240getWhite0d7_KjU();
                    long jM5201copywmQWz5c3 = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU9, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU9) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU9) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU9) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU9) : 0.0f);
                    if (((HelperPhase.Running) p).getTool() == null) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    TextKt.m3225Text4IGK_g(strJoinToString$default3, (Modifier) null, jM5201copywmQWz5c3, sp17, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp18, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, i, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 54, 119794);
                    $composer3.endReplaceGroup();
                } else {
                    if (p instanceof HelperPhase.Finished) {
                        $composer3.startReplaceGroup(1456905642);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                    }
                    $composer3.startReplaceGroup(-2078655194);
                    ComposerKt.sourceInformation($composer3, "810@42800L55,*812@42911L20,819@43323L123,816@43128L999");
                    final String warn3 = StringResources_androidKt.stringResource(R.string.agent_pinned_group_unavailable, $composer3, 0);
                    String[] strArr3 = new String[3];
                    strArr3[0] = helperStatusLabel((HelperPhase.Finished) p, $composer3, 0);
                    model = ((HelperPhase.Finished) p).getModel();
                    if (model == null) {
                        model = "";
                    }
                    strArr3[1] = model;
                    elapsedSeconds = ((HelperPhase.Finished) p).getElapsedSeconds();
                    if (elapsedSeconds != null) {
                        int p2 = elapsedSeconds.intValue();
                        strHelperElapsedLabel = helperElapsedLabel(p2);
                    } else {
                        strHelperElapsedLabel = null;
                    }
                    strArr3[2] = strHelperElapsedLabel != null ? strHelperElapsedLabel : "";
                    Iterable $this$filter$iv6 = CollectionsKt.listOf((Object[]) strArr3);
                    destination$iv$iv = new ArrayList();
                    while (r18.hasNext()) {
                        it = (String) element$iv$iv2;
                        if (it.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv2);
                        }
                    }
                    final String line3 = CollectionsKt.joinToString$default((List) destination$iv$iv, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                    Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_11 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    $composer3.startReplaceGroup(1456983677);
                    ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
                    invalid$iv = $composer3.changed(p) | $composer3.changed(line3) | $composer3.changed(warn3);
                    value$iv = $composer3.rememberedValue();
                    if (!invalid$iv) {
                    }
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HelperUiKt.HelperThumbContent$lambda$70$lambda$68$lambda$67(p, line3, warn3, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    $composer3.endReplaceGroup();
                    Modifier modifier$iv$iv3 = SemanticsModifierKt.semantics$default(companion3, false, (Function1) value$iv, 1, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_11, centerVertically8, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv9 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash9);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                    int i112 = ($changed$iv$iv$iv9 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                    int i113 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1298546101, "C832@43981L27,830@43843L266:HelperUi.kt#6dln9g");
                    $composer3.startReplaceGroup(-1897774353);
                    ComposerKt.sourceInformation($composer3, "824@43543L257");
                    if (((HelperPhase.Finished) p).getModelGroupUnavailable()) {
                        ImageVector warning3 = WarningKt.getWarning(Icons.INSTANCE.getDefault());
                        long jM9419getWarn0d7_KjU3 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        IconKt.m2682Iconww6aTOc(warning3, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU3) : 0.9f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU3) : 0.0f), $composer3, 432, 0);
                    }
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(line3, (Modifier) null, helperStatusColor(((HelperPhase.Finished) p).getStatus(), $composer3, 0), TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), TextOverflow.INSTANCE.m7855getMiddleEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3126, 119762);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceGroup();
                }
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
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i114 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
            int i115 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1295384070, "C781@40312L100,782@40430L37,782@40425L139:HelperUi.kt#6dln9g");
            $composer2 = $composer3;
            IconKt.m2682Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), accent, $composer3, 432, 0);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.helper_label, $composer3, 0), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3078, 121810);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            TextKt.m3225Text4IGK_g(info.getTitle(), (Modifier) null, Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(7), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(8), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200064, 3126, 119762);
            SpacerKt.Spacer(ColumnScope.weight$default($this$HelperThumbContent_u24lambda_u2471, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
            p = info.getPhase();
            if (p instanceof HelperPhase.Starting) {
                $composer3.startReplaceGroup(-2080598894);
                ComposerKt.sourceInformation($composer3, "787@40855L46,787@40850L142");
                String strStringResource7 = StringResources_androidKt.stringResource(R.string.agent_status_starting, $composer3, 0);
                long sp19 = TextUnitKt.getSp(6);
                long sp110 = TextUnitKt.getSp(7);
                long jM5240getWhite0d7_KjU10 = Color.INSTANCE.m5240getWhite0d7_KjU();
                TextKt.m3225Text4IGK_g(strStringResource7, (Modifier) null, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU10, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU10) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU10) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU10) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU10) : 0.0f), sp19, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp110, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 3078, 121842);
                $composer3.endReplaceGroup();
            } else if (p instanceof HelperPhase.Queued) {
                $composer3.startReplaceGroup(-2080128500);
                ComposerKt.sourceInformation($composer3, "792@41330L44,792@41325L116");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.agent_status_queued, $composer3, 0), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 3078, 121842);
                $composer3.endReplaceGroup();
            } else if (p instanceof HelperPhase.NeverStarted) {
                $composer3.startReplaceGroup(-2079968788);
                ComposerKt.sourceInformation($composer3, "793@41490L51,793@41485L148");
                String strStringResource8 = StringResources_androidKt.stringResource(R.string.agent_status_never_started, $composer3, 0);
                long sp111 = TextUnitKt.getSp(6);
                long sp112 = TextUnitKt.getSp(7);
                long jM5240getWhite0d7_KjU11 = Color.INSTANCE.m5240getWhite0d7_KjU();
                TextKt.m3225Text4IGK_g(strStringResource8, (Modifier) null, Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU11, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU11) : 0.55f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU11) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU11) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU11) : 0.0f), sp111, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp112, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 3078, 121842);
                $composer3.endReplaceGroup();
            } else if (p instanceof HelperPhase.Running) {
                $composer3.startReplaceGroup(-2079763847);
                ComposerKt.sourceInformation($composer3, "799@42123L310");
                $composer3.startReplaceGroup(1456931714);
                ComposerKt.sourceInformation($composer3, "795@41710L396");
                if (((HelperPhase.Running) p).getTool() != null) {
                    Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_12 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv7 = Modifier.INSTANCE;
                    MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_12, centerVertically9, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                    int $changed$iv$iv10 = (432 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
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
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash10);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i116 = ($changed$iv$iv$iv10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                    int i117 = ((432 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1296895878, "C796@41836L102,797@41959L129:HelperUi.kt#6dln9g");
                    IconKt.m2682Iconww6aTOc(helperToolIcon(((HelperPhase.Running) p).getTool()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(7)), accent, $composer3, 432, 0);
                    TextKt.m3225Text4IGK_g(helperToolLabel(((HelperPhase.Running) p).getTool()), (Modifier) null, accent, TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3078, 121810);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                }
                $composer3.endReplaceGroup();
                Iterable $this$filter$iv7 = CollectionsKt.listOf((Object[]) new String[]{((HelperPhase.Running) p).getActivity(), ((HelperPhase.Running) p).getClock()});
                destination$iv$iv2 = new ArrayList();
                while (r10.hasNext()) {
                    it2 = (String) element$iv$iv;
                    if (it2.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                String strJoinToString$default4 = CollectionsKt.joinToString$default((List) destination$iv$iv2, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                long sp113 = TextUnitKt.getSp(6);
                long sp114 = TextUnitKt.getSp(7);
                long jM5240getWhite0d7_KjU12 = Color.INSTANCE.m5240getWhite0d7_KjU();
                long jM5201copywmQWz5c4 = Color.m5201copywmQWz5c(jM5240getWhite0d7_KjU12, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5240getWhite0d7_KjU12) : 0.7f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5240getWhite0d7_KjU12) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5240getWhite0d7_KjU12) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5240getWhite0d7_KjU12) : 0.0f);
                if (((HelperPhase.Running) p).getTool() == null) {
                    i = 2;
                } else {
                    i = 1;
                }
                TextKt.m3225Text4IGK_g(strJoinToString$default4, (Modifier) null, jM5201copywmQWz5c4, sp113, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, sp114, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, i, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3456, 54, 119794);
                $composer3.endReplaceGroup();
            } else {
                if (p instanceof HelperPhase.Finished) {
                    $composer3.startReplaceGroup(1456905642);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                }
                $composer3.startReplaceGroup(-2078655194);
                ComposerKt.sourceInformation($composer3, "810@42800L55,*812@42911L20,819@43323L123,816@43128L999");
                final String warn4 = StringResources_androidKt.stringResource(R.string.agent_pinned_group_unavailable, $composer3, 0);
                String[] strArr4 = new String[3];
                strArr4[0] = helperStatusLabel((HelperPhase.Finished) p, $composer3, 0);
                model = ((HelperPhase.Finished) p).getModel();
                if (model == null) {
                    model = "";
                }
                strArr4[1] = model;
                elapsedSeconds = ((HelperPhase.Finished) p).getElapsedSeconds();
                if (elapsedSeconds != null) {
                    int p3 = elapsedSeconds.intValue();
                    strHelperElapsedLabel = helperElapsedLabel(p3);
                } else {
                    strHelperElapsedLabel = null;
                }
                strArr4[2] = strHelperElapsedLabel != null ? strHelperElapsedLabel : "";
                Iterable $this$filter$iv8 = CollectionsKt.listOf((Object[]) strArr4);
                destination$iv$iv = new ArrayList();
                while (r18.hasNext()) {
                    it = (String) element$iv$iv2;
                    if (it.length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        destination$iv$iv.add(element$iv$iv2);
                    }
                }
                final String line4 = CollectionsKt.joinToString$default((List) destination$iv$iv, ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
                Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_13 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                Modifier.Companion companion4 = Modifier.INSTANCE;
                $composer3.startReplaceGroup(1456983677);
                ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
                invalid$iv = $composer3.changed(p) | $composer3.changed(line4) | $composer3.changed(warn4);
                value$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HelperUiKt.HelperThumbContent$lambda$70$lambda$68$lambda$67(p, line4, warn4, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                $composer3.endReplaceGroup();
                Modifier modifier$iv$iv4 = SemanticsModifierKt.semantics$default(companion4, false, (Function1) value$iv, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_13, centerVertically10, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                int $changed$iv$iv11 = (432 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv4);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                int i118 = ($changed$iv$iv$iv11 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                int i119 = ((432 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 1298546101, "C832@43981L27,830@43843L266:HelperUi.kt#6dln9g");
                $composer3.startReplaceGroup(-1897774353);
                ComposerKt.sourceInformation($composer3, "824@43543L257");
                if (((HelperPhase.Finished) p).getModelGroupUnavailable()) {
                    ImageVector warning4 = WarningKt.getWarning(Icons.INSTANCE.getDefault());
                    long jM9419getWarn0d7_KjU4 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                    IconKt.m2682Iconww6aTOc(warning4, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU4) : 0.9f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU4) : 0.0f), $composer3, 432, 0);
                }
                $composer3.endReplaceGroup();
                TextKt.m3225Text4IGK_g(line4, (Modifier) null, helperStatusColor(((HelperPhase.Finished) p).getStatus(), $composer3, 0), TextUnitKt.getSp(6), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(7), TextOverflow.INSTANCE.m7855getMiddleEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3126, 119762);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.HelperThumbContent$lambda$71(block, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperThumbContent$lambda$70$lambda$68$lambda$67(HelperPhase $p, String $line, String $warn, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, ((HelperPhase.Finished) $p).getModelGroupUnavailable() ? $line + " — " + $warn : $line);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:129:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:131:0x0575  */
    /* JADX WARN: Code duplicated, block: B:134:0x0581  */
    /* JADX WARN: Code duplicated, block: B:135:0x0585  */
    /* JADX WARN: Code duplicated, block: B:138:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:141:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:142:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:145:0x063a  */
    /* JADX WARN: Code duplicated, block: B:148:0x065c  */
    /* JADX INFO: renamed from: AgentDetailCard-T042LqI, reason: not valid java name */
    public static final void m10680AgentDetailCardT042LqI(final String title, final ImageVector icon, long iconTint, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed, final int i) {
        long iconTint2;
        Function2<? super Composer, ? super Integer, Unit> function4;
        Function2<? super Composer, ? super Integer, Unit> function5;
        int $dirty;
        long iconTint3;
        Function2<? super Composer, ? super Integer, Unit> function6;
        Function2<? super Composer, ? super Integer, Unit> function7;
        Function0<ComposeUiNode> function0;
        Modifier modifier$iv$iv;
        int $dirty2;
        Composer $composer2;
        Function2<? super Composer, ? super Integer, Unit> function8;
        Function2<? super Composer, ? super Integer, Unit> function9;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer $composer3 = $composer.startRestartGroup(1749249090);
        ComposerKt.sourceInformation($composer3, "C(AgentDetailCard)P(3,1,2:c#ui.graphics.Color,4)853@44595L10,858@44868L803:HelperUi.kt#6dln9g");
        int $dirty3 = $changed;
        if ((i & 1) != 0) {
            $dirty3 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty3 |= $composer3.changed(title) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty3 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty3 |= $composer3.changed(icon) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            if ((i & 4) == 0) {
                iconTint2 = iconTint;
                int i2 = $composer3.changed(iconTint2) ? 256 : 128;
                $dirty3 |= i2;
            } else {
                iconTint2 = iconTint;
            }
            $dirty3 |= i2;
        } else {
            iconTint2 = iconTint;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty3 |= 3072;
            function4 = function2;
        } else if (($changed & 3072) == 0) {
            function4 = function2;
            $dirty3 |= $composer3.changedInstance(function4) ? 2048 : 1024;
        } else {
            function4 = function2;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty3 |= CpioConstants.C_ISBLK;
            function5 = function3;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            function5 = function3;
            $dirty3 |= $composer3.changedInstance(function5) ? 16384 : 8192;
        } else {
            function5 = function3;
        }
        if (($dirty3 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            iconTint3 = iconTint2;
            function8 = function4;
            function9 = function5;
            $composer2 = $composer3;
        } else {
            $composer3.startDefaults();
            ComposerKt.sourceInformation($composer3, "849@44456L10");
            if (($changed & 1) == 0 || $composer3.getDefaultsInvalid()) {
                if ((i & 4) != 0) {
                    iconTint2 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    $dirty3 &= -897;
                }
                Function2<? super Composer, ? super Integer, Unit> function10 = i3 != 0 ? null : function4;
                if (i4 != 0) {
                    $dirty = $dirty3;
                    iconTint3 = iconTint2;
                    function6 = function10;
                    function7 = null;
                } else {
                    $dirty = $dirty3;
                    iconTint3 = iconTint2;
                    function6 = function10;
                    function7 = function5;
                }
            } else {
                $composer3.skipToGroupEnd();
                if ((i & 4) != 0) {
                    $dirty3 &= -897;
                }
                $dirty = $dirty3;
                iconTint3 = iconTint2;
                function6 = function4;
                function7 = function5;
            }
            $composer3.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1749249090, $dirty, -1, "com.openminis.app.ui.chat.AgentDetailCard (HelperUi.kt:852)");
            }
            boolean isDark = ChatColorsKt.getChatColors($composer3, 0).isDark();
            long barBg = ColorKt.Color(isDark ? 4280361249L : 4293651435L);
            long cardBg = ColorKt.Color(isDark ? 4279900698L : 4293980400L);
            long stroke = ColorKt.Color(isDark ? 4282400832L : 4291940817L);
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(10));
            Modifier modifier$iv = BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), shape), cardBg, null, 2, null), Dp.m7946constructorimpl((float) 0.5d), stroke, shape);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            Function2<? super Composer, ? super Integer, Unit> function11 = function6;
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Function2<? super Composer, ? super Integer, Unit> function12 = function7;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -706704507, "C859@44982L521:HelperUi.kt#6dln9g");
            Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), barBg, null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(10));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                modifier$iv$iv = modifier$iv2;
            } else {
                modifier$iv$iv = modifier$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i8 = ((384 >> 6) & 112) | 6;
                RowScope $this$AgentDetailCard_T042LqI_u24lambda_u2474_u24lambda_u2472 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -134088648, "C860@45148L87,861@45248L28,862@45359L10,862@45289L173:HelperUi.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint3, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
                $dirty2 = $dirty;
                $composer2 = $composer3;
                TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$AgentDetailCard_T042LqI_u24lambda_u2474_u24lambda_u2472, Modifier.INSTANCE, 1.0f, false, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 199680, 3120, 120784);
                $composer3.startReplaceGroup(-697051654);
                ComposerKt.sourceInformation($composer3, "863@45485L8");
                if (function11 != null) {
                    function11.invoke($composer3, Integer.valueOf(($dirty2 >> 9) & 14));
                    Unit unit = Unit.INSTANCE;
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(1778334828);
                ComposerKt.sourceInformation($composer3, "866@45544L33,867@45590L65");
                if (function12 != null) {
                    DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, stroke, $composer3, 0, 3);
                    Modifier modifier$iv3 = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(12));
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv3 = (6 << 3) & 112;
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
                        $composer3.createNode(constructor);
                    } else {
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                        function8 = function11;
                    } else {
                        function8 = function11;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i10 = ((6 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -133604149, "C867@45647L6:HelperUi.kt#6dln9g");
                        function12.invoke($composer3, Integer.valueOf(($dirty2 >> 12) & 14));
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    int i12 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -133604149, "C867@45647L6:HelperUi.kt#6dln9g");
                    function12.invoke($composer3, Integer.valueOf(($dirty2 >> 12) & 14));
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    function8 = function11;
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
                function9 = function12;
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i14 = ((384 >> 6) & 112) | 6;
            RowScope $this$AgentDetailCard_T042LqI_u24lambda_u2474_u24lambda_u2473 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -134088648, "C860@45148L87,861@45248L28,862@45359L10,862@45289L173:HelperUi.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), iconTint3, $composer3, (($dirty >> 3) & 14) | 432 | (($dirty << 3) & 7168), 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer3, 6);
            $dirty2 = $dirty;
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(title, RowScope.weight$default($this$AgentDetailCard_T042LqI_u24lambda_u2474_u24lambda_u2473, Modifier.INSTANCE, 1.0f, false, 2, null), ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ($dirty2 & 14) | 199680, 3120, 120784);
            $composer3.startReplaceGroup(-697051654);
            ComposerKt.sourceInformation($composer3, "863@45485L8");
            if (function11 != null) {
                function11.invoke($composer3, Integer.valueOf(($dirty2 >> 9) & 14));
                Unit unit2 = Unit.INSTANCE;
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(1778334828);
            ComposerKt.sourceInformation($composer3, "866@45544L33,867@45590L65");
            if (function12 != null) {
                DividerKt.m2604HorizontalDivider9IZ8Weo(null, 0.0f, stroke, $composer3, 0, 3);
                Modifier modifier$iv4 = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(12));
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv4 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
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
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    function8 = function11;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i15 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i16 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -133604149, "C867@45647L6:HelperUi.kt#6dln9g");
                    function12.invoke($composer3, Integer.valueOf(($dirty2 >> 12) & 14));
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    function8 = function11;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                int i18 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -133604149, "C867@45647L6:HelperUi.kt#6dln9g");
                function12.invoke($composer3, Integer.valueOf(($dirty2 >> 12) & 14));
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                function8 = function11;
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
            function9 = function12;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final long j = iconTint3;
            final Function2<? super Composer, ? super Integer, Unit> function13 = function8;
            final Function2<? super Composer, ? super Integer, Unit> function14 = function9;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.AgentDetailCard_T042LqI$lambda$75(title, icon, j, function13, function14, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:43:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:47:0x023d  */
    /* JADX WARN: Code duplicated, block: B:51:0x024d  */
    /* JADX WARN: Code duplicated, block: B:54:0x029f  */
    private static final void HelperControlDetailContent(final AssistantBlock block, final String summary, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        final String payload;
        boolean z;
        String it;
        Composer $composer2 = $composer.startRestartGroup(-507297785);
        ComposerKt.sourceInformation($composer2, "C(HelperControlDetailContent)892@46621L14,894@46705L21,893@46640L1126:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(summary) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-507297785, $dirty2, -1, "com.openminis.app.ui.chat.HelperControlDetailContent (HelperUi.kt:891)");
            }
            long accent = helperAccent($composer2, 0);
            Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m837paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(12), 0.0f, 2, null), 0.0f, Dp.m7946constructorimpl(12), 0.0f, Dp.m7946constructorimpl(16), 5, null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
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
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                function0 = constructor;
            } else {
                function0 = constructor;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1765531627, "C898@46882L78:HelperUi.kt#6dln9g");
                m10680AgentDetailCardT042LqI(summary, TuneKt.getTune(Icons.INSTANCE.getDefault()), accent, null, null, $composer2, ($dirty2 >> 3) & 14, 24);
                payload = helperControlPayload(block);
                $composer2.startReplaceGroup(-1051422858);
                ComposerKt.sourceInformation($composer2, "*901@47068L51,904@47225L95,900@47027L293");
                if (payload == null) {
                    z = true;
                } else {
                    z = true;
                    m10680AgentDetailCardT042LqI(StringResources_androidKt.stringResource(R.string.agent_detail_sent_to_agent, $composer2, 0), SendKt.getSend(Icons.AutoMirrored.Filled.INSTANCE), accent, null, ComposableLambdaKt.rememberComposableLambda(-1007819514, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperControlDetailContent$1$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C905@47283L10,905@47243L63:HelperUi.kt#6dln9g");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1007819514, $changed2, -1, "com.openminis.app.ui.chat.HelperControlDetailContent.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:905)");
                            }
                            long sp = TextUnitKt.getSp(13);
                            TextKt.m3225Text4IGK_g(payload, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU(), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, $composer2, 54), $composer2, CpioConstants.C_ISBLK, 8);
                }
                $composer2.endReplaceGroup();
                it = block.getContent();
                if (StringsKt.isBlank(it)) {
                    it = null;
                }
                $composer2.startReplaceGroup(-1051410555);
                ComposerKt.sourceInformation($composer2, "*910@47450L44,912@47560L190,909@47409L341");
                if (it != null) {
                    final String result = it;
                    m10680AgentDetailCardT042LqI(StringResources_androidKt.stringResource(R.string.agent_detail_result, $composer2, 0), CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), 0L, null, ComposableLambdaKt.rememberComposableLambda(140592047, z, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperControlDetailContent$1$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C915@47693L10,913@47578L158:HelperUi.kt#6dln9g");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(140592047, $changed2, -1, "com.openminis.app.ui.chat.HelperControlDetailContent.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:913)");
                                }
                                long sp = TextUnitKt.getSp(12);
                                GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
                                TextKt.m3225Text4IGK_g(result, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), sp, (FontStyle) null, (FontWeight) null, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 130994);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }, $composer2, 54), $composer2, CpioConstants.C_ISBLK, 12);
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
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1765531627, "C898@46882L78:HelperUi.kt#6dln9g");
            m10680AgentDetailCardT042LqI(summary, TuneKt.getTune(Icons.INSTANCE.getDefault()), accent, null, null, $composer2, ($dirty2 >> 3) & 14, 24);
            payload = helperControlPayload(block);
            $composer2.startReplaceGroup(-1051422858);
            ComposerKt.sourceInformation($composer2, "*901@47068L51,904@47225L95,900@47027L293");
            if (payload == null) {
                z = true;
            } else {
                z = true;
                m10680AgentDetailCardT042LqI(StringResources_androidKt.stringResource(R.string.agent_detail_sent_to_agent, $composer2, 0), SendKt.getSend(Icons.AutoMirrored.Filled.INSTANCE), accent, null, ComposableLambdaKt.rememberComposableLambda(-1007819514, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperControlDetailContent$1$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C905@47283L10,905@47243L63:HelperUi.kt#6dln9g");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1007819514, $changed2, -1, "com.openminis.app.ui.chat.HelperControlDetailContent.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:905)");
                        }
                        long sp = TextUnitKt.getSp(13);
                        TextKt.m3225Text4IGK_g(payload, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU(), sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), $composer2, CpioConstants.C_ISBLK, 8);
            }
            $composer2.endReplaceGroup();
            it = block.getContent();
            if (StringsKt.isBlank(it)) {
                it = null;
            }
            $composer2.startReplaceGroup(-1051410555);
            ComposerKt.sourceInformation($composer2, "*910@47450L44,912@47560L190,909@47409L341");
            if (it != null) {
                final String result2 = it;
                m10680AgentDetailCardT042LqI(StringResources_androidKt.stringResource(R.string.agent_detail_result, $composer2, 0), CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), 0L, null, ComposableLambdaKt.rememberComposableLambda(140592047, z, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperControlDetailContent$1$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C915@47693L10,913@47578L158:HelperUi.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(140592047, $changed2, -1, "com.openminis.app.ui.chat.HelperControlDetailContent.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:913)");
                            }
                            long sp = TextUnitKt.getSp(12);
                            GenericFontFamily monospace = FontFamily.INSTANCE.getMonospace();
                            TextKt.m3225Text4IGK_g(result2, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), sp, (FontStyle) null, (FontWeight) null, (FontFamily) monospace, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 130994);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, 54), $composer2, CpioConstants.C_ISBLK, 12);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.HelperControlDetailContent$lambda$80(block, summary, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r14v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v10 ??, new type: com.openminis.app.ui.chat.SubAgentTimeBudget
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r17v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v3 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r17v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v4 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r17v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r17v5 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v3 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void HelperDetailContent(com.openminis.app.ui.chat.AssistantBlock r60, androidx.compose.runtime.Composer r61, int r62) {
        /*
            Method dump skipped, instruction units count: 3770
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.chat.HelperUiKt.HelperDetailContent(com.openminis.app.ui.chat.AssistantBlock, androidx.compose.runtime.Composer, int):void");
    }

    private static final String HelperDetailContent$lambda$84(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SubAgentRunDigest HelperDetailContent$lambda$87(MutableState<SubAgentRunDigest> mutableState) {
        MutableState<SubAgentRunDigest> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final SubAgentRunClock HelperDetailContent$lambda$90(MutableState<SubAgentRunClock> mutableState) {
        MutableState<SubAgentRunClock> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final long HelperDetailContent$lambda$93(MutableState<Long> mutableState) {
        MutableState<Long> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HelperDetailContent$lambda$94(MutableState<Long> mutableState, long j) {
        mutableState.setValue(Long.valueOf(j));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:62:0x0149  */
    public static final AssistantBlock syntheticBlock(AgentCallback $this$syntheticBlock) throws JSONException {
        String status;
        ToolBlockStatus toolBlockStatusResolve;
        Intrinsics.checkNotNullParameter($this$syntheticBlock, "<this>");
        boolean finished = $this$syntheticBlock.getKind() == AgentCallback.Kind.FINISHED;
        if (finished) {
            status = HelperRunner.INSTANCE.resolvedStatus(Intrinsics.areEqual($this$syntheticBlock.getStatus(), "done") ? "completed" : $this$syntheticBlock.getStatus(), $this$syntheticBlock.getBody());
        } else {
            status = "running";
        }
        JSONObject o = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, status).put("job_id", $this$syntheticBlock.getJobId()).put("callback_kind", $this$syntheticBlock.getKind().getWire());
        String it = $this$syntheticBlock.getChildSessionId();
        if (it != null) {
            o.put("child_session_id", it);
        }
        String it2 = $this$syntheticBlock.getTier();
        if (it2 != null) {
            o.put("tier_used", it2);
        }
        Integer elapsedSeconds = $this$syntheticBlock.getElapsedSeconds();
        if (elapsedSeconds != null) {
            o.put("elapsed_s", elapsedSeconds.intValue());
        }
        String it3 = $this$syntheticBlock.getTool();
        if (it3 != null) {
            o.put("tool", it3);
        }
        String it4 = $this$syntheticBlock.getActivity();
        if (it4 != null) {
            o.put(MainScreenWatch.KEY_ACTIVITY, it4);
        }
        String it5 = $this$syntheticBlock.getSummary();
        if (it5 != null) {
            o.put(ShellService.KEY_COPY_SUMMARY, "Summary: " + it5);
        }
        o.put(finished ? "result" : "last_message", $this$syntheticBlock.getBody());
        if (finished) {
            o.put("delivered_as", "new turn in this conversation");
        }
        String str = "callback_" + $this$syntheticBlock.getJobId();
        String string = o.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String title = $this$syntheticBlock.getTitle();
        if (finished) {
            switch ($this$syntheticBlock.getStatus()) {
                case "timeout":
                    toolBlockStatusResolve = ToolBlockStatus.TIMEOUT;
                    break;
                case "done":
                    toolBlockStatusResolve = ToolBlockStatus.SUCCESS;
                    break;
                case "cancelled":
                    toolBlockStatusResolve = ToolBlockStatus.CANCELLED;
                    break;
                default:
                    toolBlockStatusResolve = ToolBlockStatus.FAILED;
                    break;
            }
        } else {
            OrphanedRunningToolGate orphanedRunningToolGate = OrphanedRunningToolGate.INSTANCE;
            ToolBlockStatus toolBlockStatus = ToolBlockStatus.RUNNING;
            AgentJob agentJobJob = AgentJobRegistry.INSTANCE.job($this$syntheticBlock.getJobId());
            toolBlockStatusResolve = orphanedRunningToolGate.resolve(toolBlockStatus, false, agentJobJob != null && agentJobJob.isActive());
        }
        return new AssistantBlock(str, ScriptedToolTurn.STOP_REASON, string, toolBlockStatusResolve, title, "subagent_task", null, 0L, 0L, null, null, null, 4032, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00df  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e8  */
    public static final void AgentCallbackCard(final AgentCallback callback, final Function0<Unit> onTap, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        long accent;
        ImageVector icon;
        String headline;
        String strStringResource;
        int $dirty;
        Modifier modifier3;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(onTap, "onTap");
        Composer $composer2 = $composer.startRestartGroup(1430987107);
        ComposerKt.sourceInformation($composer2, "C(AgentCallbackCard)P(!1,2)1307@71110L14,1322@71721L98,1342@72734L10,1344@72857L42,1336@72559L1709:HelperUi.kt#6dln9g");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(callback) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(onTap) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty2 |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            $dirty = $dirty2;
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1430987107, $dirty2, -1, "com.openminis.app.ui.chat.AgentCallbackCard (HelperUi.kt:1298)");
            }
            long helperAccent = helperAccent($composer2, 0);
            boolean finished = callback.getKind() == AgentCallback.Kind.FINISHED;
            switch (callback.getStatus()) {
                case "timeout":
                    accent = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                    break;
                case "done":
                    accent = HelperStatusGreen;
                    break;
                case "cancelled":
                    accent = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                    break;
                case "running":
                    accent = helperAccent;
                    break;
                default:
                    accent = HelperStatusRed;
                    break;
            }
            if (!finished) {
                icon = SyncKt.getSync(Icons.INSTANCE.getDefault());
            } else if (Intrinsics.areEqual(callback.getStatus(), "done")) {
                icon = CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault());
            } else if (Intrinsics.areEqual(callback.getStatus(), RemoteStatus.CANCELLED)) {
                icon = CancelKt.getCancel(Icons.INSTANCE.getDefault());
            } else {
                icon = Intrinsics.areEqual(callback.getStatus(), "timeout") ? ScheduleKt.getSchedule(Icons.INSTANCE.getDefault()) : WarningKt.getWarning(Icons.INSTANCE.getDefault());
            }
            String kindLabel = StringResources_androidKt.stringResource(finished ? R.string.agent_callback_result : R.string.agent_callback_progress, $composer2, 0);
            if (callback.getTitle().length() == 0) {
                headline = kindLabel;
            } else {
                headline = kindLabel + ScheduledTaskDetailModel.CARD_SEPARATOR + callback.getTitle();
            }
            Integer turn = callback.getTurn();
            if (turn != null) {
                if ((turn.intValue() > 0 ? 1 : 0) == 0) {
                    turn = null;
                }
            } else {
                turn = null;
            }
            $composer2.startReplaceGroup(-1228469344);
            ComposerKt.sourceInformation($composer2, "*1324@71977L48");
            if (turn == null) {
                strStringResource = null;
            } else {
                strStringResource = StringResources_androidKt.stringResource(R.string.agent_callback_turn, new Object[]{Integer.valueOf(turn.intValue())}, $composer2, 0);
            }
            $composer2.endReplaceGroup();
            String turnLabel = strStringResource;
            List $this$AgentCallbackCard_u24lambda_u24152 = CollectionsKt.createListBuilder();
            $this$AgentCallbackCard_u24lambda_u24152.add(AgentCallbackLabels.INSTANCE.localizedStatus(callback.getStatus()));
            String it = callback.getElapsed();
            if (it != null) {
                if (!(it.length() > 0)) {
                    it = null;
                }
                if (it != null) {
                    Boolean.valueOf($this$AgentCallbackCard_u24lambda_u24152.add(it));
                }
            }
            if (finished) {
                String it2 = callback.getSummary();
                if (it2 != null) {
                    if (!(it2.length() > 0)) {
                        it2 = null;
                    }
                    if (it2 != null) {
                        $this$AgentCallbackCard_u24lambda_u24152.add(it2);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            } else {
                String it3 = callback.getTool();
                if (it3 != null) {
                    if (!(it3.length() > 0)) {
                        it3 = null;
                    }
                    if (it3 != null) {
                        Boolean.valueOf($this$AgentCallbackCard_u24lambda_u24152.add(it3));
                    }
                }
                if (turnLabel != null) {
                    $this$AgentCallbackCard_u24lambda_u24152.add(turnLabel);
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
            }
            String subline = CollectionsKt.joinToString$default(CollectionsKt.build($this$AgentCallbackCard_u24lambda_u24152), ScheduledTaskDetailModel.CARD_SEPARATOR, null, null, 0, null, null, 62, null);
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m300clickableoSLSa3U(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m873height3ABfNKs(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), Dp.m7946constructorimpl(56)), shape), ChatColorsKt.getChatColors($composer2, 0).m12740getSecondaryBg0d7_KjU(), null, 2, null), Dp.m7946constructorimpl(1), Color.m5201copywmQWz5c(accent, (14 & 1) != 0 ? Color.m5205getAlphaimpl(accent) : 0.25f, (14 & 2) != 0 ? Color.m5209getRedimpl(accent) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(accent) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(accent) : 0.0f), shape), (15 & 1) != 0, (15 & 2) != 0 ? null : StringResources_androidKt.stringResource(R.string.agent_open_detail, $composer2, 0), (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, onTap), Dp.m7946constructorimpl(12), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
            int $changed$iv$iv = (432 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            $dirty = $dirty2;
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            modifier3 = modifier4;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((432 >> 6) & 112) | 6;
            RowScope $this$AgentCallbackCard_u24lambda_u24155 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -173296437, "C1349@73093L240,1352@73342L769,1362@74205L10,1362@74120L142:HelperUi.kt#6dln9g");
            long j = accent;
            Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), RoundedCornerShapeKt.getCircleShape()), Color.m5201copywmQWz5c(j, (14 & 1) != 0 ? Color.m5205getAlphaimpl(j) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(j) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(j) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(j) : 0.0f), null, 2, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 66085832, "C1350@73238L85:HelperUi.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), accent, $composer2, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier$iv2 = RowScope.weight$default($this$AgentCallbackCard_u24lambda_u24155, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Column = $changed$iv$iv3 << 6;
            int $changed$iv$iv$iv3 = ($i$f$Column & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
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
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 66393445, "C1355@73588L184,1358@73870L10,1354@73533L422,1360@74028L10,1360@73968L133:HelperUi.kt#6dln9g");
            TextKt.m3226TextIbK3jfQ(ChatSearchHighlightsKt.rememberChatSearchHighlighted(headline, ChatSearchUnits.TITLE, headline.length() - callback.getTitle().length(), $composer2, 48, 0), null, ChatColorsKt.getChatColors($composer2, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, TextUnitKt.getSp(17), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, null, $composer2, 199680, 3126, 250834);
            TextKt.m3225Text4IGK_g(subline, (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(15), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 3126, 119794);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), ChatColorsKt.getChatColors($composer2, 0).m12748getTertiaryText0d7_KjU(), $composer2, 432, 0);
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
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.AgentCallbackCard$lambda$156(callback, onTap, modifier5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void AgentTranscriptScreen(final String sessionId, final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Object element$iv;
        String parentSessionId;
        Composer $composer2;
        AgentJob it;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer3 = $composer.startRestartGroup(-801289178);
        ComposerKt.sourceInformation($composer3, "C(AgentTranscriptScreen)P(1)1379@74924L7,1382@75102L122,1387@75432L107,1387@75404L135,1391@75578L16,1392@75633L16,1394@75761L16,1395@75794L91,1396@75901L59,1397@75993L73,1397@75965L101,1398@76084L14,1403@76363L50,1410@76843L107,1414@77069L39,1415@77116L5171,1405@76444L5843:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(sessionId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-801289178, $dirty2, -1, "com.openminis.app.ui.chat.AgentTranscriptScreen (HelperUi.kt:1378)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            $composer3.startReplaceGroup(-405712561);
            ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 14) == 4;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = HeadlessChatRunner.INSTANCE.viewModelFor(context, sessionId, ChatViewModelStore.PoolKind.CHILD);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final ChatViewModel vm = (ChatViewModel) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-405702016);
            ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv2 = ($dirty2 & 14) == 4;
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HelperUiKt.AgentTranscriptScreen$lambda$160$lambda$159(sessionId, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(sessionId, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv2, $composer3, $dirty2 & 14);
            final State isStreaming$delegate = SnapshotStateKt.collectAsState(vm.isStreaming(), null, $composer3, 0, 1);
            State jobs$delegate = SnapshotStateKt.collectAsState(AgentJobRegistry.INSTANCE.getJobs(), null, $composer3, 0, 1);
            Iterable $this$firstOrNull$iv = AgentTranscriptScreen$lambda$162(jobs$delegate).values();
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (AgentJob) element$iv;
                }
            } while (!Intrinsics.areEqual(it.getRunSessionId(), sessionId));
            final AgentJob job = (AgentJob) element$iv;
            State sessionTitle$delegate = SnapshotStateKt.collectAsState(vm.getSessionTitle(), null, $composer3, 0, 1);
            String strAgentTranscriptScreen$lambda$164 = AgentTranscriptScreen$lambda$164(sessionTitle$delegate);
            $composer3.startReplaceGroup(-405690448);
            ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(strAgentTranscriptScreen$lambda$164);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = HelperRunner.INSTANCE.stripChildSessionTitlePrefix(context, AgentTranscriptScreen$lambda$164(sessionTitle$delegate));
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final String title = (String) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-405687056);
            ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableLongState now$delegate = (MutableLongState) it$iv4;
            $composer3.endReplaceGroup();
            Boolean boolValueOf = Boolean.valueOf(AgentTranscriptScreen$lambda$161(isStreaming$delegate));
            $composer3.startReplaceGroup(-405684098);
            ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(isStreaming$delegate);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = (Function2) new HelperUiKt$AgentTranscriptScreen$2$1(isStreaming$delegate, now$delegate, null);
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer3, 0);
            final long accent = helperAccent($composer3, 0);
            final Long startedAt = job != null ? job.getStartedAtMs() : null;
            $composer3.startReplaceGroup(-405672281);
            ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            final MutableState callbackDetailBlock$delegate = (MutableState) it$iv6;
            $composer3.endReplaceGroup();
            ProvidedValue[] providedValueArr = new ProvidedValue[3];
            ProvidableCompositionLocal<String> localMarkdownSessionId = StreamingMarkdownTextKt.getLocalMarkdownSessionId();
            HelperConfig helperConfig = vm.getHelperConfig();
            if (helperConfig == null || (parentSessionId = helperConfig.getParentSessionId()) == null) {
                parentSessionId = sessionId;
            }
            providedValueArr[0] = localMarkdownSessionId.provides(parentSessionId);
            ProvidableCompositionLocal<Function1<String, Unit>> localMarkdownBlankTapHandler = StreamingMarkdownTextKt.getLocalMarkdownBlankTapHandler();
            $composer3.startReplaceGroup(-405656864);
            ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv5 = $composer3.changed(vm);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv5 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HelperUiKt.AgentTranscriptScreen$lambda$174$lambda$173(vm, (String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            $composer3.endReplaceGroup();
            providedValueArr[1] = localMarkdownBlankTapHandler.provides((Function1) it$iv7);
            ProvidableCompositionLocal<UsageTapBandRegistry> localUsageTapBandRegistry = UsageTapBandKt.getLocalUsageTapBandRegistry();
            $composer3.startReplaceGroup(-405649700);
            ComposerKt.sourceInformation($composer3, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv6 = $composer3.changed(vm);
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv6 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = new UsageTapBandRegistry();
                $composer3.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            }
            $composer3.endReplaceGroup();
            providedValueArr[2] = localUsageTapBandRegistry.provides((UsageTapBandRegistry) it$iv8);
            $composer2 = $composer3;
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.rememberComposableLambda(-167489690, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt.AgentTranscriptScreen.5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C1417@77157L10,1419@77244L2494,1457@79746L2535,1416@77122L5159:HelperUi.kt#6dln9g");
                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-167489690, $changed2, -1, "com.openminis.app.ui.chat.AgentTranscriptScreen.<anonymous> (HelperUi.kt:1416)");
                        }
                        long jM12725getBackground0d7_KjU = ChatColorsKt.getChatColors($composer4, 0).m12725getBackground0d7_KjU();
                        WindowInsets windowInsetsWindowInsets$default = WindowInsetsKt.WindowInsets$default(0, 0, 0, 0, 14, null);
                        final Context context2 = context;
                        final String str = title;
                        final State<Boolean> state = isStreaming$delegate;
                        final AgentJob agentJob = job;
                        final Long l = startedAt;
                        final MutableLongState mutableLongState = now$delegate;
                        final Function0<Unit> function0 = onBack;
                        final String str2 = sessionId;
                        final ChatViewModel chatViewModel = vm;
                        ScaffoldKt.m2940ScaffoldTvnljyQ(null, ComposableLambdaKt.rememberComposableLambda(-72557022, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt.AgentTranscriptScreen.5.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer5, int $changed3) {
                                ComposerKt.sourceInformation($composer5, "C1421@77363L10,1421@77330L55,1425@77651L1263,1422@77420L205,1441@78942L771,1420@77274L2454:HelperUi.kt#6dln9g");
                                if (($changed3 & 3) != 2 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-72557022, $changed3, -1, "com.openminis.app.ui.chat.AgentTranscriptScreen.<anonymous>.<anonymous> (HelperUi.kt:1420)");
                                    }
                                    TopAppBarColors topAppBarColorsM3396topAppBarColorszjMxDiM = TopAppBarDefaults.INSTANCE.m3396topAppBarColorszjMxDiM(ChatColorsKt.getChatColors($composer5, 0).m12725getBackground0d7_KjU(), 0L, 0L, 0L, 0L, $composer5, TopAppBarDefaults.$stable << 15, 30);
                                    final Context context3 = context2;
                                    final String str3 = str;
                                    final State<Boolean> state2 = state;
                                    final AgentJob agentJob2 = agentJob;
                                    final Long l2 = l;
                                    final MutableLongState mutableLongState2 = mutableLongState;
                                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1595633498, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt.AgentTranscriptScreen.5.1.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer6, int $changed4) {
                                            Function0<ComposeUiNode> function1;
                                            Function0<ComposeUiNode> function2;
                                            Function0<ComposeUiNode> function3;
                                            ComposerKt.sourceInformation($composer6, "C1426@77673L1223:HelperUi.kt#6dln9g");
                                            if (($changed4 & 3) != 2 || !$composer6.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1595633498, $changed4, -1, "com.openminis.app.ui.chat.AgentTranscriptScreen.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:1426)");
                                                }
                                                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                                                Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                                Context context4 = context3;
                                                String str4 = str3;
                                                State<Boolean> state3 = state2;
                                                AgentJob agentJob3 = agentJob2;
                                                Long l3 = l2;
                                                MutableLongState mutableLongState3 = mutableLongState2;
                                                ComposerKt.sourceInformationMarkerStart($composer6, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, centerHorizontally, $composer6, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                                int $changed$iv$iv = (390 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                                CompositionLocalMap localMap$iv$iv = $composer6.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer6, modifier$iv$iv);
                                                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer6.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer6.startReusableNode();
                                                if ($composer6.getInserting()) {
                                                    function1 = constructor;
                                                    $composer6.createNode(function1);
                                                } else {
                                                    function1 = constructor;
                                                    $composer6.useNode();
                                                }
                                                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer6);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer6, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                                int i2 = ((390 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer6, -1072764774, "C1427@77794L659,1435@78478L396:HelperUi.kt#6dln9g");
                                                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                                                ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                Modifier modifier$iv = Modifier.INSTANCE;
                                                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                                int $changed$iv$iv2 = (432 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                                CompositionLocalMap localMap$iv$iv2 = $composer6.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer6, modifier$iv);
                                                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer6.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer6.startReusableNode();
                                                if ($composer6.getInserting()) {
                                                    function2 = constructor2;
                                                    $composer6.createNode(function2);
                                                } else {
                                                    function2 = constructor2;
                                                    $composer6.useNode();
                                                }
                                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer6);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                                int i4 = ((432 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer6, 377882848, "C1432@78326L10,1430@78148L279:HelperUi.kt#6dln9g");
                                                if (HelperUiKt.AgentTranscriptScreen$lambda$161(state3)) {
                                                    $composer6.startReplaceGroup(1951852487);
                                                    ComposerKt.sourceInformation($composer6, "1428@77945L23");
                                                    HelperUiKt.HelperSpinner(12, 1.8f, $composer6, 54, 0);
                                                    $composer6.endReplaceGroup();
                                                } else {
                                                    $composer6.startReplaceGroup(377944413);
                                                    ComposerKt.sourceInformation($composer6, "1429@78002L117");
                                                    IconKt.m2682Iconww6aTOc(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), HelperUiKt.getHelperStatusGreen(), $composer6, 3504, 0);
                                                    $composer6.endReplaceGroup();
                                                }
                                                TextKt.m3225Text4IGK_g(HelperRunner.childSessionTitle$default(HelperRunner.INSTANCE, context4, str4, null, 4, null), (Modifier) null, ChatColorsKt.getChatColors($composer6, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, 199680, 3120, 120786);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                $composer6.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                                                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_5 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                                                ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                                Modifier modifier$iv2 = Modifier.INSTANCE;
                                                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_5, centerVertically2, $composer6, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                                                int $changed$iv$iv3 = (432 << 3) & 112;
                                                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                                CompositionLocalMap localMap$iv$iv3 = $composer6.getCurrentCompositionLocalMap();
                                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer6, modifier$iv2);
                                                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                                if (!($composer6.getApplier() instanceof Applier)) {
                                                    ComposablesKt.invalidApplier();
                                                }
                                                $composer6.startReusableNode();
                                                if ($composer6.getInserting()) {
                                                    function3 = constructor3;
                                                    $composer6.createNode(function3);
                                                } else {
                                                    function3 = constructor3;
                                                    $composer6.useNode();
                                                }
                                                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer6);
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                                                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                                                }
                                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                                                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                                                ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                                int i6 = ((432 >> 6) & 112) | 6;
                                                ComposerKt.sourceInformationMarkerStart($composer6, 378553223, "C:HelperUi.kt#6dln9g");
                                                String it3 = agentJob3 != null ? agentJob3.getTierUsed() : null;
                                                $composer6.startReplaceGroup(1951874308);
                                                ComposerKt.sourceInformation($composer6, "*1436@78633L12");
                                                if (it3 != null) {
                                                    HelperUiKt.TierChip(it3, false, $composer6, 0, 2);
                                                    Unit unit = Unit.INSTANCE;
                                                    Unit unit2 = Unit.INSTANCE;
                                                }
                                                $composer6.endReplaceGroup();
                                                $composer6.startReplaceGroup(1951876028);
                                                ComposerKt.sourceInformation($composer6, "1437@78823L10,1437@78714L134");
                                                if (HelperUiKt.AgentTranscriptScreen$lambda$161(state3) && l3 != null) {
                                                    TextKt.m3225Text4IGK_g(HelperRunner.INSTANCE.formatClock(HelperUiKt.AgentTranscriptScreen$lambda$167(mutableLongState3) - l3.longValue()), (Modifier) null, ChatColorsKt.getChatColors($composer6, 0).m12741getSecondaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer6, 3072, 0, 130994);
                                                }
                                                $composer6.endReplaceGroup();
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                $composer6.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                $composer6.endNode();
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                ComposerKt.sourceInformationMarkerEnd($composer6);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer6.skipToGroupEnd();
                                        }
                                    }, $composer5, 54);
                                    final Function0<Unit> function1 = function0;
                                    OmegaTokensKt.m9420OmegaAppBarGHTll3U(composableLambdaRememberComposableLambda, null, ComposableLambdaKt.rememberComposableLambda(1841441372, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt.AgentTranscriptScreen.5.1.2
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer6, int $changed4) {
                                            ComposerKt.sourceInformation($composer6, "C1423@77442L165:HelperUi.kt#6dln9g");
                                            if (($changed4 & 3) == 2 && $composer6.getSkipping()) {
                                                $composer6.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1841441372, $changed4, -1, "com.openminis.app.ui.chat.AgentTranscriptScreen.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:1423)");
                                            }
                                            IconButtonKt.IconButton(function1, null, false, null, null, ComposableSingletons$HelperUiKt.INSTANCE.m10586getLambda1$app_githubDebug(), $composer6, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer5, 54), ComposableLambdaKt.rememberComposableLambda(-1233674363, true, new AnonymousClass3(agentJob, str2, chatViewModel, state), $composer5, 54), 0.0f, null, topAppBarColorsM3396topAppBarColorszjMxDiM, null, $composer5, 3462, 178);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }

                            /* JADX INFO: renamed from: com.openminis.app.ui.chat.HelperUiKt$AgentTranscriptScreen$5$1$3, reason: invalid class name */
                            /* JADX INFO: compiled from: HelperUi.kt */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            static final class AnonymousClass3 implements Function3<RowScope, Composer, Integer, Unit> {
                                final /* synthetic */ State<Boolean> $isStreaming$delegate;
                                final /* synthetic */ AgentJob $job;
                                final /* synthetic */ String $sessionId;
                                final /* synthetic */ ChatViewModel $vm;

                                AnonymousClass3(AgentJob agentJob, String str, ChatViewModel chatViewModel, State<Boolean> state) {
                                    this.$job = agentJob;
                                    this.$sessionId = str;
                                    this.$vm = chatViewModel;
                                    this.$isStreaming$delegate = state;
                                }

                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope OmegaAppBar, Composer $composer, int $changed) {
                                    Intrinsics.checkNotNullParameter(OmegaAppBar, "$this$OmegaAppBar");
                                    ComposerKt.sourceInformation($composer, "C1443@79028L473,1443@79007L666:HelperUi.kt#6dln9g");
                                    if (($changed & 17) != 16 || !$composer.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1233674363, $changed, -1, "com.openminis.app.ui.chat.AgentTranscriptScreen.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:1442)");
                                        }
                                        if (HelperUiKt.AgentTranscriptScreen$lambda$161(this.$isStreaming$delegate)) {
                                            $composer.startReplaceGroup(-1007122069);
                                            ComposerKt.sourceInformation($composer, "CC(remember):HelperUi.kt#9igjgp");
                                            boolean invalid$iv = $composer.changed(this.$job) | $composer.changed(this.$sessionId) | $composer.changedInstance(this.$vm);
                                            final AgentJob agentJob = this.$job;
                                            final ChatViewModel chatViewModel = this.$vm;
                                            final String str = this.$sessionId;
                                            Object it$iv = $composer.rememberedValue();
                                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.HelperUiKt$AgentTranscriptScreen$5$1$3$$ExternalSyntheticLambda0
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final Object invoke() {
                                                        return HelperUiKt.AnonymousClass5.AnonymousClass1.AnonymousClass3.invoke$lambda$2$lambda$1(agentJob, chatViewModel, str);
                                                    }
                                                };
                                                $composer.updateRememberedValue(value$iv);
                                                it$iv = value$iv;
                                            }
                                            $composer.endReplaceGroup();
                                            IconButtonKt.IconButton((Function0) it$iv, null, false, null, null, ComposableSingletons$HelperUiKt.INSTANCE.m10587getLambda2$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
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
                                public static final Unit invoke$lambda$2$lambda$1(AgentJob $job, ChatViewModel $vm, String $sessionId) {
                                    if ($job != null) {
                                        AgentJobRegistry.INSTANCE.cancelSiblings($sessionId, "user-stop-transcript");
                                    } else {
                                        ChatViewModel.cancelStream$default($vm, false, 1, null);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }, $composer4, 54), null, null, null, 0, jM12725getBackground0d7_KjU, 0L, windowInsetsWindowInsets$default, ComposableLambdaKt.rememberComposableLambda(-1425765641, true, new AnonymousClass2(vm, accent, callbackDetailBlock$delegate), $composer4, 54), $composer4, 805306416, 189);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.ui.chat.HelperUiKt$AgentTranscriptScreen$5$2, reason: invalid class name */
                /* JADX INFO: compiled from: HelperUi.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<PaddingValues, Composer, Integer, Unit> {
                    final /* synthetic */ long $accent;
                    final /* synthetic */ MutableState<AssistantBlock> $callbackDetailBlock$delegate;
                    final /* synthetic */ ChatViewModel $vm;

                    AnonymousClass2(ChatViewModel chatViewModel, long j, MutableState<AssistantBlock> mutableState) {
                        this.$vm = chatViewModel;
                        this.$accent = j;
                        this.$callbackDetailBlock$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
                        invoke(paddingValues, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(PaddingValues padding, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Object value$iv;
                        int i;
                        boolean z;
                        Intrinsics.checkNotNullParameter(padding, "padding");
                        ComposerKt.sourceInformation($composer, "C1458@79767L317,1478@80810L16,1479@80873L16,1480@80942L16,1481@80994L328,1489@81532L148,1489@81483L197,*1507@82220L30,1504@82097L168:HelperUi.kt#6dln9g");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed(padding) ? 4 : 2;
                        }
                        int $dirty2 = $dirty;
                        if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1425765641, $dirty2, -1, "com.openminis.app.ui.chat.AgentTranscriptScreen.<anonymous>.<anonymous> (HelperUi.kt:1458)");
                        }
                        Modifier modifier$iv = WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), padding));
                        final ChatViewModel chatViewModel = this.$vm;
                        long j = this.$accent;
                        final MutableState<AssistantBlock> mutableState = this.$callbackDetailBlock$delegate;
                        ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv = (0 << 3) & 112;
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
                        int i2 = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i3 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer, -1155194788, "C1462@79954L25,1463@80014L45,1459@79861L213:HelperUi.kt#6dln9g");
                        $composer.startReplaceGroup(-1007092885);
                        ComposerKt.sourceInformation($composer, "CC(remember):HelperUi.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(chatViewModel);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$AgentTranscriptScreen$5$2$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HelperUiKt.AnonymousClass5.AnonymousClass2.invoke$lambda$4$lambda$1$lambda$0(chatViewModel, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv;
                        }
                        Function1 function1 = (Function1) value$iv;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(-1007090945);
                        ComposerKt.sourceInformation($composer, "CC(remember):HelperUi.kt#9igjgp");
                        Object value$iv2 = $composer.rememberedValue();
                        if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$AgentTranscriptScreen$5$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return HelperUiKt.AnonymousClass5.AnonymousClass2.invoke$lambda$4$lambda$3$lambda$2(mutableState, (AgentCallback) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                        }
                        $composer.endReplaceGroup();
                        HelperUiKt.m10681HelperTranscriptsW7UJKQ(chatViewModel, j, function1, (Function1) value$iv2, $composer, 3072, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        $composer.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        ComposerKt.sourceInformationMarkerEnd($composer);
                        State selectedId$delegate = SnapshotStateKt.collectAsState(this.$vm.getSelectedToolDetailId(), null, $composer, 0, 1);
                        State transcriptMessages$delegate = SnapshotStateKt.collectAsState(this.$vm.getMessages(), null, $composer, 0, 1);
                        State transcriptStreaming$delegate = SnapshotStateKt.collectAsState(this.$vm.getStreamingById(), null, $composer, 0, 1);
                        Object objInvoke$lambda$6 = invoke$lambda$6(transcriptMessages$delegate);
                        Object objInvoke$lambda$7 = invoke$lambda$7(transcriptStreaming$delegate);
                        $composer.startReplaceGroup(-1394081509);
                        ComposerKt.sourceInformation($composer, "CC(remember):HelperUi.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changed(objInvoke$lambda$6) | $composer.changed(objInvoke$lambda$7);
                        int $i$f$cache = 0;
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Iterable $this$filterIsInstance$iv = ChatFlatItemsKt.buildFlatChatItems$default(invoke$lambda$7(transcriptStreaming$delegate).isEmpty() ? invoke$lambda$6(transcriptMessages$delegate) : ChatFlatItemsKt.mergeStreamingOverlay(invoke$lambda$6(transcriptMessages$delegate), invoke$lambda$7(transcriptStreaming$delegate)), null, 0, null, null, 30, null);
                            Collection destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filterIsInstance$iv) {
                                boolean invalid$iv3 = invalid$iv2;
                                int $i$f$cache2 = $i$f$cache;
                                if (element$iv$iv instanceof FlatChatItem.AssistantToolUse) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                                invalid$iv2 = invalid$iv3;
                                $i$f$cache = $i$f$cache2;
                            }
                            Iterable $this$map$iv = (List) destination$iv$iv;
                            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                FlatChatItem.AssistantToolUse it = (FlatChatItem.AssistantToolUse) item$iv$iv;
                                destination$iv$iv2.add(it.getBlock());
                                $this$map$iv = $this$map$iv;
                            }
                            Object value$iv3 = (List) destination$iv$iv2;
                            $composer.updateRememberedValue(value$iv3);
                            it$iv2 = value$iv3;
                        }
                        List transcriptToolBlocks = (List) it$iv2;
                        $composer.endReplaceGroup();
                        String strInvoke$lambda$5 = invoke$lambda$5(selectedId$delegate);
                        $composer.startReplaceGroup(-1394064473);
                        ComposerKt.sourceInformation($composer, "CC(remember):HelperUi.kt#9igjgp");
                        boolean invalid$iv4 = $composer.changed(selectedId$delegate) | $composer.changedInstance(transcriptToolBlocks) | $composer.changedInstance(this.$vm);
                        ChatViewModel chatViewModel2 = this.$vm;
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv4 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv4 = (Function2) new HelperUiKt$AgentTranscriptScreen$5$2$2$1(transcriptToolBlocks, chatViewModel2, selectedId$delegate, null);
                            $composer.updateRememberedValue(value$iv4);
                            it$iv3 = value$iv4;
                        }
                        $composer.endReplaceGroup();
                        EffectsKt.LaunchedEffect(strInvoke$lambda$5, transcriptToolBlocks, (Function2) it$iv3, $composer, 0);
                        String id = invoke$lambda$5(selectedId$delegate);
                        $composer.startReplaceGroup(-1394058874);
                        ComposerKt.sourceInformation($composer, "");
                        if (id == null) {
                            z = false;
                        } else {
                            final ChatViewModel chatViewModel3 = this.$vm;
                            int index$iv = 0;
                            Iterator it2 = transcriptToolBlocks.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    i = -1;
                                    break;
                                }
                                Object item$iv = it2.next();
                                AssistantBlock it3 = (AssistantBlock) item$iv;
                                if (Intrinsics.areEqual(it3.getId(), id)) {
                                    i = index$iv;
                                    break;
                                }
                                index$iv++;
                            }
                            int idx = i;
                            $composer.startReplaceGroup(-1394055908);
                            ComposerKt.sourceInformation($composer, "1499@81973L24,1496@81829L187");
                            if (idx >= 0) {
                                $composer.startReplaceGroup(-1007028278);
                                ComposerKt.sourceInformation($composer, "CC(remember):HelperUi.kt#9igjgp");
                                boolean invalid$iv5 = $composer.changedInstance(chatViewModel3);
                                Object it$iv4 = $composer.rememberedValue();
                                if (invalid$iv5 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.HelperUiKt$AgentTranscriptScreen$5$2$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return HelperUiKt.AnonymousClass5.AnonymousClass2.invoke$lambda$14$lambda$13$lambda$12(chatViewModel3);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv5);
                                    it$iv4 = value$iv5;
                                }
                                $composer.endReplaceGroup();
                                z = false;
                                ChatToolDetailUIKt.ToolDetailSheet(transcriptToolBlocks, idx, (Function0) it$iv4, null, null, null, $composer, 0, 56);
                            } else {
                                z = false;
                            }
                            $composer.endReplaceGroup();
                            Unit unit = Unit.INSTANCE;
                        }
                        $composer.endReplaceGroup();
                        AssistantBlock block = HelperUiKt.AgentTranscriptScreen$lambda$171(this.$callbackDetailBlock$delegate);
                        if (block != null) {
                            final MutableState<AssistantBlock> mutableState2 = this.$callbackDetailBlock$delegate;
                            List listListOf = CollectionsKt.listOf(block);
                            $composer.startReplaceGroup(-1007020368);
                            ComposerKt.sourceInformation($composer, "CC(remember):HelperUi.kt#9igjgp");
                            Object it$iv5 = $composer.rememberedValue();
                            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.HelperUiKt$AgentTranscriptScreen$5$2$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return HelperUiKt.AnonymousClass5.AnonymousClass2.invoke$lambda$17$lambda$16$lambda$15(mutableState2);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv6);
                                it$iv5 = value$iv6;
                            }
                            $composer.endReplaceGroup();
                            ChatToolDetailUIKt.ToolDetailSheet(listListOf, 0, (Function0) it$iv5, null, null, null, $composer, 432, 56);
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$1$lambda$0(ChatViewModel $vm, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        ChatViewModelUiStateExtKt.openToolDetail($vm, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $callbackDetailBlock$delegate, AgentCallback it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        HelperUiKt.AgentTranscriptScreen$lambda$172($callbackDetailBlock$delegate, HelperUiKt.syntheticBlock(it));
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final String invoke$lambda$5(State<String> state) {
                        Object thisObj$iv = state.getValue();
                        return (String) thisObj$iv;
                    }

                    private static final List<ChatMessage> invoke$lambda$6(State<? extends List<ChatMessage>> state) {
                        Object thisObj$iv = state.getValue();
                        return (List) thisObj$iv;
                    }

                    private static final Map<String, StreamingDelta> invoke$lambda$7(State<? extends Map<String, StreamingDelta>> state) {
                        Object thisObj$iv = state.getValue();
                        return (Map) thisObj$iv;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$14$lambda$13$lambda$12(ChatViewModel $vm) {
                        ChatViewModelUiStateExtKt.closeToolDetail($vm);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$17$lambda$16$lambda$15(MutableState $callbackDetailBlock$delegate) {
                        HelperUiKt.AgentTranscriptScreen$lambda$172($callbackDetailBlock$delegate, null);
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.AgentTranscriptScreen$lambda$176(sessionId, onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult AgentTranscriptScreen$lambda$160$lambda$159(String $sessionId, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Function0<Unit> function0HoldWhileViewed = ChatViewModelStore.INSTANCE.holdWhileViewed($sessionId);
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.HelperUiKt$AgentTranscriptScreen$lambda$160$lambda$159$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                function0HoldWhileViewed.invoke();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AgentTranscriptScreen$lambda$161(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final Map<String, AgentJob> AgentTranscriptScreen$lambda$162(State<? extends Map<String, AgentJob>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    private static final String AgentTranscriptScreen$lambda$164(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long AgentTranscriptScreen$lambda$167(MutableLongState $now$delegate) {
        MutableLongState $this$getValue$iv = $now$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AssistantBlock AgentTranscriptScreen$lambda$171(MutableState<AssistantBlock> mutableState) {
        MutableState<AssistantBlock> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentTranscriptScreen$lambda$172(MutableState<AssistantBlock> mutableState, AssistantBlock assistantBlock) {
        mutableState.setValue(assistantBlock);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentTranscriptScreen$lambda$174$lambda$173(ChatViewModel $vm, String msgId) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        $vm.toggleUsageCapsule(StringsKt.substringBefore$default(msgId, '#', (String) null, 2, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperTranscript_sW7UJKQ$lambda$178$lambda$177(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperTranscript_sW7UJKQ$lambda$180$lambda$179(AgentCallback it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: HelperTranscript-sW7UJKQ, reason: not valid java name */
    public static final void m10681HelperTranscriptsW7UJKQ(final ChatViewModel vm, final long accent, Function1<? super String, Unit> function1, Function1<? super AgentCallback, Unit> function2, Composer $composer, final int $changed, final int i) {
        Function1<? super String, Unit> function3;
        Function1<? super AgentCallback, Unit> function4;
        Function1<? super String, Unit> function5;
        Function1<? super AgentCallback, Unit> function6;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Composer $composer2 = $composer.startRestartGroup(280485441);
        ComposerKt.sourceInformation($composer2, "C(HelperTranscript)P(3,0:c#ui.graphics.Color,2)1528@82958L2,1534@83226L2,1536@83266L16,1537@83321L16,1543@83717L16,1546@83912L37,1547@83966L243,1555@84382L4718,1551@84214L4886:HelperUi.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(vm) ? 4 : 2;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            function3 = function1;
        } else if (($changed & 384) == 0) {
            function3 = function1;
            $dirty |= $composer2.changedInstance(function3) ? 256 : 128;
        } else {
            function3 = function1;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function4 = function2;
        } else if (($changed & 3072) == 0) {
            function4 = function2;
            $dirty |= $composer2.changedInstance(function4) ? 2048 : 1024;
        } else {
            function4 = function2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1155) == 1154 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function5 = function3;
            function6 = function4;
        } else {
            if (i2 != 0) {
                $composer2.startReplaceGroup(-2044865512);
                ComposerKt.sourceInformation($composer2, "CC(remember):HelperUi.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HelperUiKt.HelperTranscript_sW7UJKQ$lambda$178$lambda$177((String) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                function5 = (Function1) it$iv;
            } else {
                function5 = function3;
            }
            if (i3 != 0) {
                $composer2.startReplaceGroup(-2044856936);
                ComposerKt.sourceInformation($composer2, "CC(remember):HelperUi.kt#9igjgp");
                Object it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return HelperUiKt.HelperTranscript_sW7UJKQ$lambda$180$lambda$179((AgentCallback) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer2.endReplaceGroup();
                function6 = (Function1) it$iv2;
            } else {
                function6 = function4;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(280485441, $dirty2, -1, "com.openminis.app.ui.chat.HelperTranscript (HelperUi.kt:1535)");
            }
            State messages$delegate = SnapshotStateKt.collectAsState(vm.getMessages(), null, $composer2, 0, 1);
            State streaming$delegate = SnapshotStateKt.collectAsState(vm.getStreamingById(), null, $composer2, 0, 1);
            final State revealedUsage$delegate = SnapshotStateKt.collectAsState(vm.getRevealedUsageIds(), null, $composer2, 0, 1);
            $composer2.startReplaceGroup(-2044834949);
            ComposerKt.sourceInformation($composer2, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(vm);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new LiveMessageTracker();
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            LiveMessageTracker liveMessageTracker = (LiveMessageTracker) it$iv3;
            $composer2.endReplaceGroup();
            Object objHelperTranscript_sW7UJKQ$lambda$181 = HelperTranscript_sW7UJKQ$lambda$181(messages$delegate);
            Object objHelperTranscript_sW7UJKQ$lambda$182 = HelperTranscript_sW7UJKQ$lambda$182(streaming$delegate);
            $composer2.startReplaceGroup(-2044833015);
            ComposerKt.sourceInformation($composer2, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(objHelperTranscript_sW7UJKQ$lambda$181) | $composer2.changed(objHelperTranscript_sW7UJKQ$lambda$182);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                List<ChatMessage> listHelperTranscript_sW7UJKQ$lambda$181 = HelperTranscript_sW7UJKQ$lambda$182(streaming$delegate).isEmpty() ? HelperTranscript_sW7UJKQ$lambda$181(messages$delegate) : ChatFlatItemsKt.mergeStreamingOverlay(HelperTranscript_sW7UJKQ$lambda$181(messages$delegate), HelperTranscript_sW7UJKQ$lambda$182(streaming$delegate));
                List merged = ChatFlatItemsKt.buildFlatChatItems$default(listHelperTranscript_sW7UJKQ$lambda$181, null, 0, null, liveMessageTracker.update(listHelperTranscript_sW7UJKQ$lambda$181, HelperTranscript_sW7UJKQ$lambda$182(streaming$delegate).keySet()), 14, null);
                $composer2.updateRememberedValue(merged);
                it$iv4 = merged;
            }
            final List items = (List) it$iv4;
            $composer2.endReplaceGroup();
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            PaddingValues paddingValuesM829PaddingValuesYgX7TsA = PaddingKt.m829PaddingValuesYgX7TsA(Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(8));
            $composer2.startReplaceGroup(-2044815228);
            ComposerKt.sourceInformation($composer2, "CC(remember):HelperUi.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(items) | (($dirty2 & 7168) == 2048) | (($dirty2 & 896) == 256) | $composer2.changed(revealedUsage$delegate) | $composer2.changedInstance(vm);
            Object value$iv4 = $composer2.rememberedValue();
            if (invalid$iv3 || value$iv4 == Composer.INSTANCE.getEmpty()) {
                final Function1<? super AgentCallback, Unit> function7 = function6;
                final Function1<? super String, Unit> function8 = function5;
                value$iv4 = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HelperUiKt.HelperTranscript_sW7UJKQ$lambda$193$lambda$192(items, function7, function8, vm, revealedUsage$delegate, (LazyListScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
            }
            $composer2.endReplaceGroup();
            LazyDslKt.LazyColumn(modifierFillMaxSize$default, null, paddingValuesM829PaddingValuesYgX7TsA, true, null, null, null, false, null, (Function1) value$iv4, $composer2, 3462, 498);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1<? super String, Unit> function9 = function5;
            final Function1<? super AgentCallback, Unit> function10 = function6;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HelperUiKt.HelperTranscript_sW7UJKQ$lambda$194(vm, accent, function9, function10, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<ChatMessage> HelperTranscript_sW7UJKQ$lambda$181(State<? extends List<ChatMessage>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final Map<String, StreamingDelta> HelperTranscript_sW7UJKQ$lambda$182(State<? extends Map<String, StreamingDelta>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> HelperTranscript_sW7UJKQ$lambda$183(State<? extends Set<String>> state) {
        Object thisObj$iv = state.getValue();
        return (Set) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HelperTranscript_sW7UJKQ$lambda$193$lambda$192(List $items, final Function1 $onOpenCallback, final Function1 $onOpenDetail, final ChatViewModel $vm, final State $revealedUsage$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List items$iv = CollectionsKt.asReversed($items);
        final Function1 key$iv = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda25
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HelperUiKt.HelperTranscript_sW7UJKQ$lambda$193$lambda$192$lambda$186((FlatChatItem) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.openminis.app.ui.chat.HelperUiKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HelperUiKt.HelperTranscript_sW7UJKQ$lambda$193$lambda$192$lambda$187((FlatChatItem) obj);
            }
        };
        LazyColumn.items(items$iv.size(), new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperTranscript_sW7UJKQ$lambda$193$lambda$192$$inlined$items$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(items$iv.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperTranscript_sW7UJKQ$lambda$193$lambda$192$$inlined$items$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(items$iv.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperTranscript_sW7UJKQ$lambda$193$lambda$192$$inlined$items$3
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Composer $composer2;
                ComposerKt.sourceInformation($composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (!$composer.shouldExecute(($dirty & 147) != 146, $dirty & 1)) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                int $changed2 = $dirty & 14;
                final FlatChatItem item = (FlatChatItem) items$iv.get(it);
                $composer.startReplaceGroup(1945535264);
                ComposerKt.sourceInformation($composer, "C:HelperUi.kt#6dln9g");
                if (item instanceof FlatChatItem.UserBubble) {
                    $composer.startReplaceGroup(1171135322);
                    ComposerKt.sourceInformation($composer, "1558@84552L135");
                    ChatUserMessageUIKt.UserMessageBubble(((FlatChatItem.UserBubble) item).getMessage(), ((FlatChatItem.UserBubble) item).getPrecededByUser(), null, null, null, null, null, null, null, null, null, $composer, 224256, 0, 1988);
                    $composer.endReplaceGroup();
                    $composer2 = $composer;
                } else if (item instanceof FlatChatItem.AgentCallbackCard) {
                    $composer.startReplaceGroup(1171141310);
                    ComposerKt.sourceInformation($composer, "1559@84782L33,1559@84741L75");
                    AgentCallback callback = ((FlatChatItem.AgentCallbackCard) item).getCallback();
                    $composer.startReplaceGroup(1171142580);
                    ComposerKt.sourceInformation($composer, "CC(remember):HelperUi.kt#9igjgp");
                    boolean invalid$iv = $composer.changed($onOpenCallback) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(item)) || ($changed2 & 48) == 32);
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        final Function1 function1 = $onOpenCallback;
                        Object value$iv = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperTranscript$3$1$3$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                function1.invoke(((FlatChatItem.AgentCallbackCard) item).getCallback());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    $composer2 = $composer;
                    HelperUiKt.AgentCallbackCard(callback, (Function0) it$iv, null, $composer, 0, 4);
                    $composer2.endReplaceGroup();
                } else {
                    $composer2 = $composer;
                    if (item instanceof FlatChatItem.ScheduledTaskCardItem) {
                        $composer2.startReplaceGroup(1171150554);
                        ComposerKt.sourceInformation($composer2, "1562@85031L39");
                        ScheduledTaskCardKt.ScheduledTaskCard(((FlatChatItem.ScheduledTaskCardItem) item).getMarker(), null, null, $composer2, 0, 6);
                        $composer2.endReplaceGroup();
                    } else if (item instanceof FlatChatItem.AssistantHeader) {
                        $composer2.startReplaceGroup(1171153444);
                        ComposerKt.sourceInformation($composer2, "1563@85122L17");
                        ChatAssistantMessageUIKt.AssistantHeader(false, $composer2, 0, 1);
                        $composer2.endReplaceGroup();
                    } else if (item instanceof FlatChatItem.AssistantText) {
                        $composer2.startReplaceGroup(1171155654);
                        ComposerKt.sourceInformation($composer2, "1564@85189L83");
                        StreamingMarkdownTextKt.StreamingMarkdownText(((FlatChatItem.AssistantText) item).getBlock().getContent(), ((FlatChatItem.AssistantText) item).getIsStreaming(), null, null, $composer2, 0, 12);
                        $composer2.endReplaceGroup();
                    } else if (item instanceof FlatChatItem.AssistantMarkdownBlock) {
                        $composer2.startReplaceGroup(1171169401);
                        ComposerKt.sourceInformation($composer2, "1573@85820L117,1569@85611L326");
                        UsageTapBandKt.UsageTapBandRowScope(((FlatChatItem.AssistantMarkdownBlock) item).getMessageId(), ((FlatChatItem.AssistantMarkdownBlock) item).getInFinalTextBlock(), ((FlatChatItem.AssistantMarkdownBlock) item).getIsLastBlockOfMessage(), ComposableLambdaKt.rememberComposableLambda(1387396308, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperTranscript$3$1$3$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed3) {
                                ComposerKt.sourceInformation($composer3, "C1574@85842L77:HelperUi.kt#6dln9g");
                                if (($changed3 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1387396308, $changed3, -1, "com.openminis.app.ui.chat.HelperTranscript.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:1574)");
                                }
                                StreamingMarkdownTextKt.StreamingMarkdownText(((FlatChatItem.AssistantMarkdownBlock) item).getRawText(), ((FlatChatItem.AssistantMarkdownBlock) item).isStreaming(), null, null, $composer3, 0, 12);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer2, 54), $composer2, 3072);
                        $composer2.endReplaceGroup();
                    } else if (item instanceof FlatChatItem.AssistantThinking) {
                        $composer2.startReplaceGroup(1171196691);
                        ComposerKt.sourceInformation($composer2, "1582@86468L192");
                        ChatAssistantMessageUIKt.ThinkingBlock(((FlatChatItem.AssistantThinking) item).getBlock(), ((FlatChatItem.AssistantThinking) item).isLastBlockOverall() && ((FlatChatItem.AssistantThinking) item).getMessageIsStreaming(), ((FlatChatItem.AssistantThinking) item).isLast(), $composer2, 0, 0);
                        $composer2.endReplaceGroup();
                    } else if (item instanceof FlatChatItem.AssistantToolUse) {
                        $composer2.startReplaceGroup(1171205227);
                        ComposerKt.sourceInformation($composer2, "");
                        if (HelperRunner.INSTANCE.isSubAgentToolName(((FlatChatItem.AssistantToolUse) item).getBlock().getToolName())) {
                            $composer2.startReplaceGroup(1171206910);
                            ComposerKt.sourceInformation($composer2, "1588@86834L31,1588@86791L75");
                            AssistantBlock block = ((FlatChatItem.AssistantToolUse) item).getBlock();
                            $composer2.startReplaceGroup(1171208242);
                            ComposerKt.sourceInformation($composer2, "CC(remember):HelperUi.kt#9igjgp");
                            boolean invalid$iv2 = $composer2.changed($onOpenDetail) | (((($changed2 & 112) ^ 48) > 32 && $composer2.changed(item)) || ($changed2 & 48) == 32);
                            Object it$iv2 = $composer2.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                final Function1 function2 = $onOpenDetail;
                                Object value$iv2 = (Function1) new Function1<String, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperTranscript$3$1$3$3$1
                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                                        invoke2(str);
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(String it2) {
                                        Intrinsics.checkNotNullParameter(it2, "it");
                                        function2.invoke(((FlatChatItem.AssistantToolUse) item).getBlock().getId());
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer2.endReplaceGroup();
                            HelperUiKt.HelperToolBlock(block, (Function1) it$iv2, null, null, null, null, $composer2, 0, 60);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(1171210156);
                            ComposerKt.sourceInformation($composer2, "1589@86892L89");
                            ChatAssistantMessageUIKt.ToolCallPill(((FlatChatItem.AssistantToolUse) item).getBlock(), ((FlatChatItem.AssistantToolUse) item).getAllToolBlocks(), null, null, null, $onOpenDetail, null, null, null, 0, $composer2, 0, 988);
                            $composer2.endReplaceGroup();
                        }
                        $composer2.endReplaceGroup();
                    } else if (item instanceof FlatChatItem.AssistantToolGroup) {
                        $composer2.startReplaceGroup(1171219575);
                        $composer2.endReplaceGroup();
                    } else if (item instanceof FlatChatItem.AssistantInfo) {
                        $composer2.startReplaceGroup(1171221328);
                        ComposerKt.sourceInformation($composer2, "1593@87243L29");
                        ChatMiscViewsKt.FallbackInfoBlock(((FlatChatItem.AssistantInfo) item).getBlock(), null, $composer2, 0, 2);
                        $composer2.endReplaceGroup();
                    } else if (item instanceof FlatChatItem.AssistantTyping) {
                        $composer2.startReplaceGroup(1171223908);
                        ComposerKt.sourceInformation($composer2, "1594@87324L17");
                        ChatIndicatorsKt.TypingIndicator(0, 0, null, $composer2, 0, 7);
                        $composer2.endReplaceGroup();
                    } else if (item instanceof FlatChatItem.AssistantError) {
                        $composer2.startReplaceGroup(1171226096);
                        ComposerKt.sourceInformation($composer2, "1595@87392L29");
                        ChatAssistantMessageUIKt.InlineErrorBanner(((FlatChatItem.AssistantError) item).getError(), null, $composer2, 0, 2);
                        $composer2.endReplaceGroup();
                    } else if (item instanceof FlatChatItem.AssistantUsage) {
                        $composer2.startReplaceGroup(1948390301);
                        ComposerKt.sourceInformation($composer2, "1607@88178L32,1611@88374L410,1605@88087L697");
                        final String msgId = StringsKt.substringBefore$default(((FlatChatItem.AssistantUsage) item).getMessageId(), '#', (String) null, 2, (Object) null);
                        final boolean shown = HelperUiKt.HelperTranscript_sW7UJKQ$lambda$183($revealedUsage$delegate).contains(msgId);
                        $composer2.startReplaceGroup(1171251251);
                        ComposerKt.sourceInformation($composer2, "CC(remember):HelperUi.kt#9igjgp");
                        boolean invalid$iv3 = $composer2.changedInstance($vm) | $composer2.changed(msgId);
                        Object it$iv3 = $composer2.rememberedValue();
                        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            final ChatViewModel chatViewModel = $vm;
                            Object value$iv3 = (Function0) new Function0<Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperTranscript$3$1$3$4$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    chatViewModel.toggleUsageCapsule(msgId);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        }
                        $composer2.endReplaceGroup();
                        BlankTapGeometryKt.UsageCapsuleRow(shown, (Function0) it$iv3, SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(12), 0.0f, 2, null), ComposableLambdaKt.rememberComposableLambda(-1151241673, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperTranscript$3$1$3$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed3) {
                                ComposerKt.sourceInformation($composer3, "C1616@88664L98,1612@88427L335:HelperUi.kt#6dln9g");
                                if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1151241673, $changed3, -1, "com.openminis.app.ui.chat.HelperTranscript.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:1612)");
                                    }
                                    boolean z = shown;
                                    EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null);
                                    ExitTransition exitTransitionFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null);
                                    final FlatChatItem flatChatItem = item;
                                    AnimatedVisibilityKt.AnimatedVisibility(z, (Modifier) null, enterTransitionFadeIn$default, exitTransitionFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(-132019953, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperTranscript$3$1$3$5.1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
                                            invoke(animatedVisibilityScope, composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer4, int $changed4) {
                                            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                                            ComposerKt.sourceInformation($composer4, "C1617@88694L42:HelperUi.kt#6dln9g");
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-132019953, $changed4, -1, "com.openminis.app.ui.chat.HelperTranscript.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:1617)");
                                            }
                                            ChatAssistantMessageUIKt.UsageCapsule(((FlatChatItem.AssistantUsage) flatChatItem).getUsage(), ((FlatChatItem.AssistantUsage) flatChatItem).getCompletedAt(), $composer4, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, $composer3, 54), $composer3, 200064, 18);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }, $composer2, 54), $composer2, 3456, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        if (!(item instanceof FlatChatItem.AssistantLegacyContent)) {
                            $composer2.startReplaceGroup(1171137859);
                            $composer2.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        $composer2.startReplaceGroup(1171273284);
                        ComposerKt.sourceInformation($composer2, "1621@88953L117,1621@88861L209");
                        UsageTapBandKt.UsageTapBandRowScope(((FlatChatItem.AssistantLegacyContent) item).getMessageId(), true, true, ComposableLambdaKt.rememberComposableLambda(-1716460491, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.HelperUiKt$HelperTranscript$3$1$3$6
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed3) {
                                ComposerKt.sourceInformation($composer3, "C1622@88975L77:HelperUi.kt#6dln9g");
                                if (($changed3 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1716460491, $changed3, -1, "com.openminis.app.ui.chat.HelperTranscript.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HelperUi.kt:1622)");
                                }
                                StreamingMarkdownTextKt.StreamingMarkdownText(((FlatChatItem.AssistantLegacyContent) item).getContent(), ((FlatChatItem.AssistantLegacyContent) item).getIsStreaming(), null, null, $composer3, 0, 12);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer2, 54), $composer2, 3504);
                        $composer2.endReplaceGroup();
                    }
                }
                $composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object HelperTranscript_sW7UJKQ$lambda$193$lambda$192$lambda$186(FlatChatItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object HelperTranscript_sW7UJKQ$lambda$193$lambda$192$lambda$187(FlatChatItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContentType();
    }
}
