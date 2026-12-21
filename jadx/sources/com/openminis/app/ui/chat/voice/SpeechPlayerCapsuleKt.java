package com.openminis.app.ui.chat.voice;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.VolumeDownKt;
import androidx.compose.material.icons.automirrored.filled.VolumeMuteKt;
import androidx.compose.material.icons.automirrored.filled.VolumeOffKt;
import androidx.compose.material.icons.automirrored.filled.VolumeUpKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.GraphicEqKt;
import androidx.compose.material.icons.filled.UnfoldMoreKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.StrokeCap;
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
import androidx.core.view.PointerIconCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.MinisApp;
import com.openminis.app.R;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.speech.VoiceOutputState;
import com.openminis.app.ui.components.DecorativeAnimationKt;
import com.openminis.app.ui.components.ReopenOnResumeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: SpeechPlayerCapsule.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0000\u001aT\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072%\b\u0002\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aA\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017H\u0003¢\u0006\u0002\u0010\u0019\u001aw\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0002\u0010!\u001aa\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u00072\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\t2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00172\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0003¢\u0006\u0004\b(\u0010)\u001a'\u0010*\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0007H\u0003¢\u0006\u0004\b,\u0010-¨\u0006.²\u0006\n\u0010/\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\nX\u008a\u0084\u0002²\u0006\f\u00101\u001a\u0004\u0018\u00010\nX\u008a\u0084\u0002²\u0006\n\u00102\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u00107\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\u0018\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010;X\u008a\u0084\u0002²\u0006\n\u0010<\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"SpeechPlayerCapsule", "", "modifier", "Landroidx/compose/ui/Modifier;", "bottomObstructionPx", "", "additionalObstructionDp", "Landroidx/compose/ui/unit/Dp;", "onEditProvider", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "instanceId", "SpeechPlayerCapsule-942rkJo", "(Landroidx/compose/ui/Modifier;IFLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "CompactSpeaker", "muted", "", "synthesizing", "speed", "", "onTap", "Lkotlin/Function0;", "onDoubleTap", "(ZZFLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ExpandedCapsule", "volumeOpen", "modelLabel", "onSpeakerTap", "onModelTap", "onSpeedTap", "onClose", "(ZZFZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "VolumeBar", "volume", "width", "onMuteToggle", "onVolumeChange", "onVolumeChangeFinished", "VolumeBar-AFY4PWA", "(FZFLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SpeakerGlyph", "ring", "SpeakerGlyph-TDGSqEk", "(ZZFLandroidx/compose/runtime/Composer;I)V", "app_githubDebug", "enabled", "speaking", "systemVoiceLabel", UiStates.EXPANDED, "idleToken", "showModelPicker", "showVolume", "animatedLift", "dragY", "isDragging", "capsuleH", "savedOffset", "Lkotlin/Pair;", "capsuleWidthPx"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SpeechPlayerCapsuleKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CompactSpeaker$lambda$35(boolean z, boolean z2, float f, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        CompactSpeaker(z, z2, f, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandedCapsule$lambda$42(boolean z, boolean z2, float f, boolean z3, String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ExpandedCapsule(z, z2, f, z3, str, function0, function1, function2, function3, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeakerGlyph_TDGSqEk$lambda$53(boolean z, boolean z2, float f, int i, Composer composer, int i2) {
        m11057SpeakerGlyphTDGSqEk(z, z2, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechPlayerCapsule_942rkJo$lambda$31(Modifier modifier, int i, float f, Function1 function1, int i2, int i3, Composer composer, int i4) {
        m11058SpeechPlayerCapsule942rkJo(modifier, i, f, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechPlayerCapsule_942rkJo$lambda$8(Modifier modifier, int i, float f, Function1 function1, int i2, int i3, Composer composer, int i4) {
        m11058SpeechPlayerCapsule942rkJo(modifier, i, f, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VolumeBar_AFY4PWA$lambda$47(float f, boolean z, float f2, Function0 function0, Function1 function1, Function0 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m11059VolumeBarAFY4PWA(f, z, f2, function0, function1, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SpeechPlayerCapsule-942rkJo, reason: not valid java name */
    public static final void m11058SpeechPlayerCapsule942rkJo(Modifier modifier, int bottomObstructionPx, float additionalObstructionDp, Function1<? super String, Unit> function1, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        int i2;
        float additionalObstructionDp2;
        Function1<? super String, Unit> function2;
        int bottomObstructionPx2;
        Modifier modifier3;
        Function1 function3;
        Composer $composer2 = $composer.startRestartGroup(129214637);
        ComposerKt.sourceInformation($composer2, "C(SpeechPlayerCapsule)P(2,1,0:c#ui.unit.Dp)158@7954L7,159@7987L34,159@7966L55,161@8069L16,162@8128L16,163@8185L16,164@8250L16,165@8323L16,166@8396L16,170@8705L16,191@9966L34,192@10022L33,193@10083L34,194@10140L34,195@10217L16,198@10346L46,198@10321L71,201@10511L242,201@10475L278,221@11546L11245,221@11492L11299,424@22879L38,424@22856L61,433@23345L7,437@23541L39,435@23446L417:SpeechPlayerCapsule.kt#ntidds");
        int $dirty = $changed;
        int i3 = i & 1;
        if (i3 != 0) {
            $dirty |= 6;
            modifier2 = modifier;
        } else if (($changed & 6) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 4 : 2;
        } else {
            modifier2 = modifier;
        }
        int i4 = i & 2;
        if (i4 != 0) {
            $dirty |= 48;
            i2 = bottomObstructionPx;
        } else if (($changed & 48) == 0) {
            i2 = bottomObstructionPx;
            $dirty |= $composer2.changed(i2) ? 32 : 16;
        } else {
            i2 = bottomObstructionPx;
        }
        int i5 = i & 4;
        if (i5 != 0) {
            $dirty |= 384;
            additionalObstructionDp2 = additionalObstructionDp;
        } else if (($changed & 384) == 0) {
            additionalObstructionDp2 = additionalObstructionDp;
            $dirty |= $composer2.changed(additionalObstructionDp2) ? 256 : 128;
        } else {
            additionalObstructionDp2 = additionalObstructionDp;
        }
        int i6 = i & 8;
        if (i6 != 0) {
            $dirty |= 3072;
            function2 = function1;
        } else if (($changed & 3072) == 0) {
            function2 = function1;
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        } else {
            function2 = function1;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            bottomObstructionPx2 = i2;
        } else {
            Modifier modifier4 = i3 != 0 ? Modifier.INSTANCE : modifier2;
            bottomObstructionPx2 = i4 != 0 ? 0 : i2;
            float additionalObstructionDp3 = i5 != 0 ? Dp.m7946constructorimpl(0) : additionalObstructionDp2;
            Function1<? super String, Unit> function4 = i6 != 0 ? null : function2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(129214637, $dirty2, -1, "com.openminis.app.ui.chat.voice.SpeechPlayerCapsule (SpeechPlayerCapsule.kt:157)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-1838785154);
            ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(context);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$1$1(context, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv, $composer2, 6);
            State enabled$delegate = SnapshotStateKt.collectAsState(VoiceOutputState.INSTANCE.isEnabled(), null, $composer2, 0, 1);
            State muted$delegate = SnapshotStateKt.collectAsState(VoiceOutputState.INSTANCE.isMuted(), null, $composer2, 0, 1);
            State speed$delegate = SnapshotStateKt.collectAsState(VoiceOutputState.INSTANCE.getSpeed(), null, $composer2, 0, 1);
            State speaking$delegate = SnapshotStateKt.collectAsState(VoiceOutputState.INSTANCE.isSpeaking(), null, $composer2, 0, 1);
            State synthesizing$delegate = SnapshotStateKt.collectAsState(VoiceOutputState.INSTANCE.isSynthesizing(), null, $composer2, 0, 1);
            State modelLabel$delegate = SnapshotStateKt.collectAsState(VoiceOutputState.INSTANCE.getActiveModelLabel(), null, $composer2, 0, 1);
            State systemVoiceLabel$delegate = SnapshotStateKt.collectAsState(VoiceOutputState.INSTANCE.getSystemVoiceLabel(), null, $composer2, 0, 1);
            boolean isActive = SpeechPlayerCapsule_942rkJo$lambda$1(enabled$delegate) || SpeechPlayerCapsule_942rkJo$lambda$4(speaking$delegate) || SpeechPlayerCapsule_942rkJo$lambda$5(synthesizing$delegate);
            if (!isActive) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    final Modifier modifier5 = modifier4;
                    final int i7 = bottomObstructionPx2;
                    final float f = additionalObstructionDp3;
                    final Function1<? super String, Unit> function5 = function4;
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$8(modifier5, i7, f, function5, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer2.startReplaceGroup(-1838721826);
            ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState expanded$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1838720035);
            ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableIntState idleToken$delegate = (MutableIntState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1838718082);
            ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState showModelPicker$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1838716258);
            ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState showVolume$delegate = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            State volume$delegate = SnapshotStateKt.collectAsState(VoiceOutputState.INSTANCE.getVolume(), null, $composer2, 0, 1);
            Boolean boolValueOf = Boolean.valueOf(SpeechPlayerCapsule_942rkJo$lambda$4(speaking$delegate));
            $composer2.startReplaceGroup(-1838709654);
            ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(speaking$delegate);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$3$1(speaking$delegate, expanded$delegate, null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv6, $composer2, 0);
            Boolean boolValueOf2 = Boolean.valueOf(SpeechPlayerCapsule_942rkJo$lambda$10(expanded$delegate));
            Integer numValueOf = Integer.valueOf(SpeechPlayerCapsule_942rkJo$lambda$13(idleToken$delegate));
            $composer2.startReplaceGroup(-1838704178);
            ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            SpeechPlayerCapsuleKt$SpeechPlayerCapsule$4$1 value$iv7 = $composer2.rememberedValue();
            if (value$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$4$1(expanded$delegate, showVolume$delegate, null);
                $composer2.updateRememberedValue(value$iv7);
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf2, numValueOf, (Function2) value$iv7, $composer2, 0);
            modifier3 = modifier4;
            BoxWithConstraintsKt.BoxWithConstraints(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), null, false, ComposableLambdaKt.rememberComposableLambda(-1819188969, true, new SpeechPlayerCapsuleKt$SpeechPlayerCapsule$5(bottomObstructionPx2, additionalObstructionDp3, expanded$delegate, idleToken$delegate, muted$delegate, showVolume$delegate, volume$delegate, synthesizing$delegate, speed$delegate, modelLabel$delegate, systemVoiceLabel$delegate, showModelPicker$delegate), $composer2, 54), $composer2, 3072, 6);
            $composer2.startReplaceGroup(-1838308606);
            ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$25$lambda$24(showModelPicker$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv8);
                it$iv7 = value$iv8;
            }
            $composer2.endReplaceGroup();
            final Function0<Unit> function0RememberReopenOnResume = ReopenOnResumeKt.rememberReopenOnResume((Function0) it$iv7, $composer2, 6);
            if (SpeechPlayerCapsule_942rkJo$lambda$16(showModelPicker$delegate)) {
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = $composer2.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Context applicationContext = ((Context) objConsume2).getApplicationContext();
                MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
                ProviderRepository repo = minisApp != null ? minisApp.getProviderRepository() : null;
                if (repo != null) {
                    $composer2.startReplaceGroup(-1838287421);
                    ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
                    Object it$iv8 = $composer2.rememberedValue();
                    if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv9 = new Function0() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda11
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$27$lambda$26(showModelPicker$delegate, idleToken$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                        it$iv8 = value$iv9;
                    }
                    Function0 function0 = (Function0) it$iv8;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-1838284363);
                    ComposerKt.sourceInformation($composer2, "*439@23665L165");
                    if (function4 == null) {
                        function3 = null;
                    } else {
                        final Function1<? super String, Unit> function6 = function4;
                        $composer2.startReplaceGroup(-1554993728);
                        ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
                        boolean invalid$iv3 = $composer2.changed(function0RememberReopenOnResume) | $composer2.changed(function6);
                        Object it$iv9 = $composer2.rememberedValue();
                        if (invalid$iv3 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv10 = new Function1() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$30$lambda$29$lambda$28(function0RememberReopenOnResume, function6, showModelPicker$delegate, (String) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                            it$iv9 = value$iv10;
                        }
                        function3 = (Function1) it$iv9;
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endReplaceGroup();
                    VoiceInputPickerSheetKt.VoiceOutputPickerSheet(repo, function0, function3, $composer2, 48, 0);
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            additionalObstructionDp2 = additionalObstructionDp3;
            function2 = function4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            final Modifier modifier6 = modifier3;
            final int i8 = bottomObstructionPx2;
            final float f2 = additionalObstructionDp2;
            final Function1<? super String, Unit> function7 = function2;
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeechPlayerCapsuleKt.SpeechPlayerCapsule_942rkJo$lambda$31(modifier6, i8, f2, function7, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean SpeechPlayerCapsule_942rkJo$lambda$1(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SpeechPlayerCapsule_942rkJo$lambda$2(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float SpeechPlayerCapsule_942rkJo$lambda$3(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SpeechPlayerCapsule_942rkJo$lambda$4(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SpeechPlayerCapsule_942rkJo$lambda$5(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SpeechPlayerCapsule_942rkJo$lambda$6(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SpeechPlayerCapsule_942rkJo$lambda$7(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SpeechPlayerCapsule_942rkJo$lambda$10(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SpeechPlayerCapsule_942rkJo$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final int SpeechPlayerCapsule_942rkJo$lambda$13(MutableIntState $idleToken$delegate) {
        MutableIntState $this$getValue$iv = $idleToken$delegate;
        return $this$getValue$iv.getIntValue();
    }

    private static final boolean SpeechPlayerCapsule_942rkJo$lambda$16(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SpeechPlayerCapsule_942rkJo$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SpeechPlayerCapsule_942rkJo$lambda$19(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SpeechPlayerCapsule_942rkJo$lambda$20(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float SpeechPlayerCapsule_942rkJo$lambda$21(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SpeechPlayerCapsule_942rkJo$bumpIdle(MutableIntState idleToken$delegate) {
        idleToken$delegate.setIntValue(SpeechPlayerCapsule_942rkJo$lambda$13(idleToken$delegate) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechPlayerCapsule_942rkJo$lambda$25$lambda$24(MutableState $showModelPicker$delegate) {
        SpeechPlayerCapsule_942rkJo$lambda$17($showModelPicker$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechPlayerCapsule_942rkJo$lambda$27$lambda$26(MutableState $showModelPicker$delegate, MutableIntState $idleToken$delegate) {
        SpeechPlayerCapsule_942rkJo$lambda$17($showModelPicker$delegate, false);
        SpeechPlayerCapsule_942rkJo$bumpIdle($idleToken$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeechPlayerCapsule_942rkJo$lambda$30$lambda$29$lambda$28(Function0 $reopenPickerOnResume, Function1 $open, MutableState $showModelPicker$delegate, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        SpeechPlayerCapsule_942rkJo$lambda$17($showModelPicker$delegate, false);
        $reopenPickerOnResume.invoke();
        $open.invoke(id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CompactSpeaker(final boolean muted, final boolean synthesizing, final float speed, final Function0<Unit> function0, final Function0<Unit> function1, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function2;
        Composer $composer2;
        Function0<ComposeUiNode> function3;
        Composer $composer3 = $composer.startRestartGroup(1596347614);
        ComposerKt.sourceInformation($composer3, "C(CompactSpeaker)P(!1,4,3,2)458@24048L1712:SpeechPlayerCapsule.kt#ntidds");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(muted) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(synthesizing) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(speed) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 16384 : 8192;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1596347614, $dirty2, -1, "com.openminis.app.ui.chat.voice.CompactSpeaker (SpeechPlayerCapsule.kt:457)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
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
                function2 = constructor;
                $composer3.createNode(function2);
            } else {
                function2 = constructor;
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
            int i2 = ((0 >> 6) & 112) | 6;
            BoxScope $this$CompactSpeaker_u24lambda_u2434 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1855764130, "C462@24159L11,464@24327L182,459@24062L602:SpeechPlayerCapsule.kt#ntidds");
            Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40));
            long surface = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface();
            $composer2 = $composer3;
            Modifier modifierM259backgroundbw27NRU = BackgroundKt.m259backgroundbw27NRU(modifierM887size3ABfNKs, Color.m5201copywmQWz5c(surface, (14 & 1) != 0 ? Color.m5205getAlphaimpl(surface) : 0.92f, (14 & 2) != 0 ? Color.m5209getRedimpl(surface) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(surface) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(surface) : 0.0f), RoundedCornerShapeKt.getCircleShape());
            float fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.5d);
            long jM5233getGray0d7_KjU = Color.INSTANCE.m5233getGray0d7_KjU();
            Modifier modifierM272borderxT4_qwU = BorderKt.m272borderxT4_qwU(modifierM259backgroundbw27NRU, fM7946constructorimpl, Color.m5201copywmQWz5c(jM5233getGray0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5233getGray0d7_KjU) : 0.25f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5233getGray0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5233getGray0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5233getGray0d7_KjU) : 0.0f), RoundedCornerShapeKt.getCircleShape());
            Boolean boolValueOf = Boolean.valueOf(muted);
            $composer3.startReplaceGroup(78690943);
            ComposerKt.sourceInformation($composer3, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            boolean invalid$iv = ((57344 & $dirty2) == 16384) | (($dirty2 & 7168) == 2048);
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (PointerInputEventHandler) new SpeechPlayerCapsuleKt$CompactSpeaker$1$1$1(function1, function0);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv2 = SuspendingPointerInputFilterKt.pointerInput(modifierM272borderxT4_qwU, boolValueOf, (PointerInputEventHandler) it$iv);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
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
                function3 = constructor2;
                $composer3.createNode(function3);
            } else {
                function3 = constructor2;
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
            ComposerKt.sourceInformationMarkerStart($composer3, -1282814187, "C472@24584L70:SpeechPlayerCapsule.kt#ntidds");
            m11057SpeakerGlyphTDGSqEk(muted, synthesizing, Dp.m7946constructorimpl(40), $composer3, ($dirty2 & 14) | 384 | ($dirty2 & 112));
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.startReplaceGroup(78717267);
            ComposerKt.sourceInformation($composer3, "493@25620L11,482@25168L576");
            if (speed > 1.0f) {
                TextKt.m3225Text4IGK_g(VoiceOutputState.INSTANCE.speedLabel(speed), PaddingKt.m836paddingVpY3zN4(BackgroundKt.m259backgroundbw27NRU(OffsetKt.m789offsetVpY3zN4($this$CompactSpeaker_u24lambda_u2434.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m7946constructorimpl(6), Dp.m7946constructorimpl(4)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary(), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(1)), Color.INSTANCE.m5240getWhite0d7_KjU(), TextUnitKt.getSp(9), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(11), 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200064, 3462, 117712);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeechPlayerCapsuleKt.CompactSpeaker$lambda$35(muted, synthesizing, speed, function0, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ExpandedCapsule(final boolean muted, final boolean synthesizing, final float speed, final boolean volumeOpen, final String modelLabel, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<ComposeUiNode> function4;
        long jM5238getTransparent0d7_KjU;
        Composer $composer2;
        Function0<ComposeUiNode> function5;
        Function0<ComposeUiNode> function6;
        int $dirty;
        Function0<ComposeUiNode> function7;
        long j;
        Composer $composer3 = $composer.startRestartGroup(532849640);
        ComposerKt.sourceInformation($composer3, "C(ExpandedCapsule)P(2,8,7,9!1,5,4,6,3)520@26585L42,525@26786L11,521@26632L4237:SpeechPlayerCapsule.kt#ntidds");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(muted) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer3.changed(synthesizing) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty2 |= 384;
        } else if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(speed) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty2 |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changed(volumeOpen) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty2 |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty2 |= $composer3.changed(modelLabel) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty2 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((196608 & $changed) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 131072 : 65536;
        }
        if ((i & 64) != 0) {
            $dirty2 |= 1572864;
        } else if ((1572864 & $changed) == 0) {
            $dirty2 |= $composer3.changedInstance(function1) ? 1048576 : 524288;
        }
        if ((i & 128) != 0) {
            $dirty2 |= 12582912;
        } else if ((12582912 & $changed) == 0) {
            $dirty2 |= $composer3.changedInstance(function2) ? 8388608 : 4194304;
        }
        if ((i & 256) != 0) {
            $dirty2 |= 100663296;
        } else if ((100663296 & $changed) == 0) {
            $dirty2 |= $composer3.changedInstance(function3) ? 67108864 : 33554432;
        }
        int i2 = i & 512;
        if (i2 != 0) {
            $dirty2 |= LZMA2Options.DICT_SIZE_MAX;
        } else if (($changed & LZMA2Options.DICT_SIZE_MAX) == 0) {
            $dirty2 |= $composer3.changed(modifier) ? 536870912 : 268435456;
        }
        if (($dirty2 & 306783379) == 306783378 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier2 = modifier;
            $dirty = $dirty2;
            $composer2 = $composer3;
        } else {
            Modifier.Companion modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(532849640, $dirty2, -1, "com.openminis.app.ui.chat.voice.ExpandedCapsule (SpeechPlayerCapsule.kt:512)");
            }
            final String volumeLabel = StringResources_androidKt.stringResource(R.string.read_aloud_volume, $composer3, 0);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(modifier3, Dp.m7946constructorimpl(40));
            modifier2 = modifier3;
            long surface = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface();
            Modifier modifierM259backgroundbw27NRU = BackgroundKt.m259backgroundbw27NRU(modifierM873height3ABfNKs, Color.m5201copywmQWz5c(surface, (14 & 1) != 0 ? Color.m5205getAlphaimpl(surface) : 0.95f, (14 & 2) != 0 ? Color.m5209getRedimpl(surface) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(surface) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(surface) : 0.0f), RoundedCornerShapeKt.RoundedCornerShape(50));
            float fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.5d);
            long jM5233getGray0d7_KjU = Color.INSTANCE.m5233getGray0d7_KjU();
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(BorderKt.m272borderxT4_qwU(modifierM259backgroundbw27NRU, fM7946constructorimpl, Color.m5201copywmQWz5c(jM5233getGray0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5233getGray0d7_KjU) : 0.25f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5233getGray0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5233getGray0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5233getGray0d7_KjU) : 0.0f), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m7946constructorimpl(14), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
                function4 = constructor;
                $composer3.createNode(function4);
            } else {
                function4 = constructor;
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
            int i4 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1944972856, "C539@27440L36,531@27113L518,544@27640L29,546@27731L1240,576@28980L29,587@29597L11,583@29455L1037,609@30501L29,613@30670L45,614@30750L11,611@30598L265:SpeechPlayerCapsule.kt#ntidds");
            Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28));
            $composer3.startReplaceGroup(-768543263);
            ComposerKt.sourceInformation($composer3, "535@27247L11");
            if (volumeOpen) {
                long primary = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary();
                jM5238getTransparent0d7_KjU = Color.m5201copywmQWz5c(primary, (14 & 1) != 0 ? Color.m5205getAlphaimpl(primary) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(primary) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(primary) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(primary) : 0.0f);
            } else {
                jM5238getTransparent0d7_KjU = Color.INSTANCE.m5238getTransparent0d7_KjU();
            }
            $composer2 = $composer3;
            $composer3.endReplaceGroup();
            Modifier modifierM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m259backgroundbw27NRU(modifierM887size3ABfNKs, jM5238getTransparent0d7_KjU, RoundedCornerShapeKt.getCircleShape()), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
            $composer3.startReplaceGroup(-768536183);
            ComposerKt.sourceInformation($composer3, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(volumeLabel);
            Object value$iv = $composer3.rememberedValue();
            if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SpeechPlayerCapsuleKt.ExpandedCapsule$lambda$41$lambda$37$lambda$36(volumeLabel, (SemanticsPropertyReceiver) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            }
            $composer3.endReplaceGroup();
            Modifier modifier$iv = SemanticsModifierKt.semantics$default(modifierM300clickableoSLSa3U, false, (Function1) value$iv, 1, null);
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
            int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1714761927, "C542@27551L70:SpeechPlayerCapsule.kt#ntidds");
            m11057SpeakerGlyphTDGSqEk(muted, synthesizing, Dp.m7946constructorimpl(28), $composer3, ($dirty2 & 14) | 384 | ($dirty2 & 112));
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Modifier modifier$iv$iv2 = ClickableKt.m300clickableoSLSa3U(SizeKt.m894widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(130), 1, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function1);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, centerVertically2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv2);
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
            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            int i8 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1714378271, "C553@28034L11,550@27907L219,556@28139L28,557@28180L209,564@28402L28,572@28850L11,569@28722L239:SpeechPlayerCapsule.kt#ntidds");
            IconKt.m2682Iconww6aTOc(GraphicEqKt.getGraphicEq(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(13)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
            TextKt.m3225Text4IGK_g(modelLabel, (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7854getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, (($dirty2 >> 12) & 14) | 199680, 3120, 120790);
            $dirty = $dirty2;
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(3)), $composer3, 6);
            ImageVector unfoldMore = UnfoldMoreKt.getUnfoldMore(Icons.INSTANCE.getDefault());
            long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
            IconKt.m2682Iconww6aTOc(unfoldMore, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.6f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), $composer3, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
            Modifier modifierM889sizeVpY3zN4 = SizeKt.m889sizeVpY3zN4(Modifier.INSTANCE, Dp.m7946constructorimpl(46), Dp.m7946constructorimpl(22));
            long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
            Modifier modifier$iv2 = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m259backgroundbw27NRU(modifierM889sizeVpY3zN4, Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.15f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f), RoundedCornerShapeKt.RoundedCornerShape(50)), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function2);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv4 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Box = $changed$iv$iv4 << 6;
            int $changed$iv$iv$iv4 = ($i$f$Box & 896) | 6;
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
            int i9 = ($changed$iv$iv$iv4 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1712481195, "C593@29832L650:SpeechPlayerCapsule.kt#ntidds");
            String strSpeedLabel = VoiceOutputState.INSTANCE.speedLabel(speed);
            if (speed > 1.0f) {
                $composer3.startReplaceGroup(-1163615637);
                ComposerKt.sourceInformation($composer3, "596@29976L11");
                long primary2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary();
                $composer3.endReplaceGroup();
                j = primary2;
            } else {
                $composer3.startReplaceGroup(-1163613868);
                ComposerKt.sourceInformation($composer3, "597@30031L11");
                long onSurfaceVariant3 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                $composer3.endReplaceGroup();
                j = onSurfaceVariant3;
            }
            TextKt.m3225Text4IGK_g(strSpeedLabel, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7802getCentere0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(11), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(11), (TextIndent) null, new PlatformTextStyle(false), (LineHeightStyle) null, 0, 0, (TextMotion) null, 16121849, (DefaultConstructorMarker) null), $composer3, 0, 3072, 56826);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
            IconKt.m2682Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.standard_sheet_close, $composer3, 0), ClickableKt.m300clickableoSLSa3U(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function3), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 0, 0);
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
            final Modifier modifier4 = modifier2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeechPlayerCapsuleKt.ExpandedCapsule$lambda$42(muted, synthesizing, speed, volumeOpen, modelLabel, function0, function1, function2, function3, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandedCapsule$lambda$41$lambda$37$lambda$36(String $volumeLabel, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, $volumeLabel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:105:0x0326  */
    /* JADX WARN: Code duplicated, block: B:108:0x0332  */
    /* JADX WARN: Code duplicated, block: B:109:0x0338  */
    /* JADX WARN: Code duplicated, block: B:120:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:121:0x03db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:123:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:125:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:126:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:137:0x05bf  */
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
    /* JADX INFO: renamed from: VolumeBar-AFY4PWA, reason: not valid java name */
    public static final void m11059VolumeBarAFY4PWA(final float volume, final boolean muted, final float width, final Function0<Unit> function0, final Function1<? super Float, Unit> function1, final Function0<Unit> function2, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        ImageVector volumeUp;
        boolean invalid$iv;
        Object it$iv;
        Modifier modifier3;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-411976949);
        ComposerKt.sourceInformation($composer3, "C(VolumeBar)P(5,1,6:c#ui.unit.Dp,2,3,4)640@31608L11,641@31644L42,647@31871L11,642@31691L1943:SpeechPlayerCapsule.kt#ntidds");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(volume) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(muted) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(width) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= CpioConstants.C_ISBLK;
        } else if (($changed & CpioConstants.C_ISBLK) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            $dirty |= $composer3.changedInstance(function2) ? 131072 : 65536;
        }
        int i2 = i & 64;
        if (i2 != 0) {
            $dirty |= 1572864;
            modifier2 = modifier;
        } else if ((1572864 & $changed) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 1048576 : 524288;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if ((599187 & $dirty2) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            $composer2 = $composer3;
        } else {
            Modifier modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-411976949, $dirty2, -1, "com.openminis.app.ui.chat.voice.VolumeBar (SpeechPlayerCapsule.kt:638)");
            }
            int percent = MathKt.roundToInt(100 * volume);
            long tint = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary();
            final String label = StringResources_androidKt.stringResource(R.string.read_aloud_volume, $composer3, 0);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierM873height3ABfNKs = SizeKt.m873height3ABfNKs(SizeKt.m892width3ABfNKs(modifier4, width), Dp.m7946constructorimpl(40));
            long surface = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface();
            Modifier modifier5 = modifier4;
            Modifier modifierM259backgroundbw27NRU = BackgroundKt.m259backgroundbw27NRU(modifierM873height3ABfNKs, Color.m5201copywmQWz5c(surface, (14 & 1) != 0 ? Color.m5205getAlphaimpl(surface) : 0.95f, (14 & 2) != 0 ? Color.m5209getRedimpl(surface) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(surface) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(surface) : 0.0f), RoundedCornerShapeKt.RoundedCornerShape(50));
            float fM7946constructorimpl = Dp.m7946constructorimpl((float) 0.5d);
            long jM5233getGray0d7_KjU = Color.INSTANCE.m5233getGray0d7_KjU();
            Modifier modifier$iv$iv = PaddingKt.m837paddingVpY3zN4$default(BorderKt.m272borderxT4_qwU(modifierM259backgroundbw27NRU, fM7946constructorimpl, Color.m5201copywmQWz5c(jM5233getGray0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5233getGray0d7_KjU) : 0.25f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5233getGray0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5233getGray0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5233getGray0d7_KjU) : 0.0f), RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m7946constructorimpl(14), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, centerVertically, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$VolumeBar_AFY4PWA_u24lambda_u2446 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1519897685, "C651@32078L650,675@33106L11,672@32971L198,681@33333L30,667@32737L637,688@33563L11,683@33383L245:SpeechPlayerCapsule.kt#ntidds");
                Modifier modifier$iv = ClickableKt.m300clickableoSLSa3U(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function3 = constructor;
                    $composer3.createNode(function3);
                } else {
                    function3 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1791359380, "C663@32626L11,655@32224L494:SpeechPlayerCapsule.kt#ntidds");
                if (muted) {
                    volumeUp = VolumeOffKt.getVolumeOff(Icons.AutoMirrored.Filled.INSTANCE);
                } else if (percent == 0) {
                    volumeUp = VolumeMuteKt.getVolumeMute(Icons.AutoMirrored.Filled.INSTANCE);
                } else if (percent < 50) {
                    volumeUp = VolumeDownKt.getVolumeDown(Icons.AutoMirrored.Filled.INSTANCE);
                } else {
                    volumeUp = VolumeUpKt.getVolumeUp(Icons.AutoMirrored.Filled.INSTANCE);
                }
                IconKt.m2682Iconww6aTOc(volumeUp, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, 2.0f);
                SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
                SliderColors sliderColorsM3027colorsq0g_0yA = sliderDefaults.m3027colorsq0g_0yA(tint, tint, 0L, Color.m5201copywmQWz5c(onSurfaceVariant, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant) : 0.25f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant) : 0.0f), 0L, 0L, 0L, 0L, 0L, 0L, $composer3, 0, 6, PointerIconCompat.TYPE_NO_DROP);
                Modifier modifierM837paddingVpY3zN4$default = PaddingKt.m837paddingVpY3zN4$default(SizeKt.m873height3ABfNKs(RowScope.weight$default($this$VolumeBar_AFY4PWA_u24lambda_u2446, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(32)), Dp.m7946constructorimpl(6), 0.0f, 2, null);
                $composer3.startReplaceGroup(1752125000);
                ComposerKt.sourceInformation($composer3, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
                invalid$iv = $composer3.changed(label);
                it$iv = $composer3.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SpeechPlayerCapsuleKt.VolumeBar_AFY4PWA$lambda$46$lambda$45$lambda$44(label, (SemanticsPropertyReceiver) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer3.endReplaceGroup();
                modifier3 = modifier5;
                $composer2 = $composer3;
                SliderKt.Slider(volume, function1, SemanticsModifierKt.semantics$default(modifierM837paddingVpY3zN4$default, false, (Function1) it$iv, 1, null), false, closedFloatingPointRangeRangeTo, 0, function2, sliderColorsM3027colorsq0g_0yA, null, $composer3, ($dirty2 & 14) | (($dirty2 >> 9) & 112) | (3670016 & ($dirty2 << 3)), 296);
                TextKt.m3225Text4IGK_g(percent + "%", SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3120, 3072, 122352);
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
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i8 = ((384 >> 6) & 112) | 6;
            RowScope $this$VolumeBar_AFY4PWA_u24lambda_u2447 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1519897685, "C651@32078L650,675@33106L11,672@32971L198,681@33333L30,667@32737L637,688@33563L11,683@33383L245:SpeechPlayerCapsule.kt#ntidds");
            Modifier modifier$iv2 = ClickableKt.m300clickableoSLSa3U(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv4 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function3 = constructor;
                $composer3.createNode(function3);
            } else {
                function3 = constructor;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i10 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1791359380, "C663@32626L11,655@32224L494:SpeechPlayerCapsule.kt#ntidds");
            if (muted) {
                volumeUp = VolumeOffKt.getVolumeOff(Icons.AutoMirrored.Filled.INSTANCE);
            } else if (percent == 0) {
                volumeUp = VolumeMuteKt.getVolumeMute(Icons.AutoMirrored.Filled.INSTANCE);
            } else if (percent < 50) {
                volumeUp = VolumeDownKt.getVolumeDown(Icons.AutoMirrored.Filled.INSTANCE);
            } else {
                volumeUp = VolumeUpKt.getVolumeUp(Icons.AutoMirrored.Filled.INSTANCE);
            }
            IconKt.m2682Iconww6aTOc(volumeUp, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), $composer3, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo2 = RangesKt.rangeTo(0.0f, 2.0f);
            SliderDefaults sliderDefaults2 = SliderDefaults.INSTANCE;
            long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant();
            SliderColors sliderColorsM3027colorsq0g_0yA2 = sliderDefaults2.m3027colorsq0g_0yA(tint, tint, 0L, Color.m5201copywmQWz5c(onSurfaceVariant2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(onSurfaceVariant2) : 0.25f, (14 & 2) != 0 ? Color.m5209getRedimpl(onSurfaceVariant2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(onSurfaceVariant2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(onSurfaceVariant2) : 0.0f), 0L, 0L, 0L, 0L, 0L, 0L, $composer3, 0, 6, PointerIconCompat.TYPE_NO_DROP);
            Modifier modifierM837paddingVpY3zN4$default2 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.m873height3ABfNKs(RowScope.weight$default($this$VolumeBar_AFY4PWA_u24lambda_u2447, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(32)), Dp.m7946constructorimpl(6), 0.0f, 2, null);
            $composer3.startReplaceGroup(1752125000);
            ComposerKt.sourceInformation($composer3, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
            invalid$iv = $composer3.changed(label);
            it$iv = $composer3.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SpeechPlayerCapsuleKt.VolumeBar_AFY4PWA$lambda$46$lambda$45$lambda$44(label, (SemanticsPropertyReceiver) obj);
                }
            };
            $composer3.updateRememberedValue(value$iv2);
            it$iv = value$iv2;
            $composer3.endReplaceGroup();
            modifier3 = modifier5;
            $composer2 = $composer3;
            SliderKt.Slider(volume, function1, SemanticsModifierKt.semantics$default(modifierM837paddingVpY3zN4$default2, false, (Function1) it$iv, 1, null), false, closedFloatingPointRangeRangeTo2, 0, function2, sliderColorsM3027colorsq0g_0yA2, null, $composer3, ($dirty2 & 14) | (($dirty2 >> 9) & 112) | (3670016 & ($dirty2 << 3)), 296);
            TextKt.m3225Text4IGK_g(percent + "%", SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7795boximpl(TextAlign.INSTANCE.m7803getEnde0LSkKk()), 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3120, 3072, 122352);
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
            final Modifier modifier6 = modifier3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeechPlayerCapsuleKt.VolumeBar_AFY4PWA$lambda$47(volume, muted, width, function0, function1, function2, modifier6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VolumeBar_AFY4PWA$lambda$46$lambda$45$lambda$44(String $label, SemanticsPropertyReceiver semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        SemanticsPropertiesKt.setContentDescription(semantics, $label);
        return Unit.INSTANCE;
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
    /* JADX INFO: renamed from: SpeakerGlyph-TDGSqEk, reason: not valid java name */
    private static final void m11057SpeakerGlyphTDGSqEk(final boolean muted, final boolean synthesizing, final float ring, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        long j;
        Composer $composer2 = $composer.startRestartGroup(-1064655221);
        ComposerKt.sourceInformation($composer2, "C(SpeakerGlyph)P(!1,2,1:c#ui.unit.Dp)697@33832L1363:SpeechPlayerCapsule.kt#ntidds");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(muted) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(synthesizing) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(ring) ? 256 : 128;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1064655221, $dirty, -1, "com.openminis.app.ui.chat.voice.SpeakerGlyph (SpeechPlayerCapsule.kt:696)");
            }
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $i$f$Box = $changed$iv$iv << 6;
            int $changed$iv$iv$iv = ($i$f$Box & 896) | 6;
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
            int i2 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1204505167, "C698@33883L324:SpeechPlayerCapsule.kt#ntidds");
            Icons.AutoMirrored.Filled filled = Icons.AutoMirrored.Filled.INSTANCE;
            ImageVector volumeOff = muted ? VolumeOffKt.getVolumeOff(filled) : VolumeUpKt.getVolumeUp(filled);
            if (muted) {
                $composer2.startReplaceGroup(-1346613174);
                ComposerKt.sourceInformation($composer2, "701@34072L11");
                long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                $composer2.endReplaceGroup();
                j = onSurfaceVariant;
            } else {
                $composer2.startReplaceGroup(-1346611263);
                ComposerKt.sourceInformation($composer2, "702@34132L11");
                long primary = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
                $composer2.endReplaceGroup();
                j = primary;
            }
            IconKt.m2682Iconww6aTOc(volumeOff, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), j, $composer2, 432, 0);
            $composer2.startReplaceGroup(-1346607993);
            ComposerKt.sourceInformation($composer2, "708@34431L24,709@34497L11,710@34570L55,710@34627L552,710@34529L650");
            if (synthesizing && !muted) {
                final State<Long> stateRememberDecorativeTick = DecorativeAnimationKt.rememberDecorativeTick($composer2, 0);
                final long arcColor = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary();
                Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, ring);
                $composer2.startReplaceGroup(-1346597583);
                ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
                boolean invalid$iv = $composer2.changed(stateRememberDecorativeTick);
                Object value$iv = $composer2.rememberedValue();
                if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SpeechPlayerCapsuleKt.SpeakerGlyph_TDGSqEk$lambda$52$lambda$49$lambda$48(stateRememberDecorativeTick, (GraphicsLayerScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                }
                $composer2.endReplaceGroup();
                Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierM887size3ABfNKs, (Function1) value$iv);
                $composer2.startReplaceGroup(-1346595262);
                ComposerKt.sourceInformation($composer2, "CC(remember):SpeechPlayerCapsule.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changed(arcColor);
                Object value$iv2 = $composer2.rememberedValue();
                if (invalid$iv2 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv2 = new Function1() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SpeechPlayerCapsuleKt.SpeakerGlyph_TDGSqEk$lambda$52$lambda$51$lambda$50(arcColor, (DrawScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                }
                $composer2.endReplaceGroup();
                CanvasKt.Canvas(modifierGraphicsLayer, (Function1) value$iv2, $composer2, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.chat.voice.SpeechPlayerCapsuleKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SpeechPlayerCapsuleKt.SpeakerGlyph_TDGSqEk$lambda$53(muted, synthesizing, ring, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeakerGlyph_TDGSqEk$lambda$52$lambda$49$lambda$48(State $tick, GraphicsLayerScope graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.setRotationZ(DecorativeAnimationKt.decorativePhase$default(((Number) $tick.getValue()).longValue(), 900, 0, 4, null) * 360.0f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SpeakerGlyph_TDGSqEk$lambda$52$lambda$51$lambda$50(long $arcColor, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        Stroke stroke = new Stroke(Canvas.mo422toPx0680j_4(Dp.m7946constructorimpl((float) 1.5d)), 0.0f, StrokeCap.INSTANCE.m5574getRoundKaPHkGw(), 0, null, 26, null);
        float x$iv = Canvas.mo422toPx0680j_4(Dp.m7946constructorimpl((float) 0.75d));
        float y$iv = Canvas.mo422toPx0680j_4(Dp.m7946constructorimpl((float) 0.75d));
        long v1$iv$iv = Float.floatToRawIntBits(x$iv);
        long v2$iv$iv = Float.floatToRawIntBits(y$iv);
        long jM4951constructorimpl = Offset.m4951constructorimpl((v1$iv$iv << 32) | (v2$iv$iv & 4294967295L));
        long arg0$iv = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv = (int) (arg0$iv >> 32);
        float width$iv = Float.intBitsToFloat(bits$iv$iv$iv) - Canvas.mo422toPx0680j_4(Dp.m7946constructorimpl((float) 1.5d));
        long arg0$iv2 = Canvas.mo5782getSizeNHjbRc();
        int bits$iv$iv$iv2 = (int) (arg0$iv2 & 4294967295L);
        float height$iv = Float.intBitsToFloat(bits$iv$iv$iv2) - Canvas.mo422toPx0680j_4(Dp.m7946constructorimpl((float) 1.5d));
        long v1$iv$iv2 = Float.floatToRawIntBits(width$iv);
        long v2$iv$iv2 = Float.floatToRawIntBits(height$iv);
        DrawScope.m5761drawArcyD3GUKo$default(Canvas, $arcColor, 0.0f, 75.0f, false, jM4951constructorimpl, Size.m5019constructorimpl((v1$iv$iv2 << 32) | (v2$iv$iv2 & 4294967295L)), 0.0f, stroke, null, 0, 832, null);
        return Unit.INSTANCE;
    }
}
