package com.openminis.app.ui.chat;

import android.content.res.Configuration;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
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
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.CheckBoxKt;
import androidx.compose.material.icons.filled.CheckBoxOutlineBlankKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.DoneKt;
import androidx.compose.material.icons.filled.EditKt;
import androidx.compose.material.icons.filled.QuestionMarkKt;
import androidx.compose.material.icons.filled.RadioButtonCheckedKt;
import androidx.compose.material.icons.filled.RadioButtonUncheckedKt;
import androidx.compose.material.icons.filled.ShieldKt;
import androidx.compose.material.icons.filled.TimerKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.font.SystemFontFamily;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.agent.userask.PendingAsk;
import com.openminis.app.agent.userask.UserAskAnswer;
import com.openminis.app.agent.userask.UserAskAnswerSource;
import com.openminis.app.agent.userask.UserAskCenter;
import com.openminis.app.agent.userask.UserAskDismissReason;
import com.openminis.app.agent.userask.UserAskOption;
import com.openminis.app.agent.userask.UserAskParser;
import com.openminis.app.agent.userask.UserAskPromptText;
import com.openminis.app.agent.userask.UserAskQuestion;
import com.openminis.app.agent.userask.UserAskQuestionType;
import com.openminis.app.agent.userask.UserAskRequest;
import com.openminis.app.agent.userask.UserAskResolver;
import com.openminis.app.agent.userask.UserAskResultStatus;
import com.openminis.app.agent.userask.UserAskRisk;
import com.openminis.app.agent.userask.UserAskState;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.theme.ChatColorsKt;
import com.openminis.app.ui.util.ExpandToggleClickableKt;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: UserAskCard.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\u001a(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0002\b\u000bH\u0001¢\u0006\u0002\u0010\f\u001a\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001a\u001d\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010\u0014\u001a8\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002\u001a7\u0010 \u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0004\b#\u0010$\u001a/\u0010%\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'H\u0003¢\u0006\u0004\b(\u0010)\u001a\u001d\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020,2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010-\u001a'\u0010.\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0004\b0\u00101\u001aa\u00102\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00103\u001a\u0002042\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0006062\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0004\b8\u00109\u001aC\u0010:\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00103\u001a\u0002042\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000606H\u0003¢\u0006\u0004\b;\u0010<\u001a[\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u001c\u0010B\u001a\u0018\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u000606¢\u0006\u0002\b\u000b¢\u0006\u0002\bDH\u0003¢\u0006\u0004\bE\u0010F\u001a;\u0010G\u001a\u00020\u00062\u0006\u0010>\u001a\u00020?2\u0006\u0010/\u001a\u00020\u001d2\u0006\u0010H\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0002\u0010I\u001ab\u0010J\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00103\u001a\u0002042\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u000f2!\u00107\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\bK\u0012\b\bL\u0012\u0004\b\b(M\u0012\u0004\u0012\u00020\u000606H\u0003¢\u0006\u0004\bN\u0010O\u001aQ\u0010P\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\u0006\u0010R\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010S\u001a\u00020\u001f2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0004\bT\u0010U\u001a[\u0010V\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010W\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020\u001d2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0006062\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0006062\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0003¢\u0006\u0002\u0010\\\u001a\u0015\u0010]\u001a\u00020\u001d2\u0006\u0010^\u001a\u00020_H\u0003¢\u0006\u0002\u0010`\u001a\u0015\u0010a\u001a\u00020\u001d2\u0006\u0010b\u001a\u00020cH\u0003¢\u0006\u0002\u0010d\u001aM\u0010e\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\u001d2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\u00190h2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020c0h2\b\u0010j\u001a\u0004\u0018\u00010k2\b\u0010l\u001a\u0004\u0018\u00010m2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003¢\u0006\u0002\u0010n\u001a\u0015\u0010o\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\u0010p\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006q²\u0006\u0016\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00130sX\u008a\u0084\u0002²\u0006\f\u0010t\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\n\u0010u\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010v\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\n\u0010w\u001a\u00020,X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\n\u0010u\u001a\u00020\u001fX\u008a\u008e\u0002"}, d2 = {"tsp", "Landroidx/compose/ui/unit/TextUnit;", "", "getTsp", "(F)J", "UserAskBlock", "", "block", "Lcom/openminis/app/ui/chat/AssistantBlock;", "fallback", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/openminis/app/ui/chat/AssistantBlock;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "UserAskWaiting", "t", "Lcom/openminis/app/ui/chat/UserAskTypography;", "(Lcom/openminis/app/ui/chat/UserAskTypography;Landroidx/compose/runtime/Composer;I)V", "UserAskPendingCard", "ask", "Lcom/openminis/app/agent/userask/PendingAsk;", "(Lcom/openminis/app/agent/userask/PendingAsk;Lcom/openminis/app/ui/chat/UserAskTypography;Landroidx/compose/runtime/Composer;I)V", "saveInput", "index", "", "q", "Lcom/openminis/app/agent/userask/UserAskQuestion;", "kind", "Lcom/openminis/app/ui/chat/InputKind;", "raw", "", "commit", "", "PendingHeader", "tint", "Landroidx/compose/ui/graphics/Color;", "PendingHeader-ww6aTOc", "(Lcom/openminis/app/agent/userask/PendingAsk;ILcom/openminis/app/agent/userask/UserAskQuestion;JLcom/openminis/app/ui/chat/UserAskTypography;Landroidx/compose/runtime/Composer;I)V", "PendingHeaderLeading", "modifier", "Landroidx/compose/ui/Modifier;", "PendingHeaderLeading-3IgeMak", "(Lcom/openminis/app/agent/userask/UserAskQuestion;JLcom/openminis/app/ui/chat/UserAskTypography;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Countdown", "expiresAtMs", "", "(JLcom/openminis/app/ui/chat/UserAskTypography;Landroidx/compose/runtime/Composer;I)V", "Chip", "text", "Chip-iJQMabo", "(Ljava/lang/String;JLcom/openminis/app/ui/chat/UserAskTypography;Landroidx/compose/runtime/Composer;I)V", "OptionsBody", "answer", "Lcom/openminis/app/agent/userask/UserAskAnswer;", "onInput", "Lkotlin/Function1;", "onTap", "OptionsBody-3f6hBDE", "(Lcom/openminis/app/agent/userask/PendingAsk;ILcom/openminis/app/agent/userask/UserAskQuestion;Lcom/openminis/app/agent/userask/UserAskAnswer;JLcom/openminis/app/ui/chat/UserAskTypography;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ConfirmBody", "ConfirmBody-cf5BqRc", "(Lcom/openminis/app/agent/userask/UserAskQuestion;Lcom/openminis/app/agent/userask/UserAskAnswer;JLcom/openminis/app/ui/chat/UserAskTypography;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ChoiceRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", UiStates.SELECTED, "onClick", "content", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "ChoiceRow-T042LqI", "(Landroidx/compose/ui/graphics/vector/ImageVector;ZJLcom/openminis/app/ui/chat/UserAskTypography;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "SecondaryRow", "filled", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;ZLcom/openminis/app/ui/chat/UserAskTypography;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ActionBar", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "heavy", "ActionBar-FHprtrg", "(Lcom/openminis/app/agent/userask/PendingAsk;ILcom/openminis/app/agent/userask/UserAskQuestion;Lcom/openminis/app/agent/userask/UserAskAnswer;JLcom/openminis/app/ui/chat/UserAskTypography;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "CapsuleButton", "label", "primary", "enabled", "CapsuleButton-oC9nPe0", "(Ljava/lang/String;JZLcom/openminis/app/ui/chat/UserAskTypography;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "InputDialog", "question", "initial", "onChange", "onDone", "onDismiss", "(Lcom/openminis/app/ui/chat/InputKind;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "shortStatus", "s", "Lcom/openminis/app/agent/userask/UserAskResultStatus;", "(Lcom/openminis/app/agent/userask/UserAskResultStatus;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "summaryLine", "r", "Lcom/openminis/app/agent/userask/UserAskResolver$Parsed;", "(Lcom/openminis/app/agent/userask/UserAskResolver$Parsed;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "UserAskResolvedCard", "blockId", "questions", "", "results", "source", "Lcom/openminis/app/agent/userask/UserAskAnswerSource;", "dismissReason", "Lcom/openminis/app/agent/userask/UserAskDismissReason;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/openminis/app/agent/userask/UserAskAnswerSource;Lcom/openminis/app/agent/userask/UserAskDismissReason;Lcom/openminis/app/ui/chat/UserAskTypography;Landroidx/compose/runtime/Composer;I)V", "displayToolTitle", "(Lcom/openminis/app/ui/chat/AssistantBlock;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_githubDebug", "asks", "", "input", UiStates.EXPANDED, "foldable", MainScreenWatch.KEY_NOW}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UserAskCardKt {

    /* JADX INFO: compiled from: UserAskCard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

        static {
            int[] iArr = new int[UserAskCardPhase.values().length];
            try {
                iArr[UserAskCardPhase.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UserAskCardPhase.RESOLVED_LIVE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UserAskCardPhase.RESOLVED_STORED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[UserAskCardPhase.STOPPED_STORED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[UserAskCardPhase.NOT_ASKED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[UserAskCardPhase.WAITING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[UserAskQuestionType.values().length];
            try {
                iArr2[UserAskQuestionType.OPTIONS.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[UserAskQuestionType.CONFIRM.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InputKind.values().length];
            try {
                iArr3[InputKind.OTHER.ordinal()] = 1;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr3[InputKind.NOTE.ordinal()] = 2;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr3[InputKind.DENY_REASON.ordinal()] = 3;
            } catch (NoSuchFieldError e11) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[UserAskResultStatus.values().length];
            try {
                iArr4[UserAskResultStatus.ANSWERED.ordinal()] = 1;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr4[UserAskResultStatus.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError e13) {
            }
            try {
                iArr4[UserAskResultStatus.DELEGATED.ordinal()] = 3;
            } catch (NoSuchFieldError e14) {
            }
            try {
                iArr4[UserAskResultStatus.APPROVED.ordinal()] = 4;
            } catch (NoSuchFieldError e15) {
            }
            try {
                iArr4[UserAskResultStatus.DENIED.ordinal()] = 5;
            } catch (NoSuchFieldError e16) {
            }
            try {
                iArr4[UserAskResultStatus.TIMEOUT.ordinal()] = 6;
            } catch (NoSuchFieldError e17) {
            }
            try {
                iArr4[UserAskResultStatus.DISMISSED.ordinal()] = 7;
            } catch (NoSuchFieldError e18) {
            }
            try {
                iArr4[UserAskResultStatus.UNAVAILABLE.ordinal()] = 8;
            } catch (NoSuchFieldError e19) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[UserAskDismissReason.values().length];
            try {
                iArr5[UserAskDismissReason.SUPERSEDED_BY_USER_MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError e20) {
            }
            try {
                iArr5[UserAskDismissReason.STOPPED.ordinal()] = 2;
            } catch (NoSuchFieldError e21) {
            }
            try {
                iArr5[UserAskDismissReason.USER_CLOSED_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError e22) {
            }
            try {
                iArr5[UserAskDismissReason.REPLACED_BY_NEW_ASK.ordinal()] = 4;
            } catch (NoSuchFieldError e23) {
            }
            $EnumSwitchMapping$4 = iArr5;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionBar_FHprtrg$lambda$87(PendingAsk pendingAsk, int i, UserAskQuestion userAskQuestion, UserAskAnswer userAskAnswer, long j, UserAskTypography userAskTypography, Function1 function1, int i2, Composer composer, int i3) {
        m10942ActionBarFHprtrg(pendingAsk, i, userAskQuestion, userAskAnswer, j, userAskTypography, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapsuleButton_oC9nPe0$lambda$89(String str, long j, boolean z, UserAskTypography userAskTypography, Modifier modifier, boolean z2, Function0 function0, int i, int i2, Composer composer, int i3) {
        m10943CapsuleButtonoC9nPe0(str, j, z, userAskTypography, modifier, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Chip_iJQMabo$lambda$59(String str, long j, UserAskTypography userAskTypography, int i, Composer composer, int i2) {
        m10944ChipiJQMabo(str, j, userAskTypography, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChoiceRow_T042LqI$lambda$80(ImageVector imageVector, boolean z, long j, UserAskTypography userAskTypography, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        m10945ChoiceRowT042LqI(imageVector, z, j, userAskTypography, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmBody_cf5BqRc$lambda$78(UserAskQuestion userAskQuestion, UserAskAnswer userAskAnswer, long j, UserAskTypography userAskTypography, Function1 function1, int i, Composer composer, int i2) {
        m10946ConfirmBodycf5BqRc(userAskQuestion, userAskAnswer, j, userAskTypography, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Countdown$lambda$58(long j, UserAskTypography userAskTypography, int i, Composer composer, int i2) {
        Countdown(j, userAskTypography, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputDialog$lambda$93(InputKind inputKind, String str, String str2, Function1 function1, Function1 function2, Function0 function0, int i, Composer composer, int i2) {
        InputDialog(inputKind, str, str2, function1, function2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionsBody_3f6hBDE$lambda$70(PendingAsk pendingAsk, int i, UserAskQuestion userAskQuestion, UserAskAnswer userAskAnswer, long j, UserAskTypography userAskTypography, Function1 function1, Function0 function0, int i2, Composer composer, int i3) {
        m10947OptionsBody3f6hBDE(pendingAsk, i, userAskQuestion, userAskAnswer, j, userAskTypography, function1, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PendingHeaderLeading_3IgeMak$lambda$52(UserAskQuestion userAskQuestion, long j, UserAskTypography userAskTypography, Modifier modifier, int i, Composer composer, int i2) {
        m10949PendingHeaderLeading3IgeMak(userAskQuestion, j, userAskTypography, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PendingHeader_ww6aTOc$lambda$47(PendingAsk pendingAsk, int i, UserAskQuestion userAskQuestion, long j, UserAskTypography userAskTypography, int i2, Composer composer, int i3) {
        m10948PendingHeaderww6aTOc(pendingAsk, i, userAskQuestion, j, userAskTypography, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecondaryRow$lambda$82(ImageVector imageVector, String str, boolean z, UserAskTypography userAskTypography, Function0 function0, int i, Composer composer, int i2) {
        SecondaryRow(imageVector, str, z, userAskTypography, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskBlock$lambda$8(AssistantBlock assistantBlock, Function2 function2, int i, Composer composer, int i2) {
        UserAskBlock(assistantBlock, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskPendingCard$lambda$44(PendingAsk pendingAsk, UserAskTypography userAskTypography, int i, Composer composer, int i2) {
        UserAskPendingCard(pendingAsk, userAskTypography, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskResolvedCard$lambda$107(String str, List list, List list2, UserAskAnswerSource userAskAnswerSource, UserAskDismissReason userAskDismissReason, UserAskTypography userAskTypography, int i, Composer composer, int i2) {
        UserAskResolvedCard(str, list, list2, userAskAnswerSource, userAskDismissReason, userAskTypography, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskWaiting$lambda$10(UserAskTypography userAskTypography, int i, Composer composer, int i2) {
        UserAskWaiting(userAskTypography, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long getTsp(float $this$tsp) {
        return TextUnitKt.getSp($this$tsp);
    }

    public static final void UserAskBlock(final AssistantBlock block, final Function2<? super Composer, ? super Integer, Unit> fallback, Composer $composer, final int $changed) {
        Object element$iv;
        UserAskState state;
        PendingAsk it;
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        Composer $composer2 = $composer.startRestartGroup(561248011);
        ComposerKt.sourceInformation($composer2, "C(UserAskBlock)202@8831L16,204@8935L76,205@9029L71,213@9476L7:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(block) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(fallback) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(561248011, $dirty2, -1, "com.openminis.app.ui.chat.UserAskBlock (UserAskCard.kt:201)");
            }
            State asks$delegate = SnapshotStateKt.collectAsState(UserAskCenter.INSTANCE.getAsks(), null, $composer2, 0, 1);
            Iterable $this$firstOrNull$iv = UserAskBlock$lambda$0(asks$delegate).values();
            Iterator it2 = $this$firstOrNull$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it2.next();
                    it = (PendingAsk) element$iv;
                }
            } while (!Intrinsics.areEqual(it.getToolCallId(), block.getId()));
            PendingAsk live = (PendingAsk) element$iv;
            String toolArgs = block.getToolArgs();
            $composer2.startReplaceGroup(1227925053);
            ComposerKt.sourceInformation($composer2, "CC(remember):UserAskCard.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(toolArgs);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object objM9465parseIoAF18A = UserAskParser.INSTANCE.m9465parseIoAF18A(block.getToolArgs());
                if (Result.m13181isFailureimpl(objM9465parseIoAF18A)) {
                    objM9465parseIoAF18A = null;
                }
                Object value$iv = (UserAskRequest) objM9465parseIoAF18A;
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            UserAskRequest request = (UserAskRequest) it$iv;
            $composer2.endReplaceGroup();
            String content = block.getContent();
            $composer2.startReplaceGroup(1227928056);
            ComposerKt.sourceInformation($composer2, "CC(remember):UserAskCard.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(content);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = UserAskResolver.INSTANCE.parseResults(block.getContent());
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            List stored = (List) it$iv2;
            $composer2.endReplaceGroup();
            UserAskCardPhase phase = UserAskCardPhase.INSTANCE.resolve((live != null ? live.getState() : null) == UserAskState.PENDING, (live == null || (state = live.getState()) == null || !state.isTerminal()) ? false : true, !stored.isEmpty(), request != null, block.getToolStatus());
            UserAskTypography.Companion companion = UserAskTypography.INSTANCE;
            ProvidableCompositionLocal<Float> localMarkdownFontScale = StreamingMarkdownTextKt.getLocalMarkdownFontScale();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localMarkdownFontScale);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            UserAskTypography t = companion.forScale(((Number) objConsume).floatValue());
            switch (WhenMappings.$EnumSwitchMapping$0[phase.ordinal()]) {
                case 1:
                    $composer2.startReplaceGroup(-588424240);
                    ComposerKt.sourceInformation($composer2, "*215@9552L25");
                    if (live != null) {
                        UserAskPendingCard(live, t, $composer2, 0);
                        Unit unit = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    break;
                case 2:
                    $composer2.startReplaceGroup(-588339331);
                    ComposerKt.sourceInformation($composer2, "*217@9646L120");
                    if (live != null) {
                        UserAskResolvedCard(block.getId(), live.getQuestions(), UserAskResolver.INSTANCE.parseResults(live.getResultJson()), live.getSource(), live.getDismissReason(), t, $composer2, 0);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    break;
                case 3:
                    $composer2.startReplaceGroup(-588140621);
                    ComposerKt.sourceInformation($composer2, "*220@9848L66");
                    if (request != null) {
                        UserAskResolvedCard(block.getId(), request.getQuestions(), stored, null, null, t, $composer2, 27648);
                        Unit unit3 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    break;
                case 4:
                    $composer2.startReplaceGroup(-587993898);
                    ComposerKt.sourceInformation($composer2, "*223@9995L95");
                    if (request != null) {
                        UserAskResolvedCard(block.getId(), request.getQuestions(), CollectionsKt.emptyList(), null, UserAskDismissReason.STOPPED, t, $composer2, 28032);
                        Unit unit4 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    break;
                case 5:
                    $composer2.startReplaceGroup(1227963515);
                    ComposerKt.sourceInformation($composer2, "225@10139L10");
                    fallback.invoke($composer2, Integer.valueOf(($dirty2 >> 3) & 14));
                    $composer2.endReplaceGroup();
                    break;
                case 6:
                    $composer2.startReplaceGroup(1227965026);
                    ComposerKt.sourceInformation($composer2, "226@10186L17");
                    UserAskWaiting(t, $composer2, 0);
                    $composer2.endReplaceGroup();
                    break;
                default:
                    $composer2.startReplaceGroup(1227943425);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.UserAskBlock$lambda$8(block, fallback, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Map<String, PendingAsk> UserAskBlock$lambda$0(State<? extends Map<String, PendingAsk>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    private static final void UserAskWaiting(final UserAskTypography t, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(753689042);
        ComposerKt.sourceInformation($composer2, "C(UserAskWaiting)234@10386L636:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(t) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(753689042, $dirty, -1, "com.openminis.app.ui.chat.UserAskWaiting (UserAskCard.kt:231)");
            }
            long tint = UserAskTint.INSTANCE.m10962getQuestion0d7_KjU();
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
            Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), shape), Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : 0.07f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), null, 2, null), Dp.m7946constructorimpl((float) 0.8d), Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), shape), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1050687593, "C245@10814L84,246@10912L41,246@10991L10,246@10907L109:UserAskCard.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(QuestionMarkKt.getQuestionMark(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), tint, $composer2, 3504, 0);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.user_ask_waiting, $composer2, 0), (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU(), getTsp(t.getSecondary()), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131058);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.UserAskWaiting$lambda$10(t, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0640  */
    /* JADX WARN: Code duplicated, block: B:103:0x0649  */
    /* JADX WARN: Code duplicated, block: B:104:0x064e  */
    /* JADX WARN: Code duplicated, block: B:107:0x065a  */
    /* JADX WARN: Code duplicated, block: B:108:0x065f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0669  */
    /* JADX WARN: Code duplicated, block: B:112:0x0670  */
    /* JADX WARN: Code duplicated, block: B:114:0x0676  */
    /* JADX WARN: Code duplicated, block: B:115:0x068b  */
    /* JADX WARN: Code duplicated, block: B:118:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:119:0x06af  */
    /* JADX WARN: Code duplicated, block: B:122:0x06da  */
    /* JADX WARN: Code duplicated, block: B:125:0x070e  */
    /* JADX WARN: Code duplicated, block: B:128:0x072f  */
    /* JADX WARN: Code duplicated, block: B:131:0x073d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0790  */
    /* JADX WARN: Code duplicated, block: B:138:0x079c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x07e0  */
    /* JADX WARN: Code duplicated, block: B:144:0x089d  */
    /* JADX WARN: Code duplicated, block: B:147:0x08a9  */
    /* JADX WARN: Code duplicated, block: B:148:0x08af  */
    /* JADX WARN: Code duplicated, block: B:151:0x08e0  */
    /* JADX WARN: Code duplicated, block: B:154:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:155:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:159:0x094c  */
    /* JADX WARN: Code duplicated, block: B:160:0x094f  */
    /* JADX WARN: Code duplicated, block: B:162:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:165:0x09c2  */
    /* JADX WARN: Code duplicated, block: B:167:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:169:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:173:0x0a00  */
    /* JADX WARN: Code duplicated, block: B:175:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:177:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:181:0x0ac0  */
    /* JADX WARN: Code duplicated, block: B:184:0x0aeb  */
    /* JADX WARN: Code duplicated, block: B:188:0x0af7  */
    /* JADX WARN: Code duplicated, block: B:192:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:195:0x0bf2  */
    /* JADX WARN: Code duplicated, block: B:199:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:202:0x0c44  */
    /* JADX WARN: Code duplicated, block: B:203:0x0c4e  */
    /* JADX WARN: Code duplicated, block: B:205:0x0c59  */
    /* JADX WARN: Code duplicated, block: B:208:0x0c60  */
    /* JADX WARN: Code duplicated, block: B:213:0x0c97  */
    /* JADX WARN: Code duplicated, block: B:217:0x0ca3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:221:0x0cea  */
    /* JADX WARN: Code duplicated, block: B:225:0x0cfb  */
    /* JADX WARN: Code duplicated, block: B:228:0x0d3a  */
    /* JADX WARN: Code duplicated, block: B:232:0x0d46  */
    /* JADX WARN: Code duplicated, block: B:236:0x0d71  */
    /* JADX WARN: Code duplicated, block: B:69:0x0448  */
    /* JADX WARN: Code duplicated, block: B:72:0x0454  */
    /* JADX WARN: Code duplicated, block: B:73:0x0458  */
    /* JADX WARN: Code duplicated, block: B:76:0x0487  */
    /* JADX WARN: Code duplicated, block: B:79:0x049a  */
    /* JADX WARN: Code duplicated, block: B:80:0x049d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0599  */
    /* JADX WARN: Code duplicated, block: B:87:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:88:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:91:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:94:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:95:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:99:0x063e  */
    private static final void UserAskPendingCard(final PendingAsk ask, final UserAskTypography t, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        Arrangement.Vertical verticalArrangement$iv;
        ScrollState bodyScroll;
        long cardBg;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        MeasurePolicy measurePolicy$iv3;
        BoxScope $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
        MeasurePolicy measurePolicy$iv4;
        int compositeKeyHash$iv$iv2;
        CompositionLocalMap localMap$iv$iv3;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        MeasurePolicy measurePolicy$iv5;
        CompositionLocalMap localMap$iv$iv4;
        boolean z;
        boolean isConfirm;
        float question;
        FontWeight.Companion companion;
        FontWeight medium;
        FontFamily.Companion companion2;
        GenericFontFamily monospace;
        long jM12739getPrimaryText0d7_KjU;
        int i;
        Modifier.Companion companionM260backgroundbw27NRU$default;
        Modifier.Companion companionM12773expandToggleClickableUMe6uN4;
        Modifier.Companion companionM835padding3ABfNKs;
        boolean invalid$iv;
        Object it$iv;
        float bodyCap;
        boolean z2;
        String str;
        boolean invalid$iv2;
        Object it$iv2;
        boolean invalid$iv3;
        Object it$iv3;
        final HapticFeedback haptic;
        Composer $composer2;
        BoxScope $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434;
        Object obj;
        boolean invalid$iv4;
        Object it$iv4;
        final InputKind kind;
        final PendingAsk pendingAsk;
        boolean invalid$iv5;
        Object it$iv5;
        boolean invalid$iv6;
        Object value$iv;
        final MutableState input$delegate;
        final MutableState input$delegate2;
        boolean invalid$iv7;
        Object it$iv6;
        boolean invalid$iv8;
        Object it$iv7;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        int i2;
        Composer $composer3 = $composer.startRestartGroup(384146464);
        ComposerKt.sourceInformation($composer3, "C(UserAskPendingCard)276@12106L7,278@12201L67,279@12328L25,279@12289L64,282@12522L56,283@12600L89,*287@12728L7,289@12794L5346,393@18377L54,394@18454L67,395@18547L16,389@18175L399:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(ask) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(t) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            pendingAsk = ask;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(384146464, $dirty2, -1, "com.openminis.app.ui.chat.UserAskPendingCard (UserAskCard.kt:271)");
            }
            final int index = RangesKt.coerceIn(ask.getCurrentIndex(), 0, CollectionsKt.getLastIndex(ask.getQuestions()));
            final UserAskQuestion q = ask.getQuestions().get(index);
            UserAskAnswer answer = ask.getAnswers().get(index);
            long tint = UserAskTint.INSTANCE.m10958forQuestionvNxB06k(q);
            ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localHapticFeedback);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final HapticFeedback haptic2 = (HapticFeedback) objConsume;
            RoundedCornerShape shape = RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM());
            String requestId = ask.getRequestId();
            $composer3.startReplaceGroup(1372595630);
            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
            boolean invalid$iv9 = $composer3.changed(requestId) | $composer3.changed(index);
            Object it$iv8 = $composer3.rememberedValue();
            if (invalid$iv9 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv8 = mutableStateMutableStateOf$default;
            }
            final MutableState input$delegate3 = (MutableState) it$iv8;
            $composer3.endReplaceGroup();
            Object[] objArr = {ask.getRequestId(), Integer.valueOf(index)};
            $composer3.startReplaceGroup(1372599652);
            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
            Object it$iv9 = $composer3.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UserAskCardKt.UserAskPendingCard$lambda$15$lambda$14();
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv9 = value$iv2;
            }
            $composer3.endReplaceGroup();
            final MutableState expanded$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv9, $composer3, 48);
            String requestId2 = ask.getRequestId();
            $composer3.startReplaceGroup(1372605891);
            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
            boolean invalid$iv10 = $composer3.changed(requestId2) | $composer3.changed(index);
            Object it$iv10 = $composer3.rememberedValue();
            if (invalid$iv10 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv10 = value$iv3;
            }
            final MutableState foldable$delegate = (MutableState) it$iv10;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1372608420);
            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
            boolean invalid$iv11 = $composer3.changed(expanded$delegate) | $composer3.changedInstance(ask);
            Object it$iv11 = $composer3.rememberedValue();
            if (invalid$iv11 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UserAskCardKt.UserAskPendingCard$lambda$22$lambda$21(ask, expanded$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv11 = value$iv4;
            }
            Function0 toggleFold = (Function0) it$iv11;
            $composer3.endReplaceGroup();
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float $this$dp$iv = Dp.m7946constructorimpl(RangesKt.coerceAtLeast((((Configuration) objConsume2).screenHeightDp * 0.5f) - 120.0f, 160.0f));
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null), shape), Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : 0.07f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), null, 2, null), Dp.m7946constructorimpl(1), Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : 0.45f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), shape), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(12));
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                measurePolicy$iv = measurePolicy$iv6;
                verticalArrangement$iv = verticalArrangement$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv6;
                verticalArrangement$iv = verticalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i4 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -2142863472, "C299@13165L37,300@13228L21,301@13310L10,302@13341L4601,383@17993L141,383@17951L183:UserAskCard.kt#6dln9g");
                m10948PendingHeaderww6aTOc(ask, index, q, tint, t, $composer3, ($dirty2 & 14) | (($dirty2 << 9) & 57344));
                bodyScroll = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
                cardBg = ColorKt.m5248compositeOverOWjLjI(Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : 0.07f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), ChatColorsKt.getChatColors($composer3, 0).m12725getBackground0d7_KjU());
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (0 << 3) & 112;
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
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    localMap$iv$iv2 = localMap$iv$iv;
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i6 = ((0 >> 6) & 112) | 6;
                    $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1869173447, "C303@13355L4004:UserAskCard.kt#6dln9g");
                    Modifier modifier$iv3 = PaddingKt.m839paddingqDBjuR0$default(ScrollKt.verticalScroll$default(NestedScrollModifierKt.nestedScroll$default(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, $this$dp$iv, 1, null), StopFlingAtEdgeConnection.INSTANCE, null, 2, null), bodyScroll, false, null, false, 14, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        measurePolicy$iv5 = measurePolicy$iv4;
                        localMap$iv$iv4 = localMap$iv$iv3;
                    } else {
                        measurePolicy$iv5 = measurePolicy$iv4;
                        localMap$iv$iv4 = localMap$iv$iv3;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                        int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i8 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1380243832, "C327@14793L91,316@14004L1511:UserAskCard.kt#6dln9g");
                        if (q.getType() == UserAskQuestionType.CONFIRM) {
                            z = true;
                        } else {
                            z = false;
                        }
                        isConfirm = z;
                        String question2 = q.getQuestion();
                        if (isConfirm) {
                            question = t.getSecondary();
                        } else {
                            question = t.getQuestion();
                        }
                        long tsp = getTsp(question);
                        companion = FontWeight.INSTANCE;
                        if (isConfirm) {
                            medium = companion.getNormal();
                        } else {
                            medium = companion.getMedium();
                        }
                        FontWeight fontWeight = medium;
                        companion2 = FontFamily.INSTANCE;
                        if (isConfirm) {
                            monospace = companion2.getMonospace();
                        } else {
                            monospace = companion2.getDefault();
                        }
                        if (isConfirm) {
                            $composer3.startReplaceGroup(1756608309);
                            ComposerKt.sourceInformation($composer3, "324@14564L10");
                            jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12728getCodeBlockText0d7_KjU();
                        } else {
                            $composer3.startReplaceGroup(1756609267);
                            ComposerKt.sourceInformation($composer3, "324@14594L10");
                            jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                        }
                        $composer3.endReplaceGroup();
                        long j = jM12739getPrimaryText0d7_KjU;
                        if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 3;
                        }
                        int i9 = i;
                        int iM7854getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        $composer3.startReplaceGroup(1756621487);
                        ComposerKt.sourceInformation($composer3, "330@15050L10");
                        companionM260backgroundbw27NRU$default = Modifier.INSTANCE;
                        if (isConfirm) {
                            companionM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(companionM260backgroundbw27NRU$default, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), ChatColorsKt.getChatColors($composer3, 0).m12727getCodeBlockBg0d7_KjU(), null, 2, null);
                        }
                        $composer3.endReplaceGroup();
                        Modifier modifierThen = modifierFillMaxWidth$default.then(companionM260backgroundbw27NRU$default);
                        if (UserAskPendingCard$lambda$19(foldable$delegate) || UserAskPendingCard$lambda$16(expanded$delegate)) {
                            companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                        } else {
                            companionM12773expandToggleClickableUMe6uN4 = ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(Modifier.INSTANCE, (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : RectangleShapeKt.getRectangleShape(), (7 & 8) != 0 ? null : null, toggleFold);
                        }
                        Modifier modifierThen2 = modifierThen.then(companionM12773expandToggleClickableUMe6uN4);
                        companionM835padding3ABfNKs = Modifier.INSTANCE;
                        if (isConfirm) {
                            companionM835padding3ABfNKs = PaddingKt.m835padding3ABfNKs(companionM835padding3ABfNKs, Dp.m7946constructorimpl(8));
                        }
                        Modifier modifierM839paddingqDBjuR0$default = PaddingKt.m839paddingqDBjuR0$default(modifierThen2.then(companionM835padding3ABfNKs), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
                        SystemFontFamily systemFontFamily = monospace;
                        $composer3.startReplaceGroup(1756615363);
                        ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                        invalid$iv = $composer3.changed(foldable$delegate) | $composer3.changed(expanded$delegate);
                        it$iv = $composer3.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda29
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$24$lambda$23(expanded$delegate, foldable$delegate, (TextLayoutResult) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                            it$iv = value$iv5;
                        }
                        $composer3.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(question2, modifierM839paddingqDBjuR0$default, j, tsp, (FontStyle) null, fontWeight, (FontFamily) systemFontFamily, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ8, false, i9, 0, (Function1<? super TextLayoutResult, Unit>) it$iv, (TextStyle) null, $composer3, 0, 48, 87952);
                        $composer3.startReplaceGroup(1756654784);
                        ComposerKt.sourceInformation($composer3, "344@16029L938");
                        if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                            Modifier modifier$iv4 = PaddingKt.m837paddingVpY3zN4$default(ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(SizeKt.m875heightInVpY3zN4$default(ClipKt.clip(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(-8), 0.0f, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : RectangleShapeKt.getRectangleShape(), (7 & 8) != 0 ? null : null, toggleFold), Dp.m7946constructorimpl(8), 0.0f, 2, null);
                            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenterStart();
                            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                            int $changed$iv$iv4 = (48 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                            CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                function1 = constructor3;
                                $composer3.createNode(function1);
                            } else {
                                function1 = constructor3;
                                $composer3.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                                bodyCap = $this$dp$iv;
                            } else {
                                bodyCap = $this$dp$iv;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                                int i10 = ($changed$iv$iv$iv4 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i11 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                                if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                                    i2 = R.string.user_ask_show_less;
                                } else {
                                    i2 = R.string.user_ask_show_more;
                                }
                                z2 = false;
                                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                            }
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                            int i12 = ($changed$iv$iv$iv4 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            int i13 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                            if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                                i2 = R.string.user_ask_show_less;
                            } else {
                                i2 = R.string.user_ask_show_more;
                            }
                            z2 = false;
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                        } else {
                            bodyCap = $this$dp$iv;
                            z2 = false;
                        }
                        $composer3.endReplaceGroup();
                        switch (WhenMappings.$EnumSwitchMapping$1[q.getType().ordinal()]) {
                            case 1:
                                str = "CC(remember):UserAskCard.kt#9igjgp";
                                $composer3.startReplaceGroup(1756687893);
                                ComposerKt.sourceInformation($composer3, "364@17111L14,364@17127L103,364@17057L173");
                                $composer3.startReplaceGroup(1756689462);
                                ComposerKt.sourceInformation($composer3, str);
                                invalid$iv2 = $composer3.changed(input$delegate3);
                                it$iv2 = $composer3.rememberedValue();
                                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv6 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                        }
                                    };
                                    $composer3.updateRememberedValue(value$iv6);
                                    it$iv2 = value$iv6;
                                }
                                Function1 function2 = (Function1) it$iv2;
                                $composer3.endReplaceGroup();
                                $composer3.startReplaceGroup(1756690063);
                                ComposerKt.sourceInformation($composer3, str);
                                invalid$iv3 = $composer3.changedInstance(haptic2);
                                it$iv3 = $composer3.rememberedValue();
                                if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                        }
                                    };
                                    $composer3.updateRememberedValue(value$iv7);
                                    it$iv3 = value$iv7;
                                }
                                $composer3.endReplaceGroup();
                                haptic = haptic2;
                                $composer2 = $composer3;
                                $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                                obj = null;
                                m10947OptionsBody3f6hBDE(ask, index, q, answer, tint, t, function2, (Function0) it$iv3, $composer2, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                                $composer2.endReplaceGroup();
                                Unit unit = Unit.INSTANCE;
                                break;
                            case 2:
                                $composer3.startReplaceGroup(1756694849);
                                ComposerKt.sourceInformation($composer3, "367@17320L14,367@17278L57");
                                $composer3.startReplaceGroup(1756696150);
                                ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                                invalid$iv8 = $composer3.changed(input$delegate3);
                                it$iv7 = $composer3.rememberedValue();
                                if (invalid$iv8 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv8 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                        }
                                    };
                                    $composer3.updateRememberedValue(value$iv8);
                                    it$iv7 = value$iv8;
                                }
                                $composer3.endReplaceGroup();
                                str = "CC(remember):UserAskCard.kt#9igjgp";
                                m10946ConfirmBodycf5BqRc(q, answer, tint, t, (Function1) it$iv7, $composer3, ($dirty2 << 6) & 7168);
                                $composer3.endReplaceGroup();
                                Unit unit2 = Unit.INSTANCE;
                                $composer2 = $composer3;
                                obj = null;
                                haptic = haptic2;
                                $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                                break;
                            default:
                                $composer3.startReplaceGroup(1756686059);
                                $composer3.endReplaceGroup();
                                throw new NoWhenBranchMatchedException();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.startReplaceGroup(-337259328);
                        ComposerKt.sourceInformation($composer3, "374@17636L286");
                        if (bodyScroll.getCanScrollForward()) {
                            BoxKt.Box(BackgroundKt.background$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default($this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, obj), Dp.m7946constructorimpl(28)), Brush.Companion.m5159verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU()), Color.m5193boximpl(cardBg)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), $composer3, 0);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        r7.endNode();
                        ComposerKt.sourceInformationMarkerEnd(r7);
                        ComposerKt.sourceInformationMarkerEnd(r7);
                        ComposerKt.sourceInformationMarkerEnd(r7);
                        $composer3.startReplaceGroup(-900258953);
                        ComposerKt.sourceInformation($composer3, str);
                        invalid$iv4 = $composer3.changedInstance(haptic);
                        it$iv4 = $composer3.rememberedValue();
                        if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv9 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                                }
                            };
                            $composer3.updateRememberedValue(value$iv9);
                            it$iv4 = value$iv9;
                        }
                        $composer3.endReplaceGroup();
                        m10942ActionBarFHprtrg(ask, r96, q, answer, tint, t, (Function1) it$iv4, $composer3, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        kind = UserAskPendingCard$lambda$12(input$delegate3);
                        if (kind == null) {
                            pendingAsk = ask;
                            $composer3 = $composer3;
                        } else {
                            String question3 = q.getQuestion();
                            if (kind == InputKind.OTHER ? (note = answer.getNote()) == null : (note = answer.getOtherText()) == null) {
                            }
                            String str2 = note;
                            $composer3 = $composer3;
                            $composer3.startReplaceGroup(-900246752);
                            ComposerKt.sourceInformation($composer3, str);
                            pendingAsk = ask;
                            invalid$iv5 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind);
                            it$iv5 = $composer3.rememberedValue();
                            if (!invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda34
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$38$lambda$37(pendingAsk, index, q, kind, (String) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv10);
                                it$iv5 = value$iv10;
                            }
                            Function1 function3 = (Function1) it$iv5;
                            $composer3.endReplaceGroup();
                            $composer3.startReplaceGroup(-900244275);
                            ComposerKt.sourceInformation($composer3, str);
                            invalid$iv6 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind) | $composer3.changed(input$delegate3);
                            value$iv = $composer3.rememberedValue();
                            if (!invalid$iv6 || value$iv == Composer.INSTANCE.getEmpty()) {
                                input$delegate = input$delegate3;
                                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv);
                            } else {
                                input$delegate = input$delegate3;
                            }
                            Function1 function4 = (Function1) value$iv;
                            $composer3.endReplaceGroup();
                            $composer3.startReplaceGroup(-900241350);
                            ComposerKt.sourceInformation($composer3, str);
                            input$delegate2 = input$delegate;
                            invalid$iv7 = $composer3.changed(input$delegate2);
                            it$iv6 = $composer3.rememberedValue();
                            if (invalid$iv7 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv11);
                                it$iv6 = value$iv11;
                            }
                            $composer3.endReplaceGroup();
                            InputDialog(kind, question3, str2, function3, function4, (Function0) it$iv6, $composer3, 0);
                            Unit unit3 = Unit.INSTANCE;
                            Unit unit4 = Unit.INSTANCE;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i14 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i15 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1380243832, "C327@14793L91,316@14004L1511:UserAskCard.kt#6dln9g");
                    if (q.getType() == UserAskQuestionType.CONFIRM) {
                        z = true;
                    } else {
                        z = false;
                    }
                    isConfirm = z;
                    String question4 = q.getQuestion();
                    if (isConfirm) {
                        question = t.getSecondary();
                    } else {
                        question = t.getQuestion();
                    }
                    long tsp2 = getTsp(question);
                    companion = FontWeight.INSTANCE;
                    if (isConfirm) {
                        medium = companion.getNormal();
                    } else {
                        medium = companion.getMedium();
                    }
                    FontWeight fontWeight2 = medium;
                    companion2 = FontFamily.INSTANCE;
                    if (isConfirm) {
                        monospace = companion2.getMonospace();
                    } else {
                        monospace = companion2.getDefault();
                    }
                    if (isConfirm) {
                        $composer3.startReplaceGroup(1756608309);
                        ComposerKt.sourceInformation($composer3, "324@14564L10");
                        jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12728getCodeBlockText0d7_KjU();
                    } else {
                        $composer3.startReplaceGroup(1756609267);
                        ComposerKt.sourceInformation($composer3, "324@14594L10");
                        jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                    }
                    $composer3.endReplaceGroup();
                    long j2 = jM12739getPrimaryText0d7_KjU;
                    if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                        i = Integer.MAX_VALUE;
                    } else {
                        i = 3;
                    }
                    int i16 = i;
                    int iM7854getEllipsisgIe3tQ9 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer3.startReplaceGroup(1756621487);
                    ComposerKt.sourceInformation($composer3, "330@15050L10");
                    companionM260backgroundbw27NRU$default = Modifier.INSTANCE;
                    if (isConfirm) {
                        companionM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(companionM260backgroundbw27NRU$default, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), ChatColorsKt.getChatColors($composer3, 0).m12727getCodeBlockBg0d7_KjU(), null, 2, null);
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifierThen3 = modifierFillMaxWidth$default2.then(companionM260backgroundbw27NRU$default);
                    if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                        companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                    } else {
                        companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                    }
                    Modifier modifierThen4 = modifierThen3.then(companionM12773expandToggleClickableUMe6uN4);
                    companionM835padding3ABfNKs = Modifier.INSTANCE;
                    if (isConfirm) {
                        companionM835padding3ABfNKs = PaddingKt.m835padding3ABfNKs(companionM835padding3ABfNKs, Dp.m7946constructorimpl(8));
                    }
                    Modifier modifierM839paddingqDBjuR0$default2 = PaddingKt.m839paddingqDBjuR0$default(modifierThen4.then(companionM835padding3ABfNKs), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
                    SystemFontFamily systemFontFamily2 = monospace;
                    $composer3.startReplaceGroup(1756615363);
                    ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                    invalid$iv = $composer3.changed(foldable$delegate) | $composer3.changed(expanded$delegate);
                    it$iv = $composer3.rememberedValue();
                    if (!invalid$iv) {
                    }
                    Object value$iv12 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$24$lambda$23(expanded$delegate, foldable$delegate, (TextLayoutResult) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv12);
                    it$iv = value$iv12;
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(question4, modifierM839paddingqDBjuR0$default2, j2, tsp2, (FontStyle) null, fontWeight2, (FontFamily) systemFontFamily2, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ9, false, i16, 0, (Function1<? super TextLayoutResult, Unit>) it$iv, (TextStyle) null, $composer3, 0, 48, 87952);
                    $composer3.startReplaceGroup(1756654784);
                    ComposerKt.sourceInformation($composer3, "344@16029L938");
                    if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                        Modifier modifier$iv5 = PaddingKt.m837paddingVpY3zN4$default(ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(SizeKt.m875heightInVpY3zN4$default(ClipKt.clip(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(-8), 0.0f, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : RectangleShapeKt.getRectangleShape(), (7 & 8) != 0 ? null : null, toggleFold), Dp.m7946constructorimpl(8), 0.0f, 2, null);
                        Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenterStart();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int $changed$iv$iv5 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function1 = constructor3;
                            $composer3.createNode(function1);
                        } else {
                            function1 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            bodyCap = $this$dp$iv;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                            int i17 = ($changed$iv$iv$iv5 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                            int i18 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                            if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                                i2 = R.string.user_ask_show_less;
                            } else {
                                i2 = R.string.user_ask_show_more;
                            }
                            z2 = false;
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                        } else {
                            bodyCap = $this$dp$iv;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i19 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        int i110 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                        if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                            i2 = R.string.user_ask_show_less;
                        } else {
                            i2 = R.string.user_ask_show_more;
                        }
                        z2 = false;
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    } else {
                        bodyCap = $this$dp$iv;
                        z2 = false;
                    }
                    $composer3.endReplaceGroup();
                    switch (WhenMappings.$EnumSwitchMapping$1[q.getType().ordinal()]) {
                        case 1:
                            str = "CC(remember):UserAskCard.kt#9igjgp";
                            $composer3.startReplaceGroup(1756687893);
                            ComposerKt.sourceInformation($composer3, "364@17111L14,364@17127L103,364@17057L173");
                            $composer3.startReplaceGroup(1756689462);
                            ComposerKt.sourceInformation($composer3, str);
                            invalid$iv2 = $composer3.changed(input$delegate3);
                            it$iv2 = $composer3.rememberedValue();
                            if (invalid$iv2) {
                                Object value$iv13 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv13);
                                it$iv2 = value$iv13;
                            } else {
                                Object value$iv14 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv14);
                                it$iv2 = value$iv14;
                            }
                            Function1 function5 = (Function1) it$iv2;
                            $composer3.endReplaceGroup();
                            $composer3.startReplaceGroup(1756690063);
                            ComposerKt.sourceInformation($composer3, str);
                            invalid$iv3 = $composer3.changedInstance(haptic2);
                            it$iv3 = $composer3.rememberedValue();
                            if (invalid$iv3) {
                                Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv15);
                                it$iv3 = value$iv15;
                            } else {
                                Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv16);
                                it$iv3 = value$iv16;
                            }
                            $composer3.endReplaceGroup();
                            haptic = haptic2;
                            $composer2 = $composer3;
                            $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                            obj = null;
                            m10947OptionsBody3f6hBDE(ask, index, q, answer, tint, t, function5, (Function0) it$iv3, $composer2, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                            $composer2.endReplaceGroup();
                            Unit unit5 = Unit.INSTANCE;
                            break;
                        case 2:
                            $composer3.startReplaceGroup(1756694849);
                            ComposerKt.sourceInformation($composer3, "367@17320L14,367@17278L57");
                            $composer3.startReplaceGroup(1756696150);
                            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                            invalid$iv8 = $composer3.changed(input$delegate3);
                            it$iv7 = $composer3.rememberedValue();
                            if (invalid$iv8) {
                                Object value$iv17 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv17);
                                it$iv7 = value$iv17;
                            } else {
                                Object value$iv18 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv18);
                                it$iv7 = value$iv18;
                            }
                            $composer3.endReplaceGroup();
                            str = "CC(remember):UserAskCard.kt#9igjgp";
                            m10946ConfirmBodycf5BqRc(q, answer, tint, t, (Function1) it$iv7, $composer3, ($dirty2 << 6) & 7168);
                            $composer3.endReplaceGroup();
                            Unit unit6 = Unit.INSTANCE;
                            $composer2 = $composer3;
                            obj = null;
                            haptic = haptic2;
                            $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                            break;
                        default:
                            $composer3.startReplaceGroup(1756686059);
                            $composer3.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-337259328);
                    ComposerKt.sourceInformation($composer3, "374@17636L286");
                    if (bodyScroll.getCanScrollForward()) {
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default($this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, obj), Dp.m7946constructorimpl(28)), Brush.Companion.m5159verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU()), Color.m5193boximpl(cardBg)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r7.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    $composer3.startReplaceGroup(-900258953);
                    ComposerKt.sourceInformation($composer3, str);
                    invalid$iv4 = $composer3.changedInstance(haptic);
                    it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv19 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer3.updateRememberedValue(value$iv19);
                        it$iv4 = value$iv19;
                    } else {
                        Object value$iv110 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer3.updateRememberedValue(value$iv110);
                        it$iv4 = value$iv110;
                    }
                    $composer3.endReplaceGroup();
                    m10942ActionBarFHprtrg(ask, r96, q, answer, tint, t, (Function1) it$iv4, $composer3, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    kind = UserAskPendingCard$lambda$12(input$delegate3);
                    if (kind == null) {
                        pendingAsk = ask;
                        $composer3 = $composer3;
                    } else {
                        String question5 = q.getQuestion();
                        String note = kind == InputKind.OTHER ? "" : "";
                        String str3 = note;
                        $composer3 = $composer3;
                        $composer3.startReplaceGroup(-900246752);
                        ComposerKt.sourceInformation($composer3, str);
                        pendingAsk = ask;
                        invalid$iv5 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind);
                        it$iv5 = $composer3.rememberedValue();
                        if (!invalid$iv5) {
                        }
                        Object value$iv111 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$38$lambda$37(pendingAsk, index, q, kind, (String) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111);
                        it$iv5 = value$iv111;
                        Function1 function6 = (Function1) it$iv5;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-900244275);
                        ComposerKt.sourceInformation($composer3, str);
                        invalid$iv6 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind) | $composer3.changed(input$delegate3);
                        value$iv = $composer3.rememberedValue();
                        if (invalid$iv6) {
                            input$delegate = input$delegate3;
                            value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            input$delegate = input$delegate3;
                            value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        }
                        Function1 function7 = (Function1) value$iv;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-900241350);
                        ComposerKt.sourceInformation($composer3, str);
                        input$delegate2 = input$delegate;
                        invalid$iv7 = $composer3.changed(input$delegate2);
                        it$iv6 = $composer3.rememberedValue();
                        if (invalid$iv7) {
                            Object value$iv112 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv112);
                            it$iv6 = value$iv112;
                        } else {
                            Object value$iv113 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv113);
                            it$iv6 = value$iv113;
                        }
                        $composer3.endReplaceGroup();
                        InputDialog(kind, question5, str3, function6, function7, (Function0) it$iv6, $composer3, 0);
                        Unit unit7 = Unit.INSTANCE;
                        Unit unit8 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i20 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i21 = ((0 >> 6) & 112) | 6;
                $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1869173447, "C303@13355L4004:UserAskCard.kt#6dln9g");
                Modifier modifier$iv6 = PaddingKt.m839paddingqDBjuR0$default(ScrollKt.verticalScroll$default(NestedScrollModifierKt.nestedScroll$default(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, $this$dp$iv, 1, null), StopFlingAtEdgeConnection.INSTANCE, null, 2, null), bodyScroll, false, null, false, 14, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv6 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv5 = measurePolicy$iv4;
                    localMap$iv$iv4 = localMap$iv$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111 = ($changed$iv$iv$iv6 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    int i112 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1380243832, "C327@14793L91,316@14004L1511:UserAskCard.kt#6dln9g");
                    if (q.getType() == UserAskQuestionType.CONFIRM) {
                        z = true;
                    } else {
                        z = false;
                    }
                    isConfirm = z;
                    String question6 = q.getQuestion();
                    if (isConfirm) {
                        question = t.getSecondary();
                    } else {
                        question = t.getQuestion();
                    }
                    long tsp3 = getTsp(question);
                    companion = FontWeight.INSTANCE;
                    if (isConfirm) {
                        medium = companion.getNormal();
                    } else {
                        medium = companion.getMedium();
                    }
                    FontWeight fontWeight3 = medium;
                    companion2 = FontFamily.INSTANCE;
                    if (isConfirm) {
                        monospace = companion2.getMonospace();
                    } else {
                        monospace = companion2.getDefault();
                    }
                    if (isConfirm) {
                        $composer3.startReplaceGroup(1756608309);
                        ComposerKt.sourceInformation($composer3, "324@14564L10");
                        jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12728getCodeBlockText0d7_KjU();
                    } else {
                        $composer3.startReplaceGroup(1756609267);
                        ComposerKt.sourceInformation($composer3, "324@14594L10");
                        jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                    }
                    $composer3.endReplaceGroup();
                    long j3 = jM12739getPrimaryText0d7_KjU;
                    if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                        i = Integer.MAX_VALUE;
                    } else {
                        i = 3;
                    }
                    int i113 = i;
                    int iM7854getEllipsisgIe3tQ10 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                    Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer3.startReplaceGroup(1756621487);
                    ComposerKt.sourceInformation($composer3, "330@15050L10");
                    companionM260backgroundbw27NRU$default = Modifier.INSTANCE;
                    if (isConfirm) {
                        companionM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(companionM260backgroundbw27NRU$default, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), ChatColorsKt.getChatColors($composer3, 0).m12727getCodeBlockBg0d7_KjU(), null, 2, null);
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifierThen5 = modifierFillMaxWidth$default3.then(companionM260backgroundbw27NRU$default);
                    if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                        companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                    } else {
                        companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                    }
                    Modifier modifierThen6 = modifierThen5.then(companionM12773expandToggleClickableUMe6uN4);
                    companionM835padding3ABfNKs = Modifier.INSTANCE;
                    if (isConfirm) {
                        companionM835padding3ABfNKs = PaddingKt.m835padding3ABfNKs(companionM835padding3ABfNKs, Dp.m7946constructorimpl(8));
                    }
                    Modifier modifierM839paddingqDBjuR0$default3 = PaddingKt.m839paddingqDBjuR0$default(modifierThen6.then(companionM835padding3ABfNKs), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
                    SystemFontFamily systemFontFamily3 = monospace;
                    $composer3.startReplaceGroup(1756615363);
                    ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                    invalid$iv = $composer3.changed(foldable$delegate) | $composer3.changed(expanded$delegate);
                    it$iv = $composer3.rememberedValue();
                    if (!invalid$iv) {
                    }
                    Object value$iv114 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$24$lambda$23(expanded$delegate, foldable$delegate, (TextLayoutResult) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv114);
                    it$iv = value$iv114;
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(question6, modifierM839paddingqDBjuR0$default3, j3, tsp3, (FontStyle) null, fontWeight3, (FontFamily) systemFontFamily3, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ10, false, i113, 0, (Function1<? super TextLayoutResult, Unit>) it$iv, (TextStyle) null, $composer3, 0, 48, 87952);
                    $composer3.startReplaceGroup(1756654784);
                    ComposerKt.sourceInformation($composer3, "344@16029L938");
                    if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                        Modifier modifier$iv7 = PaddingKt.m837paddingVpY3zN4$default(ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(SizeKt.m875heightInVpY3zN4$default(ClipKt.clip(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(-8), 0.0f, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : RectangleShapeKt.getRectangleShape(), (7 & 8) != 0 ? null : null, toggleFold), Dp.m7946constructorimpl(8), 0.0f, 2, null);
                        Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenterStart();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                        int $changed$iv$iv7 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv7);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function1 = constructor3;
                            $composer3.createNode(function1);
                        } else {
                            function1 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            bodyCap = $this$dp$iv;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                            int i114 = ($changed$iv$iv$iv7 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                            int i115 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                            if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                                i2 = R.string.user_ask_show_less;
                            } else {
                                i2 = R.string.user_ask_show_more;
                            }
                            z2 = false;
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                        } else {
                            bodyCap = $this$dp$iv;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                        int i116 = ($changed$iv$iv$iv7 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                        int i117 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                        if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                            i2 = R.string.user_ask_show_less;
                        } else {
                            i2 = R.string.user_ask_show_more;
                        }
                        z2 = false;
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    } else {
                        bodyCap = $this$dp$iv;
                        z2 = false;
                    }
                    $composer3.endReplaceGroup();
                    switch (WhenMappings.$EnumSwitchMapping$1[q.getType().ordinal()]) {
                        case 1:
                            str = "CC(remember):UserAskCard.kt#9igjgp";
                            $composer3.startReplaceGroup(1756687893);
                            ComposerKt.sourceInformation($composer3, "364@17111L14,364@17127L103,364@17057L173");
                            $composer3.startReplaceGroup(1756689462);
                            ComposerKt.sourceInformation($composer3, str);
                            invalid$iv2 = $composer3.changed(input$delegate3);
                            it$iv2 = $composer3.rememberedValue();
                            if (invalid$iv2) {
                                Object value$iv115 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv115);
                                it$iv2 = value$iv115;
                            } else {
                                Object value$iv116 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv116);
                                it$iv2 = value$iv116;
                            }
                            Function1 function8 = (Function1) it$iv2;
                            $composer3.endReplaceGroup();
                            $composer3.startReplaceGroup(1756690063);
                            ComposerKt.sourceInformation($composer3, str);
                            invalid$iv3 = $composer3.changedInstance(haptic2);
                            it$iv3 = $composer3.rememberedValue();
                            if (invalid$iv3) {
                                Object value$iv117 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv117);
                                it$iv3 = value$iv117;
                            } else {
                                Object value$iv118 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv118);
                                it$iv3 = value$iv118;
                            }
                            $composer3.endReplaceGroup();
                            haptic = haptic2;
                            $composer2 = $composer3;
                            $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                            obj = null;
                            m10947OptionsBody3f6hBDE(ask, index, q, answer, tint, t, function8, (Function0) it$iv3, $composer2, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                            $composer2.endReplaceGroup();
                            Unit unit9 = Unit.INSTANCE;
                            break;
                        case 2:
                            $composer3.startReplaceGroup(1756694849);
                            ComposerKt.sourceInformation($composer3, "367@17320L14,367@17278L57");
                            $composer3.startReplaceGroup(1756696150);
                            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                            invalid$iv8 = $composer3.changed(input$delegate3);
                            it$iv7 = $composer3.rememberedValue();
                            if (invalid$iv8) {
                                Object value$iv119 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv119);
                                it$iv7 = value$iv119;
                            } else {
                                Object value$iv1110 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv1110);
                                it$iv7 = value$iv1110;
                            }
                            $composer3.endReplaceGroup();
                            str = "CC(remember):UserAskCard.kt#9igjgp";
                            m10946ConfirmBodycf5BqRc(q, answer, tint, t, (Function1) it$iv7, $composer3, ($dirty2 << 6) & 7168);
                            $composer3.endReplaceGroup();
                            Unit unit10 = Unit.INSTANCE;
                            $composer2 = $composer3;
                            obj = null;
                            haptic = haptic2;
                            $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                            break;
                        default:
                            $composer3.startReplaceGroup(1756686059);
                            $composer3.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-337259328);
                    ComposerKt.sourceInformation($composer3, "374@17636L286");
                    if (bodyScroll.getCanScrollForward()) {
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default($this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, obj), Dp.m7946constructorimpl(28)), Brush.Companion.m5159verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU()), Color.m5193boximpl(cardBg)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r7.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    $composer3.startReplaceGroup(-900258953);
                    ComposerKt.sourceInformation($composer3, str);
                    invalid$iv4 = $composer3.changedInstance(haptic);
                    it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv1111 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1111);
                        it$iv4 = value$iv1111;
                    } else {
                        Object value$iv1112 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1112);
                        it$iv4 = value$iv1112;
                    }
                    $composer3.endReplaceGroup();
                    m10942ActionBarFHprtrg(ask, r96, q, answer, tint, t, (Function1) it$iv4, $composer3, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    kind = UserAskPendingCard$lambda$12(input$delegate3);
                    if (kind == null) {
                        pendingAsk = ask;
                        $composer3 = $composer3;
                    } else {
                        String question7 = q.getQuestion();
                        if (kind == InputKind.OTHER) {
                        }
                        String str4 = note;
                        $composer3 = $composer3;
                        $composer3.startReplaceGroup(-900246752);
                        ComposerKt.sourceInformation($composer3, str);
                        pendingAsk = ask;
                        invalid$iv5 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind);
                        it$iv5 = $composer3.rememberedValue();
                        if (!invalid$iv5) {
                        }
                        Object value$iv1113 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$38$lambda$37(pendingAsk, index, q, kind, (String) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1113);
                        it$iv5 = value$iv1113;
                        Function1 function9 = (Function1) it$iv5;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-900244275);
                        ComposerKt.sourceInformation($composer3, str);
                        invalid$iv6 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind) | $composer3.changed(input$delegate3);
                        value$iv = $composer3.rememberedValue();
                        if (invalid$iv6) {
                            input$delegate = input$delegate3;
                            value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            input$delegate = input$delegate3;
                            value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        }
                        Function1 function10 = (Function1) value$iv;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-900241350);
                        ComposerKt.sourceInformation($composer3, str);
                        input$delegate2 = input$delegate;
                        invalid$iv7 = $composer3.changed(input$delegate2);
                        it$iv6 = $composer3.rememberedValue();
                        if (invalid$iv7) {
                            Object value$iv1114 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1114);
                            it$iv6 = value$iv1114;
                        } else {
                            Object value$iv1115 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1115);
                            it$iv6 = value$iv1115;
                        }
                        $composer3.endReplaceGroup();
                        InputDialog(kind, question7, str4, function9, function10, (Function0) it$iv6, $composer3, 0);
                        Unit unit11 = Unit.INSTANCE;
                        Unit unit12 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    measurePolicy$iv5 = measurePolicy$iv4;
                    localMap$iv$iv4 = localMap$iv$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i118 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i119 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1380243832, "C327@14793L91,316@14004L1511:UserAskCard.kt#6dln9g");
                if (q.getType() == UserAskQuestionType.CONFIRM) {
                    z = true;
                } else {
                    z = false;
                }
                isConfirm = z;
                String question8 = q.getQuestion();
                if (isConfirm) {
                    question = t.getSecondary();
                } else {
                    question = t.getQuestion();
                }
                long tsp4 = getTsp(question);
                companion = FontWeight.INSTANCE;
                if (isConfirm) {
                    medium = companion.getNormal();
                } else {
                    medium = companion.getMedium();
                }
                FontWeight fontWeight4 = medium;
                companion2 = FontFamily.INSTANCE;
                if (isConfirm) {
                    monospace = companion2.getMonospace();
                } else {
                    monospace = companion2.getDefault();
                }
                if (isConfirm) {
                    $composer3.startReplaceGroup(1756608309);
                    ComposerKt.sourceInformation($composer3, "324@14564L10");
                    jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12728getCodeBlockText0d7_KjU();
                } else {
                    $composer3.startReplaceGroup(1756609267);
                    ComposerKt.sourceInformation($composer3, "324@14594L10");
                    jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                }
                $composer3.endReplaceGroup();
                long j4 = jM12739getPrimaryText0d7_KjU;
                if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                    i = Integer.MAX_VALUE;
                } else {
                    i = 3;
                }
                int i1110 = i;
                int iM7854getEllipsisgIe3tQ11 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer3.startReplaceGroup(1756621487);
                ComposerKt.sourceInformation($composer3, "330@15050L10");
                companionM260backgroundbw27NRU$default = Modifier.INSTANCE;
                if (isConfirm) {
                    companionM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(companionM260backgroundbw27NRU$default, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), ChatColorsKt.getChatColors($composer3, 0).m12727getCodeBlockBg0d7_KjU(), null, 2, null);
                }
                $composer3.endReplaceGroup();
                Modifier modifierThen7 = modifierFillMaxWidth$default4.then(companionM260backgroundbw27NRU$default);
                if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                    companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                } else {
                    companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                }
                Modifier modifierThen8 = modifierThen7.then(companionM12773expandToggleClickableUMe6uN4);
                companionM835padding3ABfNKs = Modifier.INSTANCE;
                if (isConfirm) {
                    companionM835padding3ABfNKs = PaddingKt.m835padding3ABfNKs(companionM835padding3ABfNKs, Dp.m7946constructorimpl(8));
                }
                Modifier modifierM839paddingqDBjuR0$default4 = PaddingKt.m839paddingqDBjuR0$default(modifierThen8.then(companionM835padding3ABfNKs), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
                SystemFontFamily systemFontFamily4 = monospace;
                $composer3.startReplaceGroup(1756615363);
                ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                invalid$iv = $composer3.changed(foldable$delegate) | $composer3.changed(expanded$delegate);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv1116 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$24$lambda$23(expanded$delegate, foldable$delegate, (TextLayoutResult) obj2);
                    }
                };
                $composer3.updateRememberedValue(value$iv1116);
                it$iv = value$iv1116;
                $composer3.endReplaceGroup();
                TextKt.m3225Text4IGK_g(question8, modifierM839paddingqDBjuR0$default4, j4, tsp4, (FontStyle) null, fontWeight4, (FontFamily) systemFontFamily4, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ11, false, i1110, 0, (Function1<? super TextLayoutResult, Unit>) it$iv, (TextStyle) null, $composer3, 0, 48, 87952);
                $composer3.startReplaceGroup(1756654784);
                ComposerKt.sourceInformation($composer3, "344@16029L938");
                if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                    Modifier modifier$iv8 = PaddingKt.m837paddingVpY3zN4$default(ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(SizeKt.m875heightInVpY3zN4$default(ClipKt.clip(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(-8), 0.0f, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : RectangleShapeKt.getRectangleShape(), (7 & 8) != 0 ? null : null, toggleFold), Dp.m7946constructorimpl(8), 0.0f, 2, null);
                    Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenterStart();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                    int $changed$iv$iv8 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer3, modifier$iv8);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function1 = constructor3;
                        $composer3.createNode(function1);
                    } else {
                        function1 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        bodyCap = $this$dp$iv;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                        int i1111 = ($changed$iv$iv$iv8 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                        int i1112 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                        if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                            i2 = R.string.user_ask_show_less;
                        } else {
                            i2 = R.string.user_ask_show_more;
                        }
                        z2 = false;
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    } else {
                        bodyCap = $this$dp$iv;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1113 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    int i1114 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                    if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                        i2 = R.string.user_ask_show_less;
                    } else {
                        i2 = R.string.user_ask_show_more;
                    }
                    z2 = false;
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    bodyCap = $this$dp$iv;
                    z2 = false;
                }
                $composer3.endReplaceGroup();
                switch (WhenMappings.$EnumSwitchMapping$1[q.getType().ordinal()]) {
                    case 1:
                        str = "CC(remember):UserAskCard.kt#9igjgp";
                        $composer3.startReplaceGroup(1756687893);
                        ComposerKt.sourceInformation($composer3, "364@17111L14,364@17127L103,364@17057L173");
                        $composer3.startReplaceGroup(1756689462);
                        ComposerKt.sourceInformation($composer3, str);
                        invalid$iv2 = $composer3.changed(input$delegate3);
                        it$iv2 = $composer3.rememberedValue();
                        if (invalid$iv2) {
                            Object value$iv1117 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1117);
                            it$iv2 = value$iv1117;
                        } else {
                            Object value$iv1118 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1118);
                            it$iv2 = value$iv1118;
                        }
                        Function1 function11 = (Function1) it$iv2;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1756690063);
                        ComposerKt.sourceInformation($composer3, str);
                        invalid$iv3 = $composer3.changedInstance(haptic2);
                        it$iv3 = $composer3.rememberedValue();
                        if (invalid$iv3) {
                            Object value$iv1119 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1119);
                            it$iv3 = value$iv1119;
                        } else {
                            Object value$iv11110 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11110);
                            it$iv3 = value$iv11110;
                        }
                        $composer3.endReplaceGroup();
                        haptic = haptic2;
                        $composer2 = $composer3;
                        $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                        obj = null;
                        m10947OptionsBody3f6hBDE(ask, index, q, answer, tint, t, function11, (Function0) it$iv3, $composer2, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                        $composer2.endReplaceGroup();
                        Unit unit13 = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer3.startReplaceGroup(1756694849);
                        ComposerKt.sourceInformation($composer3, "367@17320L14,367@17278L57");
                        $composer3.startReplaceGroup(1756696150);
                        ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                        invalid$iv8 = $composer3.changed(input$delegate3);
                        it$iv7 = $composer3.rememberedValue();
                        if (invalid$iv8) {
                            Object value$iv11111 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11111);
                            it$iv7 = value$iv11111;
                        } else {
                            Object value$iv11112 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11112);
                            it$iv7 = value$iv11112;
                        }
                        $composer3.endReplaceGroup();
                        str = "CC(remember):UserAskCard.kt#9igjgp";
                        m10946ConfirmBodycf5BqRc(q, answer, tint, t, (Function1) it$iv7, $composer3, ($dirty2 << 6) & 7168);
                        $composer3.endReplaceGroup();
                        Unit unit14 = Unit.INSTANCE;
                        $composer2 = $composer3;
                        obj = null;
                        haptic = haptic2;
                        $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                        break;
                    default:
                        $composer3.startReplaceGroup(1756686059);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-337259328);
                ComposerKt.sourceInformation($composer3, "374@17636L286");
                if (bodyScroll.getCanScrollForward()) {
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default($this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, obj), Dp.m7946constructorimpl(28)), Brush.Companion.m5159verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU()), Color.m5193boximpl(cardBg)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r7.endNode();
                ComposerKt.sourceInformationMarkerEnd(r7);
                ComposerKt.sourceInformationMarkerEnd(r7);
                ComposerKt.sourceInformationMarkerEnd(r7);
                $composer3.startReplaceGroup(-900258953);
                ComposerKt.sourceInformation($composer3, str);
                invalid$iv4 = $composer3.changedInstance(haptic);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv11113 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11113);
                    it$iv4 = value$iv11113;
                } else {
                    Object value$iv11114 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11114);
                    it$iv4 = value$iv11114;
                }
                $composer3.endReplaceGroup();
                m10942ActionBarFHprtrg(ask, r96, q, answer, tint, t, (Function1) it$iv4, $composer3, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                kind = UserAskPendingCard$lambda$12(input$delegate3);
                if (kind == null) {
                    pendingAsk = ask;
                    $composer3 = $composer3;
                } else {
                    String question9 = q.getQuestion();
                    if (kind == InputKind.OTHER) {
                    }
                    String str5 = note;
                    $composer3 = $composer3;
                    $composer3.startReplaceGroup(-900246752);
                    ComposerKt.sourceInformation($composer3, str);
                    pendingAsk = ask;
                    invalid$iv5 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind);
                    it$iv5 = $composer3.rememberedValue();
                    if (!invalid$iv5) {
                    }
                    Object value$iv11115 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$38$lambda$37(pendingAsk, index, q, kind, (String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11115);
                    it$iv5 = value$iv11115;
                    Function1 function12 = (Function1) it$iv5;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-900244275);
                    ComposerKt.sourceInformation($composer3, str);
                    invalid$iv6 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind) | $composer3.changed(input$delegate3);
                    value$iv = $composer3.rememberedValue();
                    if (invalid$iv6) {
                        input$delegate = input$delegate3;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        input$delegate = input$delegate3;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    }
                    Function1 function13 = (Function1) value$iv;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-900241350);
                    ComposerKt.sourceInformation($composer3, str);
                    input$delegate2 = input$delegate;
                    invalid$iv7 = $composer3.changed(input$delegate2);
                    it$iv6 = $composer3.rememberedValue();
                    if (invalid$iv7) {
                        Object value$iv11116 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11116);
                        it$iv6 = value$iv11116;
                    } else {
                        Object value$iv11117 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11117);
                        it$iv6 = value$iv11117;
                    }
                    $composer3.endReplaceGroup();
                    InputDialog(kind, question9, str5, function12, function13, (Function0) it$iv6, $composer3, 0);
                    Unit unit15 = Unit.INSTANCE;
                    Unit unit16 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i22 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i23 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -2142863472, "C299@13165L37,300@13228L21,301@13310L10,302@13341L4601,383@17993L141,383@17951L183:UserAskCard.kt#6dln9g");
            m10948PendingHeaderww6aTOc(ask, index, q, tint, t, $composer3, ($dirty2 & 14) | (($dirty2 << 9) & 57344));
            bodyScroll = ScrollKt.rememberScrollState(0, $composer3, 0, 1);
            cardBg = ColorKt.m5248compositeOverOWjLjI(Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : 0.07f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), ChatColorsKt.getChatColors($composer3, 0).m12725getBackground0d7_KjU());
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv9 = Modifier.INSTANCE;
            Alignment contentAlignment$iv6 = Alignment.INSTANCE.getTopStart();
            measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
            int $changed$iv$iv9 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer3, modifier$iv9);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i24 = ($changed$iv$iv$iv9 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i25 = ((0 >> 6) & 112) | 6;
                $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1869173447, "C303@13355L4004:UserAskCard.kt#6dln9g");
                Modifier modifier$iv10 = PaddingKt.m839paddingqDBjuR0$default(ScrollKt.verticalScroll$default(NestedScrollModifierKt.nestedScroll$default(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, $this$dp$iv, 1, null), StopFlingAtEdgeConnection.INSTANCE, null, 2, null), bodyScroll, false, null, false, 14, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv4, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv10 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer3, modifier$iv10);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv5 = measurePolicy$iv4;
                    localMap$iv$iv4 = localMap$iv$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i1115 = ($changed$iv$iv$iv10 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                    int i1116 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1380243832, "C327@14793L91,316@14004L1511:UserAskCard.kt#6dln9g");
                    if (q.getType() == UserAskQuestionType.CONFIRM) {
                        z = true;
                    } else {
                        z = false;
                    }
                    isConfirm = z;
                    String question10 = q.getQuestion();
                    if (isConfirm) {
                        question = t.getSecondary();
                    } else {
                        question = t.getQuestion();
                    }
                    long tsp5 = getTsp(question);
                    companion = FontWeight.INSTANCE;
                    if (isConfirm) {
                        medium = companion.getNormal();
                    } else {
                        medium = companion.getMedium();
                    }
                    FontWeight fontWeight5 = medium;
                    companion2 = FontFamily.INSTANCE;
                    if (isConfirm) {
                        monospace = companion2.getMonospace();
                    } else {
                        monospace = companion2.getDefault();
                    }
                    if (isConfirm) {
                        $composer3.startReplaceGroup(1756608309);
                        ComposerKt.sourceInformation($composer3, "324@14564L10");
                        jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12728getCodeBlockText0d7_KjU();
                    } else {
                        $composer3.startReplaceGroup(1756609267);
                        ComposerKt.sourceInformation($composer3, "324@14594L10");
                        jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                    }
                    $composer3.endReplaceGroup();
                    long j5 = jM12739getPrimaryText0d7_KjU;
                    if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                        i = Integer.MAX_VALUE;
                    } else {
                        i = 3;
                    }
                    int i1117 = i;
                    int iM7854getEllipsisgIe3tQ12 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                    Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer3.startReplaceGroup(1756621487);
                    ComposerKt.sourceInformation($composer3, "330@15050L10");
                    companionM260backgroundbw27NRU$default = Modifier.INSTANCE;
                    if (isConfirm) {
                        companionM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(companionM260backgroundbw27NRU$default, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), ChatColorsKt.getChatColors($composer3, 0).m12727getCodeBlockBg0d7_KjU(), null, 2, null);
                    }
                    $composer3.endReplaceGroup();
                    Modifier modifierThen9 = modifierFillMaxWidth$default5.then(companionM260backgroundbw27NRU$default);
                    if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                        companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                    } else {
                        companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                    }
                    Modifier modifierThen10 = modifierThen9.then(companionM12773expandToggleClickableUMe6uN4);
                    companionM835padding3ABfNKs = Modifier.INSTANCE;
                    if (isConfirm) {
                        companionM835padding3ABfNKs = PaddingKt.m835padding3ABfNKs(companionM835padding3ABfNKs, Dp.m7946constructorimpl(8));
                    }
                    Modifier modifierM839paddingqDBjuR0$default5 = PaddingKt.m839paddingqDBjuR0$default(modifierThen10.then(companionM835padding3ABfNKs), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
                    SystemFontFamily systemFontFamily5 = monospace;
                    $composer3.startReplaceGroup(1756615363);
                    ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                    invalid$iv = $composer3.changed(foldable$delegate) | $composer3.changed(expanded$delegate);
                    it$iv = $composer3.rememberedValue();
                    if (!invalid$iv) {
                    }
                    Object value$iv11118 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$24$lambda$23(expanded$delegate, foldable$delegate, (TextLayoutResult) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11118);
                    it$iv = value$iv11118;
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(question10, modifierM839paddingqDBjuR0$default5, j5, tsp5, (FontStyle) null, fontWeight5, (FontFamily) systemFontFamily5, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ12, false, i1117, 0, (Function1<? super TextLayoutResult, Unit>) it$iv, (TextStyle) null, $composer3, 0, 48, 87952);
                    $composer3.startReplaceGroup(1756654784);
                    ComposerKt.sourceInformation($composer3, "344@16029L938");
                    if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                        Modifier modifier$iv11 = PaddingKt.m837paddingVpY3zN4$default(ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(SizeKt.m875heightInVpY3zN4$default(ClipKt.clip(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(-8), 0.0f, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : RectangleShapeKt.getRectangleShape(), (7 & 8) != 0 ? null : null, toggleFold), Dp.m7946constructorimpl(8), 0.0f, 2, null);
                        Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenterStart();
                        ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                        int $changed$iv$iv11 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer3, modifier$iv11);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function1 = constructor3;
                            $composer3.createNode(function1);
                        } else {
                            function1 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                            bodyCap = $this$dp$iv;
                            if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                            int i1118 = ($changed$iv$iv$iv11 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                            int i1119 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                            if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                                i2 = R.string.user_ask_show_less;
                            } else {
                                i2 = R.string.user_ask_show_more;
                            }
                            z2 = false;
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                        } else {
                            bodyCap = $this$dp$iv;
                        }
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11110 = ($changed$iv$iv$iv11 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                        int i11111 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                        if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                            i2 = R.string.user_ask_show_less;
                        } else {
                            i2 = R.string.user_ask_show_more;
                        }
                        z2 = false;
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    } else {
                        bodyCap = $this$dp$iv;
                        z2 = false;
                    }
                    $composer3.endReplaceGroup();
                    switch (WhenMappings.$EnumSwitchMapping$1[q.getType().ordinal()]) {
                        case 1:
                            str = "CC(remember):UserAskCard.kt#9igjgp";
                            $composer3.startReplaceGroup(1756687893);
                            ComposerKt.sourceInformation($composer3, "364@17111L14,364@17127L103,364@17057L173");
                            $composer3.startReplaceGroup(1756689462);
                            ComposerKt.sourceInformation($composer3, str);
                            invalid$iv2 = $composer3.changed(input$delegate3);
                            it$iv2 = $composer3.rememberedValue();
                            if (invalid$iv2) {
                                Object value$iv11119 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv11119);
                                it$iv2 = value$iv11119;
                            } else {
                                Object value$iv111110 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv111110);
                                it$iv2 = value$iv111110;
                            }
                            Function1 function14 = (Function1) it$iv2;
                            $composer3.endReplaceGroup();
                            $composer3.startReplaceGroup(1756690063);
                            ComposerKt.sourceInformation($composer3, str);
                            invalid$iv3 = $composer3.changedInstance(haptic2);
                            it$iv3 = $composer3.rememberedValue();
                            if (invalid$iv3) {
                                Object value$iv111111 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv111111);
                                it$iv3 = value$iv111111;
                            } else {
                                Object value$iv111112 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv111112);
                                it$iv3 = value$iv111112;
                            }
                            $composer3.endReplaceGroup();
                            haptic = haptic2;
                            $composer2 = $composer3;
                            $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                            obj = null;
                            m10947OptionsBody3f6hBDE(ask, index, q, answer, tint, t, function14, (Function0) it$iv3, $composer2, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                            $composer2.endReplaceGroup();
                            Unit unit17 = Unit.INSTANCE;
                            break;
                        case 2:
                            $composer3.startReplaceGroup(1756694849);
                            ComposerKt.sourceInformation($composer3, "367@17320L14,367@17278L57");
                            $composer3.startReplaceGroup(1756696150);
                            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                            invalid$iv8 = $composer3.changed(input$delegate3);
                            it$iv7 = $composer3.rememberedValue();
                            if (invalid$iv8) {
                                Object value$iv111113 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv111113);
                                it$iv7 = value$iv111113;
                            } else {
                                Object value$iv111114 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv111114);
                                it$iv7 = value$iv111114;
                            }
                            $composer3.endReplaceGroup();
                            str = "CC(remember):UserAskCard.kt#9igjgp";
                            m10946ConfirmBodycf5BqRc(q, answer, tint, t, (Function1) it$iv7, $composer3, ($dirty2 << 6) & 7168);
                            $composer3.endReplaceGroup();
                            Unit unit18 = Unit.INSTANCE;
                            $composer2 = $composer3;
                            obj = null;
                            haptic = haptic2;
                            $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                            break;
                        default:
                            $composer3.startReplaceGroup(1756686059);
                            $composer3.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.startReplaceGroup(-337259328);
                    ComposerKt.sourceInformation($composer3, "374@17636L286");
                    if (bodyScroll.getCanScrollForward()) {
                        BoxKt.Box(BackgroundKt.background$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default($this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, obj), Dp.m7946constructorimpl(28)), Brush.Companion.m5159verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU()), Color.m5193boximpl(cardBg)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), $composer3, 0);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r7.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    ComposerKt.sourceInformationMarkerEnd(r7);
                    $composer3.startReplaceGroup(-900258953);
                    ComposerKt.sourceInformation($composer3, str);
                    invalid$iv4 = $composer3.changedInstance(haptic);
                    it$iv4 = $composer3.rememberedValue();
                    if (invalid$iv4) {
                        Object value$iv111115 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111115);
                        it$iv4 = value$iv111115;
                    } else {
                        Object value$iv111116 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111116);
                        it$iv4 = value$iv111116;
                    }
                    $composer3.endReplaceGroup();
                    m10942ActionBarFHprtrg(ask, r96, q, answer, tint, t, (Function1) it$iv4, $composer3, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    kind = UserAskPendingCard$lambda$12(input$delegate3);
                    if (kind == null) {
                        pendingAsk = ask;
                        $composer3 = $composer3;
                    } else {
                        String question11 = q.getQuestion();
                        if (kind == InputKind.OTHER) {
                        }
                        String str6 = note;
                        $composer3 = $composer3;
                        $composer3.startReplaceGroup(-900246752);
                        ComposerKt.sourceInformation($composer3, str);
                        pendingAsk = ask;
                        invalid$iv5 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind);
                        it$iv5 = $composer3.rememberedValue();
                        if (!invalid$iv5) {
                        }
                        Object value$iv111117 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$38$lambda$37(pendingAsk, index, q, kind, (String) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111117);
                        it$iv5 = value$iv111117;
                        Function1 function15 = (Function1) it$iv5;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-900244275);
                        ComposerKt.sourceInformation($composer3, str);
                        invalid$iv6 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind) | $composer3.changed(input$delegate3);
                        value$iv = $composer3.rememberedValue();
                        if (invalid$iv6) {
                            input$delegate = input$delegate3;
                            value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        } else {
                            input$delegate = input$delegate3;
                            value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                        }
                        Function1 function16 = (Function1) value$iv;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(-900241350);
                        ComposerKt.sourceInformation($composer3, str);
                        input$delegate2 = input$delegate;
                        invalid$iv7 = $composer3.changed(input$delegate2);
                        it$iv6 = $composer3.rememberedValue();
                        if (invalid$iv7) {
                            Object value$iv111118 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv111118);
                            it$iv6 = value$iv111118;
                        } else {
                            Object value$iv111119 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv111119);
                            it$iv6 = value$iv111119;
                        }
                        $composer3.endReplaceGroup();
                        InputDialog(kind, question11, str6, function15, function16, (Function0) it$iv6, $composer3, 0);
                        Unit unit19 = Unit.INSTANCE;
                        Unit unit110 = Unit.INSTANCE;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    measurePolicy$iv5 = measurePolicy$iv4;
                    localMap$iv$iv4 = localMap$iv$iv3;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                int i11112 = ($changed$iv$iv$iv10 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                int i11113 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1380243832, "C327@14793L91,316@14004L1511:UserAskCard.kt#6dln9g");
                if (q.getType() == UserAskQuestionType.CONFIRM) {
                    z = true;
                } else {
                    z = false;
                }
                isConfirm = z;
                String question12 = q.getQuestion();
                if (isConfirm) {
                    question = t.getSecondary();
                } else {
                    question = t.getQuestion();
                }
                long tsp6 = getTsp(question);
                companion = FontWeight.INSTANCE;
                if (isConfirm) {
                    medium = companion.getNormal();
                } else {
                    medium = companion.getMedium();
                }
                FontWeight fontWeight6 = medium;
                companion2 = FontFamily.INSTANCE;
                if (isConfirm) {
                    monospace = companion2.getMonospace();
                } else {
                    monospace = companion2.getDefault();
                }
                if (isConfirm) {
                    $composer3.startReplaceGroup(1756608309);
                    ComposerKt.sourceInformation($composer3, "324@14564L10");
                    jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12728getCodeBlockText0d7_KjU();
                } else {
                    $composer3.startReplaceGroup(1756609267);
                    ComposerKt.sourceInformation($composer3, "324@14594L10");
                    jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                }
                $composer3.endReplaceGroup();
                long j6 = jM12739getPrimaryText0d7_KjU;
                if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                    i = Integer.MAX_VALUE;
                } else {
                    i = 3;
                }
                int i11114 = i;
                int iM7854getEllipsisgIe3tQ13 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer3.startReplaceGroup(1756621487);
                ComposerKt.sourceInformation($composer3, "330@15050L10");
                companionM260backgroundbw27NRU$default = Modifier.INSTANCE;
                if (isConfirm) {
                    companionM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(companionM260backgroundbw27NRU$default, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), ChatColorsKt.getChatColors($composer3, 0).m12727getCodeBlockBg0d7_KjU(), null, 2, null);
                }
                $composer3.endReplaceGroup();
                Modifier modifierThen11 = modifierFillMaxWidth$default6.then(companionM260backgroundbw27NRU$default);
                if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                    companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                } else {
                    companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                }
                Modifier modifierThen12 = modifierThen11.then(companionM12773expandToggleClickableUMe6uN4);
                companionM835padding3ABfNKs = Modifier.INSTANCE;
                if (isConfirm) {
                    companionM835padding3ABfNKs = PaddingKt.m835padding3ABfNKs(companionM835padding3ABfNKs, Dp.m7946constructorimpl(8));
                }
                Modifier modifierM839paddingqDBjuR0$default6 = PaddingKt.m839paddingqDBjuR0$default(modifierThen12.then(companionM835padding3ABfNKs), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
                SystemFontFamily systemFontFamily6 = monospace;
                $composer3.startReplaceGroup(1756615363);
                ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                invalid$iv = $composer3.changed(foldable$delegate) | $composer3.changed(expanded$delegate);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv111120 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$24$lambda$23(expanded$delegate, foldable$delegate, (TextLayoutResult) obj2);
                    }
                };
                $composer3.updateRememberedValue(value$iv111120);
                it$iv = value$iv111120;
                $composer3.endReplaceGroup();
                TextKt.m3225Text4IGK_g(question12, modifierM839paddingqDBjuR0$default6, j6, tsp6, (FontStyle) null, fontWeight6, (FontFamily) systemFontFamily6, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ13, false, i11114, 0, (Function1<? super TextLayoutResult, Unit>) it$iv, (TextStyle) null, $composer3, 0, 48, 87952);
                $composer3.startReplaceGroup(1756654784);
                ComposerKt.sourceInformation($composer3, "344@16029L938");
                if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                    Modifier modifier$iv12 = PaddingKt.m837paddingVpY3zN4$default(ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(SizeKt.m875heightInVpY3zN4$default(ClipKt.clip(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(-8), 0.0f, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : RectangleShapeKt.getRectangleShape(), (7 & 8) != 0 ? null : null, toggleFold), Dp.m7946constructorimpl(8), 0.0f, 2, null);
                    Alignment contentAlignment$iv8 = Alignment.INSTANCE.getCenterStart();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                    int $changed$iv$iv12 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer3, modifier$iv12);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function1 = constructor3;
                        $composer3.createNode(function1);
                    } else {
                        function1 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        bodyCap = $this$dp$iv;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                        int i11115 = ($changed$iv$iv$iv12 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                        int i11116 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                        if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                            i2 = R.string.user_ask_show_less;
                        } else {
                            i2 = R.string.user_ask_show_more;
                        }
                        z2 = false;
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    } else {
                        bodyCap = $this$dp$iv;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash12);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                    int i11117 = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
                    int i11118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                    if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                        i2 = R.string.user_ask_show_less;
                    } else {
                        i2 = R.string.user_ask_show_more;
                    }
                    z2 = false;
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    bodyCap = $this$dp$iv;
                    z2 = false;
                }
                $composer3.endReplaceGroup();
                switch (WhenMappings.$EnumSwitchMapping$1[q.getType().ordinal()]) {
                    case 1:
                        str = "CC(remember):UserAskCard.kt#9igjgp";
                        $composer3.startReplaceGroup(1756687893);
                        ComposerKt.sourceInformation($composer3, "364@17111L14,364@17127L103,364@17057L173");
                        $composer3.startReplaceGroup(1756689462);
                        ComposerKt.sourceInformation($composer3, str);
                        invalid$iv2 = $composer3.changed(input$delegate3);
                        it$iv2 = $composer3.rememberedValue();
                        if (invalid$iv2) {
                            Object value$iv1111110 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1111110);
                            it$iv2 = value$iv1111110;
                        } else {
                            Object value$iv1111111 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1111111);
                            it$iv2 = value$iv1111111;
                        }
                        Function1 function17 = (Function1) it$iv2;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1756690063);
                        ComposerKt.sourceInformation($composer3, str);
                        invalid$iv3 = $composer3.changedInstance(haptic2);
                        it$iv3 = $composer3.rememberedValue();
                        if (invalid$iv3) {
                            Object value$iv1111112 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1111112);
                            it$iv3 = value$iv1111112;
                        } else {
                            Object value$iv1111113 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1111113);
                            it$iv3 = value$iv1111113;
                        }
                        $composer3.endReplaceGroup();
                        haptic = haptic2;
                        $composer2 = $composer3;
                        $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                        obj = null;
                        m10947OptionsBody3f6hBDE(ask, index, q, answer, tint, t, function17, (Function0) it$iv3, $composer2, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                        $composer2.endReplaceGroup();
                        Unit unit111 = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer3.startReplaceGroup(1756694849);
                        ComposerKt.sourceInformation($composer3, "367@17320L14,367@17278L57");
                        $composer3.startReplaceGroup(1756696150);
                        ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                        invalid$iv8 = $composer3.changed(input$delegate3);
                        it$iv7 = $composer3.rememberedValue();
                        if (invalid$iv8) {
                            Object value$iv1111114 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1111114);
                            it$iv7 = value$iv1111114;
                        } else {
                            Object value$iv1111115 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv1111115);
                            it$iv7 = value$iv1111115;
                        }
                        $composer3.endReplaceGroup();
                        str = "CC(remember):UserAskCard.kt#9igjgp";
                        m10946ConfirmBodycf5BqRc(q, answer, tint, t, (Function1) it$iv7, $composer3, ($dirty2 << 6) & 7168);
                        $composer3.endReplaceGroup();
                        Unit unit112 = Unit.INSTANCE;
                        $composer2 = $composer3;
                        obj = null;
                        haptic = haptic2;
                        $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                        break;
                    default:
                        $composer3.startReplaceGroup(1756686059);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-337259328);
                ComposerKt.sourceInformation($composer3, "374@17636L286");
                if (bodyScroll.getCanScrollForward()) {
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default($this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, obj), Dp.m7946constructorimpl(28)), Brush.Companion.m5159verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU()), Color.m5193boximpl(cardBg)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r7.endNode();
                ComposerKt.sourceInformationMarkerEnd(r7);
                ComposerKt.sourceInformationMarkerEnd(r7);
                ComposerKt.sourceInformationMarkerEnd(r7);
                $composer3.startReplaceGroup(-900258953);
                ComposerKt.sourceInformation($composer3, str);
                invalid$iv4 = $composer3.changedInstance(haptic);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv1111116 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1111116);
                    it$iv4 = value$iv1111116;
                } else {
                    Object value$iv1111117 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1111117);
                    it$iv4 = value$iv1111117;
                }
                $composer3.endReplaceGroup();
                m10942ActionBarFHprtrg(ask, r96, q, answer, tint, t, (Function1) it$iv4, $composer3, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                kind = UserAskPendingCard$lambda$12(input$delegate3);
                if (kind == null) {
                    pendingAsk = ask;
                    $composer3 = $composer3;
                } else {
                    String question13 = q.getQuestion();
                    if (kind == InputKind.OTHER) {
                    }
                    String str7 = note;
                    $composer3 = $composer3;
                    $composer3.startReplaceGroup(-900246752);
                    ComposerKt.sourceInformation($composer3, str);
                    pendingAsk = ask;
                    invalid$iv5 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind);
                    it$iv5 = $composer3.rememberedValue();
                    if (!invalid$iv5) {
                    }
                    Object value$iv1111118 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$38$lambda$37(pendingAsk, index, q, kind, (String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1111118);
                    it$iv5 = value$iv1111118;
                    Function1 function18 = (Function1) it$iv5;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-900244275);
                    ComposerKt.sourceInformation($composer3, str);
                    invalid$iv6 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind) | $composer3.changed(input$delegate3);
                    value$iv = $composer3.rememberedValue();
                    if (invalid$iv6) {
                        input$delegate = input$delegate3;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        input$delegate = input$delegate3;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    }
                    Function1 function19 = (Function1) value$iv;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-900241350);
                    ComposerKt.sourceInformation($composer3, str);
                    input$delegate2 = input$delegate;
                    invalid$iv7 = $composer3.changed(input$delegate2);
                    it$iv6 = $composer3.rememberedValue();
                    if (invalid$iv7) {
                        Object value$iv1111119 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv1111119);
                        it$iv6 = value$iv1111119;
                    } else {
                        Object value$iv11111110 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv11111110);
                        it$iv6 = value$iv11111110;
                    }
                    $composer3.endReplaceGroup();
                    InputDialog(kind, question13, str7, function18, function19, (Function0) it$iv6, $composer3, 0);
                    Unit unit113 = Unit.INSTANCE;
                    Unit unit114 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv2 = localMap$iv$iv;
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash9);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
            int i26 = ($changed$iv$iv$iv9 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i27 = ((0 >> 6) & 112) | 6;
            $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1869173447, "C303@13355L4004:UserAskCard.kt#6dln9g");
            Modifier modifier$iv13 = PaddingKt.m839paddingqDBjuR0$default(ScrollKt.verticalScroll$default(NestedScrollModifierKt.nestedScroll$default(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, $this$dp$iv, 1, null), StopFlingAtEdgeConnection.INSTANCE, null, 2, null), bodyScroll, false, null, false, 14, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
            measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv5, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv13 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer3, modifier$iv13);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv5 = measurePolicy$iv4;
                localMap$iv$iv4 = localMap$iv$iv3;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                int i11119 = ($changed$iv$iv$iv13 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                int i111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1380243832, "C327@14793L91,316@14004L1511:UserAskCard.kt#6dln9g");
                if (q.getType() == UserAskQuestionType.CONFIRM) {
                    z = true;
                } else {
                    z = false;
                }
                isConfirm = z;
                String question14 = q.getQuestion();
                if (isConfirm) {
                    question = t.getSecondary();
                } else {
                    question = t.getQuestion();
                }
                long tsp7 = getTsp(question);
                companion = FontWeight.INSTANCE;
                if (isConfirm) {
                    medium = companion.getNormal();
                } else {
                    medium = companion.getMedium();
                }
                FontWeight fontWeight7 = medium;
                companion2 = FontFamily.INSTANCE;
                if (isConfirm) {
                    monospace = companion2.getMonospace();
                } else {
                    monospace = companion2.getDefault();
                }
                if (isConfirm) {
                    $composer3.startReplaceGroup(1756608309);
                    ComposerKt.sourceInformation($composer3, "324@14564L10");
                    jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12728getCodeBlockText0d7_KjU();
                } else {
                    $composer3.startReplaceGroup(1756609267);
                    ComposerKt.sourceInformation($composer3, "324@14594L10");
                    jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                }
                $composer3.endReplaceGroup();
                long j7 = jM12739getPrimaryText0d7_KjU;
                if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                    i = Integer.MAX_VALUE;
                } else {
                    i = 3;
                }
                int i111111 = i;
                int iM7854getEllipsisgIe3tQ14 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer3.startReplaceGroup(1756621487);
                ComposerKt.sourceInformation($composer3, "330@15050L10");
                companionM260backgroundbw27NRU$default = Modifier.INSTANCE;
                if (isConfirm) {
                    companionM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(companionM260backgroundbw27NRU$default, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), ChatColorsKt.getChatColors($composer3, 0).m12727getCodeBlockBg0d7_KjU(), null, 2, null);
                }
                $composer3.endReplaceGroup();
                Modifier modifierThen13 = modifierFillMaxWidth$default7.then(companionM260backgroundbw27NRU$default);
                if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                    companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                } else {
                    companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
                }
                Modifier modifierThen14 = modifierThen13.then(companionM12773expandToggleClickableUMe6uN4);
                companionM835padding3ABfNKs = Modifier.INSTANCE;
                if (isConfirm) {
                    companionM835padding3ABfNKs = PaddingKt.m835padding3ABfNKs(companionM835padding3ABfNKs, Dp.m7946constructorimpl(8));
                }
                Modifier modifierM839paddingqDBjuR0$default7 = PaddingKt.m839paddingqDBjuR0$default(modifierThen14.then(companionM835padding3ABfNKs), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
                SystemFontFamily systemFontFamily7 = monospace;
                $composer3.startReplaceGroup(1756615363);
                ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                invalid$iv = $composer3.changed(foldable$delegate) | $composer3.changed(expanded$delegate);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv111121 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$24$lambda$23(expanded$delegate, foldable$delegate, (TextLayoutResult) obj2);
                    }
                };
                $composer3.updateRememberedValue(value$iv111121);
                it$iv = value$iv111121;
                $composer3.endReplaceGroup();
                TextKt.m3225Text4IGK_g(question14, modifierM839paddingqDBjuR0$default7, j7, tsp7, (FontStyle) null, fontWeight7, (FontFamily) systemFontFamily7, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ14, false, i111111, 0, (Function1<? super TextLayoutResult, Unit>) it$iv, (TextStyle) null, $composer3, 0, 48, 87952);
                $composer3.startReplaceGroup(1756654784);
                ComposerKt.sourceInformation($composer3, "344@16029L938");
                if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                    Modifier modifier$iv14 = PaddingKt.m837paddingVpY3zN4$default(ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(SizeKt.m875heightInVpY3zN4$default(ClipKt.clip(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(-8), 0.0f, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : RectangleShapeKt.getRectangleShape(), (7 & 8) != 0 ? null : null, toggleFold), Dp.m7946constructorimpl(8), 0.0f, 2, null);
                    Alignment contentAlignment$iv9 = Alignment.INSTANCE.getCenterStart();
                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv13 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                    int $changed$iv$iv14 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer3, modifier$iv14);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function1 = constructor3;
                        $composer3.createNode(function1);
                    } else {
                        function1 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                        bodyCap = $this$dp$iv;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                        int i111112 = ($changed$iv$iv$iv14 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance13 = BoxScopeInstance.INSTANCE;
                        int i111113 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                        if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                            i2 = R.string.user_ask_show_less;
                        } else {
                            i2 = R.string.user_ask_show_more;
                        }
                        z2 = false;
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                    } else {
                        bodyCap = $this$dp$iv;
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash14);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111114 = ($changed$iv$iv$iv14 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance14 = BoxScopeInstance.INSTANCE;
                    int i111115 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                    if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                        i2 = R.string.user_ask_show_less;
                    } else {
                        i2 = R.string.user_ask_show_more;
                    }
                    z2 = false;
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    bodyCap = $this$dp$iv;
                    z2 = false;
                }
                $composer3.endReplaceGroup();
                switch (WhenMappings.$EnumSwitchMapping$1[q.getType().ordinal()]) {
                    case 1:
                        str = "CC(remember):UserAskCard.kt#9igjgp";
                        $composer3.startReplaceGroup(1756687893);
                        ComposerKt.sourceInformation($composer3, "364@17111L14,364@17127L103,364@17057L173");
                        $composer3.startReplaceGroup(1756689462);
                        ComposerKt.sourceInformation($composer3, str);
                        invalid$iv2 = $composer3.changed(input$delegate3);
                        it$iv2 = $composer3.rememberedValue();
                        if (invalid$iv2) {
                            Object value$iv11111111 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11111111);
                            it$iv2 = value$iv11111111;
                        } else {
                            Object value$iv11111112 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11111112);
                            it$iv2 = value$iv11111112;
                        }
                        Function1 function110 = (Function1) it$iv2;
                        $composer3.endReplaceGroup();
                        $composer3.startReplaceGroup(1756690063);
                        ComposerKt.sourceInformation($composer3, str);
                        invalid$iv3 = $composer3.changedInstance(haptic2);
                        it$iv3 = $composer3.rememberedValue();
                        if (invalid$iv3) {
                            Object value$iv11111113 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11111113);
                            it$iv3 = value$iv11111113;
                        } else {
                            Object value$iv11111114 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11111114);
                            it$iv3 = value$iv11111114;
                        }
                        $composer3.endReplaceGroup();
                        haptic = haptic2;
                        $composer2 = $composer3;
                        $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                        obj = null;
                        m10947OptionsBody3f6hBDE(ask, index, q, answer, tint, t, function110, (Function0) it$iv3, $composer2, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                        $composer2.endReplaceGroup();
                        Unit unit115 = Unit.INSTANCE;
                        break;
                    case 2:
                        $composer3.startReplaceGroup(1756694849);
                        ComposerKt.sourceInformation($composer3, "367@17320L14,367@17278L57");
                        $composer3.startReplaceGroup(1756696150);
                        ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                        invalid$iv8 = $composer3.changed(input$delegate3);
                        it$iv7 = $composer3.rememberedValue();
                        if (invalid$iv8) {
                            Object value$iv11111115 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11111115);
                            it$iv7 = value$iv11111115;
                        } else {
                            Object value$iv11111116 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv11111116);
                            it$iv7 = value$iv11111116;
                        }
                        $composer3.endReplaceGroup();
                        str = "CC(remember):UserAskCard.kt#9igjgp";
                        m10946ConfirmBodycf5BqRc(q, answer, tint, t, (Function1) it$iv7, $composer3, ($dirty2 << 6) & 7168);
                        $composer3.endReplaceGroup();
                        Unit unit116 = Unit.INSTANCE;
                        $composer2 = $composer3;
                        obj = null;
                        haptic = haptic2;
                        $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                        break;
                    default:
                        $composer3.startReplaceGroup(1756686059);
                        $composer3.endReplaceGroup();
                        throw new NoWhenBranchMatchedException();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.startReplaceGroup(-337259328);
                ComposerKt.sourceInformation($composer3, "374@17636L286");
                if (bodyScroll.getCanScrollForward()) {
                    BoxKt.Box(BackgroundKt.background$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default($this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, obj), Dp.m7946constructorimpl(28)), Brush.Companion.m5159verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU()), Color.m5193boximpl(cardBg)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), $composer3, 0);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r7.endNode();
                ComposerKt.sourceInformationMarkerEnd(r7);
                ComposerKt.sourceInformationMarkerEnd(r7);
                ComposerKt.sourceInformationMarkerEnd(r7);
                $composer3.startReplaceGroup(-900258953);
                ComposerKt.sourceInformation($composer3, str);
                invalid$iv4 = $composer3.changedInstance(haptic);
                it$iv4 = $composer3.rememberedValue();
                if (invalid$iv4) {
                    Object value$iv11111117 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11111117);
                    it$iv4 = value$iv11111117;
                } else {
                    Object value$iv11111118 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11111118);
                    it$iv4 = value$iv11111118;
                }
                $composer3.endReplaceGroup();
                m10942ActionBarFHprtrg(ask, r96, q, answer, tint, t, (Function1) it$iv4, $composer3, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                kind = UserAskPendingCard$lambda$12(input$delegate3);
                if (kind == null) {
                    pendingAsk = ask;
                    $composer3 = $composer3;
                } else {
                    String question15 = q.getQuestion();
                    if (kind == InputKind.OTHER) {
                    }
                    String str8 = note;
                    $composer3 = $composer3;
                    $composer3.startReplaceGroup(-900246752);
                    ComposerKt.sourceInformation($composer3, str);
                    pendingAsk = ask;
                    invalid$iv5 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind);
                    it$iv5 = $composer3.rememberedValue();
                    if (!invalid$iv5) {
                    }
                    Object value$iv11111119 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$38$lambda$37(pendingAsk, index, q, kind, (String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv11111119);
                    it$iv5 = value$iv11111119;
                    Function1 function111 = (Function1) it$iv5;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-900244275);
                    ComposerKt.sourceInformation($composer3, str);
                    invalid$iv6 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind) | $composer3.changed(input$delegate3);
                    value$iv = $composer3.rememberedValue();
                    if (invalid$iv6) {
                        input$delegate = input$delegate3;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    } else {
                        input$delegate = input$delegate3;
                        value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv);
                    }
                    Function1 function112 = (Function1) value$iv;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(-900241350);
                    ComposerKt.sourceInformation($composer3, str);
                    input$delegate2 = input$delegate;
                    invalid$iv7 = $composer3.changed(input$delegate2);
                    it$iv6 = $composer3.rememberedValue();
                    if (invalid$iv7) {
                        Object value$iv111111110 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111110);
                        it$iv6 = value$iv111111110;
                    } else {
                        Object value$iv111111111 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111111);
                        it$iv6 = value$iv111111111;
                    }
                    $composer3.endReplaceGroup();
                    InputDialog(kind, question15, str8, function111, function112, (Function0) it$iv6, $composer3, 0);
                    Unit unit117 = Unit.INSTANCE;
                    Unit unit118 = Unit.INSTANCE;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv5 = measurePolicy$iv4;
                localMap$iv$iv4 = localMap$iv$iv3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash13);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
            int i111116 = ($changed$iv$iv$iv13 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance10 = ColumnScopeInstance.INSTANCE;
            int i111117 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1380243832, "C327@14793L91,316@14004L1511:UserAskCard.kt#6dln9g");
            if (q.getType() == UserAskQuestionType.CONFIRM) {
                z = true;
            } else {
                z = false;
            }
            isConfirm = z;
            String question16 = q.getQuestion();
            if (isConfirm) {
                question = t.getSecondary();
            } else {
                question = t.getQuestion();
            }
            long tsp8 = getTsp(question);
            companion = FontWeight.INSTANCE;
            if (isConfirm) {
                medium = companion.getNormal();
            } else {
                medium = companion.getMedium();
            }
            FontWeight fontWeight8 = medium;
            companion2 = FontFamily.INSTANCE;
            if (isConfirm) {
                monospace = companion2.getMonospace();
            } else {
                monospace = companion2.getDefault();
            }
            if (isConfirm) {
                $composer3.startReplaceGroup(1756608309);
                ComposerKt.sourceInformation($composer3, "324@14564L10");
                jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12728getCodeBlockText0d7_KjU();
            } else {
                $composer3.startReplaceGroup(1756609267);
                ComposerKt.sourceInformation($composer3, "324@14594L10");
                jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
            }
            $composer3.endReplaceGroup();
            long j8 = jM12739getPrimaryText0d7_KjU;
            if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                i = Integer.MAX_VALUE;
            } else {
                i = 3;
            }
            int i111118 = i;
            int iM7854getEllipsisgIe3tQ15 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
            Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer3.startReplaceGroup(1756621487);
            ComposerKt.sourceInformation($composer3, "330@15050L10");
            companionM260backgroundbw27NRU$default = Modifier.INSTANCE;
            if (isConfirm) {
                companionM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(companionM260backgroundbw27NRU$default, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), ChatColorsKt.getChatColors($composer3, 0).m12727getCodeBlockBg0d7_KjU(), null, 2, null);
            }
            $composer3.endReplaceGroup();
            Modifier modifierThen15 = modifierFillMaxWidth$default8.then(companionM260backgroundbw27NRU$default);
            if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
            } else {
                companionM12773expandToggleClickableUMe6uN4 = Modifier.INSTANCE;
            }
            Modifier modifierThen16 = modifierThen15.then(companionM12773expandToggleClickableUMe6uN4);
            companionM835padding3ABfNKs = Modifier.INSTANCE;
            if (isConfirm) {
                companionM835padding3ABfNKs = PaddingKt.m835padding3ABfNKs(companionM835padding3ABfNKs, Dp.m7946constructorimpl(8));
            }
            Modifier modifierM839paddingqDBjuR0$default8 = PaddingKt.m839paddingqDBjuR0$default(modifierThen16.then(companionM835padding3ABfNKs), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(6), 7, null);
            SystemFontFamily systemFontFamily8 = monospace;
            $composer3.startReplaceGroup(1756615363);
            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
            invalid$iv = $composer3.changed(foldable$delegate) | $composer3.changed(expanded$delegate);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv111122 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda29
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$24$lambda$23(expanded$delegate, foldable$delegate, (TextLayoutResult) obj2);
                }
            };
            $composer3.updateRememberedValue(value$iv111122);
            it$iv = value$iv111122;
            $composer3.endReplaceGroup();
            TextKt.m3225Text4IGK_g(question16, modifierM839paddingqDBjuR0$default8, j8, tsp8, (FontStyle) null, fontWeight8, (FontFamily) systemFontFamily8, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ15, false, i111118, 0, (Function1<? super TextLayoutResult, Unit>) it$iv, (TextStyle) null, $composer3, 0, 48, 87952);
            $composer3.startReplaceGroup(1756654784);
            ComposerKt.sourceInformation($composer3, "344@16029L938");
            if (UserAskPendingCard$lambda$19(foldable$delegate)) {
                Modifier modifier$iv15 = PaddingKt.m837paddingVpY3zN4$default(ExpandToggleClickableKt.m12773expandToggleClickableUMe6uN4(SizeKt.m875heightInVpY3zN4$default(ClipKt.clip(OffsetKt.m790offsetVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(-8), 0.0f, 2, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), (7 & 1) != 0 ? null : null, (7 & 2) != 0 ? null : null, (7 & 4) != 0 ? RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(6)) : RectangleShapeKt.getRectangleShape(), (7 & 8) != 0 ? null : null, toggleFold), Dp.m7946constructorimpl(8), 0.0f, 2, null);
                Alignment contentAlignment$iv10 = Alignment.INSTANCE.getCenterStart();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv14 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                int $changed$iv$iv15 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer3, modifier$iv15);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor3;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    bodyCap = $this$dp$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                    int i111119 = ($changed$iv$iv$iv15 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance15 = BoxScopeInstance.INSTANCE;
                    int i1111110 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                    if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                        i2 = R.string.user_ask_show_less;
                    } else {
                        i2 = R.string.user_ask_show_more;
                    }
                    z2 = false;
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                } else {
                    bodyCap = $this$dp$iv;
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash15);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                int i1111111 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance16 = BoxScopeInstance.INSTANCE;
                int i1111112 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 2062556384, "C356@16695L90,355@16665L284:UserAskCard.kt#6dln9g");
                if (UserAskPendingCard$lambda$16(expanded$delegate)) {
                    i2 = R.string.user_ask_show_less;
                } else {
                    i2 = R.string.user_ask_show_more;
                }
                z2 = false;
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i2, $composer3, 0), (Modifier) null, tint, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
            } else {
                bodyCap = $this$dp$iv;
                z2 = false;
            }
            $composer3.endReplaceGroup();
            switch (WhenMappings.$EnumSwitchMapping$1[q.getType().ordinal()]) {
                case 1:
                    str = "CC(remember):UserAskCard.kt#9igjgp";
                    $composer3.startReplaceGroup(1756687893);
                    ComposerKt.sourceInformation($composer3, "364@17111L14,364@17127L103,364@17057L173");
                    $composer3.startReplaceGroup(1756689462);
                    ComposerKt.sourceInformation($composer3, str);
                    invalid$iv2 = $composer3.changed(input$delegate3);
                    it$iv2 = $composer3.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv111111112 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111112);
                        it$iv2 = value$iv111111112;
                    } else {
                        Object value$iv111111113 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(input$delegate3, (InputKind) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111113);
                        it$iv2 = value$iv111111113;
                    }
                    Function1 function113 = (Function1) it$iv2;
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(1756690063);
                    ComposerKt.sourceInformation($composer3, str);
                    invalid$iv3 = $composer3.changedInstance(haptic2);
                    it$iv3 = $composer3.rememberedValue();
                    if (invalid$iv3) {
                        Object value$iv111111114 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111114);
                        it$iv3 = value$iv111111114;
                    } else {
                        Object value$iv111111115 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(haptic2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111115);
                        it$iv3 = value$iv111111115;
                    }
                    $composer3.endReplaceGroup();
                    haptic = haptic2;
                    $composer2 = $composer3;
                    $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                    obj = null;
                    m10947OptionsBody3f6hBDE(ask, index, q, answer, tint, t, function113, (Function0) it$iv3, $composer2, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
                    $composer2.endReplaceGroup();
                    Unit unit119 = Unit.INSTANCE;
                    break;
                case 2:
                    $composer3.startReplaceGroup(1756694849);
                    ComposerKt.sourceInformation($composer3, "367@17320L14,367@17278L57");
                    $composer3.startReplaceGroup(1756696150);
                    ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
                    invalid$iv8 = $composer3.changed(input$delegate3);
                    it$iv7 = $composer3.rememberedValue();
                    if (invalid$iv8) {
                        Object value$iv111111116 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111116);
                        it$iv7 = value$iv111111116;
                    } else {
                        Object value$iv111111117 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda32
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(input$delegate3, (InputKind) obj2);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv111111117);
                        it$iv7 = value$iv111111117;
                    }
                    $composer3.endReplaceGroup();
                    str = "CC(remember):UserAskCard.kt#9igjgp";
                    m10946ConfirmBodycf5BqRc(q, answer, tint, t, (Function1) it$iv7, $composer3, ($dirty2 << 6) & 7168);
                    $composer3.endReplaceGroup();
                    Unit unit1110 = Unit.INSTANCE;
                    $composer2 = $composer3;
                    obj = null;
                    haptic = haptic2;
                    $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434 = $this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2433;
                    break;
                default:
                    $composer3.startReplaceGroup(1756686059);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(-337259328);
            ComposerKt.sourceInformation($composer3, "374@17636L286");
            if (bodyScroll.getCanScrollForward()) {
                BoxKt.Box(BackgroundKt.background$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default($this$UserAskPendingCard_u24lambda_u2436_u24lambda_u2434.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, obj), Dp.m7946constructorimpl(28)), Brush.Companion.m5159verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU()), Color.m5193boximpl(cardBg)}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), $composer3, 0);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r7.endNode();
            ComposerKt.sourceInformationMarkerEnd(r7);
            ComposerKt.sourceInformationMarkerEnd(r7);
            ComposerKt.sourceInformationMarkerEnd(r7);
            $composer3.startReplaceGroup(-900258953);
            ComposerKt.sourceInformation($composer3, str);
            invalid$iv4 = $composer3.changedInstance(haptic);
            it$iv4 = $composer3.rememberedValue();
            if (invalid$iv4) {
                Object value$iv111111118 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                    }
                };
                $composer3.updateRememberedValue(value$iv111111118);
                it$iv4 = value$iv111111118;
            } else {
                Object value$iv111111119 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UserAskCardKt.UserAskPendingCard$lambda$36$lambda$35$lambda$34(haptic, ((Boolean) obj2).booleanValue());
                    }
                };
                $composer3.updateRememberedValue(value$iv111111119);
                it$iv4 = value$iv111111119;
            }
            $composer3.endReplaceGroup();
            m10942ActionBarFHprtrg(ask, r96, q, answer, tint, t, (Function1) it$iv4, $composer3, ($dirty2 & 14) | (($dirty2 << 12) & 458752));
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            kind = UserAskPendingCard$lambda$12(input$delegate3);
            if (kind == null) {
                pendingAsk = ask;
                $composer3 = $composer3;
            } else {
                String question17 = q.getQuestion();
                if (kind == InputKind.OTHER) {
                }
                String str9 = note;
                $composer3 = $composer3;
                $composer3.startReplaceGroup(-900246752);
                ComposerKt.sourceInformation($composer3, str);
                pendingAsk = ask;
                invalid$iv5 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind);
                it$iv5 = $composer3.rememberedValue();
                if (!invalid$iv5) {
                }
                Object value$iv111111120 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$38$lambda$37(pendingAsk, index, q, kind, (String) obj2);
                    }
                };
                $composer3.updateRememberedValue(value$iv111111120);
                it$iv5 = value$iv111111120;
                Function1 function114 = (Function1) it$iv5;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-900244275);
                ComposerKt.sourceInformation($composer3, str);
                invalid$iv6 = $composer3.changedInstance(pendingAsk) | $composer3.changed(index) | $composer3.changedInstance(q) | $composer3.changed(kind) | $composer3.changed(input$delegate3);
                value$iv = $composer3.rememberedValue();
                if (invalid$iv6) {
                    input$delegate = input$delegate3;
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    input$delegate = input$delegate3;
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$40$lambda$39(ask, index, q, kind, input$delegate, (String) obj2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                }
                Function1 function115 = (Function1) value$iv;
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(-900241350);
                ComposerKt.sourceInformation($composer3, str);
                input$delegate2 = input$delegate;
                invalid$iv7 = $composer3.changed(input$delegate2);
                it$iv6 = $composer3.rememberedValue();
                if (invalid$iv7) {
                    Object value$iv1111111110 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1111111110);
                    it$iv6 = value$iv1111111110;
                } else {
                    Object value$iv1111111111 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UserAskCardKt.UserAskPendingCard$lambda$43$lambda$42$lambda$41(input$delegate2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv1111111111);
                    it$iv6 = value$iv1111111111;
                }
                $composer3.endReplaceGroup();
                InputDialog(kind, question17, str9, function114, function115, (Function0) it$iv6, $composer3, 0);
                Unit unit1111 = Unit.INSTANCE;
                Unit unit1112 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return UserAskCardKt.UserAskPendingCard$lambda$44(pendingAsk, t, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final InputKind UserAskPendingCard$lambda$12(MutableState<InputKind> mutableState) {
        MutableState<InputKind> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState UserAskPendingCard$lambda$15$lambda$14() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean UserAskPendingCard$lambda$16(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void UserAskPendingCard$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean UserAskPendingCard$lambda$19(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void UserAskPendingCard$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskPendingCard$lambda$22$lambda$21(PendingAsk $ask, MutableState $expanded$delegate) {
        UserAskPendingCard$lambda$17($expanded$delegate, !UserAskPendingCard$lambda$16($expanded$delegate));
        UserAskCenter.INSTANCE.noteInteraction($ask.getRequestId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$24$lambda$23(MutableState $expanded$delegate, MutableState $foldable$delegate, TextLayoutResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        UserAskPendingCard$lambda$20($foldable$delegate, UserAskQuestionFold.INSTANCE.isFoldable(UserAskPendingCard$lambda$16($expanded$delegate), it.getHasVisualOverflow(), it.getLineCount()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$27$lambda$26(MutableState $input$delegate, InputKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $input$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$29$lambda$28(HapticFeedback $haptic) {
        $haptic.mo5977performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m5994getTextHandleMove5zf0vsI());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskPendingCard$lambda$36$lambda$33$lambda$32$lambda$31$lambda$30(MutableState $input$delegate, InputKind it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $input$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskPendingCard$lambda$36$lambda$35$lambda$34(HapticFeedback $haptic, boolean heavy) {
        HapticFeedbackType.Companion companion = HapticFeedbackType.INSTANCE;
        $haptic.mo5977performHapticFeedbackCdsT49E(heavy ? companion.m5990getLongPress5zf0vsI() : companion.m5994getTextHandleMove5zf0vsI());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskPendingCard$lambda$43$lambda$38$lambda$37(PendingAsk $ask, int $index, UserAskQuestion $q, InputKind $kind, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        saveInput($ask, $index, $q, $kind, it, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskPendingCard$lambda$43$lambda$40$lambda$39(PendingAsk $ask, int $index, UserAskQuestion $q, InputKind $kind, MutableState $input$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        saveInput($ask, $index, $q, $kind, it, true);
        $input$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskPendingCard$lambda$43$lambda$42$lambda$41(MutableState $input$delegate) {
        $input$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    private static final void saveInput(PendingAsk ask, int index, UserAskQuestion q, InputKind kind, String raw, boolean commit) {
        List<UserAskAnswer> answers;
        UserAskAnswer cur;
        UserAskAnswer next;
        String text = StringsKt.take(raw, 1000);
        PendingAsk pendingAsk = UserAskCenter.INSTANCE.getAsks().getValue().get(ask.getRequestId());
        if (pendingAsk == null || (answers = pendingAsk.getAnswers()) == null || (cur = (UserAskAnswer) CollectionsKt.getOrNull(answers, index)) == null) {
            return;
        }
        switch (WhenMappings.$EnumSwitchMapping$2[kind.ordinal()]) {
            case 1:
                next = cur.withOtherText(text, q);
                break;
            case 2:
            case 3:
                next = UserAskAnswer.copy$default(cur, null, null, text, false, null, 27, null);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        UserAskCenter.updateAnswer$default(UserAskCenter.INSTANCE, ask.getRequestId(), index, next, false, 8, null);
    }

    /* JADX INFO: renamed from: PendingHeader-ww6aTOc, reason: not valid java name */
    private static final void m10948PendingHeaderww6aTOc(final PendingAsk ask, final int index, final UserAskQuestion q, final long tint, final UserAskTypography t, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(986266797);
        ComposerKt.sourceInformation($composer2, "C(PendingHeader)P(!3,4:c#ui.graphics.Color)421@19883L482:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(ask) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(index) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(q) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(tint) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changed(t) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(986266797, $dirty2, -1, "com.openminis.app.ui.chat.PendingHeader (UserAskCard.kt:415)");
            }
            Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv = (438 << 3) & 112;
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
            int i2 = ((438 >> 6) & 112) | 6;
            RowScope $this$PendingHeader_ww6aTOc_u24lambda_u2446 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1970830101, "C426@20064L53:UserAskCard.kt#6dln9g");
            m10949PendingHeaderLeading3IgeMak(q, tint, t, RowScope.weight$default($this$PendingHeader_ww6aTOc_u24lambda_u2446, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, (($dirty2 >> 6) & 14) | (($dirty2 >> 6) & 112) | (($dirty2 >> 6) & 896));
            $composer2.startReplaceGroup(629163368);
            ComposerKt.sourceInformation($composer2, "428@20274L10,428@20168L131");
            if (ask.getQuestions().size() > 1) {
                TextKt.m3225Text4IGK_g((index + 1) + "/" + ask.getQuestions().size(), (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU(), getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
            }
            $composer2.endReplaceGroup();
            Long expiresAtMs = ask.getExpiresAtMs();
            $composer2.startReplaceGroup(629169897);
            ComposerKt.sourceInformation($composer2, "*430@20341L16");
            if (expiresAtMs != null) {
                long it = expiresAtMs.longValue();
                Countdown(it, t, $composer2, ($dirty2 >> 9) & 112);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.PendingHeader_ww6aTOc$lambda$47(ask, index, q, tint, t, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0421  */
    /* JADX INFO: renamed from: PendingHeaderLeading-3IgeMak, reason: not valid java name */
    private static final void m10949PendingHeaderLeading3IgeMak(final UserAskQuestion q, final long tint, final UserAskTypography t, final Modifier modifier, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2;
        String title;
        String it;
        Composer $composer3 = $composer.startRestartGroup(-1275535755);
        ComposerKt.sourceInformation($composer3, "C(PendingHeaderLeading)P(1,3:c#ui.graphics.Color,2)436@20495L1132:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(q) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(tint) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(t) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(modifier) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1275535755, $dirty2, -1, "com.openminis.app.ui.chat.PendingHeaderLeading (UserAskCard.kt:435)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            int $changed$iv = (($dirty2 >> 9) & 14) | 432;
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier);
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
            int i2 = (($changed$iv >> 6) & 112) | 6;
            RowScope $this$PendingHeaderLeading_3IgeMak_u24lambda_u2451 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1122505615, "C437@20630L388,452@21410L10,451@21319L230:UserAskCard.kt#6dln9g");
            Modifier modifier$iv = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), RoundedCornerShapeKt.getCircleShape()), Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), null, 2, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (48 << 3) & 112;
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
                function1 = constructor2;
                $composer3.createNode(function1);
            } else {
                function1 = constructor2;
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
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 957538505, "C441@20808L200:UserAskCard.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(q.getType() == UserAskQuestionType.CONFIRM ? ShieldKt.getShield(Icons.INSTANCE.getDefault()) : QuestionMarkKt.getQuestionMark(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), tint, $composer3, (($dirty2 << 6) & 7168) | 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (q.getType() == UserAskQuestionType.OPTIONS) {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(656540865);
                ComposerKt.sourceInformation($composer2, "447@21099L46");
                String strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_needs_answer, $composer2, 0);
                $composer2.endReplaceGroup();
                title = strStringResource;
            } else {
                $composer2 = $composer3;
                if (q.getRisk() == UserAskRisk.HIGH) {
                    $composer2.startReplaceGroup(656543710);
                    ComposerKt.sourceInformation($composer2, "448@21188L43");
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.user_ask_high_risk, $composer2, 0);
                    $composer2.endReplaceGroup();
                    title = strStringResource2;
                } else {
                    $composer2.startReplaceGroup(656545763);
                    ComposerKt.sourceInformation($composer2, "449@21252L48");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.user_ask_needs_approval, $composer2, 0);
                    $composer2.endReplaceGroup();
                    title = strStringResource3;
                }
            }
            TextKt.m3225Text4IGK_g(title, $this$PendingHeaderLeading_3IgeMak_u24lambda_u2451.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer2, 0).m12739getPrimaryText0d7_KjU(), getTsp(t.getTitle()), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 3120, 120784);
            String it2 = q.getHeader();
            if (it2 == null) {
                it = null;
            } else {
                if (it2.length() > 0) {
                    it = it2;
                } else {
                    it = null;
                }
            }
            $composer2.startReplaceGroup(656556748);
            ComposerKt.sourceInformation($composer2, "*455@21602L17");
            if (it != null) {
                m10944ChipiJQMabo(it, tint, t, $composer2, ($dirty2 & 112) | ($dirty2 & 896));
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
            $composer3.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.PendingHeaderLeading_3IgeMak$lambda$52(q, tint, t, modifier, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void Countdown(final long expiresAtMs, final UserAskTypography t, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(494889186);
        ComposerKt.sourceInformation($composer2, "C(Countdown)461@21723L59,462@21815L110,462@21787L138,470@22072L389:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(expiresAtMs) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(t) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(494889186, $dirty, -1, "com.openminis.app.ui.chat.Countdown (UserAskCard.kt:460)");
            }
            $composer2.startReplaceGroup(-785842054);
            ComposerKt.sourceInformation($composer2, "CC(remember):UserAskCard.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotLongStateKt.mutableLongStateOf(System.currentTimeMillis());
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableLongState now$delegate = (MutableLongState) it$iv;
            $composer2.endReplaceGroup();
            Long lValueOf = Long.valueOf(expiresAtMs);
            $composer2.startReplaceGroup(-785839059);
            ComposerKt.sourceInformation($composer2, "CC(remember):UserAskCard.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new UserAskCardKt$Countdown$1$1(now$delegate, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(lValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer2, $dirty & 14);
            long left = RangesKt.coerceAtLeast((expiresAtMs - Countdown$lambda$54(now$delegate)) / ((long) 1000), 0L);
            $composer2.startReplaceGroup(-785833089);
            ComposerKt.sourceInformation($composer2, "469@22043L10");
            long color = left <= 30 ? UserAskTint.INSTANCE.m10960getMedium0d7_KjU() : ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU();
            $composer2.endReplaceGroup();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer2, ((432 >> 3) & 14) | ((432 >> 3) & 112));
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
            ComposerKt.sourceInformationMarkerStart($composer2, 723889848, "C471@22212L43,471@22186L117,472@22312L143:UserAskCard.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(TimerKt.getTimer(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.user_ask_time_left, $composer2, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), color, $composer2, 384, 0);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            long j = 60;
            String str = String.format(Locale.US, "%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(left / j), Long.valueOf(left % j)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextKt.m3225Text4IGK_g(str, (Modifier) null, color, getTsp(t.getMeta()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.Countdown$lambda$58(expiresAtMs, t, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long Countdown$lambda$54(MutableLongState $now$delegate) {
        MutableLongState $this$getValue$iv = $now$delegate;
        return $this$getValue$iv.getLongValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Chip-iJQMabo, reason: not valid java name */
    public static final void m10944ChipiJQMabo(final String text, final long tint, final UserAskTypography t, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1155520147);
        ComposerKt.sourceInformation($composer2, "C(Chip)P(1,2:c#ui.graphics.Color)478@22549L284:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tint) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(t) ? 256 : 128;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1155520147, $dirty, -1, "com.openminis.app.ui.chat.Chip (UserAskCard.kt:477)");
            }
            TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50)), Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), null, 2, null), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(1)), tint, getTsp(t.getChip()), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, getTsp(t.getChipLineHeight()), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (($dirty << 3) & 896), 3072, 121808);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.Chip_iJQMabo$lambda$59(text, tint, t, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: OptionsBody-3f6hBDE, reason: not valid java name */
    private static final void m10947OptionsBody3f6hBDE(final PendingAsk ask, final int index, final UserAskQuestion q, final UserAskAnswer answer, final long tint, final UserAskTypography t, final Function1<? super InputKind, Unit> function1, final Function0<Unit> function0, Composer $composer, final int $changed) {
        String str;
        int $dirty;
        ImageVector radioButtonChecked;
        final int i;
        ImageVector radioButtonChecked2;
        boolean z;
        int i2;
        Object obj = answer;
        Composer $composer2 = $composer.startRestartGroup(-889349360);
        ComposerKt.sourceInformation($composer2, "C(OptionsBody)P(1,2,5!1,7:c#ui.graphics.Color,6)528@24750L74,529@24832L451,522@24477L806,558@26303L73,555@26082L301:UserAskCard.kt#6dln9g");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(ask) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(index) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(q) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changedInstance(obj) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer2.changed(tint) ? 16384 : 8192;
        }
        if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty2 |= $composer2.changed(t) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function1) ? 1048576 : 524288;
        }
        if ((12582912 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 8388608 : 4194304;
        }
        int $dirty3 = $dirty2;
        if ((4793491 & $dirty3) != 4793490 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-889349360, $dirty3, -1, "com.openminis.app.ui.chat.OptionsBody (UserAskCard.kt:494)");
            }
            Iterable options = q.getOptions();
            $composer2.startReplaceGroup(-2122253590);
            ComposerKt.sourceInformation($composer2, "*504@23537L129,508@23678L673,497@23179L1172");
            String str2 = "CC(remember):UserAskCard.kt#9igjgp";
            if (options == null) {
                str = "CC(remember):UserAskCard.kt#9igjgp";
                $dirty = $dirty3;
            } else {
                Iterable $this$forEachIndexed$iv = options;
                int index$iv = 0;
                for (Object item$iv : $this$forEachIndexed$iv) {
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final UserAskOption o = (UserAskOption) item$iv;
                    final boolean selected = answer.getSelected().contains(Integer.valueOf(index$iv)) && !answer.getDelegated();
                    if (q.getMultiSelect()) {
                        Icons.Filled filled = Icons.INSTANCE.getDefault();
                        radioButtonChecked = selected ? CheckBoxKt.getCheckBox(filled) : CheckBoxOutlineBlankKt.getCheckBoxOutlineBlank(filled);
                    } else {
                        Icons.Filled filled2 = Icons.INSTANCE.getDefault();
                        radioButtonChecked = selected ? RadioButtonCheckedKt.getRadioButtonChecked(filled2) : RadioButtonUncheckedKt.getRadioButtonUnchecked(filled2);
                    }
                    $composer2.startReplaceGroup(1641131118);
                    ComposerKt.sourceInformation($composer2, str2);
                    boolean invalid$iv = $composer2.changedInstance(ask) | (($dirty3 & 112) == 32) | $composer2.changedInstance(obj) | $composer2.changed(index$iv) | $composer2.changedInstance(q) | (($dirty3 & 29360128) == 8388608);
                    Object value$iv = $composer2.rememberedValue();
                    if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                        i = index$iv;
                        value$iv = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserAskCardKt.OptionsBody_3f6hBDE$lambda$62$lambda$61$lambda$60(ask, index, answer, i, q, function0);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                    } else {
                        i = index$iv;
                    }
                    $composer2.endReplaceGroup();
                    final int i3 = i;
                    m10945ChoiceRowT042LqI(radioButtonChecked, selected, tint, t, (Function0) value$iv, ComposableLambdaKt.rememberComposableLambda(-1155438444, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt$OptionsBody$1$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Code duplicated, block: B:28:0x01e0  */
                        /* JADX WARN: Code duplicated, block: B:31:0x01ec  */
                        /* JADX WARN: Code duplicated, block: B:32:0x01f2  */
                        /* JADX WARN: Code duplicated, block: B:43:0x0294  */
                        /* JADX WARN: Code duplicated, block: B:44:0x0299  */
                        /* JADX WARN: Code duplicated, block: B:47:0x02db  */
                        /* JADX WARN: Code duplicated, block: B:48:0x02f2  */
                        /* JADX WARN: Code duplicated, block: B:51:0x031c  */
                        /* JADX WARN: Code duplicated, block: B:53:0x0327  */
                        /* JADX WARN: Code duplicated, block: B:54:0x0329  */
                        /* JADX WARN: Code duplicated, block: B:56:0x032c  */
                        /* JADX WARN: Code duplicated, block: B:57:0x032f  */
                        /* JADX WARN: Code duplicated, block: B:61:0x0341  */
                        /* JADX WARN: Code duplicated, block: B:64:0x039c  */
                        /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
                        public final void invoke(RowScope ChoiceRow, Composer $composer3, int $changed2) {
                            Function0<ComposeUiNode> function2;
                            MeasurePolicy measurePolicy$iv;
                            int compositeKeyHash$iv$iv;
                            Function0<ComposeUiNode> constructor;
                            Composer $this$Layout_u24lambda_u240$iv$iv;
                            FontWeight.Companion companion;
                            FontWeight normal;
                            int i4;
                            String it;
                            String it2;
                            int i5;
                            Intrinsics.checkNotNullParameter(ChoiceRow, "$this$ChoiceRow");
                            ComposerKt.sourceInformation($composer3, "C509@23692L649:UserAskCard.kt#6dln9g");
                            if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1155438444, $changed2, -1, "com.openminis.app.ui.chat.OptionsBody.<anonymous>.<anonymous> (UserAskCard.kt:509)");
                                }
                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                                UserAskOption userAskOption = o;
                                UserAskTypography userAskTypography = t;
                                boolean z2 = selected;
                                int i6 = i3;
                                long j = tint;
                                ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Modifier modifier$iv = Modifier.INSTANCE;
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
                                    function2 = constructor2;
                                    $composer3.createNode(function2);
                                } else {
                                    function2 = constructor2;
                                    $composer3.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                    measurePolicy$iv = measurePolicy$iv2;
                                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i7 = ($changed$iv$iv$iv >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    int i8 = ((48 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1726399992, "C510@23767L383:UserAskCard.kt#6dln9g");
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
                                        $composer3.createNode(constructor);
                                    } else {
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
                                    int i9 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                    int i10 = ((432 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1611529782, "C511@24016L10,511@23893L146:UserAskCard.kt#6dln9g");
                                    String label = userAskOption.getLabel();
                                    long tsp = UserAskCardKt.getTsp(userAskTypography.getOptionTitle());
                                    companion = FontWeight.INSTANCE;
                                    if (z2) {
                                        normal = companion.getSemiBold();
                                    } else {
                                        normal = companion.getNormal();
                                    }
                                    TextKt.m3225Text4IGK_g(label, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU(), tsp, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131026);
                                    $composer3.startReplaceGroup(779304338);
                                    ComposerKt.sourceInformation($composer3, "512@24077L45,512@24072L60");
                                    if (i6 == 0) {
                                        i4 = 0;
                                        UserAskCardKt.m10944ChipiJQMabo(StringResources_androidKt.stringResource(R.string.user_ask_recommended, $composer3, 0), j, userAskTypography, $composer3, 0);
                                    } else {
                                        i4 = 0;
                                    }
                                    r10.endReplaceGroup();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    r11.endNode();
                                    ComposerKt.sourceInformationMarkerEnd(r11);
                                    ComposerKt.sourceInformationMarkerEnd(r11);
                                    ComposerKt.sourceInformationMarkerEnd(r11);
                                    it = userAskOption.getDescription();
                                    if (it == null) {
                                        it2 = null;
                                    } else {
                                        if (it.length() > 0) {
                                            i5 = 1;
                                        } else {
                                            i5 = i4;
                                        }
                                        if (i5 != 0) {
                                            it2 = it;
                                        } else {
                                            it2 = null;
                                        }
                                    }
                                    $composer3.startReplaceGroup(1468344064);
                                    ComposerKt.sourceInformation($composer3, "*515@24284L10,515@24236L73");
                                    if (it2 != null) {
                                        TextKt.m3225Text4IGK_g(it2, (Modifier) null, ChatColorsKt.getChatColors($composer3, i4).m12741getSecondaryText0d7_KjU(), UserAskCardKt.getTsp(userAskTypography.getOptionDetail()), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131058);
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
                                measurePolicy$iv = measurePolicy$iv2;
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                int i11 = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                int i12 = ((48 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1726399992, "C510@23767L383:UserAskCard.kt#6dln9g");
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
                                    $composer3.createNode(constructor);
                                } else {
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
                                int i13 = ($changed$iv$iv$iv3 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                                int i14 = ((432 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1611529782, "C511@24016L10,511@23893L146:UserAskCard.kt#6dln9g");
                                String label2 = userAskOption.getLabel();
                                long tsp2 = UserAskCardKt.getTsp(userAskTypography.getOptionTitle());
                                companion = FontWeight.INSTANCE;
                                if (z2) {
                                    normal = companion.getSemiBold();
                                } else {
                                    normal = companion.getNormal();
                                }
                                TextKt.m3225Text4IGK_g(label2, (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU(), tsp2, (FontStyle) null, normal, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131026);
                                $composer3.startReplaceGroup(779304338);
                                ComposerKt.sourceInformation($composer3, "512@24077L45,512@24072L60");
                                if (i6 == 0) {
                                    i4 = 0;
                                    UserAskCardKt.m10944ChipiJQMabo(StringResources_androidKt.stringResource(R.string.user_ask_recommended, $composer3, 0), j, userAskTypography, $composer3, 0);
                                } else {
                                    i4 = 0;
                                }
                                r10.endReplaceGroup();
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                r11.endNode();
                                ComposerKt.sourceInformationMarkerEnd(r11);
                                ComposerKt.sourceInformationMarkerEnd(r11);
                                ComposerKt.sourceInformationMarkerEnd(r11);
                                it = userAskOption.getDescription();
                                if (it == null) {
                                    it2 = null;
                                } else {
                                    if (it.length() > 0) {
                                        i5 = 1;
                                    } else {
                                        i5 = i4;
                                    }
                                    if (i5 != 0) {
                                        it2 = it;
                                    } else {
                                        it2 = null;
                                    }
                                }
                                $composer3.startReplaceGroup(1468344064);
                                ComposerKt.sourceInformation($composer3, "*515@24284L10,515@24236L73");
                                if (it2 != null) {
                                    TextKt.m3225Text4IGK_g(it2, (Modifier) null, ChatColorsKt.getChatColors($composer3, i4).m12741getSecondaryText0d7_KjU(), UserAskCardKt.getTsp(userAskTypography.getOptionDetail()), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131058);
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
                    }, $composer2, 54), $composer2, (($dirty3 >> 6) & 896) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (($dirty3 >> 6) & 7168));
                    obj = answer;
                    str2 = str2;
                    index$iv = index$iv2;
                    $dirty3 = $dirty3;
                }
                str = str2;
                $dirty = $dirty3;
                Unit unit = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            String otherText = answer.getOtherText();
            String string = otherText != null ? StringsKt.trim((CharSequence) otherText).toString() : null;
            if (string == null) {
                string = "";
            }
            final String other = string;
            final boolean otherSelected = (other.length() > 0) && !answer.getDelegated();
            if (q.isOpenEnded()) {
                radioButtonChecked2 = EditKt.getEdit(Icons.INSTANCE.getDefault());
            } else {
                radioButtonChecked2 = otherSelected ? RadioButtonCheckedKt.getRadioButtonChecked(Icons.INSTANCE.getDefault()) : RadioButtonUncheckedKt.getRadioButtonUnchecked(Icons.INSTANCE.getDefault());
            }
            $composer2.startReplaceGroup(-2122201384);
            ComposerKt.sourceInformation($composer2, str);
            boolean invalid$iv2 = $composer2.changedInstance(ask) | (($dirty & 3670016) == 1048576);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UserAskCardKt.OptionsBody_3f6hBDE$lambda$64$lambda$63(ask, function1);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv = value$iv2;
            }
            $composer2.endReplaceGroup();
            boolean z2 = true;
            m10945ChoiceRowT042LqI(radioButtonChecked2, otherSelected, tint, t, (Function0) it$iv, ComposableLambdaKt.rememberComposableLambda(-1477524463, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt$OptionsBody$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope ChoiceRow, Composer $composer3, int $changed2) {
                    String strStringResource;
                    long jM12741getSecondaryText0d7_KjU;
                    Intrinsics.checkNotNullParameter(ChoiceRow, "$this$ChoiceRow");
                    ComposerKt.sourceInformation($composer3, "C530@24842L435:UserAskCard.kt#6dln9g");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1477524463, $changed2, -1, "com.openminis.app.ui.chat.OptionsBody.<anonymous> (UserAskCard.kt:530)");
                        }
                        $composer3.startReplaceGroup(1641173448);
                        ComposerKt.sourceInformation($composer3, "531@24890L93");
                        if (otherSelected) {
                            strStringResource = other;
                        } else {
                            strStringResource = StringResources_androidKt.stringResource(q.isOpenEnded() ? R.string.user_ask_type_answer : R.string.user_ask_other, $composer3, 0);
                        }
                        $composer3.endReplaceGroup();
                        long tsp = UserAskCardKt.getTsp(t.getOptionTitle());
                        FontWeight semiBold = otherSelected ? FontWeight.INSTANCE.getSemiBold() : FontWeight.INSTANCE.getNormal();
                        if (otherSelected) {
                            $composer3.startReplaceGroup(1641183096);
                            ComposerKt.sourceInformation($composer3, "534@25154L10");
                            jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                        } else {
                            $composer3.startReplaceGroup(1641183994);
                            ComposerKt.sourceInformation($composer3, "534@25182L10");
                            jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                        }
                        $composer3.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, jM12741getSecondaryText0d7_KjU, tsp, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 3120, 120786);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty >> 6) & 896) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (($dirty >> 6) & 7168));
            $composer2.startReplaceGroup(-2122183498);
            ComposerKt.sourceInformation($composer2, "542@25527L157,546@25696L330,539@25318L708");
            if (q.isOpenEnded()) {
                str = str;
                z2 = true;
            } else {
                ImageVector radioButtonChecked3 = answer.getDelegated() ? RadioButtonCheckedKt.getRadioButtonChecked(Icons.INSTANCE.getDefault()) : RadioButtonUncheckedKt.getRadioButtonUnchecked(Icons.INSTANCE.getDefault());
                boolean delegated = answer.getDelegated();
                $composer2.startReplaceGroup(-2122176437);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv3 = $composer2.changedInstance(ask) | (($dirty & 112) == 32) | $composer2.changedInstance(answer) | (($dirty & 29360128) == 8388608);
                Object it$iv2 = $composer2.rememberedValue();
                if (invalid$iv3 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    i2 = 54;
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return UserAskCardKt.OptionsBody_3f6hBDE$lambda$66$lambda$65(ask, index, answer, function0);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                } else {
                    i2 = 54;
                }
                $composer2.endReplaceGroup();
                m10945ChoiceRowT042LqI(radioButtonChecked3, delegated, tint, t, (Function0) it$iv2, ComposableLambdaKt.rememberComposableLambda(-1481951892, z2, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt$OptionsBody$5
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope ChoiceRow, Composer $composer3, int $changed2) {
                        long jM12741getSecondaryText0d7_KjU;
                        Intrinsics.checkNotNullParameter(ChoiceRow, "$this$ChoiceRow");
                        ComposerKt.sourceInformation($composer3, "C548@25732L44,547@25710L306:UserAskCard.kt#6dln9g");
                        if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1481951892, $changed2, -1, "com.openminis.app.ui.chat.OptionsBody.<anonymous> (UserAskCard.kt:547)");
                            }
                            String strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_you_decide, $composer3, 0);
                            long tsp = UserAskCardKt.getTsp(t.getOptionTitle());
                            FontWeight semiBold = answer.getDelegated() ? FontWeight.INSTANCE.getSemiBold() : FontWeight.INSTANCE.getNormal();
                            if (answer.getDelegated()) {
                                $composer3.startReplaceGroup(1641208536);
                                ComposerKt.sourceInformation($composer3, "550@25949L10");
                                jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12739getPrimaryText0d7_KjU();
                            } else {
                                $composer3.startReplaceGroup(1641209434);
                                ComposerKt.sourceInformation($composer3, "550@25977L10");
                                jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                            }
                            $composer3.endReplaceGroup();
                            TextKt.m3225Text4IGK_g(strStringResource, (Modifier) null, jM12741getSecondaryText0d7_KjU, tsp, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131026);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }, $composer2, i2), $composer2, (($dirty >> 6) & 896) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE | (($dirty >> 6) & 7168));
            }
            $composer2.endReplaceGroup();
            String note = answer.getNote();
            String string2 = note != null ? StringsKt.trim((CharSequence) note).toString() : null;
            String note2 = string2 != null ? string2 : "";
            boolean z3 = note2.length() == 0 ? z2 : false;
            Icons.Filled filled3 = Icons.INSTANCE.getDefault();
            ImageVector add = z3 ? AddKt.getAdd(filled3) : EditKt.getEdit(filled3);
            $composer2.startReplaceGroup(-2122155196);
            ComposerKt.sourceInformation($composer2, "*557@26204L42");
            String strStringResource = note2;
            if (strStringResource.length() == 0 ? z2 : false) {
                z = false;
                strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_add_note, $composer2, 0);
            } else {
                z = false;
            }
            String str3 = strStringResource;
            $composer2.endReplaceGroup();
            boolean z4 = note2.length() > 0 ? z2 : z;
            $composer2.startReplaceGroup(-2122151689);
            ComposerKt.sourceInformation($composer2, str);
            boolean invalid$iv4 = $composer2.changedInstance(ask) | (($dirty & 3670016) == 1048576 ? z2 : z);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UserAskCardKt.OptionsBody_3f6hBDE$lambda$69$lambda$68(ask, function1);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            $composer2.endReplaceGroup();
            SecondaryRow(add, str3, z4, t, (Function0) it$iv3, $composer2, ($dirty >> 6) & 7168);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            $composer2 = $composer2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return UserAskCardKt.OptionsBody_3f6hBDE$lambda$70(ask, index, q, answer, tint, t, function1, function0, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionsBody_3f6hBDE$lambda$62$lambda$61$lambda$60(PendingAsk $ask, int $index, UserAskAnswer $answer, int $i, UserAskQuestion $q, Function0 $onTap) {
        UserAskCenter.updateAnswer$default(UserAskCenter.INSTANCE, $ask.getRequestId(), $index, $answer.withOption($i, $q), false, 8, null);
        $onTap.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionsBody_3f6hBDE$lambda$64$lambda$63(PendingAsk $ask, Function1 $onInput) {
        UserAskCenter.INSTANCE.noteInteraction($ask.getRequestId());
        $onInput.invoke(InputKind.OTHER);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionsBody_3f6hBDE$lambda$66$lambda$65(PendingAsk $ask, int $index, UserAskAnswer $answer, Function0 $onTap) {
        UserAskCenter.updateAnswer$default(UserAskCenter.INSTANCE, $ask.getRequestId(), $index, new UserAskAnswer(null, null, $answer.getNote(), true, null, 19, null), false, 8, null);
        $onTap.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionsBody_3f6hBDE$lambda$69$lambda$68(PendingAsk $ask, Function1 $onInput) {
        UserAskCenter.INSTANCE.noteInteraction($ask.getRequestId());
        $onInput.invoke(InputKind.NOTE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00b2  */
    /* JADX INFO: renamed from: ConfirmBody-cf5BqRc, reason: not valid java name */
    private static final void m10946ConfirmBodycf5BqRc(final UserAskQuestion q, final UserAskAnswer answer, final long tint, final UserAskTypography t, final Function1<? super InputKind, Unit> function1, Composer $composer, final int $changed) {
        String impact;
        boolean z;
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-360224897);
        ComposerKt.sourceInformation($composer2, "C(ConfirmBody)P(2!1,4:c#ui.graphics.Color,3)590@28131L34,587@27894L278:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(q) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(answer) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(tint) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(t) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-360224897, $dirty2, -1, "com.openminis.app.ui.chat.ConfirmBody (UserAskCard.kt:563)");
            }
            String it = q.getImpact();
            if (it == null) {
                impact = null;
            } else {
                if (it.length() > 0) {
                    impact = it;
                } else {
                    impact = null;
                }
            }
            $composer2.startReplaceGroup(-637997501);
            ComposerKt.sourceInformation($composer2, "*567@26780L447,577@27354L10,579@27517L21,574@27236L600");
            if (impact != null) {
                Modifier modifier$iv$iv = PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(6), 0.0f, Dp.m7946constructorimpl(4), 5, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(6));
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv = (438 << 3) & 112;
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
                int i2 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 701407086, "C568@26954L79,569@27046L171:UserAskCard.kt#6dln9g");
                IconKt.m2682Iconww6aTOc(WarningKt.getWarning(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(13)), tint, $composer2, (($dirty2 << 3) & 7168) | 432, 0);
                TextKt.m3225Text4IGK_g(q.getRisk() == UserAskRisk.HIGH ? "高风险操作" : "需要你同意", (Modifier) null, tint, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty2 & 896) | 199680, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12)));
                long jM12739getPrimaryText0d7_KjU = ChatColorsKt.getChatColors($composer2, 0).m12739getPrimaryText0d7_KjU();
                Modifier modifier$iv = TestTagKt.testTag(PaddingKt.m836paddingVpY3zN4(ScrollKt.horizontalScroll$default(BorderKt.m272borderxT4_qwU(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM12739getPrimaryText0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12739getPrimaryText0d7_KjU) : 0.06f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12739getPrimaryText0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12739getPrimaryText0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12739getPrimaryText0d7_KjU) : 0.0f), null, 2, null), Dp.m7946constructorimpl((float) 0.8d), Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(12))), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(10)), "omega_approval_command");
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (0 << 3) & 112;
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
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 702122690, "C583@27803L10,583@27679L147:UserAskCard.kt#6dln9g");
                TextKt.m3225Text4IGK_g(impact, (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).m12739getPrimaryText0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) FontFamily.INSTANCE.getMonospace(), 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(18), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 6, 129970);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            String note = answer.getNote();
            String string = note != null ? StringsKt.trim((CharSequence) note).toString() : null;
            if (string == null) {
                string = "";
            }
            String reason = string;
            boolean z2 = reason.length() == 0;
            Icons.Filled filled = Icons.INSTANCE.getDefault();
            ImageVector add = z2 ? AddKt.getAdd(filled) : EditKt.getEdit(filled);
            $composer2.startReplaceGroup(-637952784);
            ComposerKt.sourceInformation($composer2, "*589@28020L52");
            String strStringResource = reason;
            if (strStringResource.length() == 0) {
                z = false;
                strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_cancel_with_reason, $composer2, 0);
            } else {
                z = false;
            }
            String str = strStringResource;
            $composer2.endReplaceGroup();
            boolean z3 = reason.length() > 0 ? true : z;
            $composer2.startReplaceGroup(-637948942);
            ComposerKt.sourceInformation($composer2, "CC(remember):UserAskCard.kt#9igjgp");
            boolean invalid$iv = (57344 & $dirty2) == 16384 ? true : z;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UserAskCardKt.ConfirmBody_cf5BqRc$lambda$77$lambda$76(function1);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            SecondaryRow(add, str, z3, t, (Function0) it$iv, $composer2, $dirty2 & 7168);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.ConfirmBody_cf5BqRc$lambda$78(q, answer, tint, t, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConfirmBody_cf5BqRc$lambda$77$lambda$76(Function1 $onInput) {
        $onInput.invoke(InputKind.DENY_REASON);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ChoiceRow-T042LqI, reason: not valid java name */
    private static final void m10945ChoiceRowT042LqI(final ImageVector icon, final boolean selected, final long tint, final UserAskTypography t, final Function0<Unit> function0, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed) {
        int $dirty;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-1707113245);
        ComposerKt.sourceInformation($composer2, "C(ChoiceRow)P(1,3,5:c#ui.graphics.Color,4,2)603@28379L563:UserAskCard.kt#6dln9g");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changed(selected) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changed(tint) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changed(t) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function3) ? 131072 : 65536;
        }
        int $dirty3 = $dirty2;
        if ((74899 & $dirty3) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1707113245, $dirty3, -1, "com.openminis.app.ui.chat.ChoiceRow (UserAskCard.kt:602)");
            }
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m300clickableoSLSa3U(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), 0.0f, Dp.m7946constructorimpl(7), 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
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
            int i2 = ((432 >> 6) & 112) | 6;
            RowScope $this$ChoiceRow_T042LqI_u24lambda_u2479 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 1313114433, "C612@28716L109,613@28834L102:UserAskCard.kt#6dln9g");
            $composer2.startReplaceGroup(42359125);
            ComposerKt.sourceInformation($composer2, "612@28764L10");
            long jM12748getTertiaryText0d7_KjU = selected ? tint : ChatColorsKt.getChatColors($composer2, 0).m12748getTertiaryText0d7_KjU();
            $composer2.endReplaceGroup();
            Modifier.Companion companion = Modifier.INSTANCE;
            float $this$dp$iv = t.getIcon();
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(companion, Dp.m7946constructorimpl($this$dp$iv)), jM12748getTertiaryText0d7_KjU, $composer2, ($dirty3 & 14) | 48, 0);
            Modifier modifier$iv = RowScope.weight$default($this$ChoiceRow_T042LqI_u24lambda_u2479, Modifier.INSTANCE, 1.0f, false, 2, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            int $changed$iv = (($dirty3 >> 6) & 7168) | 384;
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv2 = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            $dirty = $dirty3;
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
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            function3.invoke(RowScopeInstance.INSTANCE, $composer2, Integer.valueOf((($changed$iv >> 6) & 112) | 6));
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
        } else {
            $composer2.skipToGroupEnd();
            $dirty = $dirty3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.ChoiceRow_T042LqI$lambda$80(icon, selected, tint, t, function0, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void SecondaryRow(final ImageVector icon, final String text, final boolean filled, final UserAskTypography t, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        long jM12741getSecondaryText0d7_KjU;
        Composer $composer3 = $composer.startRestartGroup(-385730264);
        ComposerKt.sourceInformation($composer3, "C(SecondaryRow)P(1,4!1,3)619@29082L628:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(text) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(filled) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(t) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        if (($dirty & 9363) != 9362 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-385730264, $dirty, -1, "com.openminis.app.ui.chat.SecondaryRow (UserAskCard.kt:618)");
            }
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m300clickableoSLSa3U(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), 0.0f, Dp.m7946constructorimpl(7), 1, null);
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
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((432 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1379076690, "C628@29442L10,628@29418L82,629@29509L195:UserAskCard.kt#6dln9g");
            IconKt.m2682Iconww6aTOc(icon, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), $composer3, 432 | ($dirty & 14), 0);
            long tsp = getTsp(t.getSecondary());
            int iM7854getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
            if (filled) {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(2033730850);
                ComposerKt.sourceInformation($composer2, "631@29641L10");
                jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer2, 0).m12739getPrimaryText0d7_KjU();
            } else {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(2033731748);
                ComposerKt.sourceInformation($composer2, "631@29669L10");
                jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU();
            }
            $composer2.endReplaceGroup();
            Composer $composer4 = $composer2;
            TextKt.m3225Text4IGK_g(text, (Modifier) null, jM12741getSecondaryText0d7_KjU, tsp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ8, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, ($dirty >> 3) & 14, 3120, 120818);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.SecondaryRow$lambda$82(icon, text, filled, t, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x034e A[LOOP:0: B:91:0x0319->B:102:0x034e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:133:0x034c A[SYNTHETIC] */
    /* JADX INFO: renamed from: ActionBar-FHprtrg, reason: not valid java name */
    private static final void m10942ActionBarFHprtrg(final PendingAsk ask, final int index, final UserAskQuestion q, final UserAskAnswer answer, final long tint, final UserAskTypography t, final Function1<? super Boolean, Unit> function1, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        boolean last;
        Iterator it;
        int $changed$iv;
        int it2;
        Composer $composer2 = $composer.startRestartGroup(958624377);
        ComposerKt.sourceInformation($composer2, "C(ActionBar)P(1,2,4!1,6:c#ui.graphics.Color,5)647@30028L191:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(ask) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(index) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(q) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(answer) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changed(tint) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changed(t) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 1048576 : 524288;
        }
        int $dirty2 = $dirty;
        if ((599187 & $dirty2) != 599186 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(958624377, $dirty2, -1, "com.openminis.app.ui.chat.ActionBar (UserAskCard.kt:645)");
            }
            final boolean showsPrevious = PendingAsk.INSTANCE.showsPrevious(index);
            final Function3 previous = ComposableLambdaKt.rememberComposableLambda(1565395489, true, new UserAskCardKt$ActionBar$previous$1(tint, t, ask, index), $composer2, 54);
            switch (WhenMappings.$EnumSwitchMapping$1[q.getType().ordinal()]) {
                case 1:
                    $composer2.startReplaceGroup(-1638569755);
                    ComposerKt.sourceInformation($composer2, "653@30279L602");
                    Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv = (54 << 3) & 112;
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
                    int $changed$iv2 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i = ((54 >> 6) & 112) | 6;
                    RowScope $this$ActionBar_FHprtrg_u24lambda_u2486 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, -2142162615, "C657@30557L78,659@30760L111,656@30526L345:UserAskCard.kt#6dln9g");
                    $composer2.startReplaceGroup(2009107514);
                    ComposerKt.sourceInformation($composer2, "654@30394L29");
                    if (showsPrevious) {
                        previous.invoke(RowScope.weight$default($this$ActionBar_FHprtrg_u24lambda_u2486, Modifier.INSTANCE, 1.0f, false, 2, null), $composer2, 48);
                    }
                    $composer2.endReplaceGroup();
                    Iterable $this$none$iv = CollectionsKt.getIndices(ask.getQuestions());
                    if (($this$none$iv instanceof Collection) && ((Collection) $this$none$iv).isEmpty()) {
                        last = true;
                    } else {
                        Iterator it3 = $this$none$iv.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                int element$iv = ((IntIterator) it3).nextInt();
                                Iterable $this$none$iv2 = $this$none$iv;
                                if (element$iv != index) {
                                    it = it3;
                                    $changed$iv = $changed$iv2;
                                    it2 = ask.getSubmitted().contains(Integer.valueOf(element$iv)) ? 0 : 1;
                                    if (it2 != 0) {
                                        last = false;
                                    } else {
                                        it3 = it;
                                        $this$none$iv = $this$none$iv2;
                                        $changed$iv2 = $changed$iv;
                                    }
                                } else {
                                    it = it3;
                                    $changed$iv = $changed$iv2;
                                }
                                if (it2 != 0) {
                                    last = false;
                                } else {
                                    it3 = it;
                                    $this$none$iv = $this$none$iv2;
                                    $changed$iv2 = $changed$iv;
                                }
                            } else {
                                last = true;
                            }
                        }
                    }
                    String strStringResource = StringResources_androidKt.stringResource(last ? R.string.user_ask_submit : R.string.user_ask_next, $composer2, 0);
                    boolean zIsComplete = answer.isComplete(q);
                    Modifier modifierWeight$default = RowScope.weight$default($this$ActionBar_FHprtrg_u24lambda_u2486, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer2.startReplaceGroup(2009119897);
                    ComposerKt.sourceInformation($composer2, "CC(remember):UserAskCard.kt#9igjgp");
                    boolean invalid$iv = $composer2.changedInstance(ask) | (($dirty2 & 112) == 32) | (($dirty2 & 3670016) == 1048576);
                    Object it$iv = $composer2.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return UserAskCardKt.ActionBar_FHprtrg$lambda$86$lambda$85$lambda$84(ask, index, function1);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer2.endReplaceGroup();
                    m10943CapsuleButtonoC9nPe0(strStringResource, tint, true, t, modifierWeight$default, zIsComplete, (Function0) it$iv, $composer2, (($dirty2 >> 9) & 112) | 384 | (($dirty2 >> 6) & 7168), 0);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceGroup();
                    break;
                case 2:
                    $composer2.startReplaceGroup(744644974);
                    ComposerKt.sourceInformation($composer2, "668@31249L7,669@31306L462,676@31817L460,683@32334L1210,683@32290L1254");
                    ProvidableCompositionLocal<HapticFeedback> localHapticFeedback = CompositionLocalsKt.getLocalHapticFeedback();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(localHapticFeedback);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    HapticFeedback hap = (HapticFeedback) objConsume;
                    final Function2 cancel = ComposableLambdaKt.rememberComposableLambda(915016014, true, new UserAskCardKt$ActionBar$cancel$1(t, hap, ask, index, answer, function1), $composer2, 54);
                    final Function2 allow = ComposableLambdaKt.rememberComposableLambda(-1775050709, true, new UserAskCardKt$ActionBar$allow$1(tint, t, hap, ask, index, function1, q), $composer2, 54);
                    BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1997885840, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt$ActionBar$2
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer, Integer num) {
                            invoke(boxWithConstraintsScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer $composer3, int $changed2) {
                            Function0<ComposeUiNode> function2;
                            Function0<ComposeUiNode> function3;
                            Function0<ComposeUiNode> function4;
                            Function0<ComposeUiNode> function5;
                            Function0<ComposeUiNode> function6;
                            Function0<ComposeUiNode> function7;
                            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                            ComposerKt.sourceInformation($composer3, "C:UserAskCard.kt#6dln9g");
                            int $dirty3 = $changed2;
                            if (($changed2 & 6) == 0) {
                                $dirty3 |= $composer3.changed(BoxWithConstraints) ? 4 : 2;
                            }
                            if (($dirty3 & 19) != 18 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1997885840, $dirty3, -1, "com.openminis.app.ui.chat.ActionBar.<anonymous> (UserAskCard.kt:684)");
                                }
                                if (!showsPrevious) {
                                    $composer3.startReplaceGroup(-2140188660);
                                    ComposerKt.sourceInformation($composer3, "685@32394L228");
                                    Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                                    Function2<Composer, Integer, Unit> function8 = cancel;
                                    Function2<Composer, Integer, Unit> function9 = allow;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                    int $changed$iv$iv2 = (54 << 3) & 112;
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
                                        function5 = constructor2;
                                        $composer3.createNode(function5);
                                    } else {
                                        function5 = constructor2;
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
                                    int i2 = ($changed$iv$iv$iv2 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    int i3 = ((54 >> 6) & 112) | 6;
                                    RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1117634584, "C686@32502L37,687@32564L36:UserAskCard.kt#6dln9g");
                                    Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                    MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                    int $changed$iv$iv3 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
                                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function6 = constructor3;
                                        $composer3.createNode(function6);
                                    } else {
                                        function6 = constructor3;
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
                                    int i4 = ($changed$iv$iv$iv3 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    int i5 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1803641139, "C686@32529L8:UserAskCard.kt#6dln9g");
                                    function8.invoke($composer3, 6);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                    Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                                    MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                                    int $changed$iv$iv4 = (0 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                    CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv4);
                                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function7 = constructor4;
                                        $composer3.createNode(function7);
                                    } else {
                                        function7 = constructor4;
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
                                    int i6 = ($changed$iv$iv$iv4 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                                    int i7 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1803702612, "C687@32591L7:UserAskCard.kt#6dln9g");
                                    function9.invoke($composer3, 6);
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
                                    $composer3.endReplaceGroup();
                                } else if (Dp.m7945compareTo0680j_4(BoxWithConstraints.mo723getMaxWidthD9Ej5fM(), Dp.m7946constructorimpl(300)) >= 0) {
                                    $composer3.startReplaceGroup(-2139889851);
                                    ComposerKt.sourceInformation($composer3, "690@32692L331");
                                    Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                                    Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                                    boolean z = showsPrevious;
                                    Function3<Modifier, Composer, Integer, Unit> function10 = previous;
                                    Function2<Composer, Integer, Unit> function11 = cancel;
                                    Function2<Composer, Integer, Unit> function12 = allow;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                    int $changed$iv$iv5 = (438 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                    CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
                                    Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function4 = constructor5;
                                        $composer3.createNode(function4);
                                    } else {
                                        function4 = constructor5;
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
                                    int i8 = ($changed$iv$iv$iv5 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    int i9 = ((438 >> 6) & 112) | 6;
                                    RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1117978560, "C692@32909L27,693@32961L8,694@32994L7:UserAskCard.kt#6dln9g");
                                    $composer3.startReplaceGroup(-1487956946);
                                    ComposerKt.sourceInformation($composer3, "691@32866L18");
                                    if (z) {
                                        function10.invoke(Modifier.INSTANCE, $composer3, 54);
                                    }
                                    $composer3.endReplaceGroup();
                                    SpacerKt.Spacer(RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null), $composer3, 0);
                                    function11.invoke($composer3, 6);
                                    function12.invoke($composer3, 6);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endReplaceGroup();
                                } else {
                                    $composer3.startReplaceGroup(-2139512395);
                                    ComposerKt.sourceInformation($composer3, "698@33167L345");
                                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(12));
                                    Function3<Modifier, Composer, Integer, Unit> function13 = previous;
                                    Function2<Composer, Integer, Unit> function14 = cancel;
                                    Function2<Composer, Integer, Unit> function15 = allow;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                    Modifier modifier$iv5 = Modifier.INSTANCE;
                                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                                    int $changed$iv$iv6 = (48 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                    CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer3, modifier$iv5);
                                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function2 = constructor6;
                                        $composer3.createNode(function2);
                                    } else {
                                        function2 = constructor6;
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
                                    int i10 = ($changed$iv$iv$iv6 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    int i11 = ((48 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1118381963, "C699@33251L196,703@33472L18:UserAskCard.kt#6dln9g");
                                    Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.m695spacedByD5KLDUw(Dp.m7946constructorimpl(8), Alignment.INSTANCE.getEnd());
                                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                                    int $changed$iv$iv7 = (54 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                                    CompositionLocalMap localMap$iv$iv7 = $composer3.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer3, modifier$iv6);
                                    Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        function3 = constructor7;
                                        $composer3.createNode(function3);
                                    } else {
                                        function3 = constructor7;
                                        $composer3.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.m4522constructorimpl($composer3);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv7.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                                        $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
                                        $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash7);
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv7, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i12 = ($changed$iv$iv$iv7 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                    int i13 = ((54 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 1804483471, "C700@33377L8,701@33414L7:UserAskCard.kt#6dln9g");
                                    function14.invoke($composer3, 6);
                                    function15.invoke($composer3, 6);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    function13.invoke(Modifier.INSTANCE, $composer3, 54);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endNode();
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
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
                    }, $composer2, 54), $composer2, 3078, 6);
                    $composer2.endReplaceGroup();
                    break;
                default:
                    $composer2.startReplaceGroup(-1638568781);
                    $composer2.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.ActionBar_FHprtrg$lambda$87(ask, index, q, answer, tint, t, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ActionBar_FHprtrg$lambda$86$lambda$85$lambda$84(PendingAsk $ask, int $index, Function1 $onTap) throws Throwable {
        UserAskCenter.INSTANCE.submitQuestion($ask.getRequestId(), $index);
        $onTap.invoke(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: CapsuleButton-oC9nPe0, reason: not valid java name */
    public static final void m10943CapsuleButtonoC9nPe0(final String label, final long tint, final boolean primary, final UserAskTypography t, Modifier modifier, boolean enabled, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean enabled2;
        float f;
        Modifier modifier3;
        Function0<ComposeUiNode> function1;
        long jM5201copywmQWz5c;
        Composer $composer2 = $composer.startRestartGroup(948907157);
        ComposerKt.sourceInformation($composer2, "C(CapsuleButton)P(1,6:c#ui.graphics.Color,4,5,2)721@33784L715:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(label) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(tint) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(primary) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(t) ? 2048 : 1024;
        }
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= CpioConstants.C_ISBLK;
            modifier2 = modifier;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 32;
        if (i3 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            enabled2 = enabled;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            enabled2 = enabled;
            $dirty |= $composer2.changed(enabled2) ? 131072 : 65536;
        } else {
            enabled2 = enabled;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 1048576 : 524288;
        }
        if (($dirty & 599187) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            boolean enabled3 = i3 != 0 ? true : enabled2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(948907157, $dirty, -1, "com.openminis.app.ui.chat.CapsuleButton (UserAskCard.kt:720)");
            }
            Modifier modifierClip = ClipKt.clip(SizeKt.m875heightInVpY3zN4$default(SizeKt.m894widthInVpY3zN4$default(modifier4, Dp.m7946constructorimpl(72), 0.0f, 2, null), UserAskTypography.INSTANCE.m10963getMIN_TAP_HEIGHTD9Ej5fM(), 0.0f, 2, null), RoundedCornerShapeKt.RoundedCornerShape(50));
            if (primary) {
                f = enabled3 ? 1.0f : 0.4f;
            } else {
                f = enabled3 ? 0.14f : 0.06f;
            }
            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f), null, 2, null), (15 & 1) != 0 ? true : enabled3, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(16), 0.0f, 2, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            modifier3 = modifier4;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i5 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1202840118, "C731@34256L237:UserAskCard.kt#6dln9g");
            long tsp = getTsp(t.getButton());
            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
            int iM7854getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
            if (primary) {
                jM5201copywmQWz5c = Color.INSTANCE.m5240getWhite0d7_KjU();
            } else {
                jM5201copywmQWz5c = Color.m5201copywmQWz5c(tint, (14 & 1) != 0 ? Color.m5205getAlphaimpl(tint) : enabled3 ? 1.0f : 0.4f, (14 & 2) != 0 ? Color.m5209getRedimpl(tint) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(tint) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(tint) : 0.0f);
            }
            TextKt.m3225Text4IGK_g(label, (Modifier) null, jM5201copywmQWz5c, tsp, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, ($dirty & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 3120, 120786);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            enabled2 = enabled3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final boolean z = enabled2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.CapsuleButton_oC9nPe0$lambda$89(label, tint, primary, t, modifier5, z, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void InputDialog(final InputKind kind, final String question, final String initial, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function2, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(1774110772);
        ComposerKt.sourceInformation($composer2, "C(InputDialog)P(1,5!2,4)747@34713L36,781@36164L91,782@36281L86,750@34821L84,751@34922L1216,748@34754L1620:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(kind) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(question) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(initial) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1774110772, $dirty2, -1, "com.openminis.app.ui.chat.InputDialog (UserAskCard.kt:746)");
            }
            $composer2.startReplaceGroup(-115940380);
            ComposerKt.sourceInformation($composer2, "CC(remember):UserAskCard.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(initial, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState text$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0(function0, ComposableLambdaKt.rememberComposableLambda(1619843196, true, new AnonymousClass1(function2, text$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(2046397694, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt.InputDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C782@36283L82:UserAskCard.kt#6dln9g");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2046397694, $changed2, -1, "com.openminis.app.ui.chat.InputDialog.<anonymous> (UserAskCard.kt:782)");
                    }
                    ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$UserAskCardKt.INSTANCE.m10642getLambda2$app_githubDebug(), $composer3, LZMA2Options.DICT_SIZE_MAX, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-1822015104, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt.InputDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C750@34823L80:UserAskCard.kt#6dln9g");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1822015104, $changed2, -1, "com.openminis.app.ui.chat.InputDialog.<anonymous> (UserAskCard.kt:750)");
                    }
                    int iM7854getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8();
                    TextKt.m3225Text4IGK_g(question, (Modifier) null, 0L, TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, iM7854getEllipsisgIe3tQ8, false, 3, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 3120, 120822);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(538745793, true, new AnonymousClass4(function1, text$delegate, kind), $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 15) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.InputDialog$lambda$93(kind, question, initial, function1, function2, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InputDialog$lambda$91(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InputDialog$lambda$92(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.UserAskCardKt$InputDialog$4, reason: invalid class name */
    /* JADX INFO: compiled from: UserAskCard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ InputKind $kind;
        final /* synthetic */ Function1<String, Unit> $onChange;
        final /* synthetic */ MutableState<String> $text$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(Function1<? super String, Unit> function1, MutableState<String> mutableState, InputKind inputKind) {
            this.$onChange = function1;
            this.$text$delegate = mutableState;
            this.$kind = inputKind;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            ComposerKt.sourceInformation($composer, "C752@34936L1192:UserAskCard.kt#6dln9g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(538745793, $changed, -1, "com.openminis.app.ui.chat.InputDialog.<anonymous> (UserAskCard.kt:752)");
                }
                final Function1<String, Unit> function1 = this.$onChange;
                final MutableState<String> mutableState = this.$text$delegate;
                final InputKind inputKind = this.$kind;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $i$f$Column = $changed$iv$iv << 6;
                int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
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
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                int i2 = ((0 >> 6) & 112) | 6;
                ColumnScope $this$invoke_u24lambda_u242 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -1904151772, "C755@35050L133,759@35219L487,753@34961L888,776@35990L10,774@35866L248:UserAskCard.kt#6dln9g");
                String strInputDialog$lambda$91 = UserAskCardKt.InputDialog$lambda$91(mutableState);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer.startReplaceGroup(1878240227);
                ComposerKt.sourceInformation($composer, "CC(remember):UserAskCard.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function1);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$InputDialog$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return UserAskCardKt.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(function1, mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strInputDialog$lambda$91, (Function1<? super String, Unit>) it$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1825710864, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt$InputDialog$4$1$2

                    /* JADX INFO: compiled from: UserAskCard.kt */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[InputKind.values().length];
                            try {
                                iArr[InputKind.OTHER.ordinal()] = 1;
                            } catch (NoSuchFieldError e) {
                            }
                            try {
                                iArr[InputKind.NOTE.ordinal()] = 2;
                            } catch (NoSuchFieldError e2) {
                            }
                            try {
                                iArr[InputKind.DENY_REASON.ordinal()] = 3;
                            } catch (NoSuchFieldError e3) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        int i3;
                        ComposerKt.sourceInformation($composer2, "C761@35279L378,760@35245L439:UserAskCard.kt#6dln9g");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1825710864, $changed2, -1, "com.openminis.app.ui.chat.InputDialog.<anonymous>.<anonymous>.<anonymous> (UserAskCard.kt:760)");
                            }
                            switch (WhenMappings.$EnumSwitchMapping$0[inputKind.ordinal()]) {
                                case 1:
                                    i3 = R.string.user_ask_your_answer;
                                    break;
                                case 2:
                                    i3 = R.string.user_ask_add_note;
                                    break;
                                case 3:
                                    i3 = R.string.user_ask_reason;
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i3, $composer2, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 8, 3, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 12583296, 905969664, 0, 7602040);
                TextKt.m3225Text4IGK_g(UserAskCardKt.InputDialog$lambda$91(mutableState).length() + "/1000", PaddingKt.m839paddingqDBjuR0$default($this$invoke_u24lambda_u242.align(Modifier.INSTANCE, Alignment.INSTANCE.getEnd()), 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null), ChatColorsKt.getChatColors($composer, 0).m12748getTertiaryText0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131056);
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onChange, MutableState $text$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            UserAskCardKt.InputDialog$lambda$92($text$delegate, StringsKt.take(it, 1000));
            $onChange.invoke(UserAskCardKt.InputDialog$lambda$91($text$delegate));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.UserAskCardKt$InputDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserAskCard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ Function1<String, Unit> $onDone;
        final /* synthetic */ MutableState<String> $text$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super String, Unit> function1, MutableState<String> mutableState) {
            this.$onDone = function1;
            this.$text$delegate = mutableState;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Function1 $onDone, MutableState $text$delegate) {
            $onDone.invoke(UserAskCardKt.InputDialog$lambda$91($text$delegate));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C781@36187L16,781@36166L87:UserAskCard.kt#6dln9g");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1619843196, $changed, -1, "com.openminis.app.ui.chat.InputDialog.<anonymous> (UserAskCard.kt:781)");
            }
            $composer.startReplaceGroup(-411242993);
            ComposerKt.sourceInformation($composer, "CC(remember):UserAskCard.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$onDone);
            final Function1<String, Unit> function1 = this.$onDone;
            final MutableState<String> mutableState = this.$text$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$InputDialog$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UserAskCardKt.AnonymousClass1.invoke$lambda$1$lambda$0(function1, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$UserAskCardKt.INSTANCE.m10641getLambda1$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final String shortStatus(UserAskResultStatus s, Composer $composer, int $changed) {
        int i;
        $composer.startReplaceGroup(-1256132244);
        ComposerKt.sourceInformation($composer, "C(shortStatus)813@37862L552:UserAskCard.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1256132244, $changed, -1, "com.openminis.app.ui.chat.shortStatus (UserAskCard.kt:813)");
        }
        switch (WhenMappings.$EnumSwitchMapping$3[s.ordinal()]) {
            case 1:
            case 2:
                i = R.string.user_ask_answered;
                break;
            case 3:
                i = R.string.user_ask_left_to_minis;
                break;
            case 4:
                i = R.string.user_ask_allowed_once;
                break;
            case 5:
                i = R.string.user_ask_cancelled;
                break;
            case 6:
                i = R.string.user_ask_timed_out;
                break;
            case 7:
                i = R.string.user_ask_skipped;
                break;
            case 8:
                i = R.string.user_ask_could_not_ask;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String strStringResource = StringResources_androidKt.stringResource(i, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String summaryLine(UserAskResolver.Parsed r, Composer $composer, int $changed) {
        String strStringResource;
        $composer.startReplaceGroup(-1910074316);
        ComposerKt.sourceInformation($composer, "C(summaryLine):UserAskCard.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1910074316, $changed, -1, "com.openminis.app.ui.chat.summaryLine (UserAskCard.kt:826)");
        }
        String a = CollectionsKt.joinToString$default(r.getAnswer(), ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null);
        switch (WhenMappings.$EnumSwitchMapping$3[r.getStatus().ordinal()]) {
            case 1:
                $composer.startReplaceGroup(-1019298123);
                ComposerKt.sourceInformation($composer, "829@38598L45");
                strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_selected, new Object[]{a}, $composer, 0);
                $composer.endReplaceGroup();
                break;
            case 2:
                $composer.startReplaceGroup(-1019295462);
                ComposerKt.sourceInformation($composer, "830@38681L50");
                strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_answered_with, new Object[]{a}, $composer, 0);
                $composer.endReplaceGroup();
                break;
            default:
                $composer.startReplaceGroup(-1019293347);
                ComposerKt.sourceInformation($composer, "831@38748L21");
                strStringResource = shortStatus(r.getStatus(), $composer, 0);
                $composer.endReplaceGroup();
                break;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0116  */
    private static final void UserAskResolvedCard(final String blockId, final List<UserAskQuestion> list, final List<UserAskResolver.Parsed> list2, final UserAskAnswerSource source, final UserAskDismissReason dismissReason, final UserAskTypography t, Composer $composer, final int $changed) {
        boolean z;
        boolean z2;
        boolean z3;
        final ImageVector glyph;
        String strStringResource;
        String str;
        Composer $composer2;
        boolean z4;
        Composer $composer3 = $composer.startRestartGroup(2068467139);
        ComposerKt.sourceInformation($composer3, "C(UserAskResolvedCard)P(!1,2,3,4)844@39078L25,844@39052L51,868@40703L47,875@41169L7,876@41194L32,877@41243L24,882@41441L90,883@41589L22,880@41328L57,884@41628L87,902@42625L1356,878@41272L2709:UserAskCard.kt#6dln9g");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(blockId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(list2) ? 256 : 128;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changed(dismissReason) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changed(t) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((73875 & $dirty2) == 73874 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2068467139, $dirty2, -1, "com.openminis.app.ui.chat.UserAskResolvedCard (UserAskCard.kt:843)");
            }
            Object[] objArr = {blockId};
            $composer3.startReplaceGroup(-2073534019);
            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UserAskCardKt.UserAskResolvedCard$lambda$95$lambda$94();
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            final MutableState expanded$delegate = (MutableState) RememberSaveableKt.rememberSaveable(objArr, (Function0) it$iv, $composer3, 48);
            if (dismissReason == null) {
                if (!list2.isEmpty()) {
                    List<UserAskResolver.Parsed> $this$all$iv = list2;
                    if (!($this$all$iv instanceof Collection) || !$this$all$iv.isEmpty()) {
                        Iterator it = $this$all$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z4 = true;
                                break;
                            }
                            Object element$iv = it.next();
                            UserAskResolver.Parsed it2 = (UserAskResolver.Parsed) element$iv;
                            if (!(it2.getStatus() == UserAskResultStatus.DISMISSED)) {
                                z4 = false;
                                break;
                            }
                        }
                    } else {
                        z4 = true;
                    }
                    z = z4;
                }
            }
            boolean allDismissed = z;
            UserAskTint userAskTint = UserAskTint.INSTANCE;
            long tint = allDismissed ? userAskTint.m10961getMuted0d7_KjU() : userAskTint.m10958forQuestionvNxB06k((UserAskQuestion) CollectionsKt.firstOrNull((List) list));
            List<UserAskResolver.Parsed> $this$any$iv = list2;
            int $i$f$any = 0;
            if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
                Iterator it3 = $this$any$iv.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = false;
                        break;
                    }
                    Object element$iv2 = it3.next();
                    UserAskResolver.Parsed it4 = (UserAskResolver.Parsed) element$iv2;
                    Iterable $this$any$iv2 = $this$any$iv;
                    int $i$f$any2 = $i$f$any;
                    if (it4.getStatus() == UserAskResultStatus.TIMEOUT) {
                        z2 = true;
                        break;
                    } else {
                        $this$any$iv = $this$any$iv2;
                        $i$f$any = $i$f$any2;
                    }
                }
            } else {
                z2 = false;
            }
            boolean anyTimeout = z2;
            List<UserAskResolver.Parsed> $this$any$iv3 = list2;
            int $i$f$any3 = 0;
            if (!($this$any$iv3 instanceof Collection) || !$this$any$iv3.isEmpty()) {
                Iterator it5 = $this$any$iv3.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z3 = false;
                        break;
                    }
                    Object element$iv3 = it5.next();
                    UserAskResolver.Parsed it6 = (UserAskResolver.Parsed) element$iv3;
                    Iterable $this$any$iv4 = $this$any$iv3;
                    int $i$f$any4 = $i$f$any3;
                    if (it6.getStatus() == UserAskResultStatus.DENIED) {
                        z3 = true;
                        break;
                    } else {
                        $this$any$iv3 = $this$any$iv4;
                        $i$f$any3 = $i$f$any4;
                    }
                }
            } else {
                z3 = false;
            }
            boolean anyDenied = z3;
            if (allDismissed) {
                glyph = CloseKt.getClose(Icons.INSTANCE.getDefault());
            } else if (anyTimeout) {
                glyph = TimerKt.getTimer(Icons.INSTANCE.getDefault());
            } else {
                glyph = anyDenied ? CloseKt.getClose(Icons.INSTANCE.getDefault()) : DoneKt.getDone(Icons.INSTANCE.getDefault());
            }
            $composer3.startReplaceGroup(-2073513764);
            ComposerKt.sourceInformation($composer3, "855@39763L10");
            long statusColor = (dismissReason != null || anyTimeout || anyDenied) ? ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU() : tint;
            $composer3.endReplaceGroup();
            switch (dismissReason == null ? -1 : WhenMappings.$EnumSwitchMapping$4[dismissReason.ordinal()]) {
                case -1:
                    $composer3.startReplaceGroup(-2073493442);
                    ComposerKt.sourceInformation($composer3, "");
                    if (list2.size() > 1) {
                        $composer3.startReplaceGroup(-2073492369);
                        ComposerKt.sourceInformation($composer3, "863@40377L107");
                        strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_n_of_m_answered, new Object[]{Integer.valueOf(UserAskResolvedText.INSTANCE.answeredCount(list2)), Integer.valueOf(list2.size())}, $composer3, 0);
                        $composer3.endReplaceGroup();
                    } else if (list2.size() == 1) {
                        $composer3.startReplaceGroup(-2073487934);
                        ComposerKt.sourceInformation($composer3, "864@40518L30");
                        strStringResource = shortStatus(list2.get(0).getStatus(), $composer3, 0);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(-2073486291);
                        ComposerKt.sourceInformation($composer3, "865@40569L41");
                        strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_skipped, $composer3, 0);
                        $composer3.endReplaceGroup();
                    }
                    $composer3.endReplaceGroup();
                    str = strStringResource;
                    break;
                case 0:
                default:
                    $composer3.startReplaceGroup(-2073506735);
                    $composer3.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
                case 1:
                    $composer3.startReplaceGroup(-2073504775);
                    ComposerKt.sourceInformation($composer3, "858@39991L53");
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.user_ask_replaced_by_message, $composer3, 0);
                    $composer3.endReplaceGroup();
                    str = strStringResource2;
                    break;
                case 2:
                    $composer3.startReplaceGroup(-2073501779);
                    ComposerKt.sourceInformation($composer3, "859@40085L41");
                    String strStringResource3 = StringResources_androidKt.stringResource(R.string.user_ask_stopped, $composer3, 0);
                    $composer3.endReplaceGroup();
                    str = strStringResource3;
                    break;
                case 3:
                    $composer3.startReplaceGroup(-2073498867);
                    ComposerKt.sourceInformation($composer3, "860@40176L41");
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.user_ask_skipped, $composer3, 0);
                    $composer3.endReplaceGroup();
                    str = strStringResource4;
                    break;
                case 4:
                    $composer3.startReplaceGroup(-2073495849);
                    ComposerKt.sourceInformation($composer3, "861@40270L51");
                    String strStringResource5 = StringResources_androidKt.stringResource(R.string.user_ask_replaced_by_newer, $composer3, 0);
                    $composer3.endReplaceGroup();
                    str = strStringResource5;
                    break;
            }
            final long statusColor2 = statusColor;
            final long statusColor3 = tint;
            final String digest = UserAskResolvedText.INSTANCE.digest(list2, dismissReason != null, StringResources_androidKt.stringResource(R.string.user_ask_left_to_minis, $composer3, 0));
            UserAskQuestion userAskQuestion = (UserAskQuestion) CollectionsKt.firstOrNull((List) list);
            final boolean isConfirm = (userAskQuestion != null ? userAskQuestion.getType() : null) == UserAskQuestionType.CONFIRM;
            ProvidableCompositionLocal<ChatToggleAnchor> localChatToggleAnchor = ToggleAnchorKt.getLocalChatToggleAnchor();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localChatToggleAnchor);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final ChatToggleAnchor anchor = (ChatToggleAnchor) objConsume;
            $composer3.startReplaceGroup(-2073466300);
            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
            Object value$iv2 = $composer3.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new TopAnchoredResize(0L, 1, null);
                $composer3.updateRememberedValue(value$iv2);
            }
            final TopAnchoredResize resize = (TopAnchoredResize) value$iv2;
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object value$iv$iv = $composer3.rememberedValue();
            if (value$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
            }
            final CoroutineScope scope = (CoroutineScope) value$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            String strStringResource6 = StringResources_androidKt.stringResource(UserAskResolvedCard$lambda$96(expanded$delegate) ? R.string.user_ask_show_less : R.string.user_ask_show_more, $composer3, 0);
            Modifier modifier = resize.getModifier();
            $composer3.startReplaceGroup(-2073453670);
            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(resize);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UserAskCardKt.UserAskResolvedCard$lambda$103$lambda$102(resize, (LayoutCoordinates) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv2 = value$iv3;
            }
            $composer3.endReplaceGroup();
            Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier, (Function1) it$iv2);
            $composer3.startReplaceGroup(-2073448200);
            ComposerKt.sourceInformation($composer3, "886@41772L835");
            ComposableLambda composableLambdaRememberComposableLambda = !UserAskResolvedCard$lambda$96(expanded$delegate) ? null : ComposableLambdaKt.rememberComposableLambda(-1352276562, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt.UserAskResolvedCard.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX WARN: Code duplicated, block: B:64:0x0364  */
                public final void invoke(ColumnScope TaskCardFrame, Composer $composer4, int $changed2) {
                    Function0<ComposeUiNode> function0;
                    Function0<ComposeUiNode> function1;
                    List<UserAskResolver.Parsed> list3;
                    String str2;
                    Intrinsics.checkNotNullParameter(TaskCardFrame, "$this$TaskCardFrame");
                    ComposerKt.sourceInformation($composer4, "C887@41790L803:UserAskCard.kt#6dln9g");
                    if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1352276562, $changed2, -1, "com.openminis.app.ui.chat.UserAskResolvedCard.<anonymous> (UserAskCard.kt:887)");
                    }
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                    Iterable iterable = list;
                    UserAskTypography userAskTypography = t;
                    List<UserAskResolver.Parsed> list4 = list2;
                    int $changed$iv = 48;
                    String str3 = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv = Modifier.INSTANCE;
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv = (48 << 3) & 112;
                    String str4 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                    String str5 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function0 = constructor;
                        $composer4.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i = ($changed$iv$iv$iv >> 6) & 14;
                    int i2 = 0;
                    String str6 = "C89@4557L9:Column.kt#2w3rfo";
                    ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i3 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1575778881, "C:UserAskCard.kt#6dln9g");
                    $composer4.startReplaceGroup(919000058);
                    ComposerKt.sourceInformation($composer4, "*889@41928L625");
                    Iterable $this$forEachIndexed$iv = iterable;
                    int $i$f$forEachIndexed = 0;
                    int i4 = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        int index$iv = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        UserAskQuestion q = (UserAskQuestion) item$iv;
                        Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                        int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                        int $changed$iv2 = $changed$iv;
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(2));
                        ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, str3);
                        Modifier modifier$iv2 = Modifier.INSTANCE;
                        int i5 = i2;
                        MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, Alignment.INSTANCE.getStart(), $composer4, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv2 = (48 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, str4);
                        int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        String str7 = str4;
                        CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
                        String str8 = str3;
                        Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                        Alignment.Horizontal horizontalAlignment$iv2 = horizontalAlignment$iv;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, str5);
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function1 = constructor2;
                            $composer4.createNode(function1);
                        } else {
                            function1 = constructor2;
                            $composer4.useNode();
                        }
                        String str9 = str5;
                        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                        int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, str6);
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        int i7 = ((48 >> 6) & 112) | 6;
                        String str10 = str6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1177248701, "C890@42096L10,890@42015L106:UserAskCard.kt#6dln9g");
                        TextKt.m3225Text4IGK_g(q.getQuestion(), (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), UserAskCardKt.getTsp(RangesKt.coerceAtLeast(userAskTypography.getSecondary() - 1.5f, 12.0f)), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131058);
                        UserAskResolver.Parsed r = (UserAskResolver.Parsed) CollectionsKt.getOrNull(list4, i4);
                        $composer4.startReplaceGroup(654765763);
                        ComposerKt.sourceInformation($composer4, "*893@42257L14,894@42440L10,892@42215L282");
                        if (r == null) {
                            list3 = list4;
                        } else {
                            String strSummaryLine = UserAskCardKt.summaryLine(r, $composer4, 0);
                            String it7 = r.getNote();
                            if (it7 == null) {
                                list3 = list4;
                                str2 = "";
                            } else {
                                if (!Boolean.valueOf(it7.length() > 0).booleanValue()) {
                                    it7 = null;
                                }
                                if (it7 != null) {
                                    list3 = list4;
                                    str2 = ScheduledTaskDetailModel.CARD_SEPARATOR + it7;
                                    if (str2 == null) {
                                    }
                                } else {
                                    list3 = list4;
                                }
                                str2 = "";
                            }
                            TextKt.m3225Text4IGK_g(strSummaryLine + str2, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12739getPrimaryText0d7_KjU(), UserAskCardKt.getTsp(userAskTypography.getSecondary()), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 131026);
                        }
                        $composer4.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        i4 = index$iv;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                        $i$f$forEachIndexed = $i$f$forEachIndexed2;
                        $changed$iv = $changed$iv2;
                        str3 = str8;
                        i2 = i5;
                        str4 = str7;
                        str5 = str9;
                        horizontalAlignment$iv = horizontalAlignment$iv2;
                        str6 = str10;
                        list4 = list3;
                    }
                    $composer4.endReplaceGroup();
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
            }, $composer3, 54);
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-2073461987);
            ComposerKt.sourceInformation($composer3, "CC(remember):UserAskCard.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(resize) | $composer3.changedInstance(scope) | $composer3.changedInstance(anchor) | $composer3.changed(expanded$delegate);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UserAskCardKt.UserAskResolvedCard$lambda$106$lambda$105(resize, scope, anchor, expanded$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            $composer3.endReplaceGroup();
            final String status = str;
            $composer2 = $composer3;
            TaskCardFrameKt.m10894TaskCardFrameAnklqjM(statusColor3, (Function0) it$iv3, strStringResource6, modifierOnGloballyPositioned, true, ComposableLambdaKt.rememberComposableLambda(2059277019, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt.UserAskResolvedCard.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C884@41630L83:UserAskCard.kt#6dln9g");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2059277019, $changed2, -1, "com.openminis.app.ui.chat.UserAskResolvedCard.<anonymous> (UserAskCard.kt:884)");
                    }
                    IconKt.m2682Iconww6aTOc(glyph, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, TaskCardMetrics.INSTANCE.m10907getIconGlyphD9Ej5fM()), statusColor3, $composer4, 432, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer3, 54), null, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(-1350567634, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt.UserAskResolvedCard.5
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope TaskCardFrame, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(TaskCardFrame, "$this$TaskCardFrame");
                    ComposerKt.sourceInformation($composer4, "C903@42652L596,903@42635L613,916@43275L700,916@43257L718:UserAskCard.kt#6dln9g");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1350567634, $changed2, -1, "com.openminis.app.ui.chat.UserAskResolvedCard.<anonymous> (UserAskCard.kt:903)");
                        }
                        final List<UserAskQuestion> list3 = list;
                        final boolean z5 = isConfirm;
                        final long j = statusColor3;
                        TaskCardFrameKt.TaskCardTitleRow(ComposableLambdaKt.rememberComposableLambda(544401178, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt.UserAskResolvedCard.5.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: Code duplicated, block: B:21:0x0067  */
                            public final void invoke(RowScope TaskCardTitleRow, Composer $composer5, int $changed3) {
                                Intrinsics.checkNotNullParameter(TaskCardTitleRow, "$this$TaskCardTitleRow");
                                ComposerKt.sourceInformation($composer5, "C911@43121L10,905@42783L455:UserAskCard.kt#6dln9g");
                                if (($changed3 & 17) == 16 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(544401178, $changed3, -1, "com.openminis.app.ui.chat.UserAskResolvedCard.<anonymous>.<anonymous> (UserAskCard.kt:904)");
                                }
                                $composer5.startReplaceGroup(919024650);
                                ComposerKt.sourceInformation($composer5, "*904@42746L22");
                                if (list3.size() == 1) {
                                    String it7 = list3.get(0).getHeader();
                                    if (it7 == null) {
                                        it7 = null;
                                    } else {
                                        if (!(it7.length() > 0)) {
                                            it7 = null;
                                        }
                                    }
                                    if (it7 != null) {
                                        TaskCardFrameKt.m10893TaskCardChipRPmYEkk(it7, j, $composer5, 0);
                                    }
                                }
                                $composer5.endReplaceGroup();
                                TextKt.m3225Text4IGK_g(UserAskResolvedText.INSTANCE.topic(list3), (Modifier) null, ChatColorsKt.getChatColors($composer5, 0).m12739getPrimaryText0d7_KjU(), TaskCardMetrics.INSTANCE.m10915getTitleSizeXSAIIZE(), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) (z5 ? FontFamily.INSTANCE.getMonospace() : FontFamily.INSTANCE.getDefault()), 0L, (TextDecoration) null, (TextAlign) null, TaskCardMetrics.INSTANCE.m10914getTitleLineHeightXSAIIZE(), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199680, 3126, 119698);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, $composer4, 54), $composer4, 6);
                        final String str2 = status;
                        final long j2 = statusColor2;
                        final String str3 = digest;
                        TaskCardFrameKt.TaskCardStatusRow(ComposableLambdaKt.rememberComposableLambda(-1095535058, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.UserAskCardKt.UserAskResolvedCard.5.2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope TaskCardStatusRow, Composer $composer5, int $changed3) {
                                Intrinsics.checkNotNullParameter(TaskCardStatusRow, "$this$TaskCardStatusRow");
                                ComposerKt.sourceInformation($composer5, "C917@43289L252,922@43597L28,925@43794L10,923@43642L309:UserAskCard.kt#6dln9g");
                                int $dirty3 = $changed3;
                                if (($changed3 & 6) == 0) {
                                    $dirty3 |= $composer5.changed(TaskCardStatusRow) ? 4 : 2;
                                }
                                int $dirty4 = $dirty3;
                                if (($dirty4 & 19) == 18 && $composer5.getSkipping()) {
                                    $composer5.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1095535058, $dirty4, -1, "com.openminis.app.ui.chat.UserAskResolvedCard.<anonymous>.<anonymous> (UserAskCard.kt:917)");
                                }
                                TextKt.m3225Text4IGK_g(str2, (Modifier) null, j2, TaskCardMetrics.INSTANCE.m10913getSubtitleSizeXSAIIZE(), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TaskCardMetrics.INSTANCE.m10912getSubtitleLineHeightXSAIIZE(), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 199680, 3126, 119762);
                                if (str3.length() > 0) {
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer5, 6);
                                    TextKt.m3225Text4IGK_g(str3, TaskCardStatusRow.weight(Modifier.INSTANCE, 1.0f, false), ChatColorsKt.getChatColors($composer5, 0).m12741getSecondaryText0d7_KjU(), TaskCardMetrics.INSTANCE.m10913getSubtitleSizeXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TaskCardMetrics.INSTANCE.m10912getSubtitleLineHeightXSAIIZE(), TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 3126, 119792);
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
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
            }, $composer3, 54), $composer2, 100884480, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UserAskCardKt.UserAskResolvedCard$lambda$107(blockId, list, list2, source, dismissReason, t, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MutableState UserAskResolvedCard$lambda$95$lambda$94() {
        return SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
    }

    private static final boolean UserAskResolvedCard$lambda$96(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void UserAskResolvedCard$lambda$97(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskResolvedCard$lambda$106$lambda$105(TopAnchoredResize $resize, CoroutineScope $scope, ChatToggleAnchor $anchor, final MutableState $expanded$delegate) {
        $resize.toggle($scope, $anchor, new Function0() { // from class: com.openminis.app.ui.chat.UserAskCardKt$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UserAskCardKt.UserAskResolvedCard$lambda$106$lambda$105$lambda$104($expanded$delegate);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskResolvedCard$lambda$106$lambda$105$lambda$104(MutableState $expanded$delegate) {
        UserAskResolvedCard$lambda$97($expanded$delegate, !UserAskResolvedCard$lambda$96($expanded$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserAskResolvedCard$lambda$103$lambda$102(TopAnchoredResize $resize, LayoutCoordinates it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $resize.setCoords(it);
        return Unit.INSTANCE;
    }

    public static final String displayToolTitle(AssistantBlock block, Composer $composer, int $changed) {
        String strStringResource;
        Intrinsics.checkNotNullParameter(block, "block");
        $composer.startReplaceGroup(-1465870378);
        ComposerKt.sourceInformation($composer, "C(displayToolTitle)942@44469L50:UserAskCard.kt#6dln9g");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1465870378, $changed, -1, "com.openminis.app.ui.chat.displayToolTitle (UserAskCard.kt:941)");
        }
        if (Intrinsics.areEqual(block.getToolName(), UserAskPromptText.TOOL_NAME)) {
            strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_question_for_you, $composer, 0);
        } else {
            String toolTitle = block.getToolTitle();
            if (toolTitle.length() == 0) {
                toolTitle = block.getToolName();
            }
            strStringResource = toolTitle;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }
}
