package com.openminis.app.ui.chat.voice;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.widget.Toast;
import androidx.autofill.HintConstants;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.BackspaceKt;
import androidx.compose.material.icons.filled.AutoAwesomeKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.KeyboardArrowDownKt;
import androidx.compose.material.icons.filled.KeyboardArrowUpKt;
import androidx.compose.material.icons.filled.LanguageKt;
import androidx.compose.material.icons.filled.MicKt;
import androidx.compose.material.icons.filled.SkipNextKt;
import androidx.compose.material.icons.filled.UnfoldMoreKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.uistate.UiStates;
import com.omegabot.ui.OmegaRadius;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.speech.RecognitionError;
import com.openminis.app.speech.RecognitionState;
import com.openminis.app.speech.SpeechRecognitionEngine;
import com.openminis.app.speech.SpeechRecognitionManager;
import com.openminis.app.speech.SystemSpeechRecognitionEngine;
import com.openminis.app.speech.VoicePipelineLog;
import com.openminis.app.speech.correction.ConversationContext;
import com.openminis.app.speech.correction.ScreenContextBuilder;
import com.openminis.app.speech.correction.VoiceCorrection;
import com.openminis.app.speech.correction.VoiceCorrectionConsent;
import com.openminis.app.speech.correction.VoiceCorrectionEngine;
import com.openminis.app.tools.ImageGenerateTool;
import com.openminis.app.ui.chat.ContextUsageHint;
import com.openminis.app.ui.chat.ContextUsageHintUiKt;
import com.openminis.app.ui.chat.SessionEnteringDots;
import com.openminis.app.ui.components.DecorativeAnimationKt;
import com.openminis.app.ui.components.ReopenOnResumeKt;
import com.openminis.app.ui.theme.ChatColorsKt;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.lang3.StringUtils;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: InlineVoiceInputPanel.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¶\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\r2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u00160\r2\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2%\b\u0002\u0010\u001b\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u0007\u0018\u00010\rH\u0001¢\u0006\u0002\u0010\u001f\u001aï\u0001\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\b\u0010&\u001a\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\b\u0010-\u001a\u0004\u0018\u00010\u000b2\u0006\u0010.\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\r2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u00106\u001a\u00020\u00102\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0003¢\u0006\u0002\u00108\u001a[\u00109\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00102\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\b\b\u0002\u00106\u001a\u00020\u00102\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0003¢\u0006\u0002\u0010:\u001a\u001b\u0010;\u001a\u00020\u00072\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0003¢\u0006\u0002\u0010=\u001aM\u0010>\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u00102\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\r2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0003¢\u0006\u0002\u0010@\u001a/\u0010A\u001a\u00020\u0013*\u00020\u00132\u0006\u0010B\u001a\u00020\u00012\b\b\u0002\u0010C\u001a\u00020D2\b\b\u0002\u0010E\u001a\u00020,H\u0002¢\u0006\u0004\bF\u0010G\u001aK\u0010H\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00102\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010J\u001a\u00020\u00102\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0003¢\u0006\u0004\bL\u0010M\u001a\u001f\u0010N\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\u00012\u0006\u0010C\u001a\u00020DH\u0003¢\u0006\u0004\bO\u0010P\u001a\u001b\u0010Q\u001a\u00020\u00072\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0003¢\u0006\u0002\u0010R\u001a\u001b\u0010S\u001a\u00020\u00072\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0003¢\u0006\u0002\u0010=\u001a7\u0010U\u001a\u00020\u00072\u0006\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0003¢\u0006\u0002\u0010Y\u001aE\u0010Z\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0003¢\u0006\u0002\u0010[\u001a-\u0010\\\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\u00102\f\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0003¢\u0006\u0002\u0010_\u001a#\u0010`\u001a\u00020\u00072\u0006\u0010a\u001a\u00020\u000b2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0003¢\u0006\u0002\u0010b\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006c²\u0006\n\u0010d\u001a\u00020eX\u008a\u0084\u0002²\u0006\n\u00106\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010f\u001a\u00020gX\u008a\u0084\u0002²\u0006\u0010\u0010h\u001a\b\u0012\u0004\u0012\u00020g0+X\u008a\u0084\u0002²\u0006\u0010\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u008a\u0084\u0002²\u0006\n\u0010]\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\f\u0010i\u001a\u0004\u0018\u00010\u001aX\u008a\u008e\u0002²\u0006\f\u0010j\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\n\u0010k\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010l\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\f\u0010&\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u0010m\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010n\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010o\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010p\u001a\u00020qX\u008a\u0084\u0002²\u0006\n\u0010r\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010s\u001a\u00020,X\u008a\u0084\u0002²\u0006\n\u0010t\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"CompactHeight", "Landroidx/compose/ui/unit/Dp;", "F", "ExpandedBase", "CompactMic", "ExpandedMic", "InlineVoiceInputPanel", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "inputText", "", "onInputTextChange", "Lkotlin/Function1;", "ensureMicPermission", "Lkotlin/coroutines/Continuation;", "", "", "modifier", "Landroidx/compose/ui/Modifier;", "conversationContextProvider", "Lcom/openminis/app/speech/correction/ScreenContextBuilder$Snapshot;", "Lcom/openminis/app/speech/correction/ConversationContext;", "captureScreen", "Lkotlin/Function0;", "contextUsageHint", "Lcom/openminis/app/ui/chat/ContextUsageHint;", "onEditProvider", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "instanceId", "(Lcom/openminis/app/data/repository/ProviderRepository;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lcom/openminis/app/ui/chat/ContextUsageHint;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ExpandedContent", "transcript", "isEditing", "isRecording", "isTranscribing", "permissionDenied", "transcribeError", "recordingTipIndex", "", "resultTipIndex", "levels", "", "", "groupName", "modelLabel", "onMicTap", "onTranscriptChange", "onBeginEdit", "onExitEdit", "onDeleteLast", "onOpenSelector", "contextUsageLine", "asrStalled", "onSwitchModel", "(Ljava/lang/String;ZZZZLjava/lang/String;IILjava/util/List;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/openminis/app/ui/chat/ContextUsageHint;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "CompactContent", "(Ljava/lang/String;ZZLjava/util/List;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SwitchModelPill", "onClick", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TranscriptArea", "onClearAll", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "micShadowNoOffset", "spread", "color", "Landroidx/compose/ui/graphics/Color;", "maxAlpha", "micShadowNoOffset-xT4_qwU", "(Landroidx/compose/ui/Modifier;FJF)Landroidx/compose/ui/Modifier;", "MicCircleButton", "diameter", "enabled", "onTap", "MicCircleButton-PBTpf3Q", "(FZZLjava/util/List;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TranscribingRing", "TranscribingRing-1jbw_BE", "(FJLandroidx/compose/runtime/Composer;I)V", "InlineMiniWaveform", "(Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "VoiceDeleteButton", "onDeleteOne", "CircleIconButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "contentDescription", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "statusLabel", "(ZZZZLjava/lang/String;IILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "VoiceEngineUnavailableNotice", UiStates.EXPANDED, "onToggleExpanded", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "NoticeActionButton", "label", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "sttState", "Lcom/openminis/app/speech/RecognitionState;", "locale", "Ljava/util/Locale;", "supportedLocales", "shownUsageHint", "editSnapshot", "isCorrecting", "showCorrectionConsent", "showModelSelector", "showLanguageMenu", "captureBase", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "engineAvailable", "animated", "repeating"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InlineVoiceInputPanelKt {
    private static final float CompactHeight = Dp.m7946constructorimpl(92);
    private static final float ExpandedBase = Dp.m7946constructorimpl(168);
    private static final float CompactMic = Dp.m7946constructorimpl(60);
    private static final float ExpandedMic = Dp.m7946constructorimpl(72);

    /* JADX INFO: compiled from: InlineVoiceInputPanel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecognitionError.values().length];
            try {
                iArr[RecognitionError.NO_MATCH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[RecognitionError.PERMISSION_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[RecognitionError.MIC_IN_USE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[RecognitionError.AUDIO_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircleIconButton$lambda$167(ImageVector imageVector, String str, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        CircleIconButton(imageVector, str, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompactContent$lambda$135(String str, boolean z, boolean z2, List list, Function0 function0, boolean z3, Function0 function1, int i, int i2, Composer composer, int i3) {
        CompactContent(str, z, z2, list, function0, z3, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandedContent$lambda$130(String str, boolean z, boolean z2, boolean z3, boolean z4, String str2, int i, int i2, List list, String str3, String str4, Function0 function0, Function1 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, ContextUsageHint contextUsageHint, boolean z5, Function0 function6, int i3, int i4, int i5, Composer composer, int i6) {
        ExpandedContent(str, z, z2, z3, z4, str2, i, i2, list, str3, str4, function0, function1, function2, function3, function4, function5, contextUsageHint, z5, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineMiniWaveform$lambda$156(List list, int i, Composer composer, int i2) {
        InlineMiniWaveform(list, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$115(ProviderRepository providerRepository, String str, Function1 function1, Function1 function2, Modifier modifier, Function1 function3, Function0 function0, ContextUsageHint contextUsageHint, Function1 function4, int i, int i2, Composer composer, int i3) {
        InlineVoiceInputPanel(providerRepository, str, function1, function2, modifier, function3, function0, contextUsageHint, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$76(ProviderRepository providerRepository, String str, Function1 function1, Function1 function2, Modifier modifier, Function1 function3, Function0 function0, ContextUsageHint contextUsageHint, Function1 function4, int i, int i2, Composer composer, int i3) {
        InlineVoiceInputPanel(providerRepository, str, function1, function2, modifier, function3, function0, contextUsageHint, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MicCircleButton_PBTpf3Q$lambda$147(float f, boolean z, boolean z2, List list, boolean z3, Function0 function0, int i, Composer composer, int i2) {
        m11045MicCircleButtonPBTpf3Q(f, z, z2, list, z3, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoticeActionButton$lambda$185(String str, Function0 function0, int i, Composer composer, int i2) {
        NoticeActionButton(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwitchModelPill$lambda$139(Function0 function0, int i, Composer composer, int i2) {
        SwitchModelPill(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscribingRing_1jbw_BE$lambda$152(float f, long j, int i, Composer composer, int i2) {
        m11046TranscribingRing1jbw_BE(f, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscriptArea$lambda$142(String str, boolean z, Function1 function1, Function0 function0, Function0 function2, int i, Composer composer, int i2) {
        TranscriptArea(str, z, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceDeleteButton$lambda$162(Function0 function0, int i, Composer composer, int i2) {
        VoiceDeleteButton(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceEngineUnavailableNotice$lambda$180(boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        VoiceEngineUnavailableNotice(z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConversationContext InlineVoiceInputPanel$lambda$1$lambda$0(ScreenContextBuilder.Snapshot it) {
        return ConversationContext.INSTANCE.getEMPTY();
    }

    /* JADX WARN: Code duplicated, block: B:331:0x0cd3  */
    /* JADX WARN: Code duplicated, block: B:334:0x0cdf  */
    /* JADX WARN: Code duplicated, block: B:335:0x0ce3  */
    /* JADX WARN: Code duplicated, block: B:338:0x0d12  */
    /* JADX WARN: Code duplicated, block: B:341:0x0d25  */
    /* JADX WARN: Code duplicated, block: B:342:0x0d28  */
    /* JADX WARN: Code duplicated, block: B:346:0x0d79  */
    /* JADX WARN: Code duplicated, block: B:347:0x0d84  */
    /* JADX WARN: Code duplicated, block: B:350:0x0d96  */
    /* JADX WARN: Code duplicated, block: B:351:0x0d99  */
    /* JADX WARN: Code duplicated, block: B:354:0x0dce  */
    /* JADX WARN: Code duplicated, block: B:355:0x0de0  */
    /* JADX WARN: Code duplicated, block: B:358:0x0e08  */
    /* JADX WARN: Code duplicated, block: B:360:0x0e27  */
    /* JADX WARN: Code duplicated, block: B:361:0x0e39  */
    /* JADX WARN: Code duplicated, block: B:363:0x0ed7  */
    /* JADX WARN: Code duplicated, block: B:366:0x0f0c  */
    /* JADX WARN: Code duplicated, block: B:411:0x11b4  */
    /* JADX WARN: Code duplicated, block: B:413:0x11d5  */
    /* JADX WARN: Code duplicated, block: B:415:0x1244  */
    /* JADX WARN: Code duplicated, block: B:418:0x1250  */
    /* JADX WARN: Code duplicated, block: B:419:0x1256  */
    /* JADX WARN: Code duplicated, block: B:422:0x1287  */
    /* JADX WARN: Code duplicated, block: B:426:0x129d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:430:0x131f  */
    /* JADX WARN: Code duplicated, block: B:431:0x1331  */
    /* JADX WARN: Code duplicated, block: B:434:0x136c  */
    /* JADX WARN: Code duplicated, block: B:435:0x137a  */
    /* JADX WARN: Code duplicated, block: B:437:0x13d5  */
    /* JADX WARN: Code duplicated, block: B:440:0x13eb  */
    /* JADX WARN: Code duplicated, block: B:442:0x145c  */
    /* JADX WARN: Code duplicated, block: B:443:0x145e  */
    /* JADX WARN: Code duplicated, block: B:446:0x1468  */
    /* JADX WARN: Code duplicated, block: B:447:0x146a  */
    /* JADX WARN: Code duplicated, block: B:450:0x1477  */
    /* JADX WARN: Code duplicated, block: B:454:0x1499 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:458:0x14f7  */
    /* JADX WARN: Code duplicated, block: B:459:0x14f9  */
    /* JADX WARN: Code duplicated, block: B:462:0x14ff  */
    /* JADX WARN: Code duplicated, block: B:463:0x1501  */
    /* JADX WARN: Code duplicated, block: B:466:0x150e  */
    /* JADX WARN: Code duplicated, block: B:470:0x151c  */
    /* JADX WARN: Code duplicated, block: B:473:0x1552  */
    /* JADX WARN: Code duplicated, block: B:474:0x1568  */
    /* JADX WARN: Code duplicated, block: B:477:0x1594  */
    /* JADX WARN: Code duplicated, block: B:481:0x15a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:485:0x15c6  */
    /* JADX WARN: Code duplicated, block: B:486:0x15c8  */
    /* JADX WARN: Code duplicated, block: B:489:0x15d0  */
    /* JADX WARN: Code duplicated, block: B:490:0x15d2  */
    /* JADX WARN: Code duplicated, block: B:493:0x15e1  */
    /* JADX WARN: Code duplicated, block: B:497:0x15ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:501:0x1621  */
    /* JADX WARN: Code duplicated, block: B:502:0x1631  */
    /* JADX WARN: Code duplicated, block: B:504:0x1661  */
    /* JADX WARN: Code duplicated, block: B:506:0x16cf  */
    /* JADX WARN: Code duplicated, block: B:507:0x16d1  */
    /* JADX WARN: Code duplicated, block: B:510:0x16da  */
    /* JADX WARN: Code duplicated, block: B:511:0x16dc  */
    /* JADX WARN: Code duplicated, block: B:514:0x16ea  */
    /* JADX WARN: Code duplicated, block: B:517:0x16f5  */
    /* JADX WARN: Code duplicated, block: B:518:0x16fd  */
    /* JADX WARN: Code duplicated, block: B:523:0x179c  */
    /* JADX WARN: Code duplicated, block: B:537:0x17e1  */
    /* JADX WARN: Code duplicated, block: B:543:0x188d  */
    /* JADX WARN: Code duplicated, block: B:546:0x18bc  */
    /* JADX WARN: Code duplicated, block: B:550:0x18da  */
    /* JADX WARN: Code duplicated, block: B:552:0x18f2  */
    /* JADX WARN: Code duplicated, block: B:556:0x1913  */
    /* JADX WARN: Code duplicated, block: B:557:0x1915  */
    /* JADX WARN: Code duplicated, block: B:559:0x1934  */
    /* JADX WARN: Code duplicated, block: B:563:0x193e  */
    /* JADX WARN: Code duplicated, block: B:568:0x196e  */
    public static final void InlineVoiceInputPanel(final ProviderRepository providerRepository, final String inputText, final Function1<? super String, Unit> onInputTextChange, final Function1<? super Continuation<? super Boolean>, ? extends Object> ensureMicPermission, Modifier modifier, Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function1, Function0<ScreenContextBuilder.Snapshot> function0, ContextUsageHint contextUsageHint, Function1<? super String, Unit> function2, Composer $composer, final int $changed, final int i) {
        ContextUsageHint contextUsageHint2;
        Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function3;
        Function0<ScreenContextBuilder.Snapshot> function4;
        Function1<? super String, Unit> function5;
        InlineVoiceInputPanelKt$InlineVoiceInputPanel$3$1 value$iv;
        String modelLabel;
        boolean z;
        State locale$delegate;
        MutableState transcript$delegate;
        final MutableState expanded$delegate;
        Continuation continuation;
        MutableIntState recordingTipIndex$delegate;
        Function0<ComposeUiNode> function6;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        Modifier modifier2;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        String str;
        String str2;
        ImageVector keyboardArrowUp;
        int i2;
        Object value$iv2;
        final MutableState expanded$delegate2;
        final MutableState showCorrectionConsent$delegate;
        Composer $composer2;
        String str3;
        String str4;
        String str5;
        int $dirty;
        final Context panelContext;
        Composer $composer3;
        final CoroutineScope scope;
        final MutableState showLanguageMenu$delegate;
        boolean z2;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function7;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Composer $composer$iv;
        Object value$iv3;
        Object value$iv4;
        int $dirty2;
        final MutableState transcript$delegate2;
        final boolean isTranscribing;
        final CoroutineScope scope2;
        final boolean isRecording;
        final Context panelContext2;
        int i3;
        final MutableState showModelSelector$delegate;
        boolean z3;
        boolean z4;
        boolean invalid$iv;
        Object value$iv5;
        int $dirty3;
        final MutableState isEditing$delegate;
        VoiceSendGate.FailedUtterance failedPrompt;
        int i4;
        Composer $composer4;
        Composer $this$cache$iv;
        Object it$iv;
        final Function0<Unit> function0RememberReopenOnResume;
        Composer $this$cache$iv2;
        Object it$iv2;
        final Function1<? super String, Unit> function8;
        boolean invalid$iv2;
        Composer $this$cache$iv3;
        Object it$iv3;
        Function1 function9;
        int i5;
        String it;
        boolean z5;
        int $dirty4;
        boolean z6;
        boolean invalid$iv3;
        final MutableState transcript$delegate3;
        Object value$iv6;
        int $dirty5;
        int i6;
        int i7;
        int i8;
        int i9;
        Composer $this$cache$iv4;
        Object it$iv4;
        Composer $this$cache$iv5;
        Object it$iv5;
        final MutableState isEditing$delegate2;
        final MutableState editSnapshot$delegate;
        Object value$iv7;
        boolean invalid$iv4;
        Object it$iv6;
        int i10;
        int i11;
        int i12;
        Object it$iv7;
        Composer $this$cache$iv6;
        Object value$iv8;
        Object value$iv9;
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        Intrinsics.checkNotNullParameter(onInputTextChange, "onInputTextChange");
        Intrinsics.checkNotNullParameter(ensureMicPermission, "ensureMicPermission");
        Composer $composer5 = $composer.startRestartGroup(1827448881);
        ComposerKt.sourceInformation($composer5, "C(InlineVoiceInputPanel)P(8,4,7,3,5,2)191@9099L77,197@9498L8,211@10397L24,212@10473L16,216@10744L50,216@10795L16,217@10851L7,218@10883L53,219@10961L45,220@11043L351,229@11445L16,230@11532L16,231@11604L16,235@11826L7,238@11893L52,239@11968L38,240@12028L34,247@12376L90,250@12516L370,250@12471L415,263@13223L42,266@13367L34,267@13435L34,284@14052L34,285@14114L42,286@14186L33,287@14246L33,288@14309L34,289@14372L34,291@14509L31,296@14753L16,297@14787L65,298@14873L61,533@26531L862,533@26510L883,550@27446L428,550@27423L451,562@27987L1044,562@27961L1070,585@29130L79,585@29103L106,590@29324L136,590@29296L164,597@29518L158,597@29465L211,*605@29715L7,614@30297L16,624@30545L8707,835@41082L40,835@41059L63,841@41260L29,839@41160L384:InlineVoiceInputPanel.kt#ntidds");
        int $dirty6 = $changed;
        if ((i & 1) != 0) {
            $dirty6 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty6 |= $composer5.changedInstance(providerRepository) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty6 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty6 |= $composer5.changed(inputText) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty6 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty6 |= $composer5.changedInstance(onInputTextChange) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty6 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty6 |= $composer5.changedInstance(ensureMicPermission) ? 2048 : 1024;
        }
        int i13 = i & 16;
        if (i13 != 0) {
            $dirty6 |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty6 |= $composer5.changed(modifier) ? 16384 : 8192;
        }
        int i14 = i & 32;
        if (i14 != 0) {
            $dirty6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & $changed) == 0) {
            $dirty6 |= $composer5.changedInstance(function1) ? 131072 : 65536;
        }
        int i15 = i & 64;
        if (i15 != 0) {
            $dirty6 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty6 |= $composer5.changedInstance(function0) ? 1048576 : 524288;
        }
        int i16 = i & 128;
        if (i16 != 0) {
            $dirty6 |= 12582912;
            contextUsageHint2 = contextUsageHint;
        } else if (($changed & 12582912) == 0) {
            contextUsageHint2 = contextUsageHint;
            $dirty6 |= $composer5.changedInstance(contextUsageHint2) ? 8388608 : 4194304;
        } else {
            contextUsageHint2 = contextUsageHint;
        }
        int i17 = i & 256;
        if (i17 != 0) {
            $dirty6 |= 100663296;
        } else if (($changed & 100663296) == 0) {
            $dirty6 |= $composer5.changedInstance(function2) ? 67108864 : 33554432;
        }
        if (($dirty6 & 38347923) == 38347922 && $composer5.getSkipping()) {
            $composer5.skipToGroupEnd();
            modifier2 = modifier;
            function3 = function1;
            function4 = function0;
            function5 = function2;
            contextUsageHint2 = contextUsageHint2;
            $composer4 = $composer5;
        } else {
            Modifier modifier3 = i13 != 0 ? Modifier.INSTANCE : modifier;
            if (i14 != 0) {
                $composer5.startReplaceGroup(-1416165646);
                ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                Object it$iv8 = $composer5.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$1$lambda$0((ScreenContextBuilder.Snapshot) obj);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv10);
                    it$iv8 = value$iv10;
                }
                $composer5.endReplaceGroup();
                function3 = (Function1) it$iv8;
            } else {
                function3 = function1;
            }
            if (i15 != 0) {
                $composer5.startReplaceGroup(-1416152947);
                ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                Object it$iv9 = $composer5.rememberedValue();
                if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv11 = (Function0) new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$InlineVoiceInputPanel$2$1
                        @Override // kotlin.jvm.functions.Function0
                        public final Void invoke() {
                            return null;
                        }
                    };
                    $composer5.updateRememberedValue(value$iv11);
                    it$iv9 = value$iv11;
                }
                $composer5.endReplaceGroup();
                function4 = (Function0) it$iv9;
            } else {
                function4 = function0;
            }
            if (i16 != 0) {
                contextUsageHint2 = null;
            }
            function5 = i17 != 0 ? null : function2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1827448881, $dirty6, -1, "com.openminis.app.ui.chat.voice.InlineVoiceInputPanel (InlineVoiceInputPanel.kt:210)");
            }
            ComposerKt.sourceInformationMarkerStart($composer5, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer5, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer5.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer5);
                $composer5.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope3 = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            State sttState$delegate = SnapshotStateKt.collectAsState(SpeechRecognitionManager.INSTANCE.getState(), null, $composer5, 0, 1);
            $composer5.startReplaceGroup(-1416113033);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv10 = $composer5.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv12 = SpeechRecognitionManager.INSTANCE.asrStalled();
                $composer5.updateRememberedValue(value$iv12);
                it$iv10 = value$iv12;
            }
            $composer5.endReplaceGroup();
            State asrStalled$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv10, null, $composer5, 0, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer5.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            final Context asrToastContext = (Context) objConsume;
            final String systemAsrName = StringResources_androidKt.stringResource(R.string.voice_asr_system_recognition, $composer5, 0);
            final String nextModelName = StringResources_androidKt.stringResource(R.string.voice_asr_next_model, $composer5, 0);
            $composer5.startReplaceGroup(-1416103164);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv5 = $composer5.changed(systemAsrName) | $composer5.changed(nextModelName) | $composer5.changedInstance(asrToastContext);
            Object it$iv11 = $composer5.rememberedValue();
            if (invalid$iv5 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$8$lambda$7(systemAsrName, nextModelName, asrToastContext);
                    }
                };
                $composer5.updateRememberedValue(value$iv13);
                it$iv11 = value$iv13;
            }
            Function0 onSwitchModel = (Function0) it$iv11;
            $composer5.endReplaceGroup();
            State locale$delegate2 = SnapshotStateKt.collectAsState(SpeechRecognitionManager.INSTANCE.getLocale(), null, $composer5, 0, 1);
            State supportedLocales$delegate = SnapshotStateKt.collectAsState(SpeechRecognitionManager.INSTANCE.getSupportedLocales(), null, $composer5, 0, 1);
            State levels$delegate = SnapshotStateKt.collectAsState(SpeechRecognitionManager.INSTANCE.getAudioLevels(), null, $composer5, 0, 1);
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer5.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            Context panelContext3 = (Context) objConsume2;
            VoiceModePrefs.INSTANCE.init(panelContext3);
            $composer5.startReplaceGroup(-1416076263);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv12 = $composer5.rememberedValue();
            if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(VoiceModePrefs.INSTANCE.getExpanded()), null, 2, null);
                $composer5.updateRememberedValue(value$iv14);
                it$iv12 = value$iv14;
            }
            MutableState expanded$delegate3 = (MutableState) it$iv12;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1416073877);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv13 = $composer5.rememberedValue();
            if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(inputText, null, 2, null);
                $composer5.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv13 = mutableStateMutableStateOf$default;
            }
            MutableState transcript$delegate4 = (MutableState) it$iv13;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1416071961);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object value$iv15 = $composer5.rememberedValue();
            if (value$iv15 == Composer.INSTANCE.getEmpty()) {
                value$iv15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer5.updateRememberedValue(value$iv15);
            }
            final MutableState isEditing$delegate3 = (MutableState) value$iv15;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1416060769);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object value$iv16 = $composer5.rememberedValue();
            if (value$iv16 == Composer.INSTANCE.getEmpty()) {
                value$iv16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer5.updateRememberedValue(value$iv16);
            }
            MutableState shownUsageHint$delegate = (MutableState) value$iv16;
            $composer5.endReplaceGroup();
            Integer numValueOf = contextUsageHint2 != null ? Integer.valueOf(contextUsageHint2.getGeneration()) : null;
            $composer5.startReplaceGroup(-1416056009);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv6 = $composer5.changedInstance(contextUsageHint2);
            Object it$iv14 = $composer5.rememberedValue();
            if (invalid$iv6 || it$iv14 == Composer.INSTANCE.getEmpty()) {
                value$iv = new InlineVoiceInputPanelKt$InlineVoiceInputPanel$3$1(contextUsageHint2, shownUsageHint$delegate, null);
                $composer5.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv14;
            }
            $composer5.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv, $composer5, 0);
            $composer5.startReplaceGroup(-1416033713);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object value$iv17 = $composer5.rememberedValue();
            if (value$iv17 == Composer.INSTANCE.getEmpty()) {
                value$iv17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer5.updateRememberedValue(value$iv17);
            }
            final MutableState editSnapshot$delegate2 = (MutableState) value$iv17;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1416029113);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object value$iv18 = $composer5.rememberedValue();
            if (value$iv18 == Composer.INSTANCE.getEmpty()) {
                value$iv18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer5.updateRememberedValue(value$iv18);
            }
            final MutableState isCorrecting$delegate = (MutableState) value$iv18;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1416026937);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv15 = $composer5.rememberedValue();
            if (it$iv15 == Composer.INSTANCE.getEmpty()) {
                Object value$iv19 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer5.updateRememberedValue(value$iv19);
                it$iv15 = value$iv19;
            }
            MutableState mutableState = (MutableState) it$iv15;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1416007193);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object value$iv20 = $composer5.rememberedValue();
            if (value$iv20 == Composer.INSTANCE.getEmpty()) {
                value$iv20 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer5.updateRememberedValue(value$iv20);
            }
            final MutableState permissionDenied$delegate = (MutableState) value$iv20;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1416005201);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv16 = $composer5.rememberedValue();
            if (it$iv16 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer5.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv16 = mutableStateMutableStateOf$default2;
            }
            final MutableState transcribeError$delegate = (MutableState) it$iv16;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1416002906);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv17 = $composer5.rememberedValue();
            if (it$iv17 == Composer.INSTANCE.getEmpty()) {
                Object value$iv21 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer5.updateRememberedValue(value$iv21);
                it$iv17 = value$iv21;
            }
            MutableIntState mutableIntState = (MutableIntState) it$iv17;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1416000986);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv18 = $composer5.rememberedValue();
            if (it$iv18 == Composer.INSTANCE.getEmpty()) {
                Object value$iv22 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer5.updateRememberedValue(value$iv22);
                it$iv18 = value$iv22;
            }
            MutableIntState resultTipIndex$delegate = (MutableIntState) it$iv18;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1415998969);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object value$iv23 = $composer5.rememberedValue();
            if (value$iv23 == Composer.INSTANCE.getEmpty()) {
                value$iv23 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer5.updateRememberedValue(value$iv23);
            }
            MutableState mutableState2 = (MutableState) value$iv23;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1415996953);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object value$iv24 = $composer5.rememberedValue();
            if (value$iv24 == Composer.INSTANCE.getEmpty()) {
                value$iv24 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer5.updateRememberedValue(value$iv24);
            }
            MutableState mutableState3 = (MutableState) value$iv24;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1415992572);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object value$iv25 = $composer5.rememberedValue();
            if (value$iv25 == Composer.INSTANCE.getEmpty()) {
                value$iv25 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer5.updateRememberedValue(value$iv25);
            }
            final MutableState captureBase$delegate = (MutableState) value$iv25;
            $composer5.endReplaceGroup();
            boolean isRecording2 = InlineVoiceInputPanel$lambda$3(sttState$delegate) == RecognitionState.RECORDING || InlineVoiceInputPanel$lambda$3(sttState$delegate) == RecognitionState.STARTING;
            boolean isTranscribing2 = InlineVoiceInputPanel$lambda$3(sttState$delegate) == RecognitionState.FINISHING;
            State config$delegate = SnapshotStateKt.collectAsState(providerRepository.getConfig(), null, $composer5, 0, 1);
            ProviderConfig providerConfigInlineVoiceInputPanel$lambda$55 = InlineVoiceInputPanel$lambda$55(config$delegate);
            $composer5.startReplaceGroup(-1415983642);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv7 = $composer5.changed(providerConfigInlineVoiceInputPanel$lambda$55);
            Object it$iv19 = $composer5.rememberedValue();
            if (invalid$iv7 || it$iv19 == Composer.INSTANCE.getEmpty()) {
                Object value$iv26 = providerRepository.resolveVoiceInputChoice();
                $composer5.updateRememberedValue(value$iv26);
                it$iv19 = value$iv26;
            }
            final ProviderRepository.VoiceInputChoice choice = (ProviderRepository.VoiceInputChoice) it$iv19;
            $composer5.endReplaceGroup();
            ProviderConfig providerConfigInlineVoiceInputPanel$lambda$56 = InlineVoiceInputPanel$lambda$55(config$delegate);
            $composer5.startReplaceGroup(-1415980894);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv8 = $composer5.changed(providerConfigInlineVoiceInputPanel$lambda$56);
            Object it$iv20 = $composer5.rememberedValue();
            if (invalid$iv8 || it$iv20 == Composer.INSTANCE.getEmpty()) {
                Object value$iv27 = providerRepository.voiceInputGroupName();
                $composer5.updateRememberedValue(value$iv27);
                it$iv20 = value$iv27;
            }
            String groupName = (String) it$iv20;
            $composer5.endReplaceGroup();
            $composer5.startReplaceGroup(-1415978023);
            ComposerKt.sourceInformation($composer5, "300@14987L178");
            if (choice.isSystem()) {
                modelLabel = StringResources_androidKt.stringResource(Intrinsics.areEqual((Object) choice.getSystemPreferOffline(), (Object) true) ? R.string.voice_system_recognition_offline : R.string.voice_system_recognition_online, $composer5, 0);
            } else {
                Pair<ProviderInstance, ModelEntry> entry = choice.getEntry();
                Intrinsics.checkNotNull(entry);
                modelLabel = entry.getSecond().getModel().getDisplayName();
            }
            $composer5.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer5.startReplaceGroup(-1415607037);
            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            int $dirty7 = $dirty6;
            boolean invalid$iv9 = $composer5.changedInstance(providerRepository) | $composer5.changedInstance(panelContext3) | (($dirty6 & 112) == 32);
            Object value$iv28 = $composer5.rememberedValue();
            if (invalid$iv9 || value$iv28 == Composer.INSTANCE.getEmpty()) {
                z = false;
                locale$delegate = locale$delegate2;
                value$iv28 = new InlineVoiceInputPanelKt$InlineVoiceInputPanel$4$1(providerRepository, panelContext3, inputText, transcript$delegate4, expanded$delegate3, null);
                $composer5.updateRememberedValue(value$iv28);
            } else {
                locale$delegate = locale$delegate2;
                z = false;
            }
            $composer5.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv28, $composer5, 6);
            Unit unit2 = Unit.INSTANCE;
            $composer5.startReplaceGroup(-1415578191);
            ComposerKt.sourceInformation($composer5, r4);
            Object it$iv21 = $composer5.rememberedValue();
            if (it$iv21 == Composer.INSTANCE.getEmpty()) {
                Object value$iv29 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$68$lambda$67((DisposableEffectScope) obj);
                    }
                };
                $composer5.updateRememberedValue(value$iv29);
                it$iv21 = value$iv29;
            }
            $composer5.endReplaceGroup();
            EffectsKt.DisposableEffect(unit2, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv21, $composer5, 54);
            $composer5.startReplaceGroup(-1415560263);
            ComposerKt.sourceInformation($composer5, r4);
            boolean invalid$iv10 = (($dirty7 & 112) == 32 ? true : z) | $composer5.changedInstance(panelContext3);
            Object value$iv30 = $composer5.rememberedValue();
            if (invalid$iv10 || value$iv30 == Composer.INSTANCE.getEmpty()) {
                value$iv30 = new InlineVoiceInputPanelKt$InlineVoiceInputPanel$6$1(inputText, transcript$delegate4, captureBase$delegate, panelContext3, editSnapshot$delegate2, isEditing$delegate3, expanded$delegate3, null);
                $composer5.updateRememberedValue(value$iv30);
            }
            $composer5.endReplaceGroup();
            EffectsKt.LaunchedEffect(inputText, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv30, $composer5, ($dirty7 >> 3) & 14);
            String strInlineVoiceInputPanel$lambda$16 = InlineVoiceInputPanel$lambda$16(transcript$delegate4);
            $composer5.startReplaceGroup(-1415524652);
            ComposerKt.sourceInformation($composer5, r4);
            Object it$iv22 = $composer5.rememberedValue();
            if (it$iv22 == Composer.INSTANCE.getEmpty()) {
                transcript$delegate = transcript$delegate4;
                expanded$delegate = expanded$delegate3;
                continuation = null;
                Object value$iv31 = (Function2) new InlineVoiceInputPanelKt$InlineVoiceInputPanel$7$1(transcript$delegate, expanded$delegate, null);
                $composer5.updateRememberedValue(value$iv31);
                it$iv22 = value$iv31;
            } else {
                transcript$delegate = transcript$delegate4;
                expanded$delegate = expanded$delegate3;
                continuation = null;
            }
            $composer5.endReplaceGroup();
            EffectsKt.LaunchedEffect(strInlineVoiceInputPanel$lambda$16, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv22, $composer5, 0);
            Boolean boolValueOf = Boolean.valueOf((boolean) r18);
            $composer5.startReplaceGroup(-1415518387);
            ComposerKt.sourceInformation($composer5, r4);
            boolean invalid$iv11 = $composer5.changed(isRecording2);
            Object it$iv23 = $composer5.rememberedValue();
            if (invalid$iv11 || it$iv23 == Composer.INSTANCE.getEmpty()) {
                Object value$iv32 = (Function2) new InlineVoiceInputPanelKt$InlineVoiceInputPanel$8$1(isRecording2, mutableIntState, continuation);
                $composer5.updateRememberedValue(value$iv32);
                it$iv23 = value$iv32;
            }
            $composer5.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv23, $composer5, 0);
            Boolean boolValueOf2 = Boolean.valueOf(InlineVoiceInputPanel$lambda$16(transcript$delegate).length() > 0);
            Boolean boolValueOf3 = Boolean.valueOf(isRecording2);
            $composer5.startReplaceGroup(-1415512157);
            ComposerKt.sourceInformation($composer5, r4);
            boolean invalid$iv12 = $composer5.changed(isRecording2);
            Object it$iv24 = $composer5.rememberedValue();
            if (invalid$iv12 || it$iv24 == Composer.INSTANCE.getEmpty()) {
                recordingTipIndex$delegate = r32;
                Object value$iv33 = (Function2) new InlineVoiceInputPanelKt$InlineVoiceInputPanel$9$1(isRecording2, recordingTipIndex$delegate, transcript$delegate, null);
                $composer5.updateRememberedValue(value$iv33);
                it$iv24 = value$iv33;
            } else {
                recordingTipIndex$delegate = resultTipIndex$delegate;
            }
            $composer5.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf2, boolValueOf3, (Function2) it$iv24, $composer5, 0);
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart($composer5, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer5.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            int $this$dp$iv = ((Configuration) objConsume3).screenHeightDp;
            float other$iv = Dp.m7946constructorimpl(Dp.m7946constructorimpl($this$dp$iv) * 0.6f);
            State engineAvailable$delegate = SnapshotStateKt.collectAsState(SpeechRecognitionManager.INSTANCE.isAvailable(), null, $composer5, 0, 1);
            $composer5.startReplaceGroup(-1415486494);
            ComposerKt.sourceInformation($composer5, "618@30444L30,616@30350L168");
            if (!InlineVoiceInputPanel$lambda$73(engineAvailable$delegate)) {
                boolean zInlineVoiceInputPanel$lambda$13 = InlineVoiceInputPanel$lambda$13(expanded$delegate);
                $composer5.startReplaceGroup(-1415482653);
                ComposerKt.sourceInformation($composer5, r4);
                Object it$iv25 = $composer5.rememberedValue();
                if (it$iv25 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv34 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$75$lambda$74(expanded$delegate);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv34);
                    it$iv25 = value$iv34;
                }
                $composer5.endReplaceGroup();
                VoiceEngineUnavailableNotice(zInlineVoiceInputPanel$lambda$13, (Function0) it$iv25, modifier3, $composer5, (($dirty7 >> 6) & 896) | 48, 0);
                $composer5.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer5.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier4 = modifier3;
                    final Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function10 = function3;
                    final Function0<ScreenContextBuilder.Snapshot> function11 = function4;
                    final ContextUsageHint contextUsageHint3 = contextUsageHint2;
                    final Function1<? super String, Unit> function12 = function5;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$76(providerRepository, inputText, onInputTextChange, ensureMicPermission, modifier4, function10, function11, contextUsageHint3, function12, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            MutableState expanded$delegate4 = expanded$delegate;
            MutableIntState resultTipIndex$delegate2 = recordingTipIndex$delegate;
            $composer5.endReplaceGroup();
            Modifier modifier5 = modifier3;
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(AnimationModifierKt.animateContentSize$default(SizeKt.m874heightInVpY3zN4(SizeKt.fillMaxWidth$default(modifier5, 0.0f, 1, null), InlineVoiceInputPanel$lambda$13(expanded$delegate4) ? ExpandedBase : CompactHeight, other$iv), AnimationSpecKt.tween$default(SessionEnteringDots.EXIT_MS, 0, null, 6, null), null, 2, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer5, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                function6 = constructor3;
                $composer5.createNode(function6);
            } else {
                function6 = constructor3;
                $composer5.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i18 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i19 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -2115725084, "C631@30835L8411:InlineVoiceInputPanel.kt#ntidds");
                modifier2 = modifier5;
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart($composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (6 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer5, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    $composer5.createNode(constructor);
                } else {
                    $composer5.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    str = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                    str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                } else {
                    str = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                    str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i20 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    int i21 = ((6 >> 6) & 112) | 6;
                    BoxScope $this$InlineVoiceInputPanel_u24lambda_u24104_u24lambda_u24103 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer5, -74587657, "C635@31099L131,639@31309L30,633@30939L400:InlineVoiceInputPanel.kt#ntidds");
                    if (InlineVoiceInputPanel$lambda$13(expanded$delegate4)) {
                        keyboardArrowUp = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault());
                    } else {
                        keyboardArrowUp = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault());
                    }
                    ImageVector imageVector = keyboardArrowUp;
                    if (InlineVoiceInputPanel$lambda$13(expanded$delegate4)) {
                        i2 = R.string.voice_panel_collapse;
                    } else {
                        i2 = R.string.voice_panel_expand;
                    }
                    String strStringResource = StringResources_androidKt.stringResource(i2, $composer5, 0);
                    Modifier modifierAlign = $this$InlineVoiceInputPanel_u24lambda_u24104_u24lambda_u24103.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart());
                    $composer5.startReplaceGroup(1660165505);
                    ComposerKt.sourceInformation($composer5, r4);
                    value$iv2 = $composer5.rememberedValue();
                    if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                        expanded$delegate2 = expanded$delegate4;
                        value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$78$lambda$77(expanded$delegate2);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv2);
                    } else {
                        expanded$delegate2 = expanded$delegate4;
                    }
                    $composer5.endReplaceGroup();
                    CircleIconButton(imageVector, strStringResource, modifierAlign, (Function0) value$iv2, $composer5, 3072, 0);
                    $composer5.startReplaceGroup(1660180687);
                    ComposerKt.sourceInformation($composer5, "648@31852L237,655@32315L648,667@33001L498,647@31800L1718");
                    if (InlineVoiceInputPanel$lambda$32(mutableState)) {
                        $composer5.startReplaceGroup(1660183088);
                        ComposerKt.sourceInformation($composer5, r4);
                        value$iv9 = $composer5.rememberedValue();
                        if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                            showCorrectionConsent$delegate = mutableState;
                            value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda27
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$80$lambda$79(showCorrectionConsent$delegate);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv9);
                        } else {
                            showCorrectionConsent$delegate = mutableState;
                        }
                        $composer5.endReplaceGroup();
                        $composer2 = $composer5;
                        Function0<ScreenContextBuilder.Snapshot> function13 = function4;
                        Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function14 = function3;
                        MutableState mutableState4 = showCorrectionConsent$delegate;
                        MutableState mutableState5 = transcript$delegate;
                        AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) value$iv9, ComposableLambdaKt.rememberComposableLambda(1134984960, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$3(panelContext3, function13, scope3, function14, inputText, onInputTextChange, mutableState4, mutableState5, isCorrecting$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-704570946, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$4(panelContext3, function13, scope3, function14, inputText, onInputTextChange, mutableState4, mutableState5, isCorrecting$delegate), $composer2, 54), null, ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11022getLambda3$app_githubDebug(), ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11023getLambda4$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                    } else {
                        showCorrectionConsent$delegate = mutableState;
                        $composer2 = $composer5;
                    }
                    $composer2.endReplaceGroup();
                    if (!InlineVoiceInputPanel$lambda$19(isEditing$delegate3) || StringsKt.isBlank(InlineVoiceInputPanel$lambda$16(transcript$delegate))) {
                        str3 = r4;
                        str4 = str;
                        str5 = str2;
                        $dirty = $dirty7;
                        panelContext = panelContext3;
                        $composer3 = r9;
                        scope = r19;
                        if (InlineVoiceInputPanel$lambda$19(isEditing$delegate3)) {
                            showLanguageMenu$delegate = mutableState3;
                            z2 = true;
                            $composer2.startReplaceGroup(-68970241);
                            $composer2.endReplaceGroup();
                        } else {
                            $composer2.startReplaceGroup(-70259903);
                            ComposerKt.sourceInformation($composer2, "716@35537L1310");
                            Modifier modifier$iv3 = r27.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd());
                            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, str4);
                            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                            int $changed$iv$iv3 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str5);
                            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function7 = constructor2;
                                $composer2.createNode(function7);
                            } else {
                                function7 = constructor2;
                                $composer2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i22 = ($changed$iv$iv$iv3 >> 6) & 14;
                            $composer$iv = $composer2;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i23 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer$iv, -1575669796, "C719@35726L45,720@35795L27,717@35608L214,723@35953L28,724@36005L824,721@35843L986:InlineVoiceInputPanel.kt#ntidds");
                            ImageVector language = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                            String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_panel_language, $composer$iv, 0);
                            $composer$iv.startReplaceGroup(1057555389);
                            ComposerKt.sourceInformation($composer$iv, str3);
                            value$iv3 = $composer$iv.rememberedValue();
                            if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                                showLanguageMenu$delegate = mutableState3;
                                value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda29
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$85$lambda$84(showLanguageMenu$delegate);
                                    }
                                };
                                $composer$iv.updateRememberedValue(value$iv3);
                            } else {
                                showLanguageMenu$delegate = mutableState3;
                            }
                            $composer$iv.endReplaceGroup();
                            CircleIconButton(language, strStringResource2, null, (Function0) value$iv3, $composer$iv, 3072, 4);
                            boolean zInlineVoiceInputPanel$lambda$50 = InlineVoiceInputPanel$lambda$50(showLanguageMenu$delegate);
                            $composer$iv.startReplaceGroup(1057560446);
                            ComposerKt.sourceInformation($composer$iv, str3);
                            value$iv4 = $composer$iv.rememberedValue();
                            if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                                value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda30
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$87$lambda$86(showLanguageMenu$delegate);
                                    }
                                };
                                $composer$iv.updateRememberedValue(value$iv4);
                            }
                            $composer$iv.endReplaceGroup();
                            z2 = true;
                            AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zInlineVoiceInputPanel$lambda$50, (Function0) value$iv4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(781866131, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$6$3(supportedLocales$delegate, locale$delegate, showLanguageMenu$delegate), $composer$iv, 54), $composer$iv, 48, 48, 2044);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            ComposerKt.sourceInformationMarkerEnd($composer$iv);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endReplaceGroup();
                        }
                    } else {
                        $composer2.startReplaceGroup(-71704286);
                        ComposerKt.sourceInformation($composer2, "687@34078L1405");
                        Modifier modifier$iv4 = $this$InlineVoiceInputPanel_u24lambda_u24104_u24lambda_u24103.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd());
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, str);
                        Alignment contentAlignment$iv3 = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                        int $changed$iv$iv4 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str2);
                        int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            $composer2.createNode(constructor4);
                        } else {
                            $composer2.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i24 = ($changed$iv$iv$iv4 >> 6) & 14;
                        Composer $composer$iv2 = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i25 = ((0 >> 6) & 112) | 6;
                        Composer $composer6 = $composer$iv2;
                        Composer $composer$iv3 = $composer$iv2;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1577114179, "C:InlineVoiceInputPanel.kt#ntidds");
                        if (InlineVoiceInputPanel$lambda$29(isCorrecting$delegate)) {
                            $composer6.startReplaceGroup(-1577128719);
                            ComposerKt.sourceInformation($composer6, "692@34365L10,689@34193L223");
                            $composer6 = $composer6;
                            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), ChatColorsKt.getChatColors($composer6, 0).m12741getSecondaryText0d7_KjU(), Dp.m7946constructorimpl(2), 0L, 0, $composer6, 390, 24);
                            $composer6.endReplaceGroup();
                            $composer$iv3 = $composer$iv3;
                            str3 = r4;
                            $dirty = $dirty7;
                            panelContext = panelContext3;
                            $composer3 = $composer5;
                            scope = r19;
                        } else {
                            $composer6.startReplaceGroup(-1576830685);
                            ComposerKt.sourceInformation($composer6, "697@34599L116,700@34743L700,695@34470L973");
                            ImageVector autoAwesome = AutoAwesomeKt.getAutoAwesome(Icons.INSTANCE.getDefault());
                            String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_correction_button_a11y, $composer6, 0);
                            $composer6.startReplaceGroup(1057522398);
                            ComposerKt.sourceInformation($composer6, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                            $composer3 = r9;
                            boolean invalid$iv13 = r9.changedInstance(panelContext3) | (($dirty7 & 3670016) == 1048576) | r9.changedInstance(r19) | (($dirty7 & 458752) == 131072) | (($dirty7 & 112) == 32) | (($dirty7 & 896) == 256);
                            Object value$iv35 = $composer6.rememberedValue();
                            if (invalid$iv13 || value$iv35 == Composer.INSTANCE.getEmpty()) {
                                panelContext = panelContext3;
                                final MutableState mutableState6 = showCorrectionConsent$delegate;
                                scope = r19;
                                $dirty = $dirty7;
                                str3 = "CC(remember):InlineVoiceInputPanel.kt#9igjgp";
                                final MutableState mutableState7 = transcript$delegate;
                                final Function0<ScreenContextBuilder.Snapshot> function15 = function4;
                                final Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function16 = function3;
                                value$iv35 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda28
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$83$lambda$82$lambda$81(panelContext, mutableState6, scope, mutableState7, isCorrecting$delegate, function15, function16, inputText, onInputTextChange);
                                    }
                                };
                                $composer6.updateRememberedValue(value$iv35);
                            } else {
                                str3 = "CC(remember):InlineVoiceInputPanel.kt#9igjgp";
                                panelContext = panelContext3;
                                $dirty = $dirty7;
                                scope = r19;
                            }
                            $composer6.endReplaceGroup();
                            CircleIconButton(autoAwesome, strStringResource3, null, (Function0) value$iv35, $composer6, 0, 4);
                            $composer6.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer6);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                        showLanguageMenu$delegate = mutableState3;
                        z2 = true;
                    }
                    if (InlineVoiceInputPanel$lambda$13(expanded$delegate2)) {
                        $composer2.startReplaceGroup(-68882108);
                        ComposerKt.sourceInformation($composer2, "758@37547L18,759@37608L139,763@37783L580,774@38398L19,775@38454L186,779@38679L28,745@36907L1915");
                        String strInlineVoiceInputPanel$lambda$17 = InlineVoiceInputPanel$lambda$16(transcript$delegate);
                        boolean zInlineVoiceInputPanel$lambda$19 = InlineVoiceInputPanel$lambda$19(isEditing$delegate3);
                        boolean zInlineVoiceInputPanel$lambda$35 = InlineVoiceInputPanel$lambda$35(permissionDenied$delegate);
                        String strInlineVoiceInputPanel$lambda$38 = InlineVoiceInputPanel$lambda$38(transcribeError$delegate);
                        int iInlineVoiceInputPanel$lambda$41 = InlineVoiceInputPanel$lambda$41(mutableIntState);
                        int iInlineVoiceInputPanel$lambda$44 = InlineVoiceInputPanel$lambda$44(resultTipIndex$delegate2);
                        List<Float> listInlineVoiceInputPanel$lambda$11 = InlineVoiceInputPanel$lambda$11(levels$delegate);
                        ContextUsageHint contextUsageHintInlineVoiceInputPanel$lambda$22 = InlineVoiceInputPanel$lambda$22(shownUsageHint$delegate);
                        boolean zInlineVoiceInputPanel$lambda$5 = InlineVoiceInputPanel$lambda$5(asrStalled$delegate);
                        $composer2.startReplaceGroup(1660365109);
                        ComposerKt.sourceInformation($composer2, str3);
                        isTranscribing = isTranscribing2;
                        isRecording = isRecording2;
                        scope2 = scope;
                        panelContext2 = panelContext;
                        boolean zChanged = $composer3.changed(isTranscribing) | $composer3.changed(isRecording) | $composer3.changedInstance(scope2) | $composer3.changedInstance(ensureMicPermission) | $composer3.changedInstance(panelContext2) | $composer3.changedInstance(choice);
                        if (($dirty & 112) == 32) {
                            z5 = z2;
                        } else {
                            z5 = false;
                        }
                        boolean z7 = zChanged | z5;
                        $dirty4 = $dirty;
                        if (($dirty4 & 896) == 256) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        invalid$iv3 = z7 | z6;
                        Composer $this$cache$iv7 = $composer2;
                        Object it$iv26 = $this$cache$iv7.rememberedValue();
                        if (!invalid$iv3 || it$iv26 == Composer.INSTANCE.getEmpty()) {
                            transcript$delegate3 = transcript$delegate;
                            $dirty5 = $dirty4;
                            i3 = 0;
                            i6 = 256;
                            value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$90$lambda$89(isTranscribing, isRecording, scope2, ensureMicPermission, permissionDenied$delegate, isEditing$delegate3, panelContext2, editSnapshot$delegate2, transcript$delegate3, choice, captureBase$delegate, transcribeError$delegate, inputText, onInputTextChange);
                                }
                            };
                            $this$cache$iv7.updateRememberedValue(value$iv6);
                        } else {
                            $dirty5 = $dirty4;
                            transcript$delegate3 = transcript$delegate;
                            i3 = 0;
                            i6 = 256;
                            value$iv6 = it$iv26;
                        }
                        Function0 function17 = (Function0) value$iv6;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(1660367182);
                        ComposerKt.sourceInformation($composer2, str3);
                        if (($dirty5 & 112) == 32) {
                            i7 = 1;
                        } else {
                            i7 = i3;
                        }
                        if (($dirty5 & 896) == i6) {
                            i8 = 1;
                        } else {
                            i8 = i3;
                        }
                        i9 = i7 | i8;
                        $this$cache$iv4 = $composer2;
                        it$iv4 = $this$cache$iv4.rememberedValue();
                        if (i9 == 0 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                            transcript$delegate2 = transcript$delegate3;
                            Object value$iv36 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$92$lambda$91(inputText, onInputTextChange, transcript$delegate2, (String) obj);
                                }
                            };
                            $this$cache$iv4.updateRememberedValue(value$iv36);
                            it$iv4 = value$iv36;
                        } else {
                            transcript$delegate2 = transcript$delegate3;
                        }
                        Function1 function18 = (Function1) it$iv4;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(1660373223);
                        ComposerKt.sourceInformation($composer2, str3);
                        $this$cache$iv5 = $composer2;
                        it$iv5 = $this$cache$iv5.rememberedValue();
                        if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                            isEditing$delegate2 = isEditing$delegate3;
                            editSnapshot$delegate = editSnapshot$delegate2;
                            value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$94$lambda$93(isEditing$delegate2, transcript$delegate2, editSnapshot$delegate);
                                }
                            };
                            $this$cache$iv5.updateRememberedValue(value$iv7);
                        } else {
                            isEditing$delegate2 = isEditing$delegate3;
                            editSnapshot$delegate = editSnapshot$delegate2;
                            value$iv7 = it$iv5;
                        }
                        Function0 function19 = (Function0) value$iv7;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(1660392342);
                        ComposerKt.sourceInformation($composer2, str3);
                        invalid$iv4 = $composer2.changedInstance(panelContext2);
                        Composer $this$cache$iv8 = $composer2;
                        it$iv6 = $this$cache$iv8.rememberedValue();
                        if (!invalid$iv4 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv37 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$96$lambda$95(panelContext2, editSnapshot$delegate, isEditing$delegate2, transcript$delegate2);
                                }
                            };
                            $this$cache$iv8.updateRememberedValue(value$iv37);
                            it$iv6 = value$iv37;
                        }
                        Function0 function20 = (Function0) it$iv6;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(1660394301);
                        ComposerKt.sourceInformation($composer2, str3);
                        if (($dirty5 & 112) == 32) {
                            i10 = 1;
                        } else {
                            i10 = i3;
                        }
                        if (($dirty5 & 896) == 256) {
                            i11 = 1;
                        } else {
                            i11 = i3;
                        }
                        i12 = i10 | i11;
                        Composer $this$cache$iv9 = $composer2;
                        it$iv7 = $this$cache$iv9.rememberedValue();
                        if (i12 == 0 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv38 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda13
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$98$lambda$97(transcript$delegate2, inputText, onInputTextChange);
                                }
                            };
                            $this$cache$iv9.updateRememberedValue(value$iv38);
                            it$iv7 = value$iv38;
                        }
                        Function0 function21 = (Function0) it$iv7;
                        $composer2.endReplaceGroup();
                        $composer2.startReplaceGroup(1660401343);
                        ComposerKt.sourceInformation($composer2, str3);
                        $this$cache$iv6 = $composer2;
                        value$iv8 = $this$cache$iv6.rememberedValue();
                        if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                            showModelSelector$delegate = mutableState2;
                            value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda14
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$100$lambda$99(showModelSelector$delegate);
                                }
                            };
                            $this$cache$iv6.updateRememberedValue(value$iv8);
                        } else {
                            showModelSelector$delegate = mutableState2;
                        }
                        $composer2.endReplaceGroup();
                        ExpandedContent(strInlineVoiceInputPanel$lambda$17, zInlineVoiceInputPanel$lambda$19, isRecording, isTranscribing, zInlineVoiceInputPanel$lambda$35, strInlineVoiceInputPanel$lambda$38, iInlineVoiceInputPanel$lambda$41, iInlineVoiceInputPanel$lambda$44, listInlineVoiceInputPanel$lambda$11, groupName, modelLabel, function17, function18, function19, function20, function21, (Function0) value$iv8, contextUsageHintInlineVoiceInputPanel$lambda$22, zInlineVoiceInputPanel$lambda$5, onSwitchModel, $composer2, 0, 1575936, 0);
                        $composer2.endReplaceGroup();
                        $dirty3 = $dirty5;
                        isEditing$delegate = isEditing$delegate2;
                    } else {
                        $dirty2 = $dirty;
                        transcript$delegate2 = transcript$delegate;
                        str3 = str3;
                        $composer3 = $composer3;
                        isTranscribing = r166;
                        scope2 = scope;
                        isRecording = isRecording2;
                        panelContext2 = panelContext;
                        i3 = 0;
                        showModelSelector$delegate = mutableState2;
                        $composer2.startReplaceGroup(-66992875);
                        ComposerKt.sourceInformation($composer2, "789@39089L18,784@38860L362");
                        String strInlineVoiceInputPanel$lambda$18 = InlineVoiceInputPanel$lambda$16(transcript$delegate2);
                        List<Float> listInlineVoiceInputPanel$lambda$12 = InlineVoiceInputPanel$lambda$11(levels$delegate);
                        $composer2.startReplaceGroup(1660414453);
                        ComposerKt.sourceInformation($composer2, str3);
                        boolean zChanged2 = $composer3.changed(isTranscribing) | $composer3.changed(isRecording) | $composer3.changedInstance(scope2) | $composer3.changedInstance(ensureMicPermission) | $composer3.changedInstance(panelContext2) | $composer3.changedInstance(choice);
                        if (($dirty2 & 112) == 32) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z8 = zChanged2 | z3;
                        if (($dirty2 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv = z8 | z4;
                        Composer $this$cache$iv10 = $composer2;
                        value$iv5 = $this$cache$iv10.rememberedValue();
                        if (invalid$iv) {
                            $dirty3 = $dirty2;
                        } else {
                            $dirty3 = $dirty2;
                            if (value$iv5 == Composer.INSTANCE.getEmpty()) {
                                isEditing$delegate = isEditing$delegate3;
                            }
                            $composer2.endReplaceGroup();
                            CompactContent(strInlineVoiceInputPanel$lambda$18, isRecording, isTranscribing, listInlineVoiceInputPanel$lambda$12, (Function0) value$iv5, InlineVoiceInputPanel$lambda$5(asrStalled$delegate), onSwitchModel, $composer2, 0, 0);
                            $composer2.endReplaceGroup();
                        }
                        isEditing$delegate = isEditing$delegate3;
                        value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$102$lambda$101(isTranscribing, isRecording, scope2, ensureMicPermission, permissionDenied$delegate, isEditing$delegate, panelContext2, editSnapshot$delegate2, transcript$delegate2, choice, captureBase$delegate, transcribeError$delegate, inputText, onInputTextChange);
                            }
                        };
                        $this$cache$iv10.updateRememberedValue(value$iv5);
                        $composer2.endReplaceGroup();
                        CompactContent(strInlineVoiceInputPanel$lambda$18, isRecording, isTranscribing, listInlineVoiceInputPanel$lambda$12, (Function0) value$iv5, InlineVoiceInputPanel$lambda$5(asrStalled$delegate), onSwitchModel, $composer2, 0, 0);
                        $composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    r4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r4);
                    ComposerKt.sourceInformationMarkerEnd(r4);
                    ComposerKt.sourceInformationMarkerEnd(r4);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    ComposerKt.sourceInformationMarkerEnd($composer5);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    failedPrompt = VoiceSendGate.INSTANCE.getQueue().getCurrent();
                    $composer3.startReplaceGroup(-1415185540);
                    ComposerKt.sourceInformation($composer3, "811@40143L2,822@40547L194,813@40245L272,810@40099L887");
                    if (failedPrompt == null && InlineVoiceInputPanel$lambda$3(sttState$delegate) == RecognitionState.IDLE && !InlineVoiceInputPanel$lambda$19(isEditing$delegate)) {
                        final SpeechRecognitionManager.FailedAudio failed = failedPrompt.getAudio();
                        $composer3.startReplaceGroup(-1415182129);
                        ComposerKt.sourceInformation($composer3, "806@39916L44");
                        if (failed.getError() == RecognitionError.TIMED_OUT) {
                            i5 = i3;
                            it = StringResources_androidKt.stringResource(R.string.voice_asr_timed_out, $composer3, i5);
                        } else {
                            i5 = i3;
                            it = failed.getMessage();
                            if (it == null) {
                                it = failed.getError().name();
                            } else {
                                if (StringsKt.isBlank(it)) {
                                    it = null;
                                }
                                if (it == null) {
                                    it = failed.getError().name();
                                }
                            }
                        }
                        $composer3.endReplaceGroup();
                        final String reason = it;
                        $composer3.startReplaceGroup(-1415172313);
                        ComposerKt.sourceInformation($composer3, str3);
                        Composer $this$cache$iv11 = $composer3;
                        Object it$iv27 = $this$cache$iv11.rememberedValue();
                        if (it$iv27 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv39 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda16
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            $this$cache$iv11.updateRememberedValue(value$iv39);
                            it$iv27 = value$iv39;
                        }
                        $composer3.endReplaceGroup();
                        $composer4 = $composer3;
                        i4 = 0;
                        AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv27, ComposableLambdaKt.rememberComposableLambda(-2003397445, true, new AnonymousClass14(inputText, onInputTextChange, panelContext2, transcript$delegate2, captureBase$delegate, transcribeError$delegate, isEditing$delegate, permissionDenied$delegate), $composer4, 54), null, ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11026getLambda7$app_githubDebug(), null, ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11027getLambda8$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(1703386006, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt.InlineVoiceInputPanel.15
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer7, int $changed2) {
                                ComposerKt.sourceInformation($composer7, "C815@40289L195,814@40263L240:InlineVoiceInputPanel.kt#ntidds");
                                if (($changed2 & 3) != 2 || !$composer7.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1703386006, $changed2, -1, "com.openminis.app.ui.chat.voice.InlineVoiceInputPanel.<anonymous> (InlineVoiceInputPanel.kt:814)");
                                    }
                                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_asr_failed_message, new Object[]{Integer.valueOf((int) Math.rint(failed.getSeconds())), reason}, $composer7, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer7, 0, 0, 131070);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer7.skipToGroupEnd();
                            }
                        }, $composer4, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer4, 1772598, 0, 16276);
                    } else {
                        i4 = i3;
                        $composer4 = $composer3;
                    }
                    $composer4.endReplaceGroup();
                    $composer4.startReplaceGroup(-1415142227);
                    ComposerKt.sourceInformation($composer4, str3);
                    $this$cache$iv = $composer4;
                    it$iv = $this$cache$iv.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv40 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$109$lambda$108(showModelSelector$delegate);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv40);
                        it$iv = value$iv40;
                    }
                    $composer4.endReplaceGroup();
                    function0RememberReopenOnResume = ReopenOnResumeKt.rememberReopenOnResume((Function0) it$iv, $composer4, 6);
                    if (InlineVoiceInputPanel$lambda$47(showModelSelector$delegate)) {
                        $composer4.startReplaceGroup(-1415136542);
                        ComposerKt.sourceInformation($composer4, str3);
                        $this$cache$iv2 = $composer4;
                        it$iv2 = $this$cache$iv2.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv41 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$111$lambda$110(showModelSelector$delegate);
                                }
                            };
                            $this$cache$iv2.updateRememberedValue(value$iv41);
                            it$iv2 = value$iv41;
                        }
                        Function0 function22 = (Function0) it$iv2;
                        $composer4.endReplaceGroup();
                        $composer4.startReplaceGroup(-1415133942);
                        ComposerKt.sourceInformation($composer4, "*843@41366L153");
                        if (function5 == null) {
                            function9 = null;
                        } else {
                            function8 = function5;
                            $composer4.startReplaceGroup(-760657123);
                            ComposerKt.sourceInformation($composer4, str3);
                            invalid$iv2 = $composer4.changed(function0RememberReopenOnResume) | $composer4.changed(function8);
                            $this$cache$iv3 = $composer4;
                            it$iv3 = $this$cache$iv3.rememberedValue();
                            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv42 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda20
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$114$lambda$113$lambda$112(function0RememberReopenOnResume, function8, showModelSelector$delegate, (String) obj);
                                    }
                                };
                                $this$cache$iv3.updateRememberedValue(value$iv42);
                                it$iv3 = value$iv42;
                            }
                            function9 = (Function1) it$iv3;
                            $composer4.endReplaceGroup();
                        }
                        $composer4.endReplaceGroup();
                        VoiceInputPickerSheetKt.VoiceInputPickerSheet(providerRepository, function22, function9, $composer4, ($dirty3 & 14) | 48, 0);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i26 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i27 = ((6 >> 6) & 112) | 6;
                BoxScope $this$InlineVoiceInputPanel_u24lambda_u24104_u24lambda_u24104 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer5, -74587657, "C635@31099L131,639@31309L30,633@30939L400:InlineVoiceInputPanel.kt#ntidds");
                if (InlineVoiceInputPanel$lambda$13(expanded$delegate4)) {
                    keyboardArrowUp = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault());
                } else {
                    keyboardArrowUp = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault());
                }
                ImageVector imageVector2 = keyboardArrowUp;
                if (InlineVoiceInputPanel$lambda$13(expanded$delegate4)) {
                    i2 = R.string.voice_panel_collapse;
                } else {
                    i2 = R.string.voice_panel_expand;
                }
                String strStringResource4 = StringResources_androidKt.stringResource(i2, $composer5, 0);
                Modifier modifierAlign2 = $this$InlineVoiceInputPanel_u24lambda_u24104_u24lambda_u24104.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart());
                $composer5.startReplaceGroup(1660165505);
                ComposerKt.sourceInformation($composer5, r4);
                value$iv2 = $composer5.rememberedValue();
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    expanded$delegate2 = expanded$delegate4;
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$78$lambda$77(expanded$delegate2);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv2);
                } else {
                    expanded$delegate2 = expanded$delegate4;
                }
                $composer5.endReplaceGroup();
                CircleIconButton(imageVector2, strStringResource4, modifierAlign2, (Function0) value$iv2, $composer5, 3072, 0);
                $composer5.startReplaceGroup(1660180687);
                ComposerKt.sourceInformation($composer5, "648@31852L237,655@32315L648,667@33001L498,647@31800L1718");
                if (InlineVoiceInputPanel$lambda$32(mutableState)) {
                    $composer5.startReplaceGroup(1660183088);
                    ComposerKt.sourceInformation($composer5, r4);
                    value$iv9 = $composer5.rememberedValue();
                    if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                        showCorrectionConsent$delegate = mutableState;
                        value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$80$lambda$79(showCorrectionConsent$delegate);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv9);
                    } else {
                        showCorrectionConsent$delegate = mutableState;
                    }
                    $composer5.endReplaceGroup();
                    $composer2 = $composer5;
                    Function0<ScreenContextBuilder.Snapshot> function110 = function4;
                    Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function111 = function3;
                    MutableState mutableState8 = showCorrectionConsent$delegate;
                    MutableState mutableState9 = transcript$delegate;
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) value$iv9, ComposableLambdaKt.rememberComposableLambda(1134984960, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$3(panelContext3, function110, scope3, function111, inputText, onInputTextChange, mutableState8, mutableState9, isCorrecting$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-704570946, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$4(panelContext3, function110, scope3, function111, inputText, onInputTextChange, mutableState8, mutableState9, isCorrecting$delegate), $composer2, 54), null, ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11022getLambda3$app_githubDebug(), ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11023getLambda4$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                } else {
                    showCorrectionConsent$delegate = mutableState;
                    $composer2 = $composer5;
                }
                $composer2.endReplaceGroup();
                if (InlineVoiceInputPanel$lambda$19(isEditing$delegate3)) {
                    str3 = r4;
                    str4 = str;
                    str5 = str2;
                    $dirty = $dirty7;
                    panelContext = panelContext3;
                    $composer3 = r9;
                    scope = r19;
                    if (InlineVoiceInputPanel$lambda$19(isEditing$delegate3)) {
                        $composer2.startReplaceGroup(-70259903);
                        ComposerKt.sourceInformation($composer2, "716@35537L1310");
                        Modifier modifier$iv5 = r27.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd());
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, str4);
                        Alignment contentAlignment$iv4 = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str5);
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function7 = constructor2;
                            $composer2.createNode(function7);
                        } else {
                            function7 = constructor2;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash5);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i28 = ($changed$iv$iv$iv5 >> 6) & 14;
                        $composer$iv = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        int i29 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1575669796, "C719@35726L45,720@35795L27,717@35608L214,723@35953L28,724@36005L824,721@35843L986:InlineVoiceInputPanel.kt#ntidds");
                        ImageVector language2 = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                        String strStringResource5 = StringResources_androidKt.stringResource(R.string.voice_panel_language, $composer$iv, 0);
                        $composer$iv.startReplaceGroup(1057555389);
                        ComposerKt.sourceInformation($composer$iv, str3);
                        value$iv3 = $composer$iv.rememberedValue();
                        if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                            showLanguageMenu$delegate = mutableState3;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda29
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$85$lambda$84(showLanguageMenu$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv3);
                        } else {
                            showLanguageMenu$delegate = mutableState3;
                        }
                        $composer$iv.endReplaceGroup();
                        CircleIconButton(language2, strStringResource5, null, (Function0) value$iv3, $composer$iv, 3072, 4);
                        boolean zInlineVoiceInputPanel$lambda$51 = InlineVoiceInputPanel$lambda$50(showLanguageMenu$delegate);
                        $composer$iv.startReplaceGroup(1057560446);
                        ComposerKt.sourceInformation($composer$iv, str3);
                        value$iv4 = $composer$iv.rememberedValue();
                        if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$87$lambda$86(showLanguageMenu$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv4);
                        }
                        $composer$iv.endReplaceGroup();
                        z2 = true;
                        AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zInlineVoiceInputPanel$lambda$51, (Function0) value$iv4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(781866131, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$6$3(supportedLocales$delegate, locale$delegate, showLanguageMenu$delegate), $composer$iv, 54), $composer$iv, 48, 48, 2044);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                    } else {
                        showLanguageMenu$delegate = mutableState3;
                        z2 = true;
                        $composer2.startReplaceGroup(-68970241);
                        $composer2.endReplaceGroup();
                    }
                } else {
                    str3 = r4;
                    str4 = str;
                    str5 = str2;
                    $dirty = $dirty7;
                    panelContext = panelContext3;
                    $composer3 = r9;
                    scope = r19;
                    if (InlineVoiceInputPanel$lambda$19(isEditing$delegate3)) {
                        $composer2.startReplaceGroup(-70259903);
                        ComposerKt.sourceInformation($composer2, "716@35537L1310");
                        Modifier modifier$iv6 = r27.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd());
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, str4);
                        Alignment contentAlignment$iv5 = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv7 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                        int $changed$iv$iv6 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str5);
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function7 = constructor2;
                            $composer2.createNode(function7);
                        } else {
                            function7 = constructor2;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i210 = ($changed$iv$iv$iv6 >> 6) & 14;
                        $composer$iv = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        int i211 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1575669796, "C719@35726L45,720@35795L27,717@35608L214,723@35953L28,724@36005L824,721@35843L986:InlineVoiceInputPanel.kt#ntidds");
                        ImageVector language3 = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                        String strStringResource6 = StringResources_androidKt.stringResource(R.string.voice_panel_language, $composer$iv, 0);
                        $composer$iv.startReplaceGroup(1057555389);
                        ComposerKt.sourceInformation($composer$iv, str3);
                        value$iv3 = $composer$iv.rememberedValue();
                        if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                            showLanguageMenu$delegate = mutableState3;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda29
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$85$lambda$84(showLanguageMenu$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv3);
                        } else {
                            showLanguageMenu$delegate = mutableState3;
                        }
                        $composer$iv.endReplaceGroup();
                        CircleIconButton(language3, strStringResource6, null, (Function0) value$iv3, $composer$iv, 3072, 4);
                        boolean zInlineVoiceInputPanel$lambda$52 = InlineVoiceInputPanel$lambda$50(showLanguageMenu$delegate);
                        $composer$iv.startReplaceGroup(1057560446);
                        ComposerKt.sourceInformation($composer$iv, str3);
                        value$iv4 = $composer$iv.rememberedValue();
                        if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$87$lambda$86(showLanguageMenu$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv4);
                        }
                        $composer$iv.endReplaceGroup();
                        z2 = true;
                        AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zInlineVoiceInputPanel$lambda$52, (Function0) value$iv4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(781866131, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$6$3(supportedLocales$delegate, locale$delegate, showLanguageMenu$delegate), $composer$iv, 54), $composer$iv, 48, 48, 2044);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                    } else {
                        showLanguageMenu$delegate = mutableState3;
                        z2 = true;
                        $composer2.startReplaceGroup(-68970241);
                        $composer2.endReplaceGroup();
                    }
                }
                if (InlineVoiceInputPanel$lambda$13(expanded$delegate2)) {
                    $composer2.startReplaceGroup(-68882108);
                    ComposerKt.sourceInformation($composer2, "758@37547L18,759@37608L139,763@37783L580,774@38398L19,775@38454L186,779@38679L28,745@36907L1915");
                    String strInlineVoiceInputPanel$lambda$19 = InlineVoiceInputPanel$lambda$16(transcript$delegate);
                    boolean zInlineVoiceInputPanel$lambda$110 = InlineVoiceInputPanel$lambda$19(isEditing$delegate3);
                    boolean zInlineVoiceInputPanel$lambda$36 = InlineVoiceInputPanel$lambda$35(permissionDenied$delegate);
                    String strInlineVoiceInputPanel$lambda$39 = InlineVoiceInputPanel$lambda$38(transcribeError$delegate);
                    int iInlineVoiceInputPanel$lambda$42 = InlineVoiceInputPanel$lambda$41(mutableIntState);
                    int iInlineVoiceInputPanel$lambda$45 = InlineVoiceInputPanel$lambda$44(resultTipIndex$delegate2);
                    List<Float> listInlineVoiceInputPanel$lambda$13 = InlineVoiceInputPanel$lambda$11(levels$delegate);
                    ContextUsageHint contextUsageHintInlineVoiceInputPanel$lambda$23 = InlineVoiceInputPanel$lambda$22(shownUsageHint$delegate);
                    boolean zInlineVoiceInputPanel$lambda$6 = InlineVoiceInputPanel$lambda$5(asrStalled$delegate);
                    $composer2.startReplaceGroup(1660365109);
                    ComposerKt.sourceInformation($composer2, str3);
                    isTranscribing = isTranscribing2;
                    isRecording = isRecording2;
                    scope2 = scope;
                    panelContext2 = panelContext;
                    boolean zChanged3 = $composer3.changed(isTranscribing) | $composer3.changed(isRecording) | $composer3.changedInstance(scope2) | $composer3.changedInstance(ensureMicPermission) | $composer3.changedInstance(panelContext2) | $composer3.changedInstance(choice);
                    if (($dirty & 112) == 32) {
                        z5 = z2;
                    } else {
                        z5 = false;
                    }
                    boolean z9 = zChanged3 | z5;
                    $dirty4 = $dirty;
                    if (($dirty4 & 896) == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv3 = z9 | z6;
                    Composer $this$cache$iv12 = $composer2;
                    Object it$iv28 = $this$cache$iv12.rememberedValue();
                    if (invalid$iv3) {
                    }
                    transcript$delegate3 = transcript$delegate;
                    $dirty5 = $dirty4;
                    i3 = 0;
                    i6 = 256;
                    value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$90$lambda$89(isTranscribing, isRecording, scope2, ensureMicPermission, permissionDenied$delegate, isEditing$delegate3, panelContext2, editSnapshot$delegate2, transcript$delegate3, choice, captureBase$delegate, transcribeError$delegate, inputText, onInputTextChange);
                        }
                    };
                    $this$cache$iv12.updateRememberedValue(value$iv6);
                    Function0 function112 = (Function0) value$iv6;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1660367182);
                    ComposerKt.sourceInformation($composer2, str3);
                    if (($dirty5 & 112) == 32) {
                        i7 = 1;
                    } else {
                        i7 = i3;
                    }
                    if (($dirty5 & 896) == i6) {
                        i8 = 1;
                    } else {
                        i8 = i3;
                    }
                    i9 = i7 | i8;
                    $this$cache$iv4 = $composer2;
                    it$iv4 = $this$cache$iv4.rememberedValue();
                    if (i9 == 0) {
                        transcript$delegate2 = transcript$delegate3;
                        Object value$iv310 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$92$lambda$91(inputText, onInputTextChange, transcript$delegate2, (String) obj);
                            }
                        };
                        $this$cache$iv4.updateRememberedValue(value$iv310);
                        it$iv4 = value$iv310;
                    } else {
                        transcript$delegate2 = transcript$delegate3;
                        Object value$iv311 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$92$lambda$91(inputText, onInputTextChange, transcript$delegate2, (String) obj);
                            }
                        };
                        $this$cache$iv4.updateRememberedValue(value$iv311);
                        it$iv4 = value$iv311;
                    }
                    Function1 function113 = (Function1) it$iv4;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1660373223);
                    ComposerKt.sourceInformation($composer2, str3);
                    $this$cache$iv5 = $composer2;
                    it$iv5 = $this$cache$iv5.rememberedValue();
                    if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                        isEditing$delegate2 = isEditing$delegate3;
                        editSnapshot$delegate = editSnapshot$delegate2;
                        value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$94$lambda$93(isEditing$delegate2, transcript$delegate2, editSnapshot$delegate);
                            }
                        };
                        $this$cache$iv5.updateRememberedValue(value$iv7);
                    } else {
                        isEditing$delegate2 = isEditing$delegate3;
                        editSnapshot$delegate = editSnapshot$delegate2;
                        value$iv7 = it$iv5;
                    }
                    Function0 function114 = (Function0) value$iv7;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1660392342);
                    ComposerKt.sourceInformation($composer2, str3);
                    invalid$iv4 = $composer2.changedInstance(panelContext2);
                    Composer $this$cache$iv13 = $composer2;
                    it$iv6 = $this$cache$iv13.rememberedValue();
                    if (!invalid$iv4) {
                    }
                    Object value$iv312 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$96$lambda$95(panelContext2, editSnapshot$delegate, isEditing$delegate2, transcript$delegate2);
                        }
                    };
                    $this$cache$iv13.updateRememberedValue(value$iv312);
                    it$iv6 = value$iv312;
                    Function0 function23 = (Function0) it$iv6;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1660394301);
                    ComposerKt.sourceInformation($composer2, str3);
                    if (($dirty5 & 112) == 32) {
                        i10 = 1;
                    } else {
                        i10 = i3;
                    }
                    if (($dirty5 & 896) == 256) {
                        i11 = 1;
                    } else {
                        i11 = i3;
                    }
                    i12 = i10 | i11;
                    Composer $this$cache$iv14 = $composer2;
                    it$iv7 = $this$cache$iv14.rememberedValue();
                    if (i12 == 0) {
                    }
                    Object value$iv313 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$98$lambda$97(transcript$delegate2, inputText, onInputTextChange);
                        }
                    };
                    $this$cache$iv14.updateRememberedValue(value$iv313);
                    it$iv7 = value$iv313;
                    Function0 function24 = (Function0) it$iv7;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1660401343);
                    ComposerKt.sourceInformation($composer2, str3);
                    $this$cache$iv6 = $composer2;
                    value$iv8 = $this$cache$iv6.rememberedValue();
                    if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                        showModelSelector$delegate = mutableState2;
                        value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$100$lambda$99(showModelSelector$delegate);
                            }
                        };
                        $this$cache$iv6.updateRememberedValue(value$iv8);
                    } else {
                        showModelSelector$delegate = mutableState2;
                    }
                    $composer2.endReplaceGroup();
                    ExpandedContent(strInlineVoiceInputPanel$lambda$19, zInlineVoiceInputPanel$lambda$110, isRecording, isTranscribing, zInlineVoiceInputPanel$lambda$36, strInlineVoiceInputPanel$lambda$39, iInlineVoiceInputPanel$lambda$42, iInlineVoiceInputPanel$lambda$45, listInlineVoiceInputPanel$lambda$13, groupName, modelLabel, function112, function113, function114, function23, function24, (Function0) value$iv8, contextUsageHintInlineVoiceInputPanel$lambda$23, zInlineVoiceInputPanel$lambda$6, onSwitchModel, $composer2, 0, 1575936, 0);
                    $composer2.endReplaceGroup();
                    $dirty3 = $dirty5;
                    isEditing$delegate = isEditing$delegate2;
                } else {
                    $dirty2 = $dirty;
                    transcript$delegate2 = transcript$delegate;
                    str3 = str3;
                    $composer3 = $composer3;
                    isTranscribing = r166;
                    scope2 = scope;
                    isRecording = isRecording2;
                    panelContext2 = panelContext;
                    i3 = 0;
                    showModelSelector$delegate = mutableState2;
                    $composer2.startReplaceGroup(-66992875);
                    ComposerKt.sourceInformation($composer2, "789@39089L18,784@38860L362");
                    String strInlineVoiceInputPanel$lambda$110 = InlineVoiceInputPanel$lambda$16(transcript$delegate2);
                    List<Float> listInlineVoiceInputPanel$lambda$14 = InlineVoiceInputPanel$lambda$11(levels$delegate);
                    $composer2.startReplaceGroup(1660414453);
                    ComposerKt.sourceInformation($composer2, str3);
                    boolean zChanged4 = $composer3.changed(isTranscribing) | $composer3.changed(isRecording) | $composer3.changedInstance(scope2) | $composer3.changedInstance(ensureMicPermission) | $composer3.changedInstance(panelContext2) | $composer3.changedInstance(choice);
                    if (($dirty2 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z10 = zChanged4 | z3;
                    if (($dirty2 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z10 | z4;
                    Composer $this$cache$iv15 = $composer2;
                    value$iv5 = $this$cache$iv15.rememberedValue();
                    if (invalid$iv) {
                        $dirty3 = $dirty2;
                        if (value$iv5 == Composer.INSTANCE.getEmpty()) {
                            isEditing$delegate = isEditing$delegate3;
                        }
                        $composer2.endReplaceGroup();
                        CompactContent(strInlineVoiceInputPanel$lambda$110, isRecording, isTranscribing, listInlineVoiceInputPanel$lambda$14, (Function0) value$iv5, InlineVoiceInputPanel$lambda$5(asrStalled$delegate), onSwitchModel, $composer2, 0, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $dirty3 = $dirty2;
                    }
                    isEditing$delegate = isEditing$delegate3;
                    value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$102$lambda$101(isTranscribing, isRecording, scope2, ensureMicPermission, permissionDenied$delegate, isEditing$delegate, panelContext2, editSnapshot$delegate2, transcript$delegate2, choice, captureBase$delegate, transcribeError$delegate, inputText, onInputTextChange);
                        }
                    };
                    $this$cache$iv15.updateRememberedValue(value$iv5);
                    $composer2.endReplaceGroup();
                    CompactContent(strInlineVoiceInputPanel$lambda$110, isRecording, isTranscribing, listInlineVoiceInputPanel$lambda$14, (Function0) value$iv5, InlineVoiceInputPanel$lambda$5(asrStalled$delegate), onSwitchModel, $composer2, 0, 0);
                    $composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                r4.endNode();
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                failedPrompt = VoiceSendGate.INSTANCE.getQueue().getCurrent();
                $composer3.startReplaceGroup(-1415185540);
                ComposerKt.sourceInformation($composer3, "811@40143L2,822@40547L194,813@40245L272,810@40099L887");
                if (failedPrompt == null) {
                    i4 = i3;
                    $composer4 = $composer3;
                } else {
                    i4 = i3;
                    $composer4 = $composer3;
                }
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(-1415142227);
                ComposerKt.sourceInformation($composer4, str3);
                $this$cache$iv = $composer4;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv43 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$109$lambda$108(showModelSelector$delegate);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv43);
                    it$iv = value$iv43;
                }
                $composer4.endReplaceGroup();
                function0RememberReopenOnResume = ReopenOnResumeKt.rememberReopenOnResume((Function0) it$iv, $composer4, 6);
                if (InlineVoiceInputPanel$lambda$47(showModelSelector$delegate)) {
                    $composer4.startReplaceGroup(-1415136542);
                    ComposerKt.sourceInformation($composer4, str3);
                    $this$cache$iv2 = $composer4;
                    it$iv2 = $this$cache$iv2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv44 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$111$lambda$110(showModelSelector$delegate);
                            }
                        };
                        $this$cache$iv2.updateRememberedValue(value$iv44);
                        it$iv2 = value$iv44;
                    }
                    Function0 function25 = (Function0) it$iv2;
                    $composer4.endReplaceGroup();
                    $composer4.startReplaceGroup(-1415133942);
                    ComposerKt.sourceInformation($composer4, "*843@41366L153");
                    if (function5 == null) {
                        function9 = null;
                    } else {
                        function8 = function5;
                        $composer4.startReplaceGroup(-760657123);
                        ComposerKt.sourceInformation($composer4, str3);
                        invalid$iv2 = $composer4.changed(function0RememberReopenOnResume) | $composer4.changed(function8);
                        $this$cache$iv3 = $composer4;
                        it$iv3 = $this$cache$iv3.rememberedValue();
                        if (invalid$iv2) {
                            Object value$iv45 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$114$lambda$113$lambda$112(function0RememberReopenOnResume, function8, showModelSelector$delegate, (String) obj);
                                }
                            };
                            $this$cache$iv3.updateRememberedValue(value$iv45);
                            it$iv3 = value$iv45;
                        } else {
                            Object value$iv46 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$114$lambda$113$lambda$112(function0RememberReopenOnResume, function8, showModelSelector$delegate, (String) obj);
                                }
                            };
                            $this$cache$iv3.updateRememberedValue(value$iv46);
                            it$iv3 = value$iv46;
                        }
                        function9 = (Function1) it$iv3;
                        $composer4.endReplaceGroup();
                    }
                    $composer4.endReplaceGroup();
                    VoiceInputPickerSheetKt.VoiceInputPickerSheet(providerRepository, function25, function9, $composer4, ($dirty3 & 14) | 48, 0);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i110 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i111 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -2115725084, "C631@30835L8411:InlineVoiceInputPanel.kt#ntidds");
            modifier2 = modifier5;
            Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer5, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv6 = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
            int $changed$iv$iv7 = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv8 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer5, modifier$iv7);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                $composer5.createNode(constructor);
            } else {
                $composer5.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                str = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i212 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i213 = ((6 >> 6) & 112) | 6;
                BoxScope $this$InlineVoiceInputPanel_u24lambda_u24104_u24lambda_u24105 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer5, -74587657, "C635@31099L131,639@31309L30,633@30939L400:InlineVoiceInputPanel.kt#ntidds");
                if (InlineVoiceInputPanel$lambda$13(expanded$delegate4)) {
                    keyboardArrowUp = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault());
                } else {
                    keyboardArrowUp = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault());
                }
                ImageVector imageVector3 = keyboardArrowUp;
                if (InlineVoiceInputPanel$lambda$13(expanded$delegate4)) {
                    i2 = R.string.voice_panel_collapse;
                } else {
                    i2 = R.string.voice_panel_expand;
                }
                String strStringResource7 = StringResources_androidKt.stringResource(i2, $composer5, 0);
                Modifier modifierAlign3 = $this$InlineVoiceInputPanel_u24lambda_u24104_u24lambda_u24105.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart());
                $composer5.startReplaceGroup(1660165505);
                ComposerKt.sourceInformation($composer5, r4);
                value$iv2 = $composer5.rememberedValue();
                if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                    expanded$delegate2 = expanded$delegate4;
                    value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$78$lambda$77(expanded$delegate2);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv2);
                } else {
                    expanded$delegate2 = expanded$delegate4;
                }
                $composer5.endReplaceGroup();
                CircleIconButton(imageVector3, strStringResource7, modifierAlign3, (Function0) value$iv2, $composer5, 3072, 0);
                $composer5.startReplaceGroup(1660180687);
                ComposerKt.sourceInformation($composer5, "648@31852L237,655@32315L648,667@33001L498,647@31800L1718");
                if (InlineVoiceInputPanel$lambda$32(mutableState)) {
                    $composer5.startReplaceGroup(1660183088);
                    ComposerKt.sourceInformation($composer5, r4);
                    value$iv9 = $composer5.rememberedValue();
                    if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                        showCorrectionConsent$delegate = mutableState;
                        value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$80$lambda$79(showCorrectionConsent$delegate);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv9);
                    } else {
                        showCorrectionConsent$delegate = mutableState;
                    }
                    $composer5.endReplaceGroup();
                    $composer2 = $composer5;
                    Function0<ScreenContextBuilder.Snapshot> function115 = function4;
                    Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function116 = function3;
                    MutableState mutableState10 = showCorrectionConsent$delegate;
                    MutableState mutableState11 = transcript$delegate;
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) value$iv9, ComposableLambdaKt.rememberComposableLambda(1134984960, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$3(panelContext3, function115, scope3, function116, inputText, onInputTextChange, mutableState10, mutableState11, isCorrecting$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-704570946, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$4(panelContext3, function115, scope3, function116, inputText, onInputTextChange, mutableState10, mutableState11, isCorrecting$delegate), $composer2, 54), null, ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11022getLambda3$app_githubDebug(), ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11023getLambda4$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                } else {
                    showCorrectionConsent$delegate = mutableState;
                    $composer2 = $composer5;
                }
                $composer2.endReplaceGroup();
                if (InlineVoiceInputPanel$lambda$19(isEditing$delegate3)) {
                    str3 = r4;
                    str4 = str;
                    str5 = str2;
                    $dirty = $dirty7;
                    panelContext = panelContext3;
                    $composer3 = r9;
                    scope = r19;
                    if (InlineVoiceInputPanel$lambda$19(isEditing$delegate3)) {
                        $composer2.startReplaceGroup(-70259903);
                        ComposerKt.sourceInformation($composer2, "716@35537L1310");
                        Modifier modifier$iv8 = r27.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd());
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, str4);
                        Alignment contentAlignment$iv7 = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv9 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                        int $changed$iv$iv8 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str5);
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer2, modifier$iv8);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function7 = constructor2;
                            $composer2.createNode(function7);
                        } else {
                            function7 = constructor2;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash8);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                        int i214 = ($changed$iv$iv$iv8 >> 6) & 14;
                        $composer$iv = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        int i215 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1575669796, "C719@35726L45,720@35795L27,717@35608L214,723@35953L28,724@36005L824,721@35843L986:InlineVoiceInputPanel.kt#ntidds");
                        ImageVector language4 = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                        String strStringResource8 = StringResources_androidKt.stringResource(R.string.voice_panel_language, $composer$iv, 0);
                        $composer$iv.startReplaceGroup(1057555389);
                        ComposerKt.sourceInformation($composer$iv, str3);
                        value$iv3 = $composer$iv.rememberedValue();
                        if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                            showLanguageMenu$delegate = mutableState3;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda29
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$85$lambda$84(showLanguageMenu$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv3);
                        } else {
                            showLanguageMenu$delegate = mutableState3;
                        }
                        $composer$iv.endReplaceGroup();
                        CircleIconButton(language4, strStringResource8, null, (Function0) value$iv3, $composer$iv, 3072, 4);
                        boolean zInlineVoiceInputPanel$lambda$53 = InlineVoiceInputPanel$lambda$50(showLanguageMenu$delegate);
                        $composer$iv.startReplaceGroup(1057560446);
                        ComposerKt.sourceInformation($composer$iv, str3);
                        value$iv4 = $composer$iv.rememberedValue();
                        if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$87$lambda$86(showLanguageMenu$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv4);
                        }
                        $composer$iv.endReplaceGroup();
                        z2 = true;
                        AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zInlineVoiceInputPanel$lambda$53, (Function0) value$iv4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(781866131, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$6$3(supportedLocales$delegate, locale$delegate, showLanguageMenu$delegate), $composer$iv, 54), $composer$iv, 48, 48, 2044);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                    } else {
                        showLanguageMenu$delegate = mutableState3;
                        z2 = true;
                        $composer2.startReplaceGroup(-68970241);
                        $composer2.endReplaceGroup();
                    }
                } else {
                    str3 = r4;
                    str4 = str;
                    str5 = str2;
                    $dirty = $dirty7;
                    panelContext = panelContext3;
                    $composer3 = r9;
                    scope = r19;
                    if (InlineVoiceInputPanel$lambda$19(isEditing$delegate3)) {
                        $composer2.startReplaceGroup(-70259903);
                        ComposerKt.sourceInformation($composer2, "716@35537L1310");
                        Modifier modifier$iv9 = r27.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd());
                        ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, str4);
                        Alignment contentAlignment$iv8 = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv10 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
                        int $changed$iv$iv9 = (0 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str5);
                        compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv9);
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function7 = constructor2;
                            $composer2.createNode(function7);
                        } else {
                            function7 = constructor2;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash9);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                        int i216 = ($changed$iv$iv$iv9 >> 6) & 14;
                        $composer$iv = $composer2;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                        int i217 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer$iv, -1575669796, "C719@35726L45,720@35795L27,717@35608L214,723@35953L28,724@36005L824,721@35843L986:InlineVoiceInputPanel.kt#ntidds");
                        ImageVector language5 = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                        String strStringResource9 = StringResources_androidKt.stringResource(R.string.voice_panel_language, $composer$iv, 0);
                        $composer$iv.startReplaceGroup(1057555389);
                        ComposerKt.sourceInformation($composer$iv, str3);
                        value$iv3 = $composer$iv.rememberedValue();
                        if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                            showLanguageMenu$delegate = mutableState3;
                            value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda29
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$85$lambda$84(showLanguageMenu$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv3);
                        } else {
                            showLanguageMenu$delegate = mutableState3;
                        }
                        $composer$iv.endReplaceGroup();
                        CircleIconButton(language5, strStringResource9, null, (Function0) value$iv3, $composer$iv, 3072, 4);
                        boolean zInlineVoiceInputPanel$lambda$54 = InlineVoiceInputPanel$lambda$50(showLanguageMenu$delegate);
                        $composer$iv.startReplaceGroup(1057560446);
                        ComposerKt.sourceInformation($composer$iv, str3);
                        value$iv4 = $composer$iv.rememberedValue();
                        if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda30
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$87$lambda$86(showLanguageMenu$delegate);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv4);
                        }
                        $composer$iv.endReplaceGroup();
                        z2 = true;
                        AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zInlineVoiceInputPanel$lambda$54, (Function0) value$iv4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(781866131, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$6$3(supportedLocales$delegate, locale$delegate, showLanguageMenu$delegate), $composer$iv, 54), $composer$iv, 48, 48, 2044);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceGroup();
                    } else {
                        showLanguageMenu$delegate = mutableState3;
                        z2 = true;
                        $composer2.startReplaceGroup(-68970241);
                        $composer2.endReplaceGroup();
                    }
                }
                if (InlineVoiceInputPanel$lambda$13(expanded$delegate2)) {
                    $composer2.startReplaceGroup(-68882108);
                    ComposerKt.sourceInformation($composer2, "758@37547L18,759@37608L139,763@37783L580,774@38398L19,775@38454L186,779@38679L28,745@36907L1915");
                    String strInlineVoiceInputPanel$lambda$111 = InlineVoiceInputPanel$lambda$16(transcript$delegate);
                    boolean zInlineVoiceInputPanel$lambda$111 = InlineVoiceInputPanel$lambda$19(isEditing$delegate3);
                    boolean zInlineVoiceInputPanel$lambda$37 = InlineVoiceInputPanel$lambda$35(permissionDenied$delegate);
                    String strInlineVoiceInputPanel$lambda$310 = InlineVoiceInputPanel$lambda$38(transcribeError$delegate);
                    int iInlineVoiceInputPanel$lambda$43 = InlineVoiceInputPanel$lambda$41(mutableIntState);
                    int iInlineVoiceInputPanel$lambda$46 = InlineVoiceInputPanel$lambda$44(resultTipIndex$delegate2);
                    List<Float> listInlineVoiceInputPanel$lambda$15 = InlineVoiceInputPanel$lambda$11(levels$delegate);
                    ContextUsageHint contextUsageHintInlineVoiceInputPanel$lambda$24 = InlineVoiceInputPanel$lambda$22(shownUsageHint$delegate);
                    boolean zInlineVoiceInputPanel$lambda$7 = InlineVoiceInputPanel$lambda$5(asrStalled$delegate);
                    $composer2.startReplaceGroup(1660365109);
                    ComposerKt.sourceInformation($composer2, str3);
                    isTranscribing = isTranscribing2;
                    isRecording = isRecording2;
                    scope2 = scope;
                    panelContext2 = panelContext;
                    boolean zChanged5 = $composer3.changed(isTranscribing) | $composer3.changed(isRecording) | $composer3.changedInstance(scope2) | $composer3.changedInstance(ensureMicPermission) | $composer3.changedInstance(panelContext2) | $composer3.changedInstance(choice);
                    if (($dirty & 112) == 32) {
                        z5 = z2;
                    } else {
                        z5 = false;
                    }
                    boolean z11 = zChanged5 | z5;
                    $dirty4 = $dirty;
                    if (($dirty4 & 896) == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    invalid$iv3 = z11 | z6;
                    Composer $this$cache$iv16 = $composer2;
                    Object it$iv29 = $this$cache$iv16.rememberedValue();
                    if (invalid$iv3) {
                    }
                    transcript$delegate3 = transcript$delegate;
                    $dirty5 = $dirty4;
                    i3 = 0;
                    i6 = 256;
                    value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$90$lambda$89(isTranscribing, isRecording, scope2, ensureMicPermission, permissionDenied$delegate, isEditing$delegate3, panelContext2, editSnapshot$delegate2, transcript$delegate3, choice, captureBase$delegate, transcribeError$delegate, inputText, onInputTextChange);
                        }
                    };
                    $this$cache$iv16.updateRememberedValue(value$iv6);
                    Function0 function117 = (Function0) value$iv6;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1660367182);
                    ComposerKt.sourceInformation($composer2, str3);
                    if (($dirty5 & 112) == 32) {
                        i7 = 1;
                    } else {
                        i7 = i3;
                    }
                    if (($dirty5 & 896) == i6) {
                        i8 = 1;
                    } else {
                        i8 = i3;
                    }
                    i9 = i7 | i8;
                    $this$cache$iv4 = $composer2;
                    it$iv4 = $this$cache$iv4.rememberedValue();
                    if (i9 == 0) {
                        transcript$delegate2 = transcript$delegate3;
                        Object value$iv314 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$92$lambda$91(inputText, onInputTextChange, transcript$delegate2, (String) obj);
                            }
                        };
                        $this$cache$iv4.updateRememberedValue(value$iv314);
                        it$iv4 = value$iv314;
                    } else {
                        transcript$delegate2 = transcript$delegate3;
                        Object value$iv315 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$92$lambda$91(inputText, onInputTextChange, transcript$delegate2, (String) obj);
                            }
                        };
                        $this$cache$iv4.updateRememberedValue(value$iv315);
                        it$iv4 = value$iv315;
                    }
                    Function1 function118 = (Function1) it$iv4;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1660373223);
                    ComposerKt.sourceInformation($composer2, str3);
                    $this$cache$iv5 = $composer2;
                    it$iv5 = $this$cache$iv5.rememberedValue();
                    if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                        isEditing$delegate2 = isEditing$delegate3;
                        editSnapshot$delegate = editSnapshot$delegate2;
                        value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$94$lambda$93(isEditing$delegate2, transcript$delegate2, editSnapshot$delegate);
                            }
                        };
                        $this$cache$iv5.updateRememberedValue(value$iv7);
                    } else {
                        isEditing$delegate2 = isEditing$delegate3;
                        editSnapshot$delegate = editSnapshot$delegate2;
                        value$iv7 = it$iv5;
                    }
                    Function0 function119 = (Function0) value$iv7;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1660392342);
                    ComposerKt.sourceInformation($composer2, str3);
                    invalid$iv4 = $composer2.changedInstance(panelContext2);
                    Composer $this$cache$iv17 = $composer2;
                    it$iv6 = $this$cache$iv17.rememberedValue();
                    if (!invalid$iv4) {
                    }
                    Object value$iv316 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$96$lambda$95(panelContext2, editSnapshot$delegate, isEditing$delegate2, transcript$delegate2);
                        }
                    };
                    $this$cache$iv17.updateRememberedValue(value$iv316);
                    it$iv6 = value$iv316;
                    Function0 function26 = (Function0) it$iv6;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1660394301);
                    ComposerKt.sourceInformation($composer2, str3);
                    if (($dirty5 & 112) == 32) {
                        i10 = 1;
                    } else {
                        i10 = i3;
                    }
                    if (($dirty5 & 896) == 256) {
                        i11 = 1;
                    } else {
                        i11 = i3;
                    }
                    i12 = i10 | i11;
                    Composer $this$cache$iv18 = $composer2;
                    it$iv7 = $this$cache$iv18.rememberedValue();
                    if (i12 == 0) {
                    }
                    Object value$iv317 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$98$lambda$97(transcript$delegate2, inputText, onInputTextChange);
                        }
                    };
                    $this$cache$iv18.updateRememberedValue(value$iv317);
                    it$iv7 = value$iv317;
                    Function0 function27 = (Function0) it$iv7;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(1660401343);
                    ComposerKt.sourceInformation($composer2, str3);
                    $this$cache$iv6 = $composer2;
                    value$iv8 = $this$cache$iv6.rememberedValue();
                    if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                        showModelSelector$delegate = mutableState2;
                        value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$100$lambda$99(showModelSelector$delegate);
                            }
                        };
                        $this$cache$iv6.updateRememberedValue(value$iv8);
                    } else {
                        showModelSelector$delegate = mutableState2;
                    }
                    $composer2.endReplaceGroup();
                    ExpandedContent(strInlineVoiceInputPanel$lambda$111, zInlineVoiceInputPanel$lambda$111, isRecording, isTranscribing, zInlineVoiceInputPanel$lambda$37, strInlineVoiceInputPanel$lambda$310, iInlineVoiceInputPanel$lambda$43, iInlineVoiceInputPanel$lambda$46, listInlineVoiceInputPanel$lambda$15, groupName, modelLabel, function117, function118, function119, function26, function27, (Function0) value$iv8, contextUsageHintInlineVoiceInputPanel$lambda$24, zInlineVoiceInputPanel$lambda$7, onSwitchModel, $composer2, 0, 1575936, 0);
                    $composer2.endReplaceGroup();
                    $dirty3 = $dirty5;
                    isEditing$delegate = isEditing$delegate2;
                } else {
                    $dirty2 = $dirty;
                    transcript$delegate2 = transcript$delegate;
                    str3 = str3;
                    $composer3 = $composer3;
                    isTranscribing = r166;
                    scope2 = scope;
                    isRecording = isRecording2;
                    panelContext2 = panelContext;
                    i3 = 0;
                    showModelSelector$delegate = mutableState2;
                    $composer2.startReplaceGroup(-66992875);
                    ComposerKt.sourceInformation($composer2, "789@39089L18,784@38860L362");
                    String strInlineVoiceInputPanel$lambda$112 = InlineVoiceInputPanel$lambda$16(transcript$delegate2);
                    List<Float> listInlineVoiceInputPanel$lambda$16 = InlineVoiceInputPanel$lambda$11(levels$delegate);
                    $composer2.startReplaceGroup(1660414453);
                    ComposerKt.sourceInformation($composer2, str3);
                    boolean zChanged6 = $composer3.changed(isTranscribing) | $composer3.changed(isRecording) | $composer3.changedInstance(scope2) | $composer3.changedInstance(ensureMicPermission) | $composer3.changedInstance(panelContext2) | $composer3.changedInstance(choice);
                    if (($dirty2 & 112) == 32) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z12 = zChanged6 | z3;
                    if (($dirty2 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv = z12 | z4;
                    Composer $this$cache$iv19 = $composer2;
                    value$iv5 = $this$cache$iv19.rememberedValue();
                    if (invalid$iv) {
                        $dirty3 = $dirty2;
                        if (value$iv5 == Composer.INSTANCE.getEmpty()) {
                            isEditing$delegate = isEditing$delegate3;
                        }
                        $composer2.endReplaceGroup();
                        CompactContent(strInlineVoiceInputPanel$lambda$112, isRecording, isTranscribing, listInlineVoiceInputPanel$lambda$16, (Function0) value$iv5, InlineVoiceInputPanel$lambda$5(asrStalled$delegate), onSwitchModel, $composer2, 0, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        $dirty3 = $dirty2;
                    }
                    isEditing$delegate = isEditing$delegate3;
                    value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda15
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$102$lambda$101(isTranscribing, isRecording, scope2, ensureMicPermission, permissionDenied$delegate, isEditing$delegate, panelContext2, editSnapshot$delegate2, transcript$delegate2, choice, captureBase$delegate, transcribeError$delegate, inputText, onInputTextChange);
                        }
                    };
                    $this$cache$iv19.updateRememberedValue(value$iv5);
                    $composer2.endReplaceGroup();
                    CompactContent(strInlineVoiceInputPanel$lambda$112, isRecording, isTranscribing, listInlineVoiceInputPanel$lambda$16, (Function0) value$iv5, InlineVoiceInputPanel$lambda$5(asrStalled$delegate), onSwitchModel, $composer2, 0, 0);
                    $composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                r4.endNode();
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd(r4);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                ComposerKt.sourceInformationMarkerEnd($composer5);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                failedPrompt = VoiceSendGate.INSTANCE.getQueue().getCurrent();
                $composer3.startReplaceGroup(-1415185540);
                ComposerKt.sourceInformation($composer3, "811@40143L2,822@40547L194,813@40245L272,810@40099L887");
                if (failedPrompt == null) {
                    i4 = i3;
                    $composer4 = $composer3;
                } else {
                    i4 = i3;
                    $composer4 = $composer3;
                }
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(-1415142227);
                ComposerKt.sourceInformation($composer4, str3);
                $this$cache$iv = $composer4;
                it$iv = $this$cache$iv.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv47 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$109$lambda$108(showModelSelector$delegate);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv47);
                    it$iv = value$iv47;
                }
                $composer4.endReplaceGroup();
                function0RememberReopenOnResume = ReopenOnResumeKt.rememberReopenOnResume((Function0) it$iv, $composer4, 6);
                if (InlineVoiceInputPanel$lambda$47(showModelSelector$delegate)) {
                    $composer4.startReplaceGroup(-1415136542);
                    ComposerKt.sourceInformation($composer4, str3);
                    $this$cache$iv2 = $composer4;
                    it$iv2 = $this$cache$iv2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv48 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$111$lambda$110(showModelSelector$delegate);
                            }
                        };
                        $this$cache$iv2.updateRememberedValue(value$iv48);
                        it$iv2 = value$iv48;
                    }
                    Function0 function28 = (Function0) it$iv2;
                    $composer4.endReplaceGroup();
                    $composer4.startReplaceGroup(-1415133942);
                    ComposerKt.sourceInformation($composer4, "*843@41366L153");
                    if (function5 == null) {
                        function9 = null;
                    } else {
                        function8 = function5;
                        $composer4.startReplaceGroup(-760657123);
                        ComposerKt.sourceInformation($composer4, str3);
                        invalid$iv2 = $composer4.changed(function0RememberReopenOnResume) | $composer4.changed(function8);
                        $this$cache$iv3 = $composer4;
                        it$iv3 = $this$cache$iv3.rememberedValue();
                        if (invalid$iv2) {
                            Object value$iv49 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$114$lambda$113$lambda$112(function0RememberReopenOnResume, function8, showModelSelector$delegate, (String) obj);
                                }
                            };
                            $this$cache$iv3.updateRememberedValue(value$iv49);
                            it$iv3 = value$iv49;
                        } else {
                            Object value$iv410 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda20
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$114$lambda$113$lambda$112(function0RememberReopenOnResume, function8, showModelSelector$delegate, (String) obj);
                                }
                            };
                            $this$cache$iv3.updateRememberedValue(value$iv410);
                            it$iv3 = value$iv410;
                        }
                        function9 = (Function1) it$iv3;
                        $composer4.endReplaceGroup();
                    }
                    $composer4.endReplaceGroup();
                    VoiceInputPickerSheetKt.VoiceInputPickerSheet(providerRepository, function28, function9, $composer4, ($dirty3 & 14) | 48, 0);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                str = "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo";
                str2 = "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh";
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i218 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i219 = ((6 >> 6) & 112) | 6;
            BoxScope $this$InlineVoiceInputPanel_u24lambda_u24104_u24lambda_u24106 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer5, -74587657, "C635@31099L131,639@31309L30,633@30939L400:InlineVoiceInputPanel.kt#ntidds");
            if (InlineVoiceInputPanel$lambda$13(expanded$delegate4)) {
                keyboardArrowUp = KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault());
            } else {
                keyboardArrowUp = KeyboardArrowUpKt.getKeyboardArrowUp(Icons.INSTANCE.getDefault());
            }
            ImageVector imageVector4 = keyboardArrowUp;
            if (InlineVoiceInputPanel$lambda$13(expanded$delegate4)) {
                i2 = R.string.voice_panel_collapse;
            } else {
                i2 = R.string.voice_panel_expand;
            }
            String strStringResource10 = StringResources_androidKt.stringResource(i2, $composer5, 0);
            Modifier modifierAlign4 = $this$InlineVoiceInputPanel_u24lambda_u24104_u24lambda_u24106.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart());
            $composer5.startReplaceGroup(1660165505);
            ComposerKt.sourceInformation($composer5, r4);
            value$iv2 = $composer5.rememberedValue();
            if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                expanded$delegate2 = expanded$delegate4;
                value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$78$lambda$77(expanded$delegate2);
                    }
                };
                $composer5.updateRememberedValue(value$iv2);
            } else {
                expanded$delegate2 = expanded$delegate4;
            }
            $composer5.endReplaceGroup();
            CircleIconButton(imageVector4, strStringResource10, modifierAlign4, (Function0) value$iv2, $composer5, 3072, 0);
            $composer5.startReplaceGroup(1660180687);
            ComposerKt.sourceInformation($composer5, "648@31852L237,655@32315L648,667@33001L498,647@31800L1718");
            if (InlineVoiceInputPanel$lambda$32(mutableState)) {
                $composer5.startReplaceGroup(1660183088);
                ComposerKt.sourceInformation($composer5, r4);
                value$iv9 = $composer5.rememberedValue();
                if (value$iv9 == Composer.INSTANCE.getEmpty()) {
                    showCorrectionConsent$delegate = mutableState;
                    value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$80$lambda$79(showCorrectionConsent$delegate);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv9);
                } else {
                    showCorrectionConsent$delegate = mutableState;
                }
                $composer5.endReplaceGroup();
                $composer2 = $composer5;
                Function0<ScreenContextBuilder.Snapshot> function1110 = function4;
                Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function1111 = function3;
                MutableState mutableState12 = showCorrectionConsent$delegate;
                MutableState mutableState13 = transcript$delegate;
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) value$iv9, ComposableLambdaKt.rememberComposableLambda(1134984960, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$3(panelContext3, function1110, scope3, function1111, inputText, onInputTextChange, mutableState12, mutableState13, isCorrecting$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(-704570946, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$4(panelContext3, function1110, scope3, function1111, inputText, onInputTextChange, mutableState12, mutableState13, isCorrecting$delegate), $composer2, 54), null, ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11022getLambda3$app_githubDebug(), ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11023getLambda4$app_githubDebug(), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
            } else {
                showCorrectionConsent$delegate = mutableState;
                $composer2 = $composer5;
            }
            $composer2.endReplaceGroup();
            if (InlineVoiceInputPanel$lambda$19(isEditing$delegate3)) {
                str3 = r4;
                str4 = str;
                str5 = str2;
                $dirty = $dirty7;
                panelContext = panelContext3;
                $composer3 = r9;
                scope = r19;
                if (InlineVoiceInputPanel$lambda$19(isEditing$delegate3)) {
                    $composer2.startReplaceGroup(-70259903);
                    ComposerKt.sourceInformation($composer2, "716@35537L1310");
                    Modifier modifier$iv10 = r27.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd());
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, str4);
                    Alignment contentAlignment$iv9 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv11 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                    int $changed$iv$iv10 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str5);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer2, modifier$iv10);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function7 = constructor2;
                        $composer2.createNode(function7);
                    } else {
                        function7 = constructor2;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash10);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2110 = ($changed$iv$iv$iv10 >> 6) & 14;
                    $composer$iv = $composer2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    int i2111 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1575669796, "C719@35726L45,720@35795L27,717@35608L214,723@35953L28,724@36005L824,721@35843L986:InlineVoiceInputPanel.kt#ntidds");
                    ImageVector language6 = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                    String strStringResource11 = StringResources_androidKt.stringResource(R.string.voice_panel_language, $composer$iv, 0);
                    $composer$iv.startReplaceGroup(1057555389);
                    ComposerKt.sourceInformation($composer$iv, str3);
                    value$iv3 = $composer$iv.rememberedValue();
                    if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                        showLanguageMenu$delegate = mutableState3;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$85$lambda$84(showLanguageMenu$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv3);
                    } else {
                        showLanguageMenu$delegate = mutableState3;
                    }
                    $composer$iv.endReplaceGroup();
                    CircleIconButton(language6, strStringResource11, null, (Function0) value$iv3, $composer$iv, 3072, 4);
                    boolean zInlineVoiceInputPanel$lambda$55 = InlineVoiceInputPanel$lambda$50(showLanguageMenu$delegate);
                    $composer$iv.startReplaceGroup(1057560446);
                    ComposerKt.sourceInformation($composer$iv, str3);
                    value$iv4 = $composer$iv.rememberedValue();
                    if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$87$lambda$86(showLanguageMenu$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv4);
                    }
                    $composer$iv.endReplaceGroup();
                    z2 = true;
                    AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zInlineVoiceInputPanel$lambda$55, (Function0) value$iv4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(781866131, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$6$3(supportedLocales$delegate, locale$delegate, showLanguageMenu$delegate), $composer$iv, 54), $composer$iv, 48, 48, 2044);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceGroup();
                } else {
                    showLanguageMenu$delegate = mutableState3;
                    z2 = true;
                    $composer2.startReplaceGroup(-68970241);
                    $composer2.endReplaceGroup();
                }
            } else {
                str3 = r4;
                str4 = str;
                str5 = str2;
                $dirty = $dirty7;
                panelContext = panelContext3;
                $composer3 = r9;
                scope = r19;
                if (InlineVoiceInputPanel$lambda$19(isEditing$delegate3)) {
                    $composer2.startReplaceGroup(-70259903);
                    ComposerKt.sourceInformation($composer2, "716@35537L1310");
                    Modifier modifier$iv11 = r27.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopEnd());
                    ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, str4);
                    Alignment contentAlignment$iv10 = Alignment.INSTANCE.getTopStart();
                    MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                    int $changed$iv$iv11 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, str5);
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer2, modifier$iv11);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function7 = constructor2;
                        $composer2.createNode(function7);
                    } else {
                        function7 = constructor2;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2112 = ($changed$iv$iv$iv11 >> 6) & 14;
                    $composer$iv = $composer2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    int i2113 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -1575669796, "C719@35726L45,720@35795L27,717@35608L214,723@35953L28,724@36005L824,721@35843L986:InlineVoiceInputPanel.kt#ntidds");
                    ImageVector language7 = LanguageKt.getLanguage(Icons.INSTANCE.getDefault());
                    String strStringResource12 = StringResources_androidKt.stringResource(R.string.voice_panel_language, $composer$iv, 0);
                    $composer$iv.startReplaceGroup(1057555389);
                    ComposerKt.sourceInformation($composer$iv, str3);
                    value$iv3 = $composer$iv.rememberedValue();
                    if (value$iv3 == Composer.INSTANCE.getEmpty()) {
                        showLanguageMenu$delegate = mutableState3;
                        value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$85$lambda$84(showLanguageMenu$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv3);
                    } else {
                        showLanguageMenu$delegate = mutableState3;
                    }
                    $composer$iv.endReplaceGroup();
                    CircleIconButton(language7, strStringResource12, null, (Function0) value$iv3, $composer$iv, 3072, 4);
                    boolean zInlineVoiceInputPanel$lambda$56 = InlineVoiceInputPanel$lambda$50(showLanguageMenu$delegate);
                    $composer$iv.startReplaceGroup(1057560446);
                    ComposerKt.sourceInformation($composer$iv, str3);
                    value$iv4 = $composer$iv.rememberedValue();
                    if (value$iv4 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$87$lambda$86(showLanguageMenu$delegate);
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv4);
                    }
                    $composer$iv.endReplaceGroup();
                    z2 = true;
                    AndroidMenu_androidKt.m2296DropdownMenuIlH_yew(zInlineVoiceInputPanel$lambda$56, (Function0) value$iv4, null, 0L, null, null, null, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(781866131, true, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$12$1$6$3(supportedLocales$delegate, locale$delegate, showLanguageMenu$delegate), $composer$iv, 54), $composer$iv, 48, 48, 2044);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceGroup();
                } else {
                    showLanguageMenu$delegate = mutableState3;
                    z2 = true;
                    $composer2.startReplaceGroup(-68970241);
                    $composer2.endReplaceGroup();
                }
            }
            if (InlineVoiceInputPanel$lambda$13(expanded$delegate2)) {
                $composer2.startReplaceGroup(-68882108);
                ComposerKt.sourceInformation($composer2, "758@37547L18,759@37608L139,763@37783L580,774@38398L19,775@38454L186,779@38679L28,745@36907L1915");
                String strInlineVoiceInputPanel$lambda$113 = InlineVoiceInputPanel$lambda$16(transcript$delegate);
                boolean zInlineVoiceInputPanel$lambda$112 = InlineVoiceInputPanel$lambda$19(isEditing$delegate3);
                boolean zInlineVoiceInputPanel$lambda$38 = InlineVoiceInputPanel$lambda$35(permissionDenied$delegate);
                String strInlineVoiceInputPanel$lambda$311 = InlineVoiceInputPanel$lambda$38(transcribeError$delegate);
                int iInlineVoiceInputPanel$lambda$47 = InlineVoiceInputPanel$lambda$41(mutableIntState);
                int iInlineVoiceInputPanel$lambda$48 = InlineVoiceInputPanel$lambda$44(resultTipIndex$delegate2);
                List<Float> listInlineVoiceInputPanel$lambda$17 = InlineVoiceInputPanel$lambda$11(levels$delegate);
                ContextUsageHint contextUsageHintInlineVoiceInputPanel$lambda$25 = InlineVoiceInputPanel$lambda$22(shownUsageHint$delegate);
                boolean zInlineVoiceInputPanel$lambda$8 = InlineVoiceInputPanel$lambda$5(asrStalled$delegate);
                $composer2.startReplaceGroup(1660365109);
                ComposerKt.sourceInformation($composer2, str3);
                isTranscribing = isTranscribing2;
                isRecording = isRecording2;
                scope2 = scope;
                panelContext2 = panelContext;
                boolean zChanged7 = $composer3.changed(isTranscribing) | $composer3.changed(isRecording) | $composer3.changedInstance(scope2) | $composer3.changedInstance(ensureMicPermission) | $composer3.changedInstance(panelContext2) | $composer3.changedInstance(choice);
                if (($dirty & 112) == 32) {
                    z5 = z2;
                } else {
                    z5 = false;
                }
                boolean z13 = zChanged7 | z5;
                $dirty4 = $dirty;
                if (($dirty4 & 896) == 256) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                invalid$iv3 = z13 | z6;
                Composer $this$cache$iv110 = $composer2;
                Object it$iv210 = $this$cache$iv110.rememberedValue();
                if (invalid$iv3) {
                }
                transcript$delegate3 = transcript$delegate;
                $dirty5 = $dirty4;
                i3 = 0;
                i6 = 256;
                value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$90$lambda$89(isTranscribing, isRecording, scope2, ensureMicPermission, permissionDenied$delegate, isEditing$delegate3, panelContext2, editSnapshot$delegate2, transcript$delegate3, choice, captureBase$delegate, transcribeError$delegate, inputText, onInputTextChange);
                    }
                };
                $this$cache$iv110.updateRememberedValue(value$iv6);
                Function0 function1112 = (Function0) value$iv6;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1660367182);
                ComposerKt.sourceInformation($composer2, str3);
                if (($dirty5 & 112) == 32) {
                    i7 = 1;
                } else {
                    i7 = i3;
                }
                if (($dirty5 & 896) == i6) {
                    i8 = 1;
                } else {
                    i8 = i3;
                }
                i9 = i7 | i8;
                $this$cache$iv4 = $composer2;
                it$iv4 = $this$cache$iv4.rememberedValue();
                if (i9 == 0) {
                    transcript$delegate2 = transcript$delegate3;
                    Object value$iv318 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$92$lambda$91(inputText, onInputTextChange, transcript$delegate2, (String) obj);
                        }
                    };
                    $this$cache$iv4.updateRememberedValue(value$iv318);
                    it$iv4 = value$iv318;
                } else {
                    transcript$delegate2 = transcript$delegate3;
                    Object value$iv319 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$92$lambda$91(inputText, onInputTextChange, transcript$delegate2, (String) obj);
                        }
                    };
                    $this$cache$iv4.updateRememberedValue(value$iv319);
                    it$iv4 = value$iv319;
                }
                Function1 function1113 = (Function1) it$iv4;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1660373223);
                ComposerKt.sourceInformation($composer2, str3);
                $this$cache$iv5 = $composer2;
                it$iv5 = $this$cache$iv5.rememberedValue();
                if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                    isEditing$delegate2 = isEditing$delegate3;
                    editSnapshot$delegate = editSnapshot$delegate2;
                    value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$94$lambda$93(isEditing$delegate2, transcript$delegate2, editSnapshot$delegate);
                        }
                    };
                    $this$cache$iv5.updateRememberedValue(value$iv7);
                } else {
                    isEditing$delegate2 = isEditing$delegate3;
                    editSnapshot$delegate = editSnapshot$delegate2;
                    value$iv7 = it$iv5;
                }
                Function0 function1114 = (Function0) value$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1660392342);
                ComposerKt.sourceInformation($composer2, str3);
                invalid$iv4 = $composer2.changedInstance(panelContext2);
                Composer $this$cache$iv111 = $composer2;
                it$iv6 = $this$cache$iv111.rememberedValue();
                if (!invalid$iv4) {
                }
                Object value$iv3110 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$96$lambda$95(panelContext2, editSnapshot$delegate, isEditing$delegate2, transcript$delegate2);
                    }
                };
                $this$cache$iv111.updateRememberedValue(value$iv3110);
                it$iv6 = value$iv3110;
                Function0 function29 = (Function0) it$iv6;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1660394301);
                ComposerKt.sourceInformation($composer2, str3);
                if (($dirty5 & 112) == 32) {
                    i10 = 1;
                } else {
                    i10 = i3;
                }
                if (($dirty5 & 896) == 256) {
                    i11 = 1;
                } else {
                    i11 = i3;
                }
                i12 = i10 | i11;
                Composer $this$cache$iv112 = $composer2;
                it$iv7 = $this$cache$iv112.rememberedValue();
                if (i12 == 0) {
                }
                Object value$iv3111 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$98$lambda$97(transcript$delegate2, inputText, onInputTextChange);
                    }
                };
                $this$cache$iv112.updateRememberedValue(value$iv3111);
                it$iv7 = value$iv3111;
                Function0 function210 = (Function0) it$iv7;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(1660401343);
                ComposerKt.sourceInformation($composer2, str3);
                $this$cache$iv6 = $composer2;
                value$iv8 = $this$cache$iv6.rememberedValue();
                if (value$iv8 == Composer.INSTANCE.getEmpty()) {
                    showModelSelector$delegate = mutableState2;
                    value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$100$lambda$99(showModelSelector$delegate);
                        }
                    };
                    $this$cache$iv6.updateRememberedValue(value$iv8);
                } else {
                    showModelSelector$delegate = mutableState2;
                }
                $composer2.endReplaceGroup();
                ExpandedContent(strInlineVoiceInputPanel$lambda$113, zInlineVoiceInputPanel$lambda$112, isRecording, isTranscribing, zInlineVoiceInputPanel$lambda$38, strInlineVoiceInputPanel$lambda$311, iInlineVoiceInputPanel$lambda$47, iInlineVoiceInputPanel$lambda$48, listInlineVoiceInputPanel$lambda$17, groupName, modelLabel, function1112, function1113, function1114, function29, function210, (Function0) value$iv8, contextUsageHintInlineVoiceInputPanel$lambda$25, zInlineVoiceInputPanel$lambda$8, onSwitchModel, $composer2, 0, 1575936, 0);
                $composer2.endReplaceGroup();
                $dirty3 = $dirty5;
                isEditing$delegate = isEditing$delegate2;
            } else {
                $dirty2 = $dirty;
                transcript$delegate2 = transcript$delegate;
                str3 = str3;
                $composer3 = $composer3;
                isTranscribing = r166;
                scope2 = scope;
                isRecording = isRecording2;
                panelContext2 = panelContext;
                i3 = 0;
                showModelSelector$delegate = mutableState2;
                $composer2.startReplaceGroup(-66992875);
                ComposerKt.sourceInformation($composer2, "789@39089L18,784@38860L362");
                String strInlineVoiceInputPanel$lambda$114 = InlineVoiceInputPanel$lambda$16(transcript$delegate2);
                List<Float> listInlineVoiceInputPanel$lambda$18 = InlineVoiceInputPanel$lambda$11(levels$delegate);
                $composer2.startReplaceGroup(1660414453);
                ComposerKt.sourceInformation($composer2, str3);
                boolean zChanged8 = $composer3.changed(isTranscribing) | $composer3.changed(isRecording) | $composer3.changedInstance(scope2) | $composer3.changedInstance(ensureMicPermission) | $composer3.changedInstance(panelContext2) | $composer3.changedInstance(choice);
                if (($dirty2 & 112) == 32) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z14 = zChanged8 | z3;
                if (($dirty2 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv = z14 | z4;
                Composer $this$cache$iv113 = $composer2;
                value$iv5 = $this$cache$iv113.rememberedValue();
                if (invalid$iv) {
                    $dirty3 = $dirty2;
                    if (value$iv5 == Composer.INSTANCE.getEmpty()) {
                        isEditing$delegate = isEditing$delegate3;
                    }
                    $composer2.endReplaceGroup();
                    CompactContent(strInlineVoiceInputPanel$lambda$114, isRecording, isTranscribing, listInlineVoiceInputPanel$lambda$18, (Function0) value$iv5, InlineVoiceInputPanel$lambda$5(asrStalled$delegate), onSwitchModel, $composer2, 0, 0);
                    $composer2.endReplaceGroup();
                } else {
                    $dirty3 = $dirty2;
                }
                isEditing$delegate = isEditing$delegate3;
                value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$104$lambda$103$lambda$102$lambda$101(isTranscribing, isRecording, scope2, ensureMicPermission, permissionDenied$delegate, isEditing$delegate, panelContext2, editSnapshot$delegate2, transcript$delegate2, choice, captureBase$delegate, transcribeError$delegate, inputText, onInputTextChange);
                    }
                };
                $this$cache$iv113.updateRememberedValue(value$iv5);
                $composer2.endReplaceGroup();
                CompactContent(strInlineVoiceInputPanel$lambda$114, isRecording, isTranscribing, listInlineVoiceInputPanel$lambda$18, (Function0) value$iv5, InlineVoiceInputPanel$lambda$5(asrStalled$delegate), onSwitchModel, $composer2, 0, 0);
                $composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            r4.endNode();
            ComposerKt.sourceInformationMarkerEnd(r4);
            ComposerKt.sourceInformationMarkerEnd(r4);
            ComposerKt.sourceInformationMarkerEnd(r4);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            ComposerKt.sourceInformationMarkerEnd($composer5);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            failedPrompt = VoiceSendGate.INSTANCE.getQueue().getCurrent();
            $composer3.startReplaceGroup(-1415185540);
            ComposerKt.sourceInformation($composer3, "811@40143L2,822@40547L194,813@40245L272,810@40099L887");
            if (failedPrompt == null) {
                i4 = i3;
                $composer4 = $composer3;
            } else {
                i4 = i3;
                $composer4 = $composer3;
            }
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1415142227);
            ComposerKt.sourceInformation($composer4, str3);
            $this$cache$iv = $composer4;
            it$iv = $this$cache$iv.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv411 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$109$lambda$108(showModelSelector$delegate);
                    }
                };
                $this$cache$iv.updateRememberedValue(value$iv411);
                it$iv = value$iv411;
            }
            $composer4.endReplaceGroup();
            function0RememberReopenOnResume = ReopenOnResumeKt.rememberReopenOnResume((Function0) it$iv, $composer4, 6);
            if (InlineVoiceInputPanel$lambda$47(showModelSelector$delegate)) {
                $composer4.startReplaceGroup(-1415136542);
                ComposerKt.sourceInformation($composer4, str3);
                $this$cache$iv2 = $composer4;
                it$iv2 = $this$cache$iv2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv412 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$111$lambda$110(showModelSelector$delegate);
                        }
                    };
                    $this$cache$iv2.updateRememberedValue(value$iv412);
                    it$iv2 = value$iv412;
                }
                Function0 function211 = (Function0) it$iv2;
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(-1415133942);
                ComposerKt.sourceInformation($composer4, "*843@41366L153");
                if (function5 == null) {
                    function9 = null;
                } else {
                    function8 = function5;
                    $composer4.startReplaceGroup(-760657123);
                    ComposerKt.sourceInformation($composer4, str3);
                    invalid$iv2 = $composer4.changed(function0RememberReopenOnResume) | $composer4.changed(function8);
                    $this$cache$iv3 = $composer4;
                    it$iv3 = $this$cache$iv3.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv413 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$114$lambda$113$lambda$112(function0RememberReopenOnResume, function8, showModelSelector$delegate, (String) obj);
                            }
                        };
                        $this$cache$iv3.updateRememberedValue(value$iv413);
                        it$iv3 = value$iv413;
                    } else {
                        Object value$iv414 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$114$lambda$113$lambda$112(function0RememberReopenOnResume, function8, showModelSelector$delegate, (String) obj);
                            }
                        };
                        $this$cache$iv3.updateRememberedValue(value$iv414);
                        it$iv3 = value$iv414;
                    }
                    function9 = (Function1) it$iv3;
                    $composer4.endReplaceGroup();
                }
                $composer4.endReplaceGroup();
                VoiceInputPickerSheetKt.VoiceInputPickerSheet(providerRepository, function211, function9, $composer4, ($dirty3 & 14) | 48, 0);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer4.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier6 = modifier2;
            final Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function30 = function3;
            final Function0<ScreenContextBuilder.Snapshot> function31 = function4;
            final ContextUsageHint contextUsageHint4 = contextUsageHint2;
            final Function1<? super String, Unit> function32 = function5;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.InlineVoiceInputPanel$lambda$115(providerRepository, inputText, onInputTextChange, ensureMicPermission, modifier6, function30, function31, contextUsageHint4, function32, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final RecognitionState InlineVoiceInputPanel$lambda$3(State<? extends RecognitionState> state) {
        Object thisObj$iv = state.getValue();
        return (RecognitionState) thisObj$iv;
    }

    private static final boolean InlineVoiceInputPanel$lambda$5(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$8$lambda$7(String $systemAsrName, String $nextModelName, Context $asrToastContext) {
        String name = SpeechRecognitionManager.INSTANCE.skipStalledTranscription($systemAsrName, $nextModelName);
        if (name != null) {
            Toast.makeText($asrToastContext, $asrToastContext.getString(R.string.voice_asr_retrying_with, name), 0).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Locale InlineVoiceInputPanel$lambda$9(State<Locale> state) {
        Object thisObj$iv = state.getValue();
        return (Locale) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Locale> InlineVoiceInputPanel$lambda$10(State<? extends List<Locale>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final List<Float> InlineVoiceInputPanel$lambda$11(State<? extends List<Float>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean InlineVoiceInputPanel$lambda$13(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void InlineVoiceInputPanel$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InlineVoiceInputPanel$lambda$16(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean InlineVoiceInputPanel$lambda$19(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void InlineVoiceInputPanel$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContextUsageHint InlineVoiceInputPanel$lambda$22(MutableState<ContextUsageHint> mutableState) {
        MutableState<ContextUsageHint> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String InlineVoiceInputPanel$lambda$26(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean InlineVoiceInputPanel$lambda$29(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineVoiceInputPanel$lambda$30(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean InlineVoiceInputPanel$lambda$32(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineVoiceInputPanel$lambda$33(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineVoiceInputPanel$leaveEditMode(Context panelContext, MutableState<String> mutableState, MutableState<Boolean> mutableState2, MutableState<String> mutableState3) {
        String before = InlineVoiceInputPanel$lambda$26(mutableState);
        mutableState.setValue(null);
        InlineVoiceInputPanel$lambda$20(mutableState2, false);
        if (before != null) {
            VoiceCorrection.captureTranscriptEdit$default(VoiceCorrection.INSTANCE, panelContext, before, InlineVoiceInputPanel$lambda$16(mutableState3), null, 8, null);
        }
    }

    private static final boolean InlineVoiceInputPanel$lambda$35(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineVoiceInputPanel$lambda$36(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String InlineVoiceInputPanel$lambda$38(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int InlineVoiceInputPanel$lambda$41(MutableIntState $recordingTipIndex$delegate) {
        MutableIntState $this$getValue$iv = $recordingTipIndex$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int InlineVoiceInputPanel$lambda$44(MutableIntState $resultTipIndex$delegate) {
        MutableIntState $this$getValue$iv = $resultTipIndex$delegate;
        return $this$getValue$iv.getIntValue();
    }

    private static final boolean InlineVoiceInputPanel$lambda$47(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void InlineVoiceInputPanel$lambda$48(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean InlineVoiceInputPanel$lambda$50(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineVoiceInputPanel$lambda$51(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String InlineVoiceInputPanel$lambda$53(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final ProviderConfig InlineVoiceInputPanel$lambda$55(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineVoiceInputPanel$persistExpanded(MutableState<Boolean> mutableState, boolean v) {
        InlineVoiceInputPanel$lambda$14(mutableState, v);
        VoiceModePrefs.INSTANCE.setExpanded(v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineVoiceInputPanel$setTranscript(String $inputText, Function1<? super String, Unit> function1, MutableState<String> mutableState, String text) {
        mutableState.setValue(text);
        VoiceSendGate.INSTANCE.setTranscript(text);
        if (!Intrinsics.areEqual($inputText, text)) {
            function1.invoke(text);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineVoiceInputPanel$runCorrection(Context panelContext, CoroutineScope scope, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Function0<ScreenContextBuilder.Snapshot> function0, Function1<? super ScreenContextBuilder.Snapshot, ConversationContext> function1, String $inputText, Function1<? super String, Unit> function2) {
        Object objM13175constructorimpl;
        String text = StringsKt.trim((CharSequence) InlineVoiceInputPanel$lambda$16(mutableState)).toString();
        if (!(text.length() == 0) && !InlineVoiceInputPanel$lambda$29(mutableState2)) {
            VoiceCorrectionEngine engine = VoiceCorrection.INSTANCE.engine(panelContext);
            if (engine == null) {
                Toast.makeText(panelContext, panelContext.getString(R.string.voice_correction_failed), 0).show();
                return;
            }
            InlineVoiceInputPanel$lambda$30(mutableState2, true);
            int startGeneration = VoiceSendGate.INSTANCE.getGeneration();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(function0.invoke());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            ScreenContextBuilder.Snapshot screenSnapshot = (ScreenContextBuilder.Snapshot) objM13175constructorimpl;
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$runCorrection$1(engine, text, startGeneration, panelContext, function1, screenSnapshot, mutableState2, mutableState, $inputText, function2, null), 3, null);
        }
    }

    private static final void InlineVoiceInputPanel$stopCapture() {
        VoicePipelineLog.INSTANCE.event("panel.stop", new Pair[0]);
        SpeechRecognitionManager.INSTANCE.stopRecording();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    private static final void InlineVoiceInputPanel$onRecognized(MutableState<Boolean> mutableState, MutableState<String> mutableState2, String $inputText, Function1<? super String, Unit> function1, MutableState<String> mutableState3, String text, boolean isFinal) {
        String str;
        if (InlineVoiceInputPanel$lambda$19(mutableState)) {
            if (isFinal) {
                VoicePipelineLog.INSTANCE.event("panel.drop", TuplesKt.to("why", "editing"), TuplesKt.to("chars", Integer.valueOf(text.length())));
                return;
            }
            return;
        }
        if (isFinal) {
            if (StringsKt.isBlank(text)) {
                VoicePipelineLog.INSTANCE.event("panel.drop", TuplesKt.to("why", "blank"));
                return;
            }
            if (InlineVoiceInputPanel$lambda$53(mutableState2).length() == 0) {
                str = "";
            } else {
                String strInlineVoiceInputPanel$lambda$53 = InlineVoiceInputPanel$lambda$53(mutableState2);
                str = StringUtils.SPACE;
                if (StringsKt.endsWith$default(strInlineVoiceInputPanel$lambda$53, StringUtils.SPACE, false, 2, (Object) null)) {
                    str = "";
                }
            }
            String sep = str;
            String joined = InlineVoiceInputPanel$lambda$53(mutableState2) + sep + text;
            mutableState2.setValue(joined);
            InlineVoiceInputPanel$setTranscript($inputText, function1, mutableState3, joined);
            VoicePipelineLog.INSTANCE.event("panel.commit", TuplesKt.to("chars", Integer.valueOf(joined.length())));
        }
    }

    private static final void InlineVoiceInputPanel$onRecognitionError(Context panelContext, MutableState<Boolean> mutableState, MutableState<String> mutableState2, RecognitionError error, String message) {
        VoicePipelineLog.INSTANCE.event("panel.error", TuplesKt.to("kind", error.name()));
        switch (WhenMappings.$EnumSwitchMapping$0[error.ordinal()]) {
            case 1:
                break;
            case 2:
                InlineVoiceInputPanel$lambda$36(mutableState, true);
                break;
            case 3:
                mutableState2.setValue(panelContext.getString(R.string.voice_mic_in_use));
                break;
            case 4:
                mutableState2.setValue(panelContext.getString(R.string.voice_mic_unavailable));
                break;
            default:
                mutableState2.setValue(message == null ? error.name() : message);
                break;
        }
    }

    private static final Function1<SpeechRecognitionManager.FailedAudio, Unit> InlineVoiceInputPanel$failureSink(final int captureGeneration) {
        return new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda47
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$failureSink$lambda$59(captureGeneration, (SpeechRecognitionManager.FailedAudio) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$failureSink$lambda$59(int $captureGeneration, SpeechRecognitionManager.FailedAudio failed) {
        Intrinsics.checkNotNullParameter(failed, "failed");
        VoicePipelineLog.INSTANCE.event("panel.failedAudio", TuplesKt.to("kind", failed.getError().name()));
        VoiceSendGate.INSTANCE.recordFailure(failed, $captureGeneration);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineVoiceInputPanel$startCapture(ProviderRepository.VoiceInputChoice choice, final MutableState<String> mutableState, final MutableState<String> mutableState2, final MutableState<String> mutableState3, final MutableState<Boolean> mutableState4, final String $inputText, final Function1<? super String, Unit> function1, final Context panelContext, final MutableState<Boolean> mutableState5) {
        Object element$iv;
        SpeechRecognitionEngine it;
        String engineId = choice.isSystem() ? "system" : "provider";
        VoicePipelineLog.INSTANCE.event("panel.start", TuplesKt.to("engine", engineId));
        SpeechRecognitionManager.INSTANCE.selectEngine(engineId);
        Iterable $this$firstOrNull$iv = SpeechRecognitionManager.INSTANCE.availableEngines();
        Iterator it2 = $this$firstOrNull$iv.iterator();
        do {
            if (!it2.hasNext()) {
                element$iv = null;
                break;
            } else {
                element$iv = it2.next();
                it = (SpeechRecognitionEngine) element$iv;
            }
        } while (!Intrinsics.areEqual(it.getId(), "system"));
        SystemSpeechRecognitionEngine systemSpeechRecognitionEngine = element$iv instanceof SystemSpeechRecognitionEngine ? (SystemSpeechRecognitionEngine) element$iv : null;
        if (systemSpeechRecognitionEngine != null) {
            systemSpeechRecognitionEngine.setPreferOffline(Intrinsics.areEqual((Object) choice.getSystemPreferOffline(), (Object) true));
        }
        mutableState2.setValue(InlineVoiceInputPanel$lambda$16(mutableState));
        mutableState3.setValue(null);
        SpeechRecognitionManager.INSTANCE.startRecording(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$startCapture$lambda$61(mutableState4, mutableState2, $inputText, function1, mutableState, (String) obj, ((Boolean) obj2).booleanValue());
            }
        }, new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$startCapture$lambda$62(panelContext, mutableState5, mutableState3, (RecognitionError) obj, (String) obj2);
            }
        }, InlineVoiceInputPanel$failureSink(VoiceSendGate.INSTANCE.getGeneration()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$startCapture$lambda$61(MutableState $isEditing$delegate, MutableState $captureBase$delegate, String $inputText, Function1 $onInputTextChange, MutableState $transcript$delegate, String text, boolean isFinal) {
        Intrinsics.checkNotNullParameter(text, "text");
        InlineVoiceInputPanel$onRecognized($isEditing$delegate, $captureBase$delegate, $inputText, $onInputTextChange, $transcript$delegate, text, isFinal);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$startCapture$lambda$62(Context $panelContext, MutableState $permissionDenied$delegate, MutableState $transcribeError$delegate, RecognitionError error, String message) {
        Intrinsics.checkNotNullParameter(error, "error");
        InlineVoiceInputPanel$onRecognitionError($panelContext, $permissionDenied$delegate, $transcribeError$delegate, error, message);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineVoiceInputPanel$retryFailedUtterance(final MutableState<String> mutableState, final MutableState<String> mutableState2, final MutableState<String> mutableState3, final MutableState<Boolean> mutableState4, final String $inputText, final Function1<? super String, Unit> function1, final Context panelContext, final MutableState<Boolean> mutableState5) {
        VoiceSendGate.FailedUtterance item = VoiceSendGate.INSTANCE.takeForRetry();
        if (item == null) {
            return;
        }
        mutableState2.setValue(InlineVoiceInputPanel$lambda$16(mutableState));
        mutableState3.setValue(null);
        boolean started = SpeechRecognitionManager.INSTANCE.retryTranscription(item.getAudio(), new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda31
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$retryFailedUtterance$lambda$63(mutableState4, mutableState2, $inputText, function1, mutableState, (String) obj, ((Boolean) obj2).booleanValue());
            }
        }, new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InlineVoiceInputPanelKt.InlineVoiceInputPanel$retryFailedUtterance$lambda$64(panelContext, mutableState5, mutableState3, (RecognitionError) obj, (String) obj2);
            }
        }, InlineVoiceInputPanel$failureSink(VoiceSendGate.INSTANCE.getGeneration()));
        if (!started) {
            VoiceSendGate.INSTANCE.requeue(item);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$retryFailedUtterance$lambda$63(MutableState $isEditing$delegate, MutableState $captureBase$delegate, String $inputText, Function1 $onInputTextChange, MutableState $transcript$delegate, String text, boolean isFinal) {
        Intrinsics.checkNotNullParameter(text, "text");
        InlineVoiceInputPanel$onRecognized($isEditing$delegate, $captureBase$delegate, $inputText, $onInputTextChange, $transcript$delegate, text, isFinal);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$retryFailedUtterance$lambda$64(Context $panelContext, MutableState $permissionDenied$delegate, MutableState $transcribeError$delegate, RecognitionError error, String message) {
        Intrinsics.checkNotNullParameter(error, "error");
        InlineVoiceInputPanel$onRecognitionError($panelContext, $permissionDenied$delegate, $transcribeError$delegate, error, message);
        return Unit.INSTANCE;
    }

    private static final void InlineVoiceInputPanel$handleMicTap(boolean isTranscribing, boolean isRecording, CoroutineScope scope, Function1<? super Continuation<? super Boolean>, ? extends Object> function1, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Context panelContext, MutableState<String> mutableState3, MutableState<String> mutableState4, ProviderRepository.VoiceInputChoice choice, MutableState<String> mutableState5, MutableState<String> mutableState6, String $inputText, Function1<? super String, Unit> function2) {
        if (isTranscribing) {
            VoiceSendGate.INSTANCE.abandonFinishForSend("transcription cancelled");
            VoicePipelineLog.INSTANCE.event("panel.cancel", TuplesKt.to("src", "micTap"));
            SpeechRecognitionManager.INSTANCE.cancelRecording();
        } else if (!isRecording) {
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new InlineVoiceInputPanelKt$InlineVoiceInputPanel$handleMicTap$1(function1, mutableState, mutableState2, panelContext, mutableState3, mutableState4, choice, mutableState5, mutableState6, $inputText, function2, null), 3, null);
        } else {
            InlineVoiceInputPanel$stopCapture();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult InlineVoiceInputPanel$lambda$68$lambda$67(DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$InlineVoiceInputPanel$lambda$68$lambda$67$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                VoiceSendGate.INSTANCE.abandonFinishForSend("voice panel closed");
                if (SpeechRecognitionManager.INSTANCE.getState().getValue() == RecognitionState.IDLE) {
                    return;
                }
                VoicePipelineLog.INSTANCE.event("panel.cancel", TuplesKt.to("src", "dispose"));
                SpeechRecognitionManager.INSTANCE.cancelRecording();
            }
        };
    }

    private static final boolean InlineVoiceInputPanel$lambda$73(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$75$lambda$74(MutableState $expanded$delegate) {
        InlineVoiceInputPanel$persistExpanded($expanded$delegate, !InlineVoiceInputPanel$lambda$13($expanded$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$78$lambda$77(MutableState $expanded$delegate) {
        InlineVoiceInputPanel$persistExpanded($expanded$delegate, !InlineVoiceInputPanel$lambda$13($expanded$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$80$lambda$79(MutableState $showCorrectionConsent$delegate) {
        InlineVoiceInputPanel$lambda$33($showCorrectionConsent$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$83$lambda$82$lambda$81(Context $panelContext, MutableState $showCorrectionConsent$delegate, CoroutineScope $scope, MutableState $transcript$delegate, MutableState $isCorrecting$delegate, Function0 $captureScreen, Function1 $conversationContextProvider, String $inputText, Function1 $onInputTextChange) {
        if (VoiceCorrectionConsent.INSTANCE.hasPrompted($panelContext)) {
            InlineVoiceInputPanel$runCorrection($panelContext, $scope, $transcript$delegate, $isCorrecting$delegate, $captureScreen, $conversationContextProvider, $inputText, $onInputTextChange);
        } else {
            InlineVoiceInputPanel$lambda$33($showCorrectionConsent$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$85$lambda$84(MutableState $showLanguageMenu$delegate) {
        InlineVoiceInputPanel$lambda$51($showLanguageMenu$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$88$lambda$87$lambda$86(MutableState $showLanguageMenu$delegate) {
        InlineVoiceInputPanel$lambda$51($showLanguageMenu$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$90$lambda$89(boolean $isTranscribing, boolean $isRecording, CoroutineScope $scope, Function1 $ensureMicPermission, MutableState $permissionDenied$delegate, MutableState $isEditing$delegate, Context $panelContext, MutableState $editSnapshot$delegate, MutableState $transcript$delegate, ProviderRepository.VoiceInputChoice $choice, MutableState $captureBase$delegate, MutableState $transcribeError$delegate, String $inputText, Function1 $onInputTextChange) {
        InlineVoiceInputPanel$handleMicTap($isTranscribing, $isRecording, $scope, $ensureMicPermission, $permissionDenied$delegate, $isEditing$delegate, $panelContext, $editSnapshot$delegate, $transcript$delegate, $choice, $captureBase$delegate, $transcribeError$delegate, $inputText, $onInputTextChange);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$92$lambda$91(String $inputText, Function1 $onInputTextChange, MutableState $transcript$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        VoiceSendGate.INSTANCE.abandonFinishForSend("text edited");
        InlineVoiceInputPanel$setTranscript($inputText, $onInputTextChange, $transcript$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$94$lambda$93(MutableState $isEditing$delegate, MutableState $transcript$delegate, MutableState $editSnapshot$delegate) {
        VoiceSendGate.INSTANCE.abandonFinishForSend("editing");
        if (!InlineVoiceInputPanel$lambda$19($isEditing$delegate)) {
            if (SpeechRecognitionManager.INSTANCE.getState().getValue() != RecognitionState.IDLE) {
                VoicePipelineLog.INSTANCE.event("panel.cancel", TuplesKt.to("src", "beginEdit"));
                SpeechRecognitionManager.INSTANCE.cancelRecording();
            }
            $editSnapshot$delegate.setValue(InlineVoiceInputPanel$lambda$16($transcript$delegate));
            InlineVoiceInputPanel$lambda$20($isEditing$delegate, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$96$lambda$95(Context $panelContext, MutableState $editSnapshot$delegate, MutableState $isEditing$delegate, MutableState $transcript$delegate) {
        InlineVoiceInputPanel$leaveEditMode($panelContext, $editSnapshot$delegate, $isEditing$delegate, $transcript$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$98$lambda$97(MutableState $transcript$delegate, String $inputText, Function1 $onInputTextChange) {
        VoiceSendGate.INSTANCE.abandonFinishForSend("backspace");
        if (InlineVoiceInputPanel$lambda$16($transcript$delegate).length() > 0) {
            InlineVoiceInputPanel$setTranscript($inputText, $onInputTextChange, $transcript$delegate, StringsKt.dropLast(InlineVoiceInputPanel$lambda$16($transcript$delegate), 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$100$lambda$99(MutableState $showModelSelector$delegate) {
        InlineVoiceInputPanel$lambda$48($showModelSelector$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$104$lambda$103$lambda$102$lambda$101(boolean $isTranscribing, boolean $isRecording, CoroutineScope $scope, Function1 $ensureMicPermission, MutableState $permissionDenied$delegate, MutableState $isEditing$delegate, Context $panelContext, MutableState $editSnapshot$delegate, MutableState $transcript$delegate, ProviderRepository.VoiceInputChoice $choice, MutableState $captureBase$delegate, MutableState $transcribeError$delegate, String $inputText, Function1 $onInputTextChange) {
        InlineVoiceInputPanel$handleMicTap($isTranscribing, $isRecording, $scope, $ensureMicPermission, $permissionDenied$delegate, $isEditing$delegate, $panelContext, $editSnapshot$delegate, $transcript$delegate, $choice, $captureBase$delegate, $transcribeError$delegate, $inputText, $onInputTextChange);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$InlineVoiceInputPanel$14, reason: invalid class name */
    /* JADX INFO: compiled from: InlineVoiceInputPanel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass14 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $captureBase$delegate;
        final /* synthetic */ String $inputText;
        final /* synthetic */ MutableState<Boolean> $isEditing$delegate;
        final /* synthetic */ Function1<String, Unit> $onInputTextChange;
        final /* synthetic */ Context $panelContext;
        final /* synthetic */ MutableState<Boolean> $permissionDenied$delegate;
        final /* synthetic */ MutableState<String> $transcribeError$delegate;
        final /* synthetic */ MutableState<String> $transcript$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass14(String str, Function1<? super String, Unit> function1, Context context, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5) {
            this.$inputText = str;
            this.$onInputTextChange = function1;
            this.$panelContext = context;
            this.$transcript$delegate = mutableState;
            this.$captureBase$delegate = mutableState2;
            this.$transcribeError$delegate = mutableState3;
            this.$isEditing$delegate = mutableState4;
            this.$permissionDenied$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $transcript$delegate, MutableState $captureBase$delegate, MutableState $transcribeError$delegate, MutableState $isEditing$delegate, String $inputText, Function1 $onInputTextChange, Context $panelContext, MutableState $permissionDenied$delegate) {
            InlineVoiceInputPanelKt.InlineVoiceInputPanel$retryFailedUtterance($transcript$delegate, $captureBase$delegate, $transcribeError$delegate, $isEditing$delegate, $inputText, $onInputTextChange, $panelContext, $permissionDenied$delegate);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C823@40613L26,823@40592L135:InlineVoiceInputPanel.kt#ntidds");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2003397445, $changed, -1, "com.openminis.app.ui.chat.voice.InlineVoiceInputPanel.<anonymous> (InlineVoiceInputPanel.kt:823)");
            }
            $composer.startReplaceGroup(-760681346);
            ComposerKt.sourceInformation($composer, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$inputText) | $composer.changed(this.$onInputTextChange) | $composer.changedInstance(this.$panelContext);
            final MutableState<String> mutableState = this.$transcript$delegate;
            final MutableState<String> mutableState2 = this.$captureBase$delegate;
            final MutableState<String> mutableState3 = this.$transcribeError$delegate;
            final MutableState<Boolean> mutableState4 = this.$isEditing$delegate;
            final String str = this.$inputText;
            final Function1<String, Unit> function1 = this.$onInputTextChange;
            final Context context = this.$panelContext;
            final MutableState<Boolean> mutableState5 = this.$permissionDenied$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$InlineVoiceInputPanel$14$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.AnonymousClass14.invoke$lambda$1$lambda$0(mutableState, mutableState2, mutableState3, mutableState4, str, function1, context, mutableState5);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$InlineVoiceInputPanelKt.INSTANCE.m11024getLambda5$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$109$lambda$108(MutableState $showModelSelector$delegate) {
        InlineVoiceInputPanel$lambda$48($showModelSelector$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$111$lambda$110(MutableState $showModelSelector$delegate) {
        InlineVoiceInputPanel$lambda$48($showModelSelector$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVoiceInputPanel$lambda$114$lambda$113$lambda$112(Function0 $reopenSelectorOnResume, Function1 $open, MutableState $showModelSelector$delegate, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        InlineVoiceInputPanel$lambda$48($showModelSelector$delegate, false);
        $reopenSelectorOnResume.invoke();
        $open.invoke(id);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0144  */
    /* JADX WARN: Code duplicated, block: B:109:0x0149  */
    /* JADX WARN: Code duplicated, block: B:111:0x014d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0155  */
    /* JADX WARN: Code duplicated, block: B:114:0x0158  */
    /* JADX WARN: Code duplicated, block: B:116:0x015d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0163  */
    /* JADX WARN: Code duplicated, block: B:120:0x0168  */
    /* JADX WARN: Code duplicated, block: B:122:0x016c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0174  */
    /* JADX WARN: Code duplicated, block: B:125:0x0177  */
    /* JADX WARN: Code duplicated, block: B:127:0x017c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0182  */
    /* JADX WARN: Code duplicated, block: B:131:0x0185  */
    /* JADX WARN: Code duplicated, block: B:133:0x0189  */
    /* JADX WARN: Code duplicated, block: B:135:0x018f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0192  */
    /* JADX WARN: Code duplicated, block: B:140:0x0199  */
    /* JADX WARN: Code duplicated, block: B:141:0x019e  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:146:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:151:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:152:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:154:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:156:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:157:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:161:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:162:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:164:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:166:0x01de  */
    /* JADX WARN: Code duplicated, block: B:167:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:171:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:172:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:174:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:176:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:177:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:179:0x0204  */
    /* JADX WARN: Code duplicated, block: B:182:0x020d  */
    /* JADX WARN: Code duplicated, block: B:183:0x0212  */
    /* JADX WARN: Code duplicated, block: B:185:0x0216  */
    /* JADX WARN: Code duplicated, block: B:187:0x021e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0221  */
    /* JADX WARN: Code duplicated, block: B:190:0x0226  */
    /* JADX WARN: Code duplicated, block: B:193:0x0230  */
    /* JADX WARN: Code duplicated, block: B:194:0x0235  */
    /* JADX WARN: Code duplicated, block: B:196:0x0239  */
    /* JADX WARN: Code duplicated, block: B:198:0x0241  */
    /* JADX WARN: Code duplicated, block: B:199:0x0244  */
    /* JADX WARN: Code duplicated, block: B:201:0x0249  */
    /* JADX WARN: Code duplicated, block: B:204:0x0253  */
    /* JADX WARN: Code duplicated, block: B:205:0x0258  */
    /* JADX WARN: Code duplicated, block: B:207:0x025c  */
    /* JADX WARN: Code duplicated, block: B:209:0x0264  */
    /* JADX WARN: Code duplicated, block: B:210:0x0267  */
    /* JADX WARN: Code duplicated, block: B:212:0x026c  */
    /* JADX WARN: Code duplicated, block: B:221:0x029c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:222:0x029e  */
    /* JADX WARN: Code duplicated, block: B:223:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:225:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:226:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:228:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:230:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:233:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:236:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:239:0x038a  */
    /* JADX WARN: Code duplicated, block: B:242:0x0396  */
    /* JADX WARN: Code duplicated, block: B:243:0x039a  */
    /* JADX WARN: Code duplicated, block: B:246:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:249:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:250:0x03df  */
    /* JADX WARN: Code duplicated, block: B:254:0x0439  */
    /* JADX WARN: Code duplicated, block: B:256:0x0442  */
    /* JADX WARN: Code duplicated, block: B:257:0x0444  */
    /* JADX WARN: Code duplicated, block: B:260:0x0448  */
    /* JADX WARN: Code duplicated, block: B:261:0x045a  */
    /* JADX WARN: Code duplicated, block: B:263:0x046e  */
    /* JADX WARN: Code duplicated, block: B:264:0x0470  */
    /* JADX WARN: Code duplicated, block: B:267:0x047f  */
    /* JADX WARN: Code duplicated, block: B:271:0x048b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:276:0x0562  */
    /* JADX WARN: Code duplicated, block: B:279:0x056e  */
    /* JADX WARN: Code duplicated, block: B:280:0x0572  */
    /* JADX WARN: Code duplicated, block: B:283:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:287:0x05b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:291:0x0603  */
    /* JADX WARN: Code duplicated, block: B:293:0x0608  */
    /* JADX WARN: Code duplicated, block: B:296:0x0610 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:299:0x0617  */
    /* JADX WARN: Code duplicated, block: B:300:0x061a  */
    /* JADX WARN: Code duplicated, block: B:304:0x0622  */
    /* JADX WARN: Code duplicated, block: B:305:0x0697  */
    /* JADX WARN: Code duplicated, block: B:308:0x074e  */
    /* JADX WARN: Code duplicated, block: B:310:0x07ca  */
    /* JADX WARN: Code duplicated, block: B:311:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:314:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:318:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:322:0x086d  */
    /* JADX WARN: Code duplicated, block: B:324:0x092a  */
    /* JADX WARN: Code duplicated, block: B:327:0x0936  */
    /* JADX WARN: Code duplicated, block: B:328:0x093c  */
    /* JADX WARN: Code duplicated, block: B:331:0x096f  */
    /* JADX WARN: Code duplicated, block: B:335:0x0985 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:340:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:343:0x0b06  */
    /* JADX WARN: Code duplicated, block: B:344:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:347:0x0b39  */
    /* JADX WARN: Code duplicated, block: B:351:0x0b4f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:355:0x0c84  */
    /* JADX WARN: Code duplicated, block: B:356:0x0c86  */
    /* JADX WARN: Code duplicated, block: B:359:0x0c91  */
    /* JADX WARN: Code duplicated, block: B:363:0x0c9d  */
    /* JADX WARN: Code duplicated, block: B:366:0x0d36  */
    /* JADX WARN: Code duplicated, block: B:369:0x0d42  */
    /* JADX WARN: Code duplicated, block: B:370:0x0d48  */
    /* JADX WARN: Code duplicated, block: B:373:0x0d79  */
    /* JADX WARN: Code duplicated, block: B:377:0x0d8f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:381:0x0dee  */
    /* JADX WARN: Code duplicated, block: B:384:0x0f47  */
    /* JADX WARN: Code duplicated, block: B:387:0x0f50  */
    /* JADX WARN: Code duplicated, block: B:388:0x0f92  */
    /* JADX WARN: Not found block with instruction: 0x0425: MOVE (r2v0 ?? I:??[OBJECT, ARRAY] A[D('$composer' androidx.compose.runtime.Composer)]) A[DONT_GENERATE, REMOVE] */
    private static final void ExpandedContent(final String transcript, final boolean isEditing, final boolean isRecording, final boolean isTranscribing, final boolean permissionDenied, final String transcribeError, final int recordingTipIndex, final int resultTipIndex, final List<Float> list, final String groupName, final String modelLabel, final Function0<Unit> function0, final Function1<? super String, Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, final Function0<Unit> function5, ContextUsageHint contextUsageLine, boolean asrStalled, Function0<Unit> function6, Composer $composer, final int $changed, final int $changed1, final int i) {
        int i2;
        int $dirty;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        ContextUsageHint contextUsageHint;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ContextUsageHint contextUsageLine2;
        boolean asrStalled2;
        Function0<Unit> function7;
        Alignment.Horizontal horizontalAlignment$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv2;
        Alignment.Horizontal horizontalAlignment$iv2;
        boolean invalid$iv;
        Object it$iv;
        Composer $composer$iv;
        Composer $composer2;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Composer $composer$iv2;
        ContextUsageHint usageLine;
        Composer $composer3;
        Composer $composer4;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        boolean z;
        boolean invalid$iv2;
        Object it$iv2;
        int compositeKeyHash$iv$iv4;
        Function0<Unit> function8;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function9;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        int compositeKeyHash$iv$iv5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function10;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        boolean z2;
        boolean invalid$iv3;
        Composer $this$cache$iv;
        Object it$iv3;
        boolean z3;
        Object it$iv4;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer $composer5 = $composer.startRestartGroup(1328252477);
        ComposerKt.sourceInformation($composer5, "C(ExpandedContent)P(19,3,4,5,15,18,16,17,6,2,7,11,14,8,10,9,12,1)877@42368L2,879@42380L7010:InlineVoiceInputPanel.kt#ntidds");
        int $dirty2 = $changed;
        int $dirty1 = $changed1;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer5.changed(transcript) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer5.changed(isEditing) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer5.changed(isRecording) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer5.changed(isTranscribing) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty2 |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer5.changed(permissionDenied) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty2 |= $composer5.changed(transcribeError) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty2 |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty2 |= $composer5.changed(recordingTipIndex) ? 1048576 : 524288;
        }
        if ((i & 128) != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer5.changed(resultTipIndex) ? 8388608 : 4194304;
        }
        if ((i & 256) != 0) {
            $dirty2 |= 100663296;
        } else if ((100663296 & $changed) == 0) {
            $dirty2 |= $composer5.changedInstance(list) ? 67108864 : 33554432;
        }
        if ((i & 512) == 0) {
            if ((805306368 & $changed) == 0) {
                i2 = $composer5.changed(groupName) ? 536870912 : 268435456;
            }
            $dirty = $dirty2;
            if ((i & 1024) != 0) {
                $dirty1 |= 6;
            } else if (($changed1 & 6) != 0) {
                if ($composer5.changed(modelLabel)) {
                    i3 = 4;
                } else {
                    i3 = 2;
                }
                $dirty1 |= i3;
            }
            if ((i & 2048) != 0) {
                $dirty1 |= 48;
            } else if (($changed1 & 48) != 0) {
                if ($composer5.changedInstance(function0)) {
                    i4 = 32;
                } else {
                    i4 = 16;
                }
                $dirty1 |= i4;
            }
            if ((i & 4096) != 0) {
                $dirty1 |= 384;
            } else if (($changed1 & 384) == 0) {
                if ($composer5.changedInstance(function1)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                $dirty1 |= i5;
            }
            if ((i & 8192) != 0) {
                $dirty1 |= 3072;
            } else if (($changed1 & 3072) != 0) {
                if ($composer5.changedInstance(function2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                $dirty1 |= i6;
            }
            if ((i & 16384) != 0) {
                $dirty1 |= CpioConstants.C_ISBLK;
            } else if (($changed1 & CpioConstants.C_ISBLK) == 0) {
                if ($composer5.changedInstance(function3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                $dirty1 |= i7;
            }
            if ((32768 & i) != 0) {
                $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if ($composer5.changedInstance(function4)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                $dirty1 |= i8;
            }
            if ((65536 & i) != 0) {
                $dirty1 |= 1572864;
            } else if (($changed1 & 1572864) != 0) {
                if ($composer5.changedInstance(function5)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                $dirty1 |= i9;
            }
            i10 = i & 131072;
            if (i10 != 0) {
                $dirty1 |= 12582912;
                contextUsageHint = contextUsageLine;
            } else if (($changed1 & 12582912) == 0) {
                contextUsageHint = contextUsageLine;
                if ($composer5.changedInstance(contextUsageHint)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                $dirty1 |= i11;
            } else {
                contextUsageHint = contextUsageLine;
            }
            i12 = i & 262144;
            if (i12 != 0) {
                $dirty1 |= 100663296;
            } else if (($changed1 & 100663296) != 0) {
                if ($composer5.changed(asrStalled)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                $dirty1 |= i13;
            }
            i14 = i & 524288;
            if (i14 != 0) {
                $dirty1 |= LZMA2Options.DICT_SIZE_MAX;
            } else if (($changed1 & LZMA2Options.DICT_SIZE_MAX) != 0) {
                if ($composer5.changedInstance(function6)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                $dirty1 |= i15;
            }
            if (($dirty & 306783379) != 306783378 && (306783379 & $dirty1) == 306783378 && $composer5.getSkipping()) {
                $composer5.skipToGroupEnd();
                asrStalled2 = asrStalled;
                function8 = function6;
                $dirty = $dirty;
                contextUsageLine2 = contextUsageHint;
            } else {
                if (i10 != 0) {
                    contextUsageLine2 = null;
                } else {
                    contextUsageLine2 = contextUsageHint;
                }
                if (i12 != 0) {
                    asrStalled2 = false;
                } else {
                    asrStalled2 = asrStalled;
                }
                if (i14 != 0) {
                    $composer5.startReplaceGroup(-1239547468);
                    ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    it$iv4 = $composer5.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        $composer5.updateRememberedValue(value$iv);
                        it$iv4 = value$iv;
                    }
                    $composer5.endReplaceGroup();
                    function7 = (Function0) it$iv4;
                } else {
                    function7 = function6;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1328252477, $dirty, $dirty1, "com.openminis.app.ui.chat.voice.ExpandedContent (InlineVoiceInputPanel.kt:878)");
                }
                Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null);
                horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer5, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
                CompositionLocalMap localMap$iv$iv = $composer5.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer5, modifier$iv);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                final Function0<Unit> function11 = function7;
                ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer5.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer5.startReusableNode();
                if ($composer5.getInserting()) {
                    $composer5.createNode(constructor);
                } else {
                    $composer5.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv2 = measurePolicy$iv;
                    horizontalAlignment$iv2 = horizontalAlignment$iv;
                } else {
                    measurePolicy$iv2 = measurePolicy$iv;
                    horizontalAlignment$iv2 = horizontalAlignment$iv;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i16 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i17 = ((390 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer5, -1285562358, "C899@43154L2130,965@46132L30,968@46241L1699,1002@47950L29,1009@48213L10,1010@48285L20,1005@48042L1342:InlineVoiceInputPanel.kt#ntidds");
                    $composer5.startReplaceGroup(-1565496793);
                    ComposerKt.sourceInformation($composer5, "892@42905L26,887@42680L266,894@42959L29");
                    if (isEditing) {
                        $composer5.startReplaceGroup(-1565488149);
                        ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                        if (($dirty1 & 896) == 256) {
                            invalid$iv = true;
                        } else {
                            invalid$iv = false;
                        }
                        it$iv = $composer5.rememberedValue();
                        if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv2);
                            it$iv = value$iv2;
                        }
                        $composer5.endReplaceGroup();
                        $composer$iv = $composer5;
                        TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                        $composer2 = $composer5;
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                    } else {
                        if (transcript.length() > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            $composer5.startReplaceGroup(-1565488149);
                            ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                            if (($dirty1 & 896) == 256) {
                                invalid$iv = true;
                            } else {
                                invalid$iv = false;
                            }
                            it$iv = $composer5.rememberedValue();
                            if (!invalid$iv) {
                            }
                            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                                }
                            };
                            $composer5.updateRememberedValue(value$iv3);
                            it$iv = value$iv3;
                            $composer5.endReplaceGroup();
                            $composer$iv = $composer5;
                            TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                            $composer2 = $composer5;
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                        } else {
                            $composer$iv = $composer5;
                            $composer2 = $composer5;
                        }
                    }
                    $composer2.endReplaceGroup();
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(36), 0.0f, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv2 = (390 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(constructor2);
                    } else {
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i18 = ($changed$iv$iv$iv2 >> 6) & 14;
                    $composer$iv2 = $composer2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i19 = ((390 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer$iv2, -450398461, "C:InlineVoiceInputPanel.kt#ntidds");
                    if (contextUsageLine2 == null) {
                        ContextUsageHint contextUsageHint2 = isRecording && !isTranscribing ? contextUsageLine2 : null;
                        usageLine = contextUsageHint2;
                        if (usageLine != null) {
                            $composer$iv2.startReplaceGroup(-450327534);
                            ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                            TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                            $composer$iv2.endReplaceGroup();
                            $composer3 = $composer$iv2;
                        } else {
                            $composer$iv2.startReplaceGroup(-449936779);
                            ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                            $composer3 = $composer$iv2;
                            TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                            $composer3.endReplaceGroup();
                        }
                        $composer3.startReplaceGroup(-1399970560);
                        ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
                        if (isEditing) {
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                            String strStringResource = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                            TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                            FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                            long jM12741getSecondaryText0d7_KjU = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                            long jM12741getSecondaryText0d7_KjU2 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU2) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU2) : 0.0f), null, 2, null);
                            $composer3.startReplaceGroup(-1399954016);
                            ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                            if (($dirty1 & 57344) == 16384) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv3 = z2;
                            $this$cache$iv = $composer3;
                            it$iv3 = $this$cache$iv.rememberedValue();
                            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                                    }
                                };
                                $this$cache$iv.updateRememberedValue(value$iv4);
                                it$iv3 = value$iv4;
                            }
                            $composer3.endReplaceGroup();
                            TextKt.m3225Text4IGK_g(strStringResource, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU, 0L, (FontStyle) null, semiBold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                        }
                        $composer3.endReplaceGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                        $composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer4 = $composer2;
                        $composer4.startReplaceGroup(-1565409845);
                        ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
                        if (transcribeError != null) {
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                            Modifier modifierClip2 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                            long jM9419getWarn0d7_KjU = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                            Modifier modifier$iv$iv2 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip2, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically2, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv3 = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv2);
                            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                function10 = constructor5;
                                $composer4.createNode(function10);
                            } else {
                                function10 = constructor5;
                                $composer4.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash3);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i20 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            int i21 = ((384 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                            TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                            TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                        }
                        $composer4.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                        Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                        int $changed$iv$iv4 = (54 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            $composer4.createNode(constructor3);
                        } else {
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i22 = ($changed$iv$iv$iv4 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i23 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
                        m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
                        CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                                invoke(bool.booleanValue(), composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                                Function0<ComposeUiNode> function12;
                                ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                                int $dirty3 = $changed2;
                                if (($changed2 & 6) == 0) {
                                    $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                                }
                                if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                                    }
                                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getEnd();
                                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                    Function0<Unit> function13 = function11;
                                    String str = transcript;
                                    boolean z4 = isEditing;
                                    Function0<Unit> function14 = function4;
                                    ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                    MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                    int $changed$iv$iv5 = (438 << 3) & 112;
                                    ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                    CompositionLocalMap localMap$iv$iv5 = $composer6.getCurrentCompositionLocalMap();
                                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer6, modifier$iv3);
                                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                    if (!($composer6.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer6.startReusableNode();
                                    if ($composer6.getInserting()) {
                                        function12 = constructor6;
                                        $composer6.createNode(function12);
                                    } else {
                                        function12 = constructor6;
                                        $composer6.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash5);
                                    }
                                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                                    int i24 = ($changed$iv$iv$iv5 >> 6) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                    RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                                    int i25 = ((438 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                                    if (stalled) {
                                        $composer6.startReplaceGroup(-1810856122);
                                        ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                                        InlineVoiceInputPanelKt.SwitchModelPill(function13, $composer6, 0);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                                        $composer6.endReplaceGroup();
                                    } else {
                                        if ((str.length() > 0) && !z4) {
                                            $composer6.startReplaceGroup(-1810666495);
                                            ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                            InlineVoiceInputPanelKt.VoiceDeleteButton(function14, $composer6, 0);
                                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                            $composer6.endReplaceGroup();
                                        } else {
                                            $composer6.startReplaceGroup(-1810525228);
                                            $composer6.endReplaceGroup();
                                        }
                                    }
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
                        }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                        Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                        Modifier modifierClip3 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                        long jM12741getSecondaryText0d7_KjU3 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                        Modifier modifierM260backgroundbw27NRU$default2 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip3, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU3) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU3) : 0.0f), null, 2, null);
                        $composer4.startReplaceGroup(-1565315995);
                        ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                        if (($dirty1 & 3670016) == 1048576) {
                            z = true;
                        } else {
                            z = false;
                        }
                        invalid$iv2 = z;
                        it$iv2 = $composer4.rememberedValue();
                        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv5);
                            it$iv2 = value$iv5;
                        }
                        $composer4.endReplaceGroup();
                        Modifier modifier$iv$iv3 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default2, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
                        ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv6 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, centerVertically3, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv5 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
                        function8 = function11;
                        Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv3);
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function9 = constructor4;
                            $composer4.createNode(function9);
                        } else {
                            function9 = constructor4;
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash5);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                        int i24 = ($changed$iv$iv$iv5 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        int i25 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
                        $composer4.startReplaceGroup(-1399849920);
                        ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
                        if (groupName != null) {
                            TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                            long jM12741getSecondaryText0d7_KjU4 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                            TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU4) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU4) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall, $composer4, 6, 0, 65530);
                        }
                        $composer4.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
                        ImageVector unfoldMore = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
                        Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                        long jM12741getSecondaryText0d7_KjU5 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                        IconKt.m2682Iconww6aTOc(unfoldMore, (String) null, modifierM887size3ABfNKs, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU5, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU5) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU5) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU5) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU5) : 0.0f), $composer4, 432, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer$iv);
                        r20.endNode();
                        ComposerKt.sourceInformationMarkerEnd(r20);
                        ComposerKt.sourceInformationMarkerEnd(r20);
                        ComposerKt.sourceInformationMarkerEnd(r20);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    usageLine = contextUsageHint2;
                    if (usageLine != null) {
                        $composer$iv2.startReplaceGroup(-450327534);
                        ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                        TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                        $composer$iv2.endReplaceGroup();
                        $composer3 = $composer$iv2;
                    } else {
                        $composer$iv2.startReplaceGroup(-449936779);
                        ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                        $composer3 = $composer$iv2;
                        TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                        $composer3.endReplaceGroup();
                    }
                    $composer3.startReplaceGroup(-1399970560);
                    ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
                    if (isEditing) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                        TextStyle labelMedium2 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                        FontWeight semiBold2 = FontWeight.INSTANCE.getSemiBold();
                        long jM12741getSecondaryText0d7_KjU6 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                        Modifier modifierClip4 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                        long jM12741getSecondaryText0d7_KjU7 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                        Modifier modifierM260backgroundbw27NRU$default3 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip4, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU7, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU7) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU7) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU7) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU7) : 0.0f), null, 2, null);
                        $composer3.startReplaceGroup(-1399954016);
                        ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                        if (($dirty1 & 57344) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv3 = z2;
                        $this$cache$iv = $composer3;
                        it$iv3 = $this$cache$iv.rememberedValue();
                        if (invalid$iv3) {
                            Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                                }
                            };
                            $this$cache$iv.updateRememberedValue(value$iv6);
                            it$iv3 = value$iv6;
                        } else {
                            Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                                }
                            };
                            $this$cache$iv.updateRememberedValue(value$iv7);
                            it$iv3 = value$iv7;
                        }
                        $composer3.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(strStringResource2, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default3, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU6, 0L, (FontStyle) null, semiBold2, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium2, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer4 = $composer2;
                    $composer4.startReplaceGroup(-1565409845);
                    ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
                    if (transcribeError != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                        Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                        Modifier modifierClip5 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                        long jM9419getWarn0d7_KjU2 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        Modifier modifier$iv$iv4 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip5, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU2) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU2) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                        ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, centerVertically4, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv6 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv6 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv4);
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function10 = constructor5;
                            $composer4.createNode(function10);
                        } else {
                            function10 = constructor5;
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                        int i26 = ($changed$iv$iv$iv6 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                        int i27 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                        TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                        TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                    }
                    $composer4.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                    int $changed$iv$iv7 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv7 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(constructor3);
                    } else {
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                    int i28 = ($changed$iv$iv$iv7 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    int i29 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
                    m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
                    CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                            invoke(bool.booleanValue(), composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                            Function0<ComposeUiNode> function12;
                            ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                            int $dirty3 = $changed2;
                            if (($changed2 & 6) == 0) {
                                $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                            }
                            if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                                }
                                Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getEnd();
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                Function0<Unit> function13 = function11;
                                String str = transcript;
                                boolean z4 = isEditing;
                                Function0<Unit> function14 = function4;
                                ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                int $changed$iv$iv8 = (438 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                CompositionLocalMap localMap$iv$iv8 = $composer6.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer6, modifier$iv4);
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer6.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer6.startReusableNode();
                                if ($composer6.getInserting()) {
                                    function12 = constructor6;
                                    $composer6.createNode(function12);
                                } else {
                                    function12 = constructor6;
                                    $composer6.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash8);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                                int i210 = ($changed$iv$iv$iv8 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                                int i211 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                                if (stalled) {
                                    $composer6.startReplaceGroup(-1810856122);
                                    ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                                    InlineVoiceInputPanelKt.SwitchModelPill(function13, $composer6, 0);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                                    $composer6.endReplaceGroup();
                                } else {
                                    if ((str.length() > 0) && !z4) {
                                        $composer6.startReplaceGroup(-1810666495);
                                        ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                        InlineVoiceInputPanelKt.VoiceDeleteButton(function14, $composer6, 0);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                        $composer6.endReplaceGroup();
                                    } else {
                                        $composer6.startReplaceGroup(-1810525228);
                                        $composer6.endReplaceGroup();
                                    }
                                }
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
                    }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                    Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierClip6 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM12741getSecondaryText0d7_KjU8 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default4 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip6, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU8, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU8) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU8) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU8) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU8) : 0.0f), null, 2, null);
                    $composer4.startReplaceGroup(-1565315995);
                    ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 3670016) == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv2 = z;
                    it$iv2 = $composer4.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv8);
                        it$iv2 = value$iv8;
                    } else {
                        Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv9);
                        it$iv2 = value$iv9;
                    }
                    $composer4.endReplaceGroup();
                    Modifier modifier$iv$iv5 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default4, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, centerVertically5, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv8 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv8 = $composer4.getCurrentCompositionLocalMap();
                    function8 = function11;
                    Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv5);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function9 = constructor4;
                        $composer4.createNode(function9);
                    } else {
                        function9 = constructor4;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash8);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                    int i210 = ($changed$iv$iv$iv8 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                    int i211 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
                    $composer4.startReplaceGroup(-1399849920);
                    ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
                    if (groupName != null) {
                        TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                        TextStyle labelSmall2 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                        long jM12741getSecondaryText0d7_KjU9 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                        TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU9, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU9) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU9) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU9) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU9) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall2, $composer4, 6, 0, 65530);
                    }
                    $composer4.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
                    ImageVector unfoldMore2 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
                    Modifier modifierM887size3ABfNKs2 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                    long jM12741getSecondaryText0d7_KjU10 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    IconKt.m2682Iconww6aTOc(unfoldMore2, (String) null, modifierM887size3ABfNKs2, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU10, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU10) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU10) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU10) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU10) : 0.0f), $composer4, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    r20.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i110 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i111 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -1285562358, "C899@43154L2130,965@46132L30,968@46241L1699,1002@47950L29,1009@48213L10,1010@48285L20,1005@48042L1342:InlineVoiceInputPanel.kt#ntidds");
                $composer5.startReplaceGroup(-1565496793);
                ComposerKt.sourceInformation($composer5, "892@42905L26,887@42680L266,894@42959L29");
                if (isEditing) {
                    $composer5.startReplaceGroup(-1565488149);
                    ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 896) == 256) {
                        invalid$iv = true;
                    } else {
                        invalid$iv = false;
                    }
                    it$iv = $composer5.rememberedValue();
                    if (!invalid$iv) {
                    }
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv10);
                    it$iv = value$iv10;
                    $composer5.endReplaceGroup();
                    $composer$iv = $composer5;
                    TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                    $composer2 = $composer5;
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                } else {
                    if (transcript.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        $composer5.startReplaceGroup(-1565488149);
                        ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                        if (($dirty1 & 896) == 256) {
                            invalid$iv = true;
                        } else {
                            invalid$iv = false;
                        }
                        it$iv = $composer5.rememberedValue();
                        if (!invalid$iv) {
                        }
                        Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv11);
                        it$iv = value$iv11;
                        $composer5.endReplaceGroup();
                        $composer$iv = $composer5;
                        TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                        $composer2 = $composer5;
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                    } else {
                        $composer$iv = $composer5;
                        $composer2 = $composer5;
                    }
                }
                $composer2.endReplaceGroup();
                Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifier$iv$iv6 = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(36), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv10 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, centerVertically6, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv9 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv9 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv6);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor2);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash9);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv9, ComposeUiNode.INSTANCE.getSetModifier());
                int i112 = ($changed$iv$iv$iv9 >> 6) & 14;
                $composer$iv2 = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                int i113 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -450398461, "C:InlineVoiceInputPanel.kt#ntidds");
                if (contextUsageLine2 == null) {
                    if (isRecording && !isTranscribing) {
                    }
                    usageLine = contextUsageHint2;
                    if (usageLine != null) {
                        $composer$iv2.startReplaceGroup(-450327534);
                        ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                        TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                        $composer$iv2.endReplaceGroup();
                        $composer3 = $composer$iv2;
                    } else {
                        $composer$iv2.startReplaceGroup(-449936779);
                        ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                        $composer3 = $composer$iv2;
                        TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                        $composer3.endReplaceGroup();
                    }
                    $composer3.startReplaceGroup(-1399970560);
                    ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
                    if (isEditing) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                        TextStyle labelMedium3 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                        FontWeight semiBold3 = FontWeight.INSTANCE.getSemiBold();
                        long jM12741getSecondaryText0d7_KjU11 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                        Modifier modifierClip7 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                        long jM12741getSecondaryText0d7_KjU12 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                        Modifier modifierM260backgroundbw27NRU$default5 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip7, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU12, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU12) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU12) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU12) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU12) : 0.0f), null, 2, null);
                        $composer3.startReplaceGroup(-1399954016);
                        ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                        if (($dirty1 & 57344) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv3 = z2;
                        $this$cache$iv = $composer3;
                        it$iv3 = $this$cache$iv.rememberedValue();
                        if (invalid$iv3) {
                            Object value$iv12 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                                }
                            };
                            $this$cache$iv.updateRememberedValue(value$iv12);
                            it$iv3 = value$iv12;
                        } else {
                            Object value$iv13 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                                }
                            };
                            $this$cache$iv.updateRememberedValue(value$iv13);
                            it$iv3 = value$iv13;
                        }
                        $composer3.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(strStringResource3, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default5, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU11, 0L, (FontStyle) null, semiBold3, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium3, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer4 = $composer2;
                    $composer4.startReplaceGroup(-1565409845);
                    ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
                    if (transcribeError != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                        Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
                        Modifier modifierClip8 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                        long jM9419getWarn0d7_KjU3 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        Modifier modifier$iv$iv7 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip8, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU3, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU3) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU3) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                        ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv11 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, centerVertically7, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv10 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv10 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv10 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv7);
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function10 = constructor5;
                            $composer4.createNode(function10);
                        } else {
                            function10 = constructor5;
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash10);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv10, ComposeUiNode.INSTANCE.getSetModifier());
                        int i212 = ($changed$iv$iv$iv10 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                        int i213 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                        TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                        TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                    }
                    $composer4.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                    Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv12 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv3, false);
                    int $changed$iv$iv11 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv11 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv11 = ComposedModifierKt.materializeModifier($composer4, modifier$iv4);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(constructor3);
                    } else {
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11, ComposeUiNode.INSTANCE.getSetModifier());
                    int i214 = ($changed$iv$iv$iv11 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i215 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
                    m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
                    CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                            invoke(bool.booleanValue(), composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                            Function0<ComposeUiNode> function12;
                            ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                            int $dirty3 = $changed2;
                            if (($changed2 & 6) == 0) {
                                $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                            }
                            if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                                }
                                Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getEnd();
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                Function0<Unit> function13 = function11;
                                String str = transcript;
                                boolean z4 = isEditing;
                                Function0<Unit> function14 = function4;
                                ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                int $changed$iv$iv12 = (438 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                CompositionLocalMap localMap$iv$iv12 = $composer6.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer6, modifier$iv5);
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer6.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer6.startReusableNode();
                                if ($composer6.getInserting()) {
                                    function12 = constructor6;
                                    $composer6.createNode(function12);
                                } else {
                                    function12 = constructor6;
                                    $composer6.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash12);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                                int i216 = ($changed$iv$iv$iv12 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                                int i217 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                                if (stalled) {
                                    $composer6.startReplaceGroup(-1810856122);
                                    ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                                    InlineVoiceInputPanelKt.SwitchModelPill(function13, $composer6, 0);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                                    $composer6.endReplaceGroup();
                                } else {
                                    if ((str.length() > 0) && !z4) {
                                        $composer6.startReplaceGroup(-1810666495);
                                        ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                        InlineVoiceInputPanelKt.VoiceDeleteButton(function14, $composer6, 0);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                        $composer6.endReplaceGroup();
                                    } else {
                                        $composer6.startReplaceGroup(-1810525228);
                                        $composer6.endReplaceGroup();
                                    }
                                }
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
                    }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                    Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierClip9 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM12741getSecondaryText0d7_KjU13 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default6 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip9, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU13, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU13) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU13) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU13) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU13) : 0.0f), null, 2, null);
                    $composer4.startReplaceGroup(-1565315995);
                    ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 3670016) == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv2 = z;
                    it$iv2 = $composer4.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv14 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv14);
                        it$iv2 = value$iv14;
                    } else {
                        Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv15);
                        it$iv2 = value$iv15;
                    }
                    $composer4.endReplaceGroup();
                    Modifier modifier$iv$iv8 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default6, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv13 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, centerVertically8, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv12 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv12 = $composer4.getCurrentCompositionLocalMap();
                    function8 = function11;
                    Modifier materialized$iv$iv12 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv8);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function9 = constructor4;
                        $composer4.createNode(function9);
                    } else {
                        function9 = constructor4;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash12);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv12, ComposeUiNode.INSTANCE.getSetModifier());
                    int i216 = ($changed$iv$iv$iv12 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                    int i217 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
                    $composer4.startReplaceGroup(-1399849920);
                    ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
                    if (groupName != null) {
                        TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                        TextStyle labelSmall3 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                        long jM12741getSecondaryText0d7_KjU14 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                        TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU14, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU14) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU14) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU14) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU14) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall3, $composer4, 6, 0, 65530);
                    }
                    $composer4.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
                    ImageVector unfoldMore3 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
                    Modifier modifierM887size3ABfNKs3 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                    long jM12741getSecondaryText0d7_KjU15 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    IconKt.m2682Iconww6aTOc(unfoldMore3, (String) null, modifierM887size3ABfNKs3, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU15, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU15) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU15) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU15) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU15) : 0.0f), $composer4, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    r20.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                usageLine = contextUsageHint2;
                if (usageLine != null) {
                    $composer$iv2.startReplaceGroup(-450327534);
                    ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                    TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                    $composer$iv2.endReplaceGroup();
                    $composer3 = $composer$iv2;
                } else {
                    $composer$iv2.startReplaceGroup(-449936779);
                    ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                    $composer3 = $composer$iv2;
                    TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                    $composer3.endReplaceGroup();
                }
                $composer3.startReplaceGroup(-1399970560);
                ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
                if (isEditing) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    String strStringResource4 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                    TextStyle labelMedium4 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                    FontWeight semiBold4 = FontWeight.INSTANCE.getSemiBold();
                    long jM12741getSecondaryText0d7_KjU16 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierClip10 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM12741getSecondaryText0d7_KjU17 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default7 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip10, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU17, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU17) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU17) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU17) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU17) : 0.0f), null, 2, null);
                    $composer3.startReplaceGroup(-1399954016);
                    ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 57344) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv3 = z2;
                    $this$cache$iv = $composer3;
                    it$iv3 = $this$cache$iv.rememberedValue();
                    if (invalid$iv3) {
                        Object value$iv16 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv16);
                        it$iv3 = value$iv16;
                    } else {
                        Object value$iv17 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv17);
                        it$iv3 = value$iv17;
                    }
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(strStringResource4, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default7, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU16, 0L, (FontStyle) null, semiBold4, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium4, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer4 = $composer2;
                $composer4.startReplaceGroup(-1565409845);
                ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
                if (transcribeError != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                    Alignment.Vertical centerVertically9 = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierClip11 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM9419getWarn0d7_KjU4 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                    Modifier modifier$iv$iv9 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip11, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU4, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU4) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU4) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv14 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, centerVertically9, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv13 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv13 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv13 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv9);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function10 = constructor5;
                        $composer4.createNode(function10);
                    } else {
                        function10 = constructor5;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash13);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv13, ComposeUiNode.INSTANCE.getSetModifier());
                    int i218 = ($changed$iv$iv$iv13 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                    int i219 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                    TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                    TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                }
                $composer4.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv15 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv4, false);
                int $changed$iv$iv14 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv14 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv14 = ComposedModifierKt.materializeModifier($composer4, modifier$iv5);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(constructor3);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash14);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv14, ComposeUiNode.INSTANCE.getSetModifier());
                int i2110 = ($changed$iv$iv$iv14 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                int i2111 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
                m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
                CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                        invoke(bool.booleanValue(), composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                        Function0<ComposeUiNode> function12;
                        ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                        int $dirty3 = $changed2;
                        if (($changed2 & 6) == 0) {
                            $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                        }
                        if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                            }
                            Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getEnd();
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            Function0<Unit> function13 = function11;
                            String str = transcript;
                            boolean z4 = isEditing;
                            Function0<Unit> function14 = function4;
                            ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv15 = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                            CompositionLocalMap localMap$iv$iv15 = $composer6.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer6, modifier$iv6);
                            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer6.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer6.startReusableNode();
                            if ($composer6.getInserting()) {
                                function12 = constructor6;
                                $composer6.createNode(function12);
                            } else {
                                function12 = constructor6;
                                $composer6.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash15);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                            int i2112 = ($changed$iv$iv$iv15 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                            int i2113 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                            if (stalled) {
                                $composer6.startReplaceGroup(-1810856122);
                                ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                                InlineVoiceInputPanelKt.SwitchModelPill(function13, $composer6, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                                $composer6.endReplaceGroup();
                            } else {
                                if ((str.length() > 0) && !z4) {
                                    $composer6.startReplaceGroup(-1810666495);
                                    ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                    InlineVoiceInputPanelKt.VoiceDeleteButton(function14, $composer6, 0);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                    $composer6.endReplaceGroup();
                                } else {
                                    $composer6.startReplaceGroup(-1810525228);
                                    $composer6.endReplaceGroup();
                                }
                            }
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
                }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                Alignment.Vertical centerVertically10 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierClip12 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long jM12741getSecondaryText0d7_KjU18 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                Modifier modifierM260backgroundbw27NRU$default8 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip12, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU18, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU18) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU18) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU18) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU18) : 0.0f), null, 2, null);
                $composer4.startReplaceGroup(-1565315995);
                ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                if (($dirty1 & 3670016) == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv2 = z;
                it$iv2 = $composer4.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv18);
                    it$iv2 = value$iv18;
                } else {
                    Object value$iv19 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv19);
                    it$iv2 = value$iv19;
                }
                $composer4.endReplaceGroup();
                Modifier modifier$iv$iv10 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default8, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv16 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, centerVertically10, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv15 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv15 = $composer4.getCurrentCompositionLocalMap();
                function8 = function11;
                Modifier materialized$iv$iv15 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv10);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function9 = constructor4;
                    $composer4.createNode(function9);
                } else {
                    function9 = constructor4;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash15);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv15, ComposeUiNode.INSTANCE.getSetModifier());
                int i2112 = ($changed$iv$iv$iv15 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                int i2113 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
                $composer4.startReplaceGroup(-1399849920);
                ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
                if (groupName != null) {
                    TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    TextStyle labelSmall4 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                    long jM12741getSecondaryText0d7_KjU19 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU19, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU19) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU19) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU19) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU19) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall4, $composer4, 6, 0, 65530);
                }
                $composer4.endReplaceGroup();
                TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
                ImageVector unfoldMore4 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
                Modifier modifierM887size3ABfNKs4 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                long jM12741getSecondaryText0d7_KjU110 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                IconKt.m2682Iconww6aTOc(unfoldMore4, (String) null, modifierM887size3ABfNKs4, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU110, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU110) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU110) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU110) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU110) : 0.0f), $composer4, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                r20.endNode();
                ComposerKt.sourceInformationMarkerEnd(r20);
                ComposerKt.sourceInformationMarkerEnd(r20);
                ComposerKt.sourceInformationMarkerEnd(r20);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = $composer5.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final ContextUsageHint contextUsageHint3 = contextUsageLine2;
                final boolean z4 = asrStalled2;
                final Function0<Unit> function12 = function8;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return InlineVoiceInputPanelKt.ExpandedContent$lambda$130(transcript, isEditing, isRecording, isTranscribing, permissionDenied, transcribeError, recordingTipIndex, resultTipIndex, list, groupName, modelLabel, function0, function1, function2, function3, function4, function5, contextUsageHint3, z4, function12, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i2 = LZMA2Options.DICT_SIZE_MAX;
        $dirty2 |= i2;
        $dirty = $dirty2;
        if ((i & 1024) != 0) {
            $dirty1 |= 6;
        } else if (($changed1 & 6) != 0) {
            if ($composer5.changed(modelLabel)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            $dirty1 |= i3;
        }
        if ((i & 2048) != 0) {
            $dirty1 |= 48;
        } else if (($changed1 & 48) != 0) {
            if ($composer5.changedInstance(function0)) {
                i4 = 32;
            } else {
                i4 = 16;
            }
            $dirty1 |= i4;
        }
        if ((i & 4096) != 0) {
            $dirty1 |= 384;
        } else if (($changed1 & 384) == 0) {
            if ($composer5.changedInstance(function1)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            $dirty1 |= i5;
        }
        if ((i & 8192) != 0) {
            $dirty1 |= 3072;
        } else if (($changed1 & 3072) != 0) {
            if ($composer5.changedInstance(function2)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            $dirty1 |= i6;
        }
        if ((i & 16384) != 0) {
            $dirty1 |= CpioConstants.C_ISBLK;
        } else if (($changed1 & CpioConstants.C_ISBLK) == 0) {
            if ($composer5.changedInstance(function3)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            $dirty1 |= i7;
        }
        if ((32768 & i) != 0) {
            $dirty1 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed1 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if ($composer5.changedInstance(function4)) {
                i8 = 131072;
            } else {
                i8 = 65536;
            }
            $dirty1 |= i8;
        }
        if ((65536 & i) != 0) {
            $dirty1 |= 1572864;
        } else if (($changed1 & 1572864) != 0) {
            if ($composer5.changedInstance(function5)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            $dirty1 |= i9;
        }
        i10 = i & 131072;
        if (i10 != 0) {
            $dirty1 |= 12582912;
            contextUsageHint = contextUsageLine;
        } else if (($changed1 & 12582912) == 0) {
            contextUsageHint = contextUsageLine;
            if ($composer5.changedInstance(contextUsageHint)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            $dirty1 |= i11;
        } else {
            contextUsageHint = contextUsageLine;
        }
        i12 = i & 262144;
        if (i12 != 0) {
            $dirty1 |= 100663296;
        } else if (($changed1 & 100663296) != 0) {
            if ($composer5.changed(asrStalled)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            $dirty1 |= i13;
        }
        i14 = i & 524288;
        if (i14 != 0) {
            $dirty1 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed1 & LZMA2Options.DICT_SIZE_MAX) != 0) {
            if ($composer5.changedInstance(function6)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            $dirty1 |= i15;
        }
        if (($dirty & 306783379) != 306783378) {
            if (i10 != 0) {
                contextUsageLine2 = null;
            } else {
                contextUsageLine2 = contextUsageHint;
            }
            if (i12 != 0) {
                asrStalled2 = false;
            } else {
                asrStalled2 = asrStalled;
            }
            if (i14 != 0) {
                $composer5.startReplaceGroup(-1239547468);
                ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                it$iv4 = $composer5.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv20 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer5.updateRememberedValue(value$iv20);
                    it$iv4 = value$iv20;
                }
                $composer5.endReplaceGroup();
                function7 = (Function0) it$iv4;
            } else {
                function7 = function6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1328252477, $dirty, $dirty1, "com.openminis.app.ui.chat.voice.ExpandedContent (InlineVoiceInputPanel.kt:878)");
            }
            Modifier modifier$iv6 = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null);
            horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer5, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv16 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv16 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv16 = ComposedModifierKt.materializeModifier($composer5, modifier$iv6);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 6) & 896) | 6;
            final Function0<Unit> function13 = function7;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                $composer5.createNode(constructor);
            } else {
                $composer5.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                horizontalAlignment$iv2 = horizontalAlignment$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
                int i114 = ($changed$iv$iv$iv16 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i115 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -1285562358, "C899@43154L2130,965@46132L30,968@46241L1699,1002@47950L29,1009@48213L10,1010@48285L20,1005@48042L1342:InlineVoiceInputPanel.kt#ntidds");
                $composer5.startReplaceGroup(-1565496793);
                ComposerKt.sourceInformation($composer5, "892@42905L26,887@42680L266,894@42959L29");
                if (isEditing) {
                    $composer5.startReplaceGroup(-1565488149);
                    ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 896) == 256) {
                        invalid$iv = true;
                    } else {
                        invalid$iv = false;
                    }
                    it$iv = $composer5.rememberedValue();
                    if (!invalid$iv) {
                    }
                    Object value$iv110 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv110);
                    it$iv = value$iv110;
                    $composer5.endReplaceGroup();
                    $composer$iv = $composer5;
                    TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                    $composer2 = $composer5;
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                } else {
                    if (transcript.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        $composer5.startReplaceGroup(-1565488149);
                        ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                        if (($dirty1 & 896) == 256) {
                            invalid$iv = true;
                        } else {
                            invalid$iv = false;
                        }
                        it$iv = $composer5.rememberedValue();
                        if (!invalid$iv) {
                        }
                        Object value$iv111 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv111);
                        it$iv = value$iv111;
                        $composer5.endReplaceGroup();
                        $composer$iv = $composer5;
                        TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                        $composer2 = $composer5;
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                    } else {
                        $composer$iv = $composer5;
                        $composer2 = $composer5;
                    }
                }
                $composer2.endReplaceGroup();
                Alignment.Vertical centerVertically11 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifier$iv$iv11 = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(36), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv17 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, centerVertically11, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv17 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv17 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv11);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor2);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash17);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv17, ComposeUiNode.INSTANCE.getSetModifier());
                int i116 = ($changed$iv$iv$iv17 >> 6) & 14;
                $composer$iv2 = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                int i117 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -450398461, "C:InlineVoiceInputPanel.kt#ntidds");
                if (contextUsageLine2 == null) {
                    if (isRecording && !isTranscribing) {
                    }
                    usageLine = contextUsageHint2;
                    if (usageLine != null) {
                        $composer$iv2.startReplaceGroup(-450327534);
                        ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                        TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                        $composer$iv2.endReplaceGroup();
                        $composer3 = $composer$iv2;
                    } else {
                        $composer$iv2.startReplaceGroup(-449936779);
                        ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                        $composer3 = $composer$iv2;
                        TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                        $composer3.endReplaceGroup();
                    }
                    $composer3.startReplaceGroup(-1399970560);
                    ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
                    if (isEditing) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        String strStringResource5 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                        TextStyle labelMedium5 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                        FontWeight semiBold5 = FontWeight.INSTANCE.getSemiBold();
                        long jM12741getSecondaryText0d7_KjU111 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                        Modifier modifierClip13 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                        long jM12741getSecondaryText0d7_KjU112 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                        Modifier modifierM260backgroundbw27NRU$default9 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip13, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU112, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU112) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU112) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU112) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU112) : 0.0f), null, 2, null);
                        $composer3.startReplaceGroup(-1399954016);
                        ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                        if (($dirty1 & 57344) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv3 = z2;
                        $this$cache$iv = $composer3;
                        it$iv3 = $this$cache$iv.rememberedValue();
                        if (invalid$iv3) {
                            Object value$iv112 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                                }
                            };
                            $this$cache$iv.updateRememberedValue(value$iv112);
                            it$iv3 = value$iv112;
                        } else {
                            Object value$iv113 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                                }
                            };
                            $this$cache$iv.updateRememberedValue(value$iv113);
                            it$iv3 = value$iv113;
                        }
                        $composer3.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(strStringResource5, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default9, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU111, 0L, (FontStyle) null, semiBold5, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium5, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer4 = $composer2;
                    $composer4.startReplaceGroup(-1565409845);
                    ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
                    if (transcribeError != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                        Alignment.Vertical centerVertically12 = Alignment.INSTANCE.getCenterVertically();
                        Modifier modifierClip14 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                        long jM9419getWarn0d7_KjU5 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        Modifier modifier$iv$iv12 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip14, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU5, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU5) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU5) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU5) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU5) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                        ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, centerVertically12, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv18 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv18 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv18 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv12);
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function10 = constructor5;
                            $composer4.createNode(function10);
                        } else {
                            function10 = constructor5;
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash18);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv18, ComposeUiNode.INSTANCE.getSetModifier());
                        int i2114 = ($changed$iv$iv$iv18 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                        int i2115 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                        TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                        TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                    }
                    $composer4.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                    Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv19 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv5, false);
                    int $changed$iv$iv19 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv19 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv19 = ComposedModifierKt.materializeModifier($composer4, modifier$iv7);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(constructor3);
                    } else {
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash19);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv19, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2116 = ($changed$iv$iv$iv19 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i2117 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
                    m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
                    CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                            invoke(bool.booleanValue(), composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                            Function0<ComposeUiNode> function14;
                            ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                            int $dirty3 = $changed2;
                            if (($changed2 & 6) == 0) {
                                $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                            }
                            if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                                }
                                Modifier modifier$iv8 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.getEnd();
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                Function0<Unit> function15 = function13;
                                String str = transcript;
                                boolean z5 = isEditing;
                                Function0<Unit> function16 = function4;
                                ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                int $changed$iv$iv110 = (438 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                CompositionLocalMap localMap$iv$iv110 = $composer6.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer6, modifier$iv8);
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer6.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer6.startReusableNode();
                                if ($composer6.getInserting()) {
                                    function14 = constructor6;
                                    $composer6.createNode(function14);
                                } else {
                                    function14 = constructor6;
                                    $composer6.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash110);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv110, ComposeUiNode.INSTANCE.getSetModifier());
                                int i2118 = ($changed$iv$iv$iv110 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                                int i2119 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                                if (stalled) {
                                    $composer6.startReplaceGroup(-1810856122);
                                    ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                                    InlineVoiceInputPanelKt.SwitchModelPill(function15, $composer6, 0);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                                    $composer6.endReplaceGroup();
                                } else {
                                    if ((str.length() > 0) && !z5) {
                                        $composer6.startReplaceGroup(-1810666495);
                                        ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                        InlineVoiceInputPanelKt.VoiceDeleteButton(function16, $composer6, 0);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                        $composer6.endReplaceGroup();
                                    } else {
                                        $composer6.startReplaceGroup(-1810525228);
                                        $composer6.endReplaceGroup();
                                    }
                                }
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
                    }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                    Alignment.Vertical centerVertically13 = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierClip15 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM12741getSecondaryText0d7_KjU113 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default10 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip15, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU113, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU113) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU113) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU113) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU113) : 0.0f), null, 2, null);
                    $composer4.startReplaceGroup(-1565315995);
                    ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 3670016) == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv2 = z;
                    it$iv2 = $composer4.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv114 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv114);
                        it$iv2 = value$iv114;
                    } else {
                        Object value$iv115 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv115);
                        it$iv2 = value$iv115;
                    }
                    $composer4.endReplaceGroup();
                    Modifier modifier$iv$iv13 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default10, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv13 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv13, centerVertically13, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv110 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv110 = $composer4.getCurrentCompositionLocalMap();
                    function8 = function13;
                    Modifier materialized$iv$iv110 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv13);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function9 = constructor4;
                        $composer4.createNode(function9);
                    } else {
                        function9 = constructor4;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash110);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv110, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2118 = ($changed$iv$iv$iv110 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                    int i2119 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
                    $composer4.startReplaceGroup(-1399849920);
                    ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
                    if (groupName != null) {
                        TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                        TextStyle labelSmall5 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                        long jM12741getSecondaryText0d7_KjU114 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                        TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU114, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU114) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU114) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU114) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU114) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall5, $composer4, 6, 0, 65530);
                    }
                    $composer4.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
                    ImageVector unfoldMore5 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
                    Modifier modifierM887size3ABfNKs5 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                    long jM12741getSecondaryText0d7_KjU115 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    IconKt.m2682Iconww6aTOc(unfoldMore5, (String) null, modifierM887size3ABfNKs5, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU115, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU115) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU115) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU115) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU115) : 0.0f), $composer4, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    r20.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                usageLine = contextUsageHint2;
                if (usageLine != null) {
                    $composer$iv2.startReplaceGroup(-450327534);
                    ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                    TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                    $composer$iv2.endReplaceGroup();
                    $composer3 = $composer$iv2;
                } else {
                    $composer$iv2.startReplaceGroup(-449936779);
                    ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                    $composer3 = $composer$iv2;
                    TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                    $composer3.endReplaceGroup();
                }
                $composer3.startReplaceGroup(-1399970560);
                ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
                if (isEditing) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    String strStringResource6 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                    TextStyle labelMedium6 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                    FontWeight semiBold6 = FontWeight.INSTANCE.getSemiBold();
                    long jM12741getSecondaryText0d7_KjU116 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierClip16 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM12741getSecondaryText0d7_KjU117 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default11 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip16, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU117, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU117) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU117) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU117) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU117) : 0.0f), null, 2, null);
                    $composer3.startReplaceGroup(-1399954016);
                    ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 57344) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv3 = z2;
                    $this$cache$iv = $composer3;
                    it$iv3 = $this$cache$iv.rememberedValue();
                    if (invalid$iv3) {
                        Object value$iv116 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv116);
                        it$iv3 = value$iv116;
                    } else {
                        Object value$iv117 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv117);
                        it$iv3 = value$iv117;
                    }
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(strStringResource6, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default11, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU116, 0L, (FontStyle) null, semiBold6, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium6, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer4 = $composer2;
                $composer4.startReplaceGroup(-1565409845);
                ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
                if (transcribeError != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                    Alignment.Vertical centerVertically14 = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierClip17 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM9419getWarn0d7_KjU6 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                    Modifier modifier$iv$iv14 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip17, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU6, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU6) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU6) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU6) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU6) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv14 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv14, centerVertically14, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv111 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv111 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv111 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv14);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv111 = (($changed$iv$iv111 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function10 = constructor5;
                        $composer4.createNode(function10);
                    } else {
                        function10 = constructor5;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash111);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv111, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21110 = ($changed$iv$iv$iv111 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                    int i21111 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                    TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                    TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                }
                $composer4.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                Modifier modifier$iv8 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment contentAlignment$iv6 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv112 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv6, false);
                int $changed$iv$iv112 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv112 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv112 = ComposedModifierKt.materializeModifier($composer4, modifier$iv8);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(constructor3);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash112);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv112, ComposeUiNode.INSTANCE.getSetModifier());
                int i21112 = ($changed$iv$iv$iv112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                int i21113 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
                m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
                CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                        invoke(bool.booleanValue(), composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                        Function0<ComposeUiNode> function14;
                        ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                        int $dirty3 = $changed2;
                        if (($changed2 & 6) == 0) {
                            $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                        }
                        if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                            }
                            Modifier modifier$iv9 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.getEnd();
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            Function0<Unit> function15 = function13;
                            String str = transcript;
                            boolean z5 = isEditing;
                            Function0<Unit> function16 = function4;
                            ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv113 = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                            CompositionLocalMap localMap$iv$iv113 = $composer6.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer6, modifier$iv9);
                            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer6.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer6.startReusableNode();
                            if ($composer6.getInserting()) {
                                function14 = constructor6;
                                $composer6.createNode(function14);
                            } else {
                                function14 = constructor6;
                                $composer6.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash113);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv113, ComposeUiNode.INSTANCE.getSetModifier());
                            int i21114 = ($changed$iv$iv$iv113 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
                            int i21115 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                            if (stalled) {
                                $composer6.startReplaceGroup(-1810856122);
                                ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                                InlineVoiceInputPanelKt.SwitchModelPill(function15, $composer6, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                                $composer6.endReplaceGroup();
                            } else {
                                if ((str.length() > 0) && !z5) {
                                    $composer6.startReplaceGroup(-1810666495);
                                    ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                    InlineVoiceInputPanelKt.VoiceDeleteButton(function16, $composer6, 0);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                    $composer6.endReplaceGroup();
                                } else {
                                    $composer6.startReplaceGroup(-1810525228);
                                    $composer6.endReplaceGroup();
                                }
                            }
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
                }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                Alignment.Vertical centerVertically15 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierClip18 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long jM12741getSecondaryText0d7_KjU118 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                Modifier modifierM260backgroundbw27NRU$default12 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip18, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU118, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU118) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU118) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU118) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU118) : 0.0f), null, 2, null);
                $composer4.startReplaceGroup(-1565315995);
                ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                if (($dirty1 & 3670016) == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv2 = z;
                it$iv2 = $composer4.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv118 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv118);
                    it$iv2 = value$iv118;
                } else {
                    Object value$iv119 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv119);
                    it$iv2 = value$iv119;
                }
                $composer4.endReplaceGroup();
                Modifier modifier$iv$iv15 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default12, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv15 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv113 = RowKt.rowMeasurePolicy(horizontalArrangement$iv15, centerVertically15, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv113 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv113 = $composer4.getCurrentCompositionLocalMap();
                function8 = function13;
                Modifier materialized$iv$iv113 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv15);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function9 = constructor4;
                    $composer4.createNode(function9);
                } else {
                    function9 = constructor4;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash113);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv113, ComposeUiNode.INSTANCE.getSetModifier());
                int i21114 = ($changed$iv$iv$iv113 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
                int i21115 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
                $composer4.startReplaceGroup(-1399849920);
                ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
                if (groupName != null) {
                    TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    TextStyle labelSmall6 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                    long jM12741getSecondaryText0d7_KjU119 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU119, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU119) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU119) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU119) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU119) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall6, $composer4, 6, 0, 65530);
                }
                $composer4.endReplaceGroup();
                TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
                ImageVector unfoldMore6 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
                Modifier modifierM887size3ABfNKs6 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                long jM12741getSecondaryText0d7_KjU1110 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                IconKt.m2682Iconww6aTOc(unfoldMore6, (String) null, modifierM887size3ABfNKs6, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU1110, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU1110) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU1110) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU1110) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU1110) : 0.0f), $composer4, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                r20.endNode();
                ComposerKt.sourceInformationMarkerEnd(r20);
                ComposerKt.sourceInformationMarkerEnd(r20);
                ComposerKt.sourceInformationMarkerEnd(r20);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
                horizontalAlignment$iv2 = horizontalAlignment$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash16);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv16, ComposeUiNode.INSTANCE.getSetModifier());
            int i118 = ($changed$iv$iv$iv16 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i119 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -1285562358, "C899@43154L2130,965@46132L30,968@46241L1699,1002@47950L29,1009@48213L10,1010@48285L20,1005@48042L1342:InlineVoiceInputPanel.kt#ntidds");
            $composer5.startReplaceGroup(-1565496793);
            ComposerKt.sourceInformation($composer5, "892@42905L26,887@42680L266,894@42959L29");
            if (isEditing) {
                $composer5.startReplaceGroup(-1565488149);
                ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                if (($dirty1 & 896) == 256) {
                    invalid$iv = true;
                } else {
                    invalid$iv = false;
                }
                it$iv = $composer5.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv1110 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                    }
                };
                $composer5.updateRememberedValue(value$iv1110);
                it$iv = value$iv1110;
                $composer5.endReplaceGroup();
                $composer$iv = $composer5;
                TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                $composer2 = $composer5;
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
            } else {
                if (transcript.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    $composer5.startReplaceGroup(-1565488149);
                    ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 896) == 256) {
                        invalid$iv = true;
                    } else {
                        invalid$iv = false;
                    }
                    it$iv = $composer5.rememberedValue();
                    if (!invalid$iv) {
                    }
                    Object value$iv1111 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv1111);
                    it$iv = value$iv1111;
                    $composer5.endReplaceGroup();
                    $composer$iv = $composer5;
                    TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                    $composer2 = $composer5;
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                } else {
                    $composer$iv = $composer5;
                    $composer2 = $composer5;
                }
            }
            $composer2.endReplaceGroup();
            Alignment.Vertical centerVertically16 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifier$iv$iv16 = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(36), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv16 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv16, centerVertically16, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv114 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv114 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv16);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv114 = (($changed$iv$iv114 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor2);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash114);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv114, ComposeUiNode.INSTANCE.getSetModifier());
            int i1110 = ($changed$iv$iv$iv114 >> 6) & 14;
            $composer$iv2 = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance16 = RowScopeInstance.INSTANCE;
            int i1111 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, -450398461, "C:InlineVoiceInputPanel.kt#ntidds");
            if (contextUsageLine2 == null) {
                if (isRecording && !isTranscribing) {
                }
                usageLine = contextUsageHint2;
                if (usageLine != null) {
                    $composer$iv2.startReplaceGroup(-450327534);
                    ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                    TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                    $composer$iv2.endReplaceGroup();
                    $composer3 = $composer$iv2;
                } else {
                    $composer$iv2.startReplaceGroup(-449936779);
                    ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                    $composer3 = $composer$iv2;
                    TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                    $composer3.endReplaceGroup();
                }
                $composer3.startReplaceGroup(-1399970560);
                ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
                if (isEditing) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    String strStringResource7 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                    TextStyle labelMedium7 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                    FontWeight semiBold7 = FontWeight.INSTANCE.getSemiBold();
                    long jM12741getSecondaryText0d7_KjU1111 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierClip19 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM12741getSecondaryText0d7_KjU1112 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default13 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip19, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU1112, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU1112) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU1112) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU1112) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU1112) : 0.0f), null, 2, null);
                    $composer3.startReplaceGroup(-1399954016);
                    ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 57344) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv3 = z2;
                    $this$cache$iv = $composer3;
                    it$iv3 = $this$cache$iv.rememberedValue();
                    if (invalid$iv3) {
                        Object value$iv1112 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv1112);
                        it$iv3 = value$iv1112;
                    } else {
                        Object value$iv1113 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv1113);
                        it$iv3 = value$iv1113;
                    }
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(strStringResource7, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default13, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU1111, 0L, (FontStyle) null, semiBold7, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium7, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer4 = $composer2;
                $composer4.startReplaceGroup(-1565409845);
                ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
                if (transcribeError != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                    Alignment.Vertical centerVertically17 = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierClip110 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM9419getWarn0d7_KjU7 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                    Modifier modifier$iv$iv17 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip110, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU7, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU7) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU7) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU7) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU7) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv17 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv17, centerVertically17, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv115 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv115 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv115 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv17);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv115 = (($changed$iv$iv115 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function10 = constructor5;
                        $composer4.createNode(function10);
                    } else {
                        function10 = constructor5;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash115);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21116 = ($changed$iv$iv$iv115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance17 = RowScopeInstance.INSTANCE;
                    int i21117 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                    TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                    TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                }
                $composer4.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                Modifier modifier$iv9 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv7, false);
                int $changed$iv$iv116 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv116 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv116 = ComposedModifierKt.materializeModifier($composer4, modifier$iv9);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv116 = (($changed$iv$iv116 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(constructor3);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash116);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv116, ComposeUiNode.INSTANCE.getSetModifier());
                int i21118 = ($changed$iv$iv$iv116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                int i21119 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
                m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
                CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                        invoke(bool.booleanValue(), composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                        Function0<ComposeUiNode> function14;
                        ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                        int $dirty3 = $changed2;
                        if (($changed2 & 6) == 0) {
                            $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                        }
                        if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                            }
                            Modifier modifier$iv10 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalArrangement$iv18 = Arrangement.INSTANCE.getEnd();
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            Function0<Unit> function15 = function13;
                            String str = transcript;
                            boolean z5 = isEditing;
                            Function0<Unit> function16 = function4;
                            ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv18, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv117 = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                            CompositionLocalMap localMap$iv$iv117 = $composer6.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer6, modifier$iv10);
                            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv117 = (($changed$iv$iv117 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer6.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer6.startReusableNode();
                            if ($composer6.getInserting()) {
                                function14 = constructor6;
                                $composer6.createNode(function14);
                            } else {
                                function14 = constructor6;
                                $composer6.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash117);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv117, ComposeUiNode.INSTANCE.getSetModifier());
                            int i211110 = ($changed$iv$iv$iv117 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance18 = RowScopeInstance.INSTANCE;
                            int i211111 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                            if (stalled) {
                                $composer6.startReplaceGroup(-1810856122);
                                ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                                InlineVoiceInputPanelKt.SwitchModelPill(function15, $composer6, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                                $composer6.endReplaceGroup();
                            } else {
                                if ((str.length() > 0) && !z5) {
                                    $composer6.startReplaceGroup(-1810666495);
                                    ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                    InlineVoiceInputPanelKt.VoiceDeleteButton(function16, $composer6, 0);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                    $composer6.endReplaceGroup();
                                } else {
                                    $composer6.startReplaceGroup(-1810525228);
                                    $composer6.endReplaceGroup();
                                }
                            }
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
                }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                Alignment.Vertical centerVertically18 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierClip111 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long jM12741getSecondaryText0d7_KjU1113 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                Modifier modifierM260backgroundbw27NRU$default14 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip111, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU1113, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU1113) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU1113) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU1113) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU1113) : 0.0f), null, 2, null);
                $composer4.startReplaceGroup(-1565315995);
                ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                if (($dirty1 & 3670016) == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv2 = z;
                it$iv2 = $composer4.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv1114 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv1114);
                    it$iv2 = value$iv1114;
                } else {
                    Object value$iv1115 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv1115);
                    it$iv2 = value$iv1115;
                }
                $composer4.endReplaceGroup();
                Modifier modifier$iv$iv18 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default14, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv18 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv18, centerVertically18, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv117 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv117 = $composer4.getCurrentCompositionLocalMap();
                function8 = function13;
                Modifier materialized$iv$iv117 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv18);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv117 = (($changed$iv$iv117 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function9 = constructor4;
                    $composer4.createNode(function9);
                } else {
                    function9 = constructor4;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash117);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv117, ComposeUiNode.INSTANCE.getSetModifier());
                int i211110 = ($changed$iv$iv$iv117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance18 = RowScopeInstance.INSTANCE;
                int i211111 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
                $composer4.startReplaceGroup(-1399849920);
                ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
                if (groupName != null) {
                    TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    TextStyle labelSmall7 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                    long jM12741getSecondaryText0d7_KjU1114 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU1114, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU1114) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU1114) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU1114) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU1114) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall7, $composer4, 6, 0, 65530);
                }
                $composer4.endReplaceGroup();
                TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
                ImageVector unfoldMore7 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
                Modifier modifierM887size3ABfNKs7 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                long jM12741getSecondaryText0d7_KjU1115 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                IconKt.m2682Iconww6aTOc(unfoldMore7, (String) null, modifierM887size3ABfNKs7, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU1115, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU1115) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU1115) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU1115) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU1115) : 0.0f), $composer4, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                r20.endNode();
                ComposerKt.sourceInformationMarkerEnd(r20);
                ComposerKt.sourceInformationMarkerEnd(r20);
                ComposerKt.sourceInformationMarkerEnd(r20);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            usageLine = contextUsageHint2;
            if (usageLine != null) {
                $composer$iv2.startReplaceGroup(-450327534);
                ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                $composer$iv2.endReplaceGroup();
                $composer3 = $composer$iv2;
            } else {
                $composer$iv2.startReplaceGroup(-449936779);
                ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                $composer3 = $composer$iv2;
                TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                $composer3.endReplaceGroup();
            }
            $composer3.startReplaceGroup(-1399970560);
            ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
            if (isEditing) {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                String strStringResource8 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                TextStyle labelMedium8 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                FontWeight semiBold8 = FontWeight.INSTANCE.getSemiBold();
                long jM12741getSecondaryText0d7_KjU1116 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                Modifier modifierClip112 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long jM12741getSecondaryText0d7_KjU1117 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                Modifier modifierM260backgroundbw27NRU$default15 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip112, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU1117, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU1117) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU1117) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU1117) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU1117) : 0.0f), null, 2, null);
                $composer3.startReplaceGroup(-1399954016);
                ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                if (($dirty1 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv3 = z2;
                $this$cache$iv = $composer3;
                it$iv3 = $this$cache$iv.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv1116 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv1116);
                    it$iv3 = value$iv1116;
                } else {
                    Object value$iv1117 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv1117);
                    it$iv3 = value$iv1117;
                }
                $composer3.endReplaceGroup();
                TextKt.m3225Text4IGK_g(strStringResource8, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default15, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU1116, 0L, (FontStyle) null, semiBold8, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium8, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer4 = $composer2;
            $composer4.startReplaceGroup(-1565409845);
            ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
            if (transcribeError != null) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                Alignment.Vertical centerVertically19 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierClip113 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long jM9419getWarn0d7_KjU8 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                Modifier modifier$iv$iv19 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip113, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU8, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU8) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU8) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU8) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU8) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv19 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv118 = RowKt.rowMeasurePolicy(horizontalArrangement$iv19, centerVertically19, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv118 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv118 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv118 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv19);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv118 = (($changed$iv$iv118 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function10 = constructor5;
                    $composer4.createNode(function10);
                } else {
                    function10 = constructor5;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash118);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv118, ComposeUiNode.INSTANCE.getSetModifier());
                int i211112 = ($changed$iv$iv$iv118 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance19 = RowScopeInstance.INSTANCE;
                int i211113 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
            }
            $composer4.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
            Modifier modifier$iv10 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment contentAlignment$iv8 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv119 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv8, false);
            int $changed$iv$iv119 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv119 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv119 = ComposedModifierKt.materializeModifier($composer4, modifier$iv10);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv119 = (($changed$iv$iv119 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                $composer4.createNode(constructor3);
            } else {
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash119);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv119, ComposeUiNode.INSTANCE.getSetModifier());
            int i211114 = ($changed$iv$iv$iv119 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
            int i211115 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
            m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
            CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                    invoke(bool.booleanValue(), composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                    Function0<ComposeUiNode> function14;
                    ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                    int $dirty3 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                    }
                    if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                        }
                        Modifier modifier$iv11 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalArrangement$iv110 = Arrangement.INSTANCE.getEnd();
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        Function0<Unit> function15 = function13;
                        String str = transcript;
                        boolean z5 = isEditing;
                        Function0<Unit> function16 = function4;
                        ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv1110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv110, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv1110 = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                        CompositionLocalMap localMap$iv$iv1110 = $composer6.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer6, modifier$iv11);
                        Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1110 = (($changed$iv$iv1110 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer6.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer6.startReusableNode();
                        if ($composer6.getInserting()) {
                            function14 = constructor6;
                            $composer6.createNode(function14);
                        } else {
                            function14 = constructor6;
                            $composer6.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash1110);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv1110, ComposeUiNode.INSTANCE.getSetModifier());
                        int i211116 = ($changed$iv$iv$iv1110 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance110 = RowScopeInstance.INSTANCE;
                        int i211117 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                        if (stalled) {
                            $composer6.startReplaceGroup(-1810856122);
                            ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                            InlineVoiceInputPanelKt.SwitchModelPill(function15, $composer6, 0);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                            $composer6.endReplaceGroup();
                        } else {
                            if ((str.length() > 0) && !z5) {
                                $composer6.startReplaceGroup(-1810666495);
                                ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                InlineVoiceInputPanelKt.VoiceDeleteButton(function16, $composer6, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                $composer6.endReplaceGroup();
                            } else {
                                $composer6.startReplaceGroup(-1810525228);
                                $composer6.endReplaceGroup();
                            }
                        }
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
            }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
            Alignment.Vertical centerVertically110 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierClip114 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
            long jM12741getSecondaryText0d7_KjU1118 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
            Modifier modifierM260backgroundbw27NRU$default16 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip114, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU1118, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU1118) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU1118) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU1118) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU1118) : 0.0f), null, 2, null);
            $composer4.startReplaceGroup(-1565315995);
            ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            if (($dirty1 & 3670016) == 1048576) {
                z = true;
            } else {
                z = false;
            }
            invalid$iv2 = z;
            it$iv2 = $composer4.rememberedValue();
            if (invalid$iv2) {
                Object value$iv1118 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                    }
                };
                $composer4.updateRememberedValue(value$iv1118);
                it$iv2 = value$iv1118;
            } else {
                Object value$iv1119 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                    }
                };
                $composer4.updateRememberedValue(value$iv1119);
                it$iv2 = value$iv1119;
            }
            $composer4.endReplaceGroup();
            Modifier modifier$iv$iv110 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default16, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv110 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv1110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv110, centerVertically110, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv1110 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv1110 = $composer4.getCurrentCompositionLocalMap();
            function8 = function13;
            Modifier materialized$iv$iv1110 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv110);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv1110 = (($changed$iv$iv1110 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function9 = constructor4;
                $composer4.createNode(function9);
            } else {
                function9 = constructor4;
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1110);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1110, ComposeUiNode.INSTANCE.getSetModifier());
            int i211116 = ($changed$iv$iv$iv1110 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance110 = RowScopeInstance.INSTANCE;
            int i211117 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
            $composer4.startReplaceGroup(-1399849920);
            ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
            if (groupName != null) {
                TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                TextStyle labelSmall8 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                long jM12741getSecondaryText0d7_KjU1119 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU1119, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU1119) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU1119) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU1119) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU1119) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall8, $composer4, 6, 0, 65530);
            }
            $composer4.endReplaceGroup();
            TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
            ImageVector unfoldMore8 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
            Modifier modifierM887size3ABfNKs8 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
            long jM12741getSecondaryText0d7_KjU11110 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
            IconKt.m2682Iconww6aTOc(unfoldMore8, (String) null, modifierM887size3ABfNKs8, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU11110, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU11110) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU11110) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU11110) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU11110) : 0.0f), $composer4, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            r20.endNode();
            ComposerKt.sourceInformationMarkerEnd(r20);
            ComposerKt.sourceInformationMarkerEnd(r20);
            ComposerKt.sourceInformationMarkerEnd(r20);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            if (i10 != 0) {
                contextUsageLine2 = null;
            } else {
                contextUsageLine2 = contextUsageHint;
            }
            if (i12 != 0) {
                asrStalled2 = false;
            } else {
                asrStalled2 = asrStalled;
            }
            if (i14 != 0) {
                $composer5.startReplaceGroup(-1239547468);
                ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                it$iv4 = $composer5.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv21 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer5.updateRememberedValue(value$iv21);
                    it$iv4 = value$iv21;
                }
                $composer5.endReplaceGroup();
                function7 = (Function0) it$iv4;
            } else {
                function7 = function6;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1328252477, $dirty, $dirty1, "com.openminis.app.ui.chat.voice.ExpandedContent (InlineVoiceInputPanel.kt:878)");
            }
            Modifier modifier$iv11 = PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(6), 0.0f, 0.0f, 13, null);
            horizontalAlignment$iv = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart($composer5, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv, $composer5, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv120 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer5, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer5, 0));
            CompositionLocalMap localMap$iv$iv120 = $composer5.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv120 = ComposedModifierKt.materializeModifier($composer5, modifier$iv11);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv120 = (($changed$iv$iv120 << 6) & 896) | 6;
            final Function0<Unit> function14 = function7;
            ComposerKt.sourceInformationMarkerStart($composer5, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer5.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer5.startReusableNode();
            if ($composer5.getInserting()) {
                $composer5.createNode(constructor);
            } else {
                $composer5.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv120, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash120 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv2 = measurePolicy$iv;
                horizontalAlignment$iv2 = horizontalAlignment$iv;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv120, ComposeUiNode.INSTANCE.getSetModifier());
                int i1112 = ($changed$iv$iv$iv120 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                int i1113 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer5, -1285562358, "C899@43154L2130,965@46132L30,968@46241L1699,1002@47950L29,1009@48213L10,1010@48285L20,1005@48042L1342:InlineVoiceInputPanel.kt#ntidds");
                $composer5.startReplaceGroup(-1565496793);
                ComposerKt.sourceInformation($composer5, "892@42905L26,887@42680L266,894@42959L29");
                if (isEditing) {
                    $composer5.startReplaceGroup(-1565488149);
                    ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 896) == 256) {
                        invalid$iv = true;
                    } else {
                        invalid$iv = false;
                    }
                    it$iv = $composer5.rememberedValue();
                    if (!invalid$iv) {
                    }
                    Object value$iv11110 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv11110);
                    it$iv = value$iv11110;
                    $composer5.endReplaceGroup();
                    $composer$iv = $composer5;
                    TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                    $composer2 = $composer5;
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                } else {
                    if (transcript.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        $composer5.startReplaceGroup(-1565488149);
                        ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                        if (($dirty1 & 896) == 256) {
                            invalid$iv = true;
                        } else {
                            invalid$iv = false;
                        }
                        it$iv = $composer5.rememberedValue();
                        if (!invalid$iv) {
                        }
                        Object value$iv11111 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                            }
                        };
                        $composer5.updateRememberedValue(value$iv11111);
                        it$iv = value$iv11111;
                        $composer5.endReplaceGroup();
                        $composer$iv = $composer5;
                        TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                        $composer2 = $composer5;
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                    } else {
                        $composer$iv = $composer5;
                        $composer2 = $composer5;
                    }
                }
                $composer2.endReplaceGroup();
                Alignment.Vertical centerVertically111 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifier$iv$iv111 = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(36), 0.0f, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv111 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv1111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv111, centerVertically111, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv1111 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv1111 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1111 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv111);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1111 = (($changed$iv$iv1111 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor2);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1111);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1111, ComposeUiNode.INSTANCE.getSetModifier());
                int i1114 = ($changed$iv$iv$iv1111 >> 6) & 14;
                $composer$iv2 = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance111 = RowScopeInstance.INSTANCE;
                int i1115 = ((390 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv2, -450398461, "C:InlineVoiceInputPanel.kt#ntidds");
                if (contextUsageLine2 == null) {
                    if (isRecording && !isTranscribing) {
                    }
                    usageLine = contextUsageHint2;
                    if (usageLine != null) {
                        $composer$iv2.startReplaceGroup(-450327534);
                        ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                        TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                        $composer$iv2.endReplaceGroup();
                        $composer3 = $composer$iv2;
                    } else {
                        $composer$iv2.startReplaceGroup(-449936779);
                        ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                        $composer3 = $composer$iv2;
                        TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                        $composer3.endReplaceGroup();
                    }
                    $composer3.startReplaceGroup(-1399970560);
                    ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
                    if (isEditing) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                        String strStringResource9 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                        TextStyle labelMedium9 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                        FontWeight semiBold9 = FontWeight.INSTANCE.getSemiBold();
                        long jM12741getSecondaryText0d7_KjU11111 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                        Modifier modifierClip115 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                        long jM12741getSecondaryText0d7_KjU11112 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                        Modifier modifierM260backgroundbw27NRU$default17 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip115, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU11112, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU11112) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU11112) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU11112) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU11112) : 0.0f), null, 2, null);
                        $composer3.startReplaceGroup(-1399954016);
                        ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                        if (($dirty1 & 57344) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        invalid$iv3 = z2;
                        $this$cache$iv = $composer3;
                        it$iv3 = $this$cache$iv.rememberedValue();
                        if (invalid$iv3) {
                            Object value$iv11112 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                                }
                            };
                            $this$cache$iv.updateRememberedValue(value$iv11112);
                            it$iv3 = value$iv11112;
                        } else {
                            Object value$iv11113 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                                }
                            };
                            $this$cache$iv.updateRememberedValue(value$iv11113);
                            it$iv3 = value$iv11113;
                        }
                        $composer3.endReplaceGroup();
                        TextKt.m3225Text4IGK_g(strStringResource9, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default17, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU11111, 0L, (FontStyle) null, semiBold9, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium9, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                    }
                    $composer3.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer4 = $composer2;
                    $composer4.startReplaceGroup(-1565409845);
                    ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
                    if (transcribeError != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                        Alignment.Vertical centerVertically112 = Alignment.INSTANCE.getCenterVertically();
                        Modifier modifierClip116 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                        long jM9419getWarn0d7_KjU9 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                        Modifier modifier$iv$iv112 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip116, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU9, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU9) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU9) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU9) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU9) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                        ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Arrangement.Horizontal horizontalArrangement$iv112 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv1112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv112, centerVertically112, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv1112 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv1112 = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv1112 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv112);
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv1112 = (($changed$iv$iv1112 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function10 = constructor5;
                            $composer4.createNode(function10);
                        } else {
                            function10 = constructor5;
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash1112);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv1112, ComposeUiNode.INSTANCE.getSetModifier());
                        int i211118 = ($changed$iv$iv$iv1112 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance112 = RowScopeInstance.INSTANCE;
                        int i211119 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                        TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                        TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                    }
                    $composer4.endReplaceGroup();
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                    Modifier modifier$iv12 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment contentAlignment$iv9 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv1113 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv9, false);
                    int $changed$iv$iv1113 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv1113 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1113 = ComposedModifierKt.materializeModifier($composer4, modifier$iv12);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1113 = (($changed$iv$iv1113 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        $composer4.createNode(constructor3);
                    } else {
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1113);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1113, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2111110 = ($changed$iv$iv$iv1113 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                    int i2111111 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
                    m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
                    CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                            invoke(bool.booleanValue(), composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                            Function0<ComposeUiNode> function15;
                            ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                            int $dirty3 = $changed2;
                            if (($changed2 & 6) == 0) {
                                $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                            }
                            if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                                }
                                Modifier modifier$iv13 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Arrangement.Horizontal horizontalArrangement$iv113 = Arrangement.INSTANCE.getEnd();
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                                Function0<Unit> function16 = function14;
                                String str = transcript;
                                boolean z5 = isEditing;
                                Function0<Unit> function17 = function4;
                                ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv1114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv113, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                                int $changed$iv$iv1114 = (438 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                                CompositionLocalMap localMap$iv$iv1114 = $composer6.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer6, modifier$iv13);
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv1114 = (($changed$iv$iv1114 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer6.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer6.startReusableNode();
                                if ($composer6.getInserting()) {
                                    function15 = constructor6;
                                    $composer6.createNode(function15);
                                } else {
                                    function15 = constructor6;
                                    $composer6.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv1114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash1114);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv1114, ComposeUiNode.INSTANCE.getSetModifier());
                                int i2111112 = ($changed$iv$iv$iv1114 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                RowScopeInstance rowScopeInstance113 = RowScopeInstance.INSTANCE;
                                int i2111113 = ((438 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                                if (stalled) {
                                    $composer6.startReplaceGroup(-1810856122);
                                    ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                                    InlineVoiceInputPanelKt.SwitchModelPill(function16, $composer6, 0);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                                    $composer6.endReplaceGroup();
                                } else {
                                    if ((str.length() > 0) && !z5) {
                                        $composer6.startReplaceGroup(-1810666495);
                                        ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                        InlineVoiceInputPanelKt.VoiceDeleteButton(function17, $composer6, 0);
                                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                        $composer6.endReplaceGroup();
                                    } else {
                                        $composer6.startReplaceGroup(-1810525228);
                                        $composer6.endReplaceGroup();
                                    }
                                }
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
                    }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                    Alignment.Vertical centerVertically113 = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierClip117 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM12741getSecondaryText0d7_KjU11113 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default18 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip117, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU11113, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU11113) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU11113) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU11113) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU11113) : 0.0f), null, 2, null);
                    $composer4.startReplaceGroup(-1565315995);
                    ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 3670016) == 1048576) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv2 = z;
                    it$iv2 = $composer4.rememberedValue();
                    if (invalid$iv2) {
                        Object value$iv11114 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv11114);
                        it$iv2 = value$iv11114;
                    } else {
                        Object value$iv11115 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                            }
                        };
                        $composer4.updateRememberedValue(value$iv11115);
                        it$iv2 = value$iv11115;
                    }
                    $composer4.endReplaceGroup();
                    Modifier modifier$iv$iv113 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default18, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv113 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv113, centerVertically113, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv1114 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv1114 = $composer4.getCurrentCompositionLocalMap();
                    function8 = function14;
                    Modifier materialized$iv$iv1114 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv113);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1114 = (($changed$iv$iv1114 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function9 = constructor4;
                        $composer4.createNode(function9);
                    } else {
                        function9 = constructor4;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1114);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1114, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2111112 = ($changed$iv$iv$iv1114 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance113 = RowScopeInstance.INSTANCE;
                    int i2111113 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
                    $composer4.startReplaceGroup(-1399849920);
                    ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
                    if (groupName != null) {
                        TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                        TextStyle labelSmall9 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                        long jM12741getSecondaryText0d7_KjU11114 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                        TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU11114, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU11114) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU11114) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU11114) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU11114) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall9, $composer4, 6, 0, 65530);
                    }
                    $composer4.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
                    ImageVector unfoldMore9 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
                    Modifier modifierM887size3ABfNKs9 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                    long jM12741getSecondaryText0d7_KjU11115 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    IconKt.m2682Iconww6aTOc(unfoldMore9, (String) null, modifierM887size3ABfNKs9, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU11115, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU11115) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU11115) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU11115) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU11115) : 0.0f), $composer4, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    r20.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    ComposerKt.sourceInformationMarkerEnd(r20);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                usageLine = contextUsageHint2;
                if (usageLine != null) {
                    $composer$iv2.startReplaceGroup(-450327534);
                    ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                    TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                    $composer$iv2.endReplaceGroup();
                    $composer3 = $composer$iv2;
                } else {
                    $composer$iv2.startReplaceGroup(-449936779);
                    ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                    $composer3 = $composer$iv2;
                    TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                    $composer3.endReplaceGroup();
                }
                $composer3.startReplaceGroup(-1399970560);
                ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
                if (isEditing) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    String strStringResource10 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                    TextStyle labelMedium10 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                    FontWeight semiBold10 = FontWeight.INSTANCE.getSemiBold();
                    long jM12741getSecondaryText0d7_KjU11116 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierClip118 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM12741getSecondaryText0d7_KjU11117 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default19 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip118, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU11117, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU11117) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU11117) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU11117) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU11117) : 0.0f), null, 2, null);
                    $composer3.startReplaceGroup(-1399954016);
                    ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 57344) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv3 = z2;
                    $this$cache$iv = $composer3;
                    it$iv3 = $this$cache$iv.rememberedValue();
                    if (invalid$iv3) {
                        Object value$iv11116 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv11116);
                        it$iv3 = value$iv11116;
                    } else {
                        Object value$iv11117 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv11117);
                        it$iv3 = value$iv11117;
                    }
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(strStringResource10, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default19, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU11116, 0L, (FontStyle) null, semiBold10, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium10, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer4 = $composer2;
                $composer4.startReplaceGroup(-1565409845);
                ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
                if (transcribeError != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                    Alignment.Vertical centerVertically114 = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierClip119 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM9419getWarn0d7_KjU10 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                    Modifier modifier$iv$iv114 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip119, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU10, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU10) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU10) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU10) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU10) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv114 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1115 = RowKt.rowMeasurePolicy(horizontalArrangement$iv114, centerVertically114, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv1115 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv1115 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1115 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv114);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1115 = (($changed$iv$iv1115 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function10 = constructor5;
                        $composer4.createNode(function10);
                    } else {
                        function10 = constructor5;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv1115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv1115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash1115);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv1115, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2111114 = ($changed$iv$iv$iv1115 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance114 = RowScopeInstance.INSTANCE;
                    int i2111115 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                    TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                    TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                }
                $composer4.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                Modifier modifier$iv13 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment contentAlignment$iv10 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv1116 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv10, false);
                int $changed$iv$iv1116 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv1116 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv1116 = ComposedModifierKt.materializeModifier($composer4, modifier$iv13);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1116 = (($changed$iv$iv1116 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(constructor3);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv1116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv1116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1116);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv1116, ComposeUiNode.INSTANCE.getSetModifier());
                int i2111116 = ($changed$iv$iv$iv1116 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
                int i2111117 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
                m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
                CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                        invoke(bool.booleanValue(), composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                        Function0<ComposeUiNode> function15;
                        ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                        int $dirty3 = $changed2;
                        if (($changed2 & 6) == 0) {
                            $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                        }
                        if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                            }
                            Modifier modifier$iv14 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalArrangement$iv115 = Arrangement.INSTANCE.getEnd();
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            Function0<Unit> function16 = function14;
                            String str = transcript;
                            boolean z5 = isEditing;
                            Function0<Unit> function17 = function4;
                            ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv1117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv115, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv1117 = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                            CompositionLocalMap localMap$iv$iv1117 = $composer6.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer6, modifier$iv14);
                            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv1117 = (($changed$iv$iv1117 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer6.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer6.startReusableNode();
                            if ($composer6.getInserting()) {
                                function15 = constructor6;
                                $composer6.createNode(function15);
                            } else {
                                function15 = constructor6;
                                $composer6.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv1117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash1117);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv1117, ComposeUiNode.INSTANCE.getSetModifier());
                            int i2111118 = ($changed$iv$iv$iv1117 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance115 = RowScopeInstance.INSTANCE;
                            int i2111119 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                            if (stalled) {
                                $composer6.startReplaceGroup(-1810856122);
                                ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                                InlineVoiceInputPanelKt.SwitchModelPill(function16, $composer6, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                                $composer6.endReplaceGroup();
                            } else {
                                if ((str.length() > 0) && !z5) {
                                    $composer6.startReplaceGroup(-1810666495);
                                    ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                    InlineVoiceInputPanelKt.VoiceDeleteButton(function17, $composer6, 0);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                    $composer6.endReplaceGroup();
                                } else {
                                    $composer6.startReplaceGroup(-1810525228);
                                    $composer6.endReplaceGroup();
                                }
                            }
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
                }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                Alignment.Vertical centerVertically115 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierClip1110 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long jM12741getSecondaryText0d7_KjU11118 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                Modifier modifierM260backgroundbw27NRU$default110 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip1110, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU11118, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU11118) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU11118) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU11118) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU11118) : 0.0f), null, 2, null);
                $composer4.startReplaceGroup(-1565315995);
                ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                if (($dirty1 & 3670016) == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv2 = z;
                it$iv2 = $composer4.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv11118 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv11118);
                    it$iv2 = value$iv11118;
                } else {
                    Object value$iv11119 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv11119);
                    it$iv2 = value$iv11119;
                }
                $composer4.endReplaceGroup();
                Modifier modifier$iv$iv115 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default110, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv115 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv1117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv115, centerVertically115, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv1117 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv1117 = $composer4.getCurrentCompositionLocalMap();
                function8 = function14;
                Modifier materialized$iv$iv1117 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv115);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv1117 = (($changed$iv$iv1117 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function9 = constructor4;
                    $composer4.createNode(function9);
                } else {
                    function9 = constructor4;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1117);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv1117, ComposeUiNode.INSTANCE.getSetModifier());
                int i2111118 = ($changed$iv$iv$iv1117 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance115 = RowScopeInstance.INSTANCE;
                int i2111119 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
                $composer4.startReplaceGroup(-1399849920);
                ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
                if (groupName != null) {
                    TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    TextStyle labelSmall10 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                    long jM12741getSecondaryText0d7_KjU11119 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU11119, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU11119) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU11119) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU11119) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU11119) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall10, $composer4, 6, 0, 65530);
                }
                $composer4.endReplaceGroup();
                TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
                ImageVector unfoldMore10 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
                Modifier modifierM887size3ABfNKs10 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                long jM12741getSecondaryText0d7_KjU111110 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                IconKt.m2682Iconww6aTOc(unfoldMore10, (String) null, modifierM887size3ABfNKs10, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU111110, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU111110) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU111110) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU111110) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU111110) : 0.0f), $composer4, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                r20.endNode();
                ComposerKt.sourceInformationMarkerEnd(r20);
                ComposerKt.sourceInformationMarkerEnd(r20);
                ComposerKt.sourceInformationMarkerEnd(r20);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv2 = measurePolicy$iv;
                horizontalAlignment$iv2 = horizontalAlignment$iv;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash120);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv120, ComposeUiNode.INSTANCE.getSetModifier());
            int i1116 = ($changed$iv$iv$iv120 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer5, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
            int i1117 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer5, -1285562358, "C899@43154L2130,965@46132L30,968@46241L1699,1002@47950L29,1009@48213L10,1010@48285L20,1005@48042L1342:InlineVoiceInputPanel.kt#ntidds");
            $composer5.startReplaceGroup(-1565496793);
            ComposerKt.sourceInformation($composer5, "892@42905L26,887@42680L266,894@42959L29");
            if (isEditing) {
                $composer5.startReplaceGroup(-1565488149);
                ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                if (($dirty1 & 896) == 256) {
                    invalid$iv = true;
                } else {
                    invalid$iv = false;
                }
                it$iv = $composer5.rememberedValue();
                if (!invalid$iv) {
                }
                Object value$iv111110 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                    }
                };
                $composer5.updateRememberedValue(value$iv111110);
                it$iv = value$iv111110;
                $composer5.endReplaceGroup();
                $composer$iv = $composer5;
                TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                $composer2 = $composer5;
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
            } else {
                if (transcript.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    $composer5.startReplaceGroup(-1565488149);
                    ComposerKt.sourceInformation($composer5, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 896) == 256) {
                        invalid$iv = true;
                    } else {
                        invalid$iv = false;
                    }
                    it$iv = $composer5.rememberedValue();
                    if (!invalid$iv) {
                    }
                    Object value$iv111111 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$119$lambda$118(function1);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv111111);
                    it$iv = value$iv111111;
                    $composer5.endReplaceGroup();
                    $composer$iv = $composer5;
                    TranscriptArea(transcript, isEditing, function1, function2, (Function0) it$iv, $composer5, ($dirty & 14) | ($dirty & 112) | ($dirty1 & 896) | ($dirty1 & 7168));
                    $composer2 = $composer5;
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(6)), $composer2, 6);
                } else {
                    $composer$iv = $composer5;
                    $composer2 = $composer5;
                }
            }
            $composer2.endReplaceGroup();
            Alignment.Vertical centerVertically116 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifier$iv$iv116 = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m7946constructorimpl(36), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv116 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv1118 = RowKt.rowMeasurePolicy(horizontalArrangement$iv116, centerVertically116, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv1118 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv1118 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv1118 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv116);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv1118 = (($changed$iv$iv1118 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor2);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv1118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv1118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash1118);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv1118, ComposeUiNode.INSTANCE.getSetModifier());
            int i1118 = ($changed$iv$iv$iv1118 >> 6) & 14;
            $composer$iv2 = $composer2;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance116 = RowScopeInstance.INSTANCE;
            int i1119 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer$iv2, -450398461, "C:InlineVoiceInputPanel.kt#ntidds");
            if (contextUsageLine2 == null) {
                if (isRecording && !isTranscribing) {
                }
                usageLine = contextUsageHint2;
                if (usageLine != null) {
                    $composer$iv2.startReplaceGroup(-450327534);
                    ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                    TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                    $composer$iv2.endReplaceGroup();
                    $composer3 = $composer$iv2;
                } else {
                    $composer$iv2.startReplaceGroup(-449936779);
                    ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                    $composer3 = $composer$iv2;
                    TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                    $composer3.endReplaceGroup();
                }
                $composer3.startReplaceGroup(-1399970560);
                ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
                if (isEditing) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    String strStringResource11 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                    TextStyle labelMedium11 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                    FontWeight semiBold11 = FontWeight.INSTANCE.getSemiBold();
                    long jM12741getSecondaryText0d7_KjU111111 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierClip1111 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM12741getSecondaryText0d7_KjU111112 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default111 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip1111, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU111112, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU111112) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU111112) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU111112) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU111112) : 0.0f), null, 2, null);
                    $composer3.startReplaceGroup(-1399954016);
                    ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                    if (($dirty1 & 57344) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv3 = z2;
                    $this$cache$iv = $composer3;
                    it$iv3 = $this$cache$iv.rememberedValue();
                    if (invalid$iv3) {
                        Object value$iv111112 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv111112);
                        it$iv3 = value$iv111112;
                    } else {
                        Object value$iv111113 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv111113);
                        it$iv3 = value$iv111113;
                    }
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g(strStringResource11, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default111, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU111111, 0L, (FontStyle) null, semiBold11, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium11, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
                }
                $composer3.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer4 = $composer2;
                $composer4.startReplaceGroup(-1565409845);
                ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
                if (transcribeError != null) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                    Alignment.Vertical centerVertically117 = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierClip1112 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                    long jM9419getWarn0d7_KjU11 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                    Modifier modifier$iv$iv117 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip1112, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU11, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU11) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU11) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU11) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU11) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                    ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv117 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv1119 = RowKt.rowMeasurePolicy(horizontalArrangement$iv117, centerVertically117, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv1119 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                    CompositionLocalMap localMap$iv$iv1119 = $composer4.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv1119 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv117);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv1119 = (($changed$iv$iv1119 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function10 = constructor5;
                        $composer4.createNode(function10);
                    } else {
                        function10 = constructor5;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv1119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv1119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash1119);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv1119, ComposeUiNode.INSTANCE.getSetModifier());
                    int i21111110 = ($changed$iv$iv$iv1119 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance117 = RowScopeInstance.INSTANCE;
                    int i21111111 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                    TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                    TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                }
                $composer4.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
                Modifier modifier$iv14 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment contentAlignment$iv11 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv11110 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv11, false);
                int $changed$iv$iv11110 = (54 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv11110 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11110 = ComposedModifierKt.materializeModifier($composer4, modifier$iv14);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11110 = (($changed$iv$iv11110 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    $composer4.createNode(constructor3);
                } else {
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11110);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11110, ComposeUiNode.INSTANCE.getSetModifier());
                int i21111112 = ($changed$iv$iv$iv11110 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
                int i21111113 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
                m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
                CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                        invoke(bool.booleanValue(), composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                        Function0<ComposeUiNode> function15;
                        ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                        int $dirty3 = $changed2;
                        if (($changed2 & 6) == 0) {
                            $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                        }
                        if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                            }
                            Modifier modifier$iv15 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalArrangement$iv118 = Arrangement.INSTANCE.getEnd();
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            Function0<Unit> function16 = function14;
                            String str = transcript;
                            boolean z5 = isEditing;
                            Function0<Unit> function17 = function4;
                            ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv11111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv118, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv11111 = (438 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                            CompositionLocalMap localMap$iv$iv11111 = $composer6.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer6, modifier$iv15);
                            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv11111 = (($changed$iv$iv11111 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer6.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer6.startReusableNode();
                            if ($composer6.getInserting()) {
                                function15 = constructor6;
                                $composer6.createNode(function15);
                            } else {
                                function15 = constructor6;
                                $composer6.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv11111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash11111);
                            }
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv11111, ComposeUiNode.INSTANCE.getSetModifier());
                            int i21111114 = ($changed$iv$iv$iv11111 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance118 = RowScopeInstance.INSTANCE;
                            int i21111115 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                            if (stalled) {
                                $composer6.startReplaceGroup(-1810856122);
                                ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                                InlineVoiceInputPanelKt.SwitchModelPill(function16, $composer6, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                                $composer6.endReplaceGroup();
                            } else {
                                if ((str.length() > 0) && !z5) {
                                    $composer6.startReplaceGroup(-1810666495);
                                    ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                    InlineVoiceInputPanelKt.VoiceDeleteButton(function17, $composer6, 0);
                                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                    $composer6.endReplaceGroup();
                                } else {
                                    $composer6.startReplaceGroup(-1810525228);
                                    $composer6.endReplaceGroup();
                                }
                            }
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
                }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
                Alignment.Vertical centerVertically118 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierClip1113 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long jM12741getSecondaryText0d7_KjU111113 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                Modifier modifierM260backgroundbw27NRU$default112 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip1113, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU111113, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU111113) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU111113) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU111113) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU111113) : 0.0f), null, 2, null);
                $composer4.startReplaceGroup(-1565315995);
                ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                if (($dirty1 & 3670016) == 1048576) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv2 = z;
                it$iv2 = $composer4.rememberedValue();
                if (invalid$iv2) {
                    Object value$iv111114 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv111114);
                    it$iv2 = value$iv111114;
                } else {
                    Object value$iv111115 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv111115);
                    it$iv2 = value$iv111115;
                }
                $composer4.endReplaceGroup();
                Modifier modifier$iv$iv118 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default112, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv118 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv118, centerVertically118, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv11111 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv11111 = $composer4.getCurrentCompositionLocalMap();
                function8 = function14;
                Modifier materialized$iv$iv11111 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv118);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11111 = (($changed$iv$iv11111 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function9 = constructor4;
                    $composer4.createNode(function9);
                } else {
                    function9 = constructor4;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11111);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11111, ComposeUiNode.INSTANCE.getSetModifier());
                int i21111114 = ($changed$iv$iv$iv11111 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance118 = RowScopeInstance.INSTANCE;
                int i21111115 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
                $composer4.startReplaceGroup(-1399849920);
                ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
                if (groupName != null) {
                    TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                    TextStyle labelSmall11 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                    long jM12741getSecondaryText0d7_KjU111114 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                    TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU111114, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU111114) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU111114) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU111114) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU111114) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall11, $composer4, 6, 0, 65530);
                }
                $composer4.endReplaceGroup();
                TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
                ImageVector unfoldMore11 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
                Modifier modifierM887size3ABfNKs11 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                long jM12741getSecondaryText0d7_KjU111115 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                IconKt.m2682Iconww6aTOc(unfoldMore11, (String) null, modifierM887size3ABfNKs11, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU111115, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU111115) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU111115) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU111115) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU111115) : 0.0f), $composer4, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                r20.endNode();
                ComposerKt.sourceInformationMarkerEnd(r20);
                ComposerKt.sourceInformationMarkerEnd(r20);
                ComposerKt.sourceInformationMarkerEnd(r20);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            usageLine = contextUsageHint2;
            if (usageLine != null) {
                $composer$iv2.startReplaceGroup(-450327534);
                ComposerKt.sourceInformation($composer$iv2, "910@43783L36,911@43863L10,912@43914L10,909@43724L352");
                TextKt.m3226TextIbK3jfQ(ContextUsageHintUiKt.contextUsageAnnotatedText(usageLine, $composer$iv2, 0), null, ChatColorsKt.getChatColors($composer$iv2, 0).m12741getSecondaryText0d7_KjU(), 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, null, null, MaterialTheme.INSTANCE.getTypography($composer$iv2, MaterialTheme.$stable).getBodyMedium(), $composer$iv2, 0, 3120, 120826);
                $composer$iv2.endReplaceGroup();
                $composer3 = $composer$iv2;
            } else {
                $composer$iv2.startReplaceGroup(-449936779);
                ComposerKt.sourceInformation($composer$iv2, "918@44147L187,922@44378L10,923@44429L10,917@44114L477");
                $composer3 = $composer$iv2;
                TextKt.m3225Text4IGK_g(statusLabel(permissionDenied, isEditing, isRecording, isTranscribing, transcript, recordingTipIndex, resultTipIndex, $composer$iv2, (($dirty >> 3) & 3670016) | (($dirty >> 12) & 14) | ($dirty & 112) | ($dirty & 896) | ($dirty & 7168) | (($dirty << 12) & 57344) | (($dirty >> 3) & 458752)), (Modifier) null, ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 3120, 55290);
                $composer3.endReplaceGroup();
            }
            $composer3.startReplaceGroup(-1399970560);
            ComposerKt.sourceInformation($composer3, "929@44651L28,931@44722L46,932@44812L10,934@44918L10,937@45074L10,938@45155L16,930@44696L564");
            if (isEditing) {
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                String strStringResource12 = StringResources_androidKt.stringResource(R.string.voice_panel_exit_edit, $composer3, 0);
                TextStyle labelMedium12 = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getLabelMedium();
                FontWeight semiBold12 = FontWeight.INSTANCE.getSemiBold();
                long jM12741getSecondaryText0d7_KjU111116 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                Modifier modifierClip1114 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long jM12741getSecondaryText0d7_KjU111117 = ChatColorsKt.getChatColors($composer3, 0).m12741getSecondaryText0d7_KjU();
                Modifier modifierM260backgroundbw27NRU$default113 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip1114, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU111117, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU111117) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU111117) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU111117) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU111117) : 0.0f), null, 2, null);
                $composer3.startReplaceGroup(-1399954016);
                ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                if (($dirty1 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv3 = z2;
                $this$cache$iv = $composer3;
                it$iv3 = $this$cache$iv.rememberedValue();
                if (invalid$iv3) {
                    Object value$iv111116 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv111116);
                    it$iv3 = value$iv111116;
                } else {
                    Object value$iv111117 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(function3);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv111117);
                    it$iv3 = value$iv111117;
                }
                $composer3.endReplaceGroup();
                TextKt.m3225Text4IGK_g(strStringResource12, PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default113, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv3), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(3)), jM12741getSecondaryText0d7_KjU111116, 0L, (FontStyle) null, semiBold12, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelMedium12, $composer3, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65496);
            }
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer$iv2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer4 = $composer2;
            $composer4.startReplaceGroup(-1565409845);
            ComposerKt.sourceInformation($composer4, "946@45371L29,947@45413L699");
            if (transcribeError != null) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer4, 6);
                Alignment.Vertical centerVertically119 = Alignment.INSTANCE.getCenterVertically();
                Modifier modifierClip1115 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
                long jM9419getWarn0d7_KjU12 = OmegaTokens.INSTANCE.m9419getWarn0d7_KjU();
                Modifier modifier$iv$iv119 = PaddingKt.m836paddingVpY3zN4(BackgroundKt.m260backgroundbw27NRU$default(modifierClip1115, Color.m5201copywmQWz5c(jM9419getWarn0d7_KjU12, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9419getWarn0d7_KjU12) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9419getWarn0d7_KjU12) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9419getWarn0d7_KjU12) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9419getWarn0d7_KjU12) : 0.0f), null, 2, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(5));
                ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv119 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv11112 = RowKt.rowMeasurePolicy(horizontalArrangement$iv119, centerVertically119, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv11112 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                CompositionLocalMap localMap$iv$iv11112 = $composer4.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv11112 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv119);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv11112 = (($changed$iv$iv11112 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer4.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer4.startReusableNode();
                if ($composer4.getInserting()) {
                    function10 = constructor5;
                    $composer4.createNode(function10);
                } else {
                    function10 = constructor5;
                    $composer4.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer4);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv11112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv11112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash11112);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv11112, ComposeUiNode.INSTANCE.getSetModifier());
                int i21111116 = ($changed$iv$iv$iv11112 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance119 = RowScopeInstance.INSTANCE;
                int i21111117 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer4, -448298118, "C954@45753L70,955@45840L28,958@45970L10,959@46021L10,956@45885L213:InlineVoiceInputPanel.kt#ntidds");
                TextKt.m3225Text4IGK_g("⚠︎", (Modifier) null, OmegaTokens.INSTANCE.m9419getWarn0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(5)), $composer4, 6);
                TextKt.m3225Text4IGK_g(transcribeError, (Modifier) null, ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, ($dirty >> 15) & 14, 3072, 57338);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                $composer4.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
                ComposerKt.sourceInformationMarkerEnd($composer4);
            }
            $composer4.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer4, 6);
            Modifier modifier$iv15 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment contentAlignment$iv12 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv11113 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv12, false);
            int $changed$iv$iv11113 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv11113 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv11113 = ComposedModifierKt.materializeModifier($composer4, modifier$iv15);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv11113 = (($changed$iv$iv11113 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                $composer4.createNode(constructor3);
            } else {
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11113);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv11113, ComposeUiNode.INSTANCE.getSetModifier());
            int i21111118 = ($changed$iv$iv$iv11113 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
            int i21111119 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -447555172, "C971@46467L261,985@47288L642,985@47228L702:InlineVoiceInputPanel.kt#ntidds");
            m11045MicCircleButtonPBTpf3Q(ExpandedMic, isRecording, isTranscribing, list, true, function0, $composer4, (($dirty >> 3) & 112) | 24582 | (($dirty >> 3) & 896) | (($dirty >> 15) & 7168) | (($dirty1 << 12) & 458752));
            CrossfadeKt.Crossfade(Boolean.valueOf(asrStalled2), (Modifier) null, (FiniteAnimationSpec<Float>) null, "asrStallSwap", ComposableLambdaKt.rememberComposableLambda(409186210, true, new Function3<Boolean, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$ExpandedContent$2$4$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Composer composer, Integer num) {
                    invoke(bool.booleanValue(), composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean stalled, Composer $composer6, int $changed2) {
                    Function0<ComposeUiNode> function15;
                    ComposerKt.sourceInformation($composer6, "C986@47317L599:InlineVoiceInputPanel.kt#ntidds");
                    int $dirty3 = $changed2;
                    if (($changed2 & 6) == 0) {
                        $dirty3 |= $composer6.changed(stalled) ? 4 : 2;
                    }
                    if (($dirty3 & 19) != 18 || !$composer6.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(409186210, $dirty3, -1, "com.openminis.app.ui.chat.voice.ExpandedContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:986)");
                        }
                        Modifier modifier$iv16 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalArrangement$iv1110 = Arrangement.INSTANCE.getEnd();
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        Function0<Unit> function16 = function14;
                        String str = transcript;
                        boolean z5 = isEditing;
                        Function0<Unit> function17 = function4;
                        ComposerKt.sourceInformationMarkerStart($composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv11114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1110, verticalAlignment$iv, $composer6, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                        int $changed$iv$iv11114 = (438 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer6, 0));
                        CompositionLocalMap localMap$iv$iv11114 = $composer6.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer6, modifier$iv16);
                        Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv11114 = (($changed$iv$iv11114 << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer6.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer6.startReusableNode();
                        if ($composer6.getInserting()) {
                            function15 = constructor6;
                            $composer6.createNode(function15);
                        } else {
                            function15 = constructor6;
                            $composer6.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m4522constructorimpl($composer6);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv11114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash11114);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv6, materialized$iv$iv11114, ComposeUiNode.INSTANCE.getSetModifier());
                        int i211111110 = ($changed$iv$iv$iv11114 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance1110 = RowScopeInstance.INSTANCE;
                        int i211111111 = ((438 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer6, -1810862538, "C:InlineVoiceInputPanel.kt#ntidds");
                        if (stalled) {
                            $composer6.startReplaceGroup(-1810856122);
                            ComposerKt.sourceInformation($composer6, "992@47586L40,993@47651L29");
                            InlineVoiceInputPanelKt.SwitchModelPill(function16, $composer6, 0);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer6, 6);
                            $composer6.endReplaceGroup();
                        } else {
                            if ((str.length() > 0) && !z5) {
                                $composer6.startReplaceGroup(-1810666495);
                                ComposerKt.sourceInformation($composer6, "995@47777L45,996@47847L29");
                                InlineVoiceInputPanelKt.VoiceDeleteButton(function17, $composer6, 0);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30)), $composer6, 6);
                                $composer6.endReplaceGroup();
                            } else {
                                $composer6.startReplaceGroup(-1810525228);
                                $composer6.endReplaceGroup();
                            }
                        }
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
            }, $composer4, 54), $composer4, (($dirty1 >> 24) & 14) | 27648, 6);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer4, 6);
            Alignment.Vertical centerVertically1110 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierClip1116 = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
            long jM12741getSecondaryText0d7_KjU111118 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
            Modifier modifierM260backgroundbw27NRU$default114 = BackgroundKt.m260backgroundbw27NRU$default(modifierClip1116, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU111118, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU111118) : 0.1f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU111118) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU111118) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU111118) : 0.0f), null, 2, null);
            $composer4.startReplaceGroup(-1565315995);
            ComposerKt.sourceInformation($composer4, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            if (($dirty1 & 3670016) == 1048576) {
                z = true;
            } else {
                z = false;
            }
            invalid$iv2 = z;
            it$iv2 = $composer4.rememberedValue();
            if (invalid$iv2) {
                Object value$iv111118 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                    }
                };
                $composer4.updateRememberedValue(value$iv111118);
                it$iv2 = value$iv111118;
            } else {
                Object value$iv111119 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.ExpandedContent$lambda$129$lambda$127$lambda$126(function5);
                    }
                };
                $composer4.updateRememberedValue(value$iv111119);
                it$iv2 = value$iv111119;
            }
            $composer4.endReplaceGroup();
            Modifier modifier$iv$iv1110 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierM260backgroundbw27NRU$default114, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(10), Dp.m7946constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv1110 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv11114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv1110, centerVertically1110, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv11114 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv11114 = $composer4.getCurrentCompositionLocalMap();
            function8 = function14;
            Modifier materialized$iv$iv11114 = ComposedModifierKt.materializeModifier($composer4, modifier$iv$iv1110);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv11114 = (($changed$iv$iv11114 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, r7);
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function9 = constructor4;
                $composer4.createNode(function9);
            } else {
                function9 = constructor4;
                $composer4.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer4);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv11114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv11114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash11114);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv11114, ComposeUiNode.INSTANCE.getSetModifier());
            int i211111110 = ($changed$iv$iv$iv11114 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance1110 = RowScopeInstance.INSTANCE;
            int i211111111 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -445659522, "C1028@48974L10,1029@49035L11,1026@48902L197,1032@49112L28,1037@49316L10,1033@49153L221:InlineVoiceInputPanel.kt#ntidds");
            $composer4.startReplaceGroup(-1399849920);
            ComposerKt.sourceInformation($composer4, "1016@48513L10,1018@48630L11,1014@48434L234,1022@48762L10,1023@48813L10,1020@48685L190");
            if (groupName != null) {
                TextKt.m3225Text4IGK_g(groupName, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, (($dirty >> 27) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65498);
                TextStyle labelSmall12 = MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall();
                long jM12741getSecondaryText0d7_KjU111119 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
                TextKt.m3225Text4IGK_g("  ·  ", (Modifier) null, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU111119, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU111119) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU111119) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU111119) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU111119) : 0.0f), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, labelSmall12, $composer4, 6, 0, 65530);
            }
            $composer4.endReplaceGroup();
            TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getLabelSmall(), $composer4, $dirty1 & 14, 3072, 57338);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer4, 6);
            ImageVector unfoldMore12 = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
            Modifier modifierM887size3ABfNKs12 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
            long jM12741getSecondaryText0d7_KjU1111110 = ChatColorsKt.getChatColors($composer4, 0).m12741getSecondaryText0d7_KjU();
            IconKt.m2682Iconww6aTOc(unfoldMore12, (String) null, modifierM887size3ABfNKs12, Color.m5201copywmQWz5c(jM12741getSecondaryText0d7_KjU1111110, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM12741getSecondaryText0d7_KjU1111110) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM12741getSecondaryText0d7_KjU1111110) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM12741getSecondaryText0d7_KjU1111110) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM12741getSecondaryText0d7_KjU1111110) : 0.0f), $composer4, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer$iv);
            r20.endNode();
            ComposerKt.sourceInformationMarkerEnd(r20);
            ComposerKt.sourceInformationMarkerEnd(r20);
            ComposerKt.sourceInformationMarkerEnd(r20);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = $composer5.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final ContextUsageHint contextUsageHint4 = contextUsageLine2;
            final boolean z5 = asrStalled2;
            final Function0 function15 = function8;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.ExpandedContent$lambda$130(transcript, isEditing, isRecording, isTranscribing, permissionDenied, transcribeError, recordingTipIndex, resultTipIndex, list, groupName, modelLabel, function0, function1, function2, function3, function4, function5, contextUsageHint4, z5, function15, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandedContent$lambda$129$lambda$119$lambda$118(Function1 $onTranscriptChange) {
        $onTranscriptChange.invoke("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandedContent$lambda$129$lambda$123$lambda$122$lambda$121(Function0 $onExitEdit) {
        $onExitEdit.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandedContent$lambda$129$lambda$127$lambda$126(Function0 $onOpenSelector) {
        $onOpenSelector.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x04bf  */
    private static final void CompactContent(final String transcript, final boolean isRecording, final boolean isTranscribing, final List<Float> list, final Function0<Unit> function0, boolean asrStalled, Function0<Unit> function1, Composer $composer, final int $changed, final int i) {
        boolean z;
        Function0<Unit> function2;
        final Function0<Unit> function3;
        Function0<ComposeUiNode> function4;
        Function0<ComposeUiNode> function5;
        Modifier materialized$iv$iv;
        Function0<Unit> function6;
        boolean asrStalled2;
        Composer $composer2 = $composer.startRestartGroup(1891184658);
        ComposerKt.sourceInformation($composer2, "C(CompactContent)P(6,1,2,3,4)1053@49710L2,1055@49722L1547:InlineVoiceInputPanel.kt#ntidds");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(transcript) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isRecording) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(isTranscribing) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            z = asrStalled;
        } else if ((196608 & $changed) == 0) {
            z = asrStalled;
            $dirty |= $composer2.changed(z) ? 131072 : 65536;
        } else {
            z = asrStalled;
        }
        int i3 = i & 64;
        if (i3 != 0) {
            $dirty |= 1572864;
            function2 = function1;
        } else if ((1572864 & $changed) == 0) {
            function2 = function1;
            $dirty |= $composer2.changedInstance(function2) ? 1048576 : 524288;
        } else {
            function2 = function1;
        }
        if ((599187 & $dirty) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            asrStalled2 = z;
            function6 = function2;
        } else {
            boolean asrStalled3 = i2 != 0 ? false : z;
            if (i3 != 0) {
                $composer2.startReplaceGroup(229312934);
                ComposerKt.sourceInformation($composer2, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                Object it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda44
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                function3 = (Function0) it$iv;
                $composer2.endReplaceGroup();
            } else {
                function3 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1891184658, $dirty, -1, "com.openminis.app.ui.chat.voice.CompactContent (InlineVoiceInputPanel.kt:1054)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            float arg0$iv = CompactHeight;
            float other$iv = Dp.m7946constructorimpl(16);
            Modifier modifier$iv$iv = SizeKt.m873height3ABfNKs(modifierFillMaxWidth$default, Dp.m7946constructorimpl(arg0$iv - other$iv));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(center, centerHorizontally, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function4 = constructor;
                $composer2.createNode(function4);
            } else {
                function4 = constructor;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i5 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -2080541115, "C1072@50390L873:InlineVoiceInputPanel.kt#ntidds");
            $composer2.startReplaceGroup(-482757190);
            ComposerKt.sourceInformation($composer2, "1064@50021L70,1065@50131L10,1066@50178L10,1063@49999L248,1069@50260L29");
            if (transcript.length() > 0) {
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_panel_buffered_chars, new Object[]{Integer.valueOf(transcript.length())}, $composer2, 0), (Modifier) null, ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 3072, 57338);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (54 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function5 = constructor2;
                $composer2.createNode(function5);
            } else {
                function5 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                materialized$iv$iv = materialized$iv$iv2;
            } else {
                materialized$iv$iv = materialized$iv$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i7 = ((54 >> 6) & 112) | 6;
                BoxScope $this$CompactContent_u24lambda_u24134_u24lambda_u24133 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 228348477, "C1073@50481L260,1086@51039L214,1081@50781L472:InlineVoiceInputPanel.kt#ntidds");
                int $changed$iv = $dirty & 896;
                m11045MicCircleButtonPBTpf3Q(CompactMic, isRecording, isTranscribing, list, true, function0, $composer2, ($dirty & 112) | 24582 | $changed$iv | ($dirty & 7168) | (($dirty << 3) & 458752));
                function6 = function3;
                AnimatedVisibilityKt.AnimatedVisibility(asrStalled3, $this$CompactContent_u24lambda_u24134_u24lambda_u24133.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(358005350, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$CompactContent$2$1$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
                        invoke(animatedVisibilityScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer3, int $changed2) {
                        Function0<ComposeUiNode> function7;
                        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                        ComposerKt.sourceInformation($composer3, "C1087@51057L182:InlineVoiceInputPanel.kt#ntidds");
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(358005350, $changed2, -1, "com.openminis.app.ui.chat.voice.CompactContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:1087)");
                        }
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        Function0<Unit> function8 = function3;
                        ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier modifier$iv2 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv3 = (384 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                        int i8 = ($changed$iv$iv$iv3 >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i9 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1023816023, "C1088@51131L40,1089@51192L29:InlineVoiceInputPanel.kt#ntidds");
                        InlineVoiceInputPanelKt.SwitchModelPill(function8, $composer3, 0);
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer3, 6);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), $composer2, (($dirty >> 15) & 14) | 200064, 16);
                ComposerKt.sourceInformationMarkerEnd($composer2);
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
                asrStalled2 = asrStalled3;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i9 = ((54 >> 6) & 112) | 6;
            BoxScope $this$CompactContent_u24lambda_u24134_u24lambda_u24134 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 228348477, "C1073@50481L260,1086@51039L214,1081@50781L472:InlineVoiceInputPanel.kt#ntidds");
            int $changed$iv2 = $dirty & 896;
            m11045MicCircleButtonPBTpf3Q(CompactMic, isRecording, isTranscribing, list, true, function0, $composer2, ($dirty & 112) | 24582 | $changed$iv2 | ($dirty & 7168) | (($dirty << 3) & 458752));
            function6 = function3;
            AnimatedVisibilityKt.AnimatedVisibility(asrStalled3, $this$CompactContent_u24lambda_u24134_u24lambda_u24134.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterEnd()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(358005350, true, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$CompactContent$2$1$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer, Integer num) {
                    invoke(animatedVisibilityScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(AnimatedVisibilityScope AnimatedVisibility, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function7;
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    ComposerKt.sourceInformation($composer3, "C1087@51057L182:InlineVoiceInputPanel.kt#ntidds");
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(358005350, $changed2, -1, "com.openminis.app.ui.chat.voice.CompactContent.<anonymous>.<anonymous>.<anonymous> (InlineVoiceInputPanel.kt:1087)");
                    }
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    Function0<Unit> function8 = function3;
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv2 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv3 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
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
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i10 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i11 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1023816023, "C1088@51131L40,1089@51192L29:InlineVoiceInputPanel.kt#ntidds");
                    InlineVoiceInputPanelKt.SwitchModelPill(function8, $composer3, 0);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), $composer3, 6);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, (($dirty >> 15) & 14) | 200064, 16);
            ComposerKt.sourceInformationMarkerEnd($composer2);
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
            asrStalled2 = asrStalled3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final boolean z2 = asrStalled2;
            final Function0<Unit> function7 = function6;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.CompactContent$lambda$135(transcript, isRecording, isTranscribing, list, function0, z2, function7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SwitchModelPill(final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(1232297171);
        ComposerKt.sourceInformation($composer2, "C(SwitchModelPill)1104@51636L52,1109@51862L11,1111@51968L29,1105@51693L880:InlineVoiceInputPanel.kt#ntidds");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1232297171, $dirty2, -1, "com.openminis.app.ui.chat.voice.SwitchModelPill (InlineVoiceInputPanel.kt:1103)");
            }
            final String a11y = StringResources_androidKt.stringResource(R.string.voice_asr_switch_model_a11y, $composer2, 0);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.RoundedCornerShape(50));
            long primary = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
            Modifier modifierM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(primary, (14 & 1) != 0 ? Color.m5205getAlphaimpl(primary) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(primary) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(primary) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(primary) : 0.0f), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
            $composer2.startReplaceGroup(1546676221);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(a11y);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InlineVoiceInputPanelKt.SwitchModelPill$lambda$137$lambda$136(a11y, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv$iv = PaddingKt.m836paddingVpY3zN4(SemanticsModifierKt.semantics$default(modifierM300clickableoSLSa3U, false, (Function1) it$iv, 1, null), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(7));
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1311782070, "C1118@52232L11,1114@52073L189,1120@52271L28,1122@52326L47,1123@52409L10,1125@52511L11,1121@52308L259:InlineVoiceInputPanel.kt#ntidds");
            IconKt.m2682Iconww6aTOc(SkipNextKt.getSkipNext(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_asr_switch_model, $composer2, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary(), 0L, (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelMedium(), $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 3072, 57306);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.SwitchModelPill$lambda$139(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwitchModelPill$lambda$137$lambda$136(String $a11y, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, $a11y);
        return Unit.INSTANCE;
    }

    private static final void TranscriptArea(final String transcript, final boolean isEditing, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function2, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function3;
        Composer $composer2 = $composer.startRestartGroup(-1493024166);
        ComposerKt.sourceInformation($composer2, "C(TranscriptArea)P(4!1,3)*1141@52886L7:InlineVoiceInputPanel.kt#ntidds");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(transcript) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isEditing) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) != 9362 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1493024166, $dirty2, -1, "com.openminis.app.ui.chat.voice.TranscriptArea (InlineVoiceInputPanel.kt:1140)");
            }
            ProvidableCompositionLocal<Configuration> localConfiguration = AndroidCompositionLocals_androidKt.getLocalConfiguration();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localConfiguration);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            int $this$dp$iv = ((Configuration) objConsume).screenHeightDp;
            float screenH = Dp.m7946constructorimpl($this$dp$iv);
            float other$iv = Dp.m7946constructorimpl(screenH * 0.6f);
            float other$iv2 = ExpandedBase;
            float arg0$iv = Dp.m7946constructorimpl(other$iv - other$iv2);
            if (isEditing) {
                $composer2.startReplaceGroup(462011561);
                ComposerKt.sourceInformation($composer2, "1146@53152L309");
                VoiceTranscriptEditorKt.m11071VoiceTranscriptEditor942rkJo(transcript, function1, arg0$iv, PaddingKt.m837paddingVpY3zN4$default(SizeKt.m874heightInVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(28), arg0$iv), Dp.m7946constructorimpl(32), 0.0f, 2, null), $composer2, ($dirty2 & 14) | (($dirty2 >> 3) & 112), 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(462511467);
                ComposerKt.sourceInformation($composer2, "1161@53670L21,1162@53729L193,1156@53483L790");
                Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.m837paddingVpY3zN4$default(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, arg0$iv, 1, null), Dp.m7946constructorimpl(32), 0.0f, 2, null), ScrollKt.rememberScrollState(0, $composer2, 0, 1), false, null, false, 14, null);
                Unit unit = Unit.INSTANCE;
                $composer2.startReplaceGroup(-1786188014);
                ComposerKt.sourceInformation($composer2, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
                boolean invalid$iv = (($dirty2 & 7168) == 2048) | ((57344 & $dirty2) == 16384);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = (PointerInputEventHandler) new InlineVoiceInputPanelKt$TranscriptArea$1$1(function0, function2);
                    $composer2.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer2.endReplaceGroup();
                Modifier modifier$iv = SuspendingPointerInputFilterKt.pointerInput(modifierVerticalScroll$default, unit, (PointerInputEventHandler) it$iv);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                    function3 = constructor;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor;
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
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -110716439, "C1172@54069L10,1173@54129L11,1170@53997L266:InlineVoiceInputPanel.kt#ntidds");
                TextKt.m3225Text4IGK_g(transcript, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, ($dirty2 & 14) | 48, 0, 65016);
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
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.TranscriptArea$lambda$142(transcript, isEditing, function1, function0, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: micShadowNoOffset-xT4_qwU$default, reason: not valid java name */
    static /* synthetic */ Modifier m11048micShadowNoOffsetxT4_qwU$default(Modifier modifier, float f, long j, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = Color.INSTANCE.m5229getBlack0d7_KjU();
        }
        if ((i & 4) != 0) {
            f2 = 0.1f;
        }
        return m11047micShadowNoOffsetxT4_qwU(modifier, f, j, f2);
    }

    /* JADX INFO: renamed from: micShadowNoOffset-xT4_qwU, reason: not valid java name */
    private static final Modifier m11047micShadowNoOffsetxT4_qwU(Modifier $this$micShadowNoOffset_u2dxT4_qwU, final float spread, final long color, final float maxAlpha) {
        return DrawModifierKt.drawBehind($this$micShadowNoOffset_u2dxT4_qwU, new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InlineVoiceInputPanelKt.micShadowNoOffset_xT4_qwU$lambda$143(spread, color, maxAlpha, (DrawScope) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit micShadowNoOffset_xT4_qwU$lambda$143(float $spread, long $color, float $maxAlpha, DrawScope drawBehind) {
        Intrinsics.checkNotNullParameter(drawBehind, "$this$drawBehind");
        float r = Size.m5027getMinDimensionimpl(drawBehind.mo5782getSizeNHjbRc()) / 2.0f;
        float spreadPx = drawBehind.mo422toPx0680j_4($spread);
        float outer = r + spreadPx;
        float edge = r / outer;
        DrawScope.m5762drawCircleV9BoPsw$default(drawBehind, Brush.INSTANCE.m5167radialGradientP_VxKs((Pair<Float, Color>[]) new Pair[]{TuplesKt.to(Float.valueOf(0.0f), Color.m5193boximpl(Color.m5201copywmQWz5c($color, (14 & 1) != 0 ? Color.m5205getAlphaimpl($color) : $maxAlpha, (14 & 2) != 0 ? Color.m5209getRedimpl($color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl($color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl($color) : 0.0f))), TuplesKt.to(Float.valueOf(edge), Color.m5193boximpl(Color.m5201copywmQWz5c($color, (14 & 1) != 0 ? Color.m5205getAlphaimpl($color) : $maxAlpha, (14 & 2) != 0 ? Color.m5209getRedimpl($color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl($color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl($color) : 0.0f))), TuplesKt.to(Float.valueOf(edge + ((1.0f - edge) * 0.45f)), Color.m5193boximpl(Color.m5201copywmQWz5c($color, (14 & 1) != 0 ? Color.m5205getAlphaimpl($color) : $maxAlpha * 0.35f, (14 & 2) != 0 ? Color.m5209getRedimpl($color) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl($color) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl($color) : 0.0f))), TuplesKt.to(Float.valueOf(1.0f), Color.m5193boximpl(Color.INSTANCE.m5238getTransparent0d7_KjU()))}, (8 & 2) != 0 ? Offset.INSTANCE.m4974getUnspecifiedF1C5BW0() : drawBehind.mo5781getCenterF1C5BW0(), (8 & 4) != 0 ? Float.POSITIVE_INFINITY : outer, (8 & 8) != 0 ? TileMode.INSTANCE.m5593getClamp3opZhB0() : 0), outer, drawBehind.mo5781getCenterF1C5BW0(), 0.0f, null, null, 0, 120, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: MicCircleButton-PBTpf3Q, reason: not valid java name */
    private static final void m11045MicCircleButtonPBTpf3Q(final float diameter, final boolean isRecording, final boolean isTranscribing, final List<Float> list, final boolean enabled, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(-1244881566);
        ComposerKt.sourceInformation($composer2, "C(MicCircleButton)P(0:c#ui.unit.Dp,2,3,4)1246@56938L11,1236@56464L1333:InlineVoiceInputPanel.kt#ntidds");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(diameter) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(isRecording) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(isTranscribing) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer2.changed(enabled) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) != 74898 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1244881566, $dirty2, -1, "com.openminis.app.ui.chat.voice.MicCircleButton (InlineVoiceInputPanel.kt:1235)");
            }
            Modifier modifierClip = ClipKt.clip(BackgroundKt.m259backgroundbw27NRU(m11048micShadowNoOffsetxT4_qwU$default(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, diameter), Dp.m7946constructorimpl(10), 0L, 0.0f, 6, null), Color.INSTANCE.m5240getWhite0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
            $composer2.startReplaceGroup(420564806);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv = (458752 & $dirty2) == 131072;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.MicCircleButton_PBTpf3Q$lambda$145$lambda$144(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = ClickableKt.m300clickableoSLSa3U(modifierClip, (15 & 1) != 0 ? true : enabled, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1859593118, "C:InlineVoiceInputPanel.kt#ntidds");
            $composer2.startReplaceGroup(-1741129051);
            ComposerKt.sourceInformation($composer2, "1252@57139L11,1250@57046L127");
            if (isTranscribing) {
                int $changed$iv$iv$iv2 = $dirty2 & 14;
                m11046TranscribingRing1jbw_BE(diameter, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary(), $composer2, $changed$iv$iv$iv2);
            }
            $composer2.endReplaceGroup();
            if (isRecording) {
                $composer2.startReplaceGroup(-1741122339);
                ComposerKt.sourceInformation($composer2, "1256@57226L35");
                InlineMiniWaveform(list, $composer2, ($dirty2 >> 9) & 14);
                $composer2.endReplaceGroup();
            } else if (isTranscribing) {
                $composer2.startReplaceGroup(1859854075);
                ComposerKt.sourceInformation($composer2, "1259@57372L57,1257@57292L237");
                IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.voice_panel_cancel_transcription, $composer2, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(22)), Color.INSTANCE.m5229getBlack0d7_KjU(), $composer2, 3456, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1860109825);
                ComposerKt.sourceInformation($composer2, "1265@57628L53,1263@57550L231");
                IconKt.m2682Iconww6aTOc(MicKt.getMic(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.voice_panel_toggle_recording, $composer2, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(26)), Color.INSTANCE.m5229getBlack0d7_KjU(), $composer2, 3456, 0);
                $composer2.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.MicCircleButton_PBTpf3Q$lambda$147(diameter, isRecording, isTranscribing, list, enabled, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MicCircleButton_PBTpf3Q$lambda$145$lambda$144(Function0 $onTap) {
        $onTap.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: TranscribingRing-1jbw_BE, reason: not valid java name */
    private static final void m11046TranscribingRing1jbw_BE(final float diameter, final long color, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1435303352);
        ComposerKt.sourceInformation($composer2, "C(TranscribingRing)P(1:c#ui.unit.Dp,0:c#ui.graphics.Color)1297@58943L24,1298@59028L55,1298@59085L592,1298@58972L705:InlineVoiceInputPanel.kt#ntidds");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(diameter) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(color) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1435303352, $dirty, -1, "com.openminis.app.ui.chat.voice.TranscribingRing (InlineVoiceInputPanel.kt:1293)");
            }
            final float stroke = Dp.m7946constructorimpl((float) 2.5d);
            final State<Long> stateRememberDecorativeTick = DecorativeAnimationKt.rememberDecorativeTick($composer2, 0);
            Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, diameter);
            $composer2.startReplaceGroup(379276039);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(stateRememberDecorativeTick);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InlineVoiceInputPanelKt.TranscribingRing_1jbw_BE$lambda$149$lambda$148(stateRememberDecorativeTick, (GraphicsLayerScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierM887size3ABfNKs, (Function1) it$iv);
            $composer2.startReplaceGroup(379278400);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv2 = ($dirty & 112) == 32;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InlineVoiceInputPanelKt.TranscribingRing_1jbw_BE$lambda$151$lambda$150(stroke, color, (DrawScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            CanvasKt.Canvas(modifierGraphicsLayer, (Function1) it$iv2, $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda43
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.TranscribingRing_1jbw_BE$lambda$152(diameter, color, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscribingRing_1jbw_BE$lambda$149$lambda$148(State $tick, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setRotationZ(DecorativeAnimationKt.decorativePhase$default(((Number) $tick.getValue()).longValue(), 900, 0, 4, null) * 360.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TranscribingRing_1jbw_BE$lambda$151$lambda$150(float $stroke, long $color, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float strokePx = Canvas.mo422toPx0680j_4($stroke);
        float inset = strokePx / 2.0f;
        long v1$iv$iv = Float.floatToRawIntBits(inset);
        long v2$iv$iv = Float.floatToRawIntBits(inset);
        long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float width$iv = Float.intBitsToFloat(bits$iv$iv$iv) - strokePx;
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float height$iv = Float.intBitsToFloat(bits$iv$iv$iv2) - strokePx;
        long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
        long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
        DrawScope.m5761drawArcyD3GUKo$default(Canvas, $color, 0.0f, 75.0f, false, jM4951constructorimpl, Size.m5019constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, new Stroke(strokePx, 0.0f, StrokeCap.INSTANCE.m5574getRoundKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
        return Unit.INSTANCE;
    }

    private static final void InlineMiniWaveform(final List<Float> list, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(1260428952);
        ComposerKt.sourceInformation($composer2, "C(InlineMiniWaveform)1320@59824L1681:InlineVoiceInputPanel.kt#ntidds");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(list) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1260428952, $dirty, -1, "com.openminis.app.ui.chat.voice.InlineMiniWaveform (InlineVoiceInputPanel.kt:1319)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(3));
            int $changed$iv = 432;
            int $i$f$Row = 0;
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
            ComposerKt.sourceInformationMarkerStart($composer2, -271859471, "C:InlineVoiceInputPanel.kt#ntidds");
            List tail = CollectionsKt.takeLast(list, 7);
            $composer2.startReplaceGroup(-1671336313);
            ComposerKt.sourceInformation($composer2, "*1340@61035L192,1345@61240L249");
            List $this$forEachIndexed$iv = tail;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                float level = ((Number) item$iv).floatValue();
                int index = index$iv;
                List tail2 = tail;
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                int $changed$iv2 = $changed$iv;
                State<Float> stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(level, AnimationSpecKt.spring$default(0.6f, 900.0f, null, 4, null), 0.0f, "voiceBar" + index, null, $composer2, 48, 20);
                Modifier modifierM892width3ABfNKs = SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3));
                float $this$dp$iv = 5 + (InlineMiniWaveform$lambda$155$lambda$154$lambda$153(stateAnimateFloatAsState) * 21);
                Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(modifierM892width3ABfNKs, ((Dp) RangesKt.coerceAtMost(Dp.m7944boximpl(Dp.m7946constructorimpl($this$dp$iv)), Dp.m7944boximpl(Dp.m7946constructorimpl(26)))).m7960unboximpl());
                long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
                BoxKt.Box(BackgroundKt.m259backgroundbw27NRU(modifierM873height3ABfNKs, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.85f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), RoundedCornerShapeKt.RoundedCornerShape(50)), $composer2, 0);
                index$iv = index$iv2;
                tail = tail2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $changed$iv = $changed$iv2;
                $i$f$Row = $i$f$Row;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda49
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.InlineMiniWaveform$lambda$156(list, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float InlineMiniWaveform$lambda$155$lambda$154$lambda$153(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceDeleteButton(final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(1288347538);
        ComposerKt.sourceInformation($composer2, "C(VoiceDeleteButton)1358@61705L24,1359@61751L34,1363@61872L10,1364@61937L10,1366@62041L617,1360@61790L1169:InlineVoiceInputPanel.kt#ntidds");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1288347538, $dirty, -1, "com.openminis.app.ui.chat.voice.VoiceDeleteButton (InlineVoiceInputPanel.kt:1357)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-467245565);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState repeating$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            Modifier modifierClip = ClipKt.clip(BorderKt.m272borderxT4_qwU(BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(47)), ChatColorsKt.getChatColors($composer2, 0).m12735getInputIconBg0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), Dp.m7946constructorimpl((float) 0.5d), ChatColorsKt.getChatColors($composer2, 0).m12736getInputIconBorder0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-467235702);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(scope) | (($dirty & 14) == 4);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (PointerInputEventHandler) new InlineVoiceInputPanelKt$VoiceDeleteButton$1$1(scope, function0, repeating$delegate);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SuspendingPointerInputFilterKt.pointerInput(modifierClip, unit, (PointerInputEventHandler) it$iv2);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1167562629, "C1388@62809L43,1389@62873L10,1386@62721L232:InlineVoiceInputPanel.kt#ntidds");
            IconKt.m2682Iconww6aTOc(BackspaceKt.getBackspace(Icons.AutoMirrored.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.voice_panel_delete, $composer2, 0), SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(21)), ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU(), $composer2, 384, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.VoiceDeleteButton$lambda$162(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean VoiceDeleteButton$lambda$158(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceDeleteButton$lambda$159(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void CircleIconButton(final ImageVector icon, final String contentDescription, Modifier modifier, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(524880754);
        ComposerKt.sourceInformation($composer2, "C(CircleIconButton)P(1)1405@63247L10,1406@63312L10,1409@63444L39,1411@63534L13,1402@63165L627:InlineVoiceInputPanel.kt#ntidds");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(contentDescription) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(524880754, $dirty2, -1, "com.openminis.app.ui.chat.voice.CircleIconButton (InlineVoiceInputPanel.kt:1401)");
            }
            Modifier modifierClip = ClipKt.clip(BorderKt.m272borderxT4_qwU(BackgroundKt.m259backgroundbw27NRU(SizeKt.m887size3ABfNKs(modifier4, Dp.m7946constructorimpl(30)), ChatColorsKt.getChatColors($composer2, 0).m12735getInputIconBg0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), Dp.m7946constructorimpl((float) 0.5d), ChatColorsKt.getChatColors($composer2, 0).m12736getInputIconBorder0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
            $composer2.startReplaceGroup(-638488592);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-638485738);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 7168) == 2048;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.CircleIconButton$lambda$165$lambda$164(function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = ClickableKt.m296clickableO2vRcR0(modifierClip, mutableInteractionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv2);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            modifier3 = modifier4;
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
            int i3 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1272190283, "C1417@63706L10,1414@63610L176:InlineVoiceInputPanel.kt#ntidds");
            IconKt.m2682Iconww6aTOc(icon, contentDescription, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), ChatColorsKt.getChatColors($composer2, 0).m12741getSecondaryText0d7_KjU(), $composer2, ($dirty2 & 14) | 384 | ($dirty2 & 112), 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            boolean propagateMinConstraints$iv = ComposerKt.isTraceInProgress();
            if (propagateMinConstraints$iv) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.CircleIconButton$lambda$167(icon, contentDescription, modifier5, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircleIconButton$lambda$165$lambda$164(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    private static final String statusLabel(boolean permissionDenied, boolean isEditing, boolean isRecording, boolean isTranscribing, String transcript, int recordingTipIndex, int resultTipIndex, Composer $composer, int $changed) {
        $composer.startReplaceGroup(-2003739211);
        ComposerKt.sourceInformation($composer, "C(statusLabel)P(3!3,6)1464@65715L49:InlineVoiceInputPanel.kt#ntidds");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2003739211, $changed, -1, "com.openminis.app.ui.chat.voice.statusLabel (InlineVoiceInputPanel.kt:1432)");
        }
        $composer.startReplaceGroup(-557021241);
        ComposerKt.sourceInformation($composer, "1433@64065L54");
        if (permissionDenied) {
            String strStringResource = StringResources_androidKt.stringResource(R.string.voice_panel_permission_denied, $composer, 0);
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return strStringResource;
        }
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-557018442);
        ComposerKt.sourceInformation($composer, "1434@64146L44");
        if (isEditing) {
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_panel_editing, $composer, 0);
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return strStringResource2;
        }
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-557015140);
        ComposerKt.sourceInformation($composer, "1448@64971L58,1449@65043L50,1450@65107L52,1451@65173L50");
        if (isRecording) {
            List tips = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(R.string.voice_panel_tip_tap_to_transcribe, $composer, 0), StringResources_androidKt.stringResource(R.string.voice_panel_tip_listening, $composer, 0), StringResources_androidKt.stringResource(R.string.voice_panel_tip_hold_delete, $composer, 0), StringResources_androidKt.stringResource(R.string.voice_panel_tip_listening, $composer, 0)});
            String str = (String) tips.get(recordingTipIndex % tips.size());
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return str;
        }
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-556980929);
        ComposerKt.sourceInformation($composer, "1455@65323L48");
        if (isTranscribing) {
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_panel_recognizing, $composer, 0);
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return strStringResource3;
        }
        $composer.endReplaceGroup();
        $composer.startReplaceGroup(-556978117);
        ComposerKt.sourceInformation($composer, "1458@65446L56,1459@65516L56,1460@65586L52");
        if (!(transcript.length() > 0)) {
            $composer.endReplaceGroup();
            String strStringResource4 = StringResources_androidKt.stringResource(R.string.voice_panel_tap_to_speak, $composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            $composer.endReplaceGroup();
            return strStringResource4;
        }
        List tips2 = CollectionsKt.listOf((Object[]) new String[]{StringResources_androidKt.stringResource(R.string.voice_panel_tip_double_tap_edit, $composer, 0), StringResources_androidKt.stringResource(R.string.voice_panel_tip_tap_to_continue, $composer, 0), StringResources_androidKt.stringResource(R.string.voice_panel_tip_hold_delete, $composer, 0)});
        String str2 = (String) tips2.get(resultTipIndex % tips2.size());
        $composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return str2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final void VoiceEngineUnavailableNotice(final boolean expanded, final Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Composer $composer2;
        Function0<ComposeUiNode> function3;
        Composer $composer3 = $composer.startRestartGroup(205135182);
        ComposerKt.sourceInformation($composer3, "C(VoiceEngineUnavailableNotice)P(!1,2)1488@66668L7,1489@66680L3328:InlineVoiceInputPanel.kt#ntidds");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(expanded) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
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
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(205135182, $dirty2, -1, "com.openminis.app.ui.chat.voice.VoiceEngineUnavailableNotice (InlineVoiceInputPanel.kt:1487)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(AnimationModifierKt.animateContentSize$default(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), expanded ? ExpandedBase : CompactHeight, 0.0f, 2, null), AnimationSpecKt.tween$default(SessionEnteringDots.EXIT_MS, 0, null, 6, null), null, 2, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            Modifier modifier3 = modifier2;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i4 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1973959334, "C1496@66954L894,1516@67858L41,1519@67934L51,1521@68070L11,1518@67909L317,1526@68236L41,1528@68287L1715:InlineVoiceInputPanel.kt#ntidds");
            Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv2 = (6 << 3) & 112;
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
                function2 = constructor2;
                $composer3.createNode(function2);
            } else {
                function2 = constructor2;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer3);
            $composer2 = $composer3;
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i6 = ((6 >> 6) & 112) | 6;
            BoxScope $this$VoiceEngineUnavailableNotice_u24lambda_u24179_u24lambda_u24170 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1053605531, "C1499@67168L131,1503@67378L22,1497@67008L392,1506@67443L52,1508@67622L11,1505@67414L424:InlineVoiceInputPanel.kt#ntidds");
            Icons.Filled filled = Icons.INSTANCE.getDefault();
            ImageVector keyboardArrowDown = expanded ? KeyboardArrowDownKt.getKeyboardArrowDown(filled) : KeyboardArrowUpKt.getKeyboardArrowUp(filled);
            String strStringResource = StringResources_androidKt.stringResource(expanded ? R.string.voice_panel_collapse : R.string.voice_panel_expand, $composer3, 0);
            Modifier modifierAlign = $this$VoiceEngineUnavailableNotice_u24lambda_u24179_u24lambda_u24170.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart());
            $composer3.startReplaceGroup(1351497078);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 112) == 32;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.VoiceEngineUnavailableNotice$lambda$179$lambda$170$lambda$169$lambda$168(function0);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            CircleIconButton(keyboardArrowDown, strStringResource, modifierAlign, (Function0) it$iv, $composer3, 0, 0);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_panel_no_engine_title, $composer3, 0), PaddingKt.m837paddingVpY3zN4$default($this$VoiceEngineUnavailableNotice_u24lambda_u24179_u24lambda_u24170.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopCenter()), Dp.m7946constructorimpl(44), 0.0f, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (DefaultConstructorMarker) null), $composer3, 0, 1572864, 65016);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.voice_panel_no_engine_body, $composer3, 0), PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(8), 0.0f, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), $composer3, 48, 1572864, 65016);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
            Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
            int $changed$iv$iv3 = (54 << 3) & 112;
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
                function3 = constructor3;
                $composer3.createNode(function3);
            } else {
                function3 = constructor3;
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
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int $changed2 = ((54 >> 6) & 112) | 6;
            final RowScope $this$VoiceEngineUnavailableNotice_u24lambda_u24179_u24lambda_u24178 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1052181825, "C1532@68439L58,1532@68499L946,1532@68420L1025,1552@69458L39,1553@69529L61,1553@69592L400,1553@69510L482:InlineVoiceInputPanel.kt#ntidds");
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.voice_panel_no_engine_open_system, $composer3, 0);
            $composer3.startReplaceGroup(1351533874);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv2 = (((($changed2 & 14) ^ 6) > 4 && $composer3.changed($this$VoiceEngineUnavailableNotice_u24lambda_u24179_u24lambda_u24178)) || ($changed2 & 6) == 4) | $composer3.changedInstance(ctx);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.VoiceEngineUnavailableNotice$lambda$179$lambda$178$lambda$174$lambda$173($this$VoiceEngineUnavailableNotice_u24lambda_u24179_u24lambda_u24178, ctx);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            NoticeActionButton(strStringResource2, (Function0) it$iv2, $composer3, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.voice_panel_no_engine_open_providers, $composer3, 0);
            $composer3.startReplaceGroup(1351568304);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv3 = (((($changed2 & 14) ^ 6) > 4 && $composer3.changed($this$VoiceEngineUnavailableNotice_u24lambda_u24179_u24lambda_u24178)) || ($changed2 & 6) == 4) | $composer3.changedInstance(ctx);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda52
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.VoiceEngineUnavailableNotice$lambda$179$lambda$178$lambda$177$lambda$176($this$VoiceEngineUnavailableNotice_u24lambda_u24179_u24lambda_u24178, ctx);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer3.endReplaceGroup();
            NoticeActionButton(strStringResource3, (Function0) it$iv3, $composer3, 0);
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
            modifier2 = modifier3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier4 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.VoiceEngineUnavailableNotice$lambda$180(expanded, function0, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceEngineUnavailableNotice$lambda$179$lambda$170$lambda$169$lambda$168(Function0 $onToggleExpanded) {
        $onToggleExpanded.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceEngineUnavailableNotice$lambda$179$lambda$178$lambda$174$lambda$173(RowScope $this_Row, Context $ctx) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            $ctx.startActivity(new Intent("android.settings.VOICE_INPUT_SETTINGS").addFlags(268435456));
            objM13175constructorimpl = Result.m13175constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        boolean opened = ((Boolean) objM13175constructorimpl).booleanValue();
        if (!opened) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                $ctx.startActivity(new Intent("android.settings.SETTINGS").addFlags(268435456));
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceEngineUnavailableNotice$lambda$179$lambda$178$lambda$177$lambda$176(RowScope $this_Row, Context $ctx) {
        try {
            Result.Companion companion = Result.INSTANCE;
            $ctx.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ImageGenerateTool.SETTINGS_LINK)).addFlags(268435456));
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    private static final void NoticeActionButton(final String label, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1811658868);
        ComposerKt.sourceInformation($composer3, "C(NoticeActionButton)1572@70219L10,1573@70326L10,1576@70542L39,1578@70632L13,1570@70162L757:InlineVoiceInputPanel.kt#ntidds");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1811658868, $dirty2, -1, "com.openminis.app.ui.chat.voice.NoticeActionButton (InlineVoiceInputPanel.kt:1569)");
            }
            Modifier modifierClip = ClipKt.clip(BorderKt.m272borderxT4_qwU(BackgroundKt.m259backgroundbw27NRU(Modifier.INSTANCE, ChatColorsKt.getChatColors($composer3, 0).m12735getInputIconBg0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), Dp.m7946constructorimpl((float) 0.5d), ChatColorsKt.getChatColors($composer3, 0).m12736getInputIconBorder0d7_KjU(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()));
            $composer3.startReplaceGroup(-97124235);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = InteractionSourceKt.MutableInteractionSource();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-97121381);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineVoiceInputPanel.kt#9igjgp");
            boolean invalid$iv = ($dirty2 & 112) == 32;
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineVoiceInputPanelKt.NoticeActionButton$lambda$183$lambda$182(function0);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m296clickableO2vRcR0(modifierClip, mutableInteractionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv2), Dp.m7946constructorimpl(12), Dp.m7946constructorimpl(7));
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -417906141, "C1585@70881L11,1582@70766L147:InlineVoiceInputPanel.kt#ntidds");
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(label, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), $composer3, $dirty2 & 14, 1572864, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.InlineVoiceInputPanelKt$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineVoiceInputPanelKt.NoticeActionButton$lambda$185(label, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NoticeActionButton$lambda$183$lambda$182(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }
}
