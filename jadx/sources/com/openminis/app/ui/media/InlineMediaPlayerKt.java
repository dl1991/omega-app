package com.openminis.app.ui.media;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.MediaController;
import android.widget.VideoView;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PauseKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.DialogWindowProvider;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.ui.chat.ToolDurationWire;
import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InlineMediaPlayer.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0002\u001a#\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u0010\u001a+\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00032\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0003¢\u0006\u0002\u0010\u0017\u001a\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002\u001a \u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0003H\u0002¨\u0006 ²\u0006\n\u0010!\u001a\u00020\"X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010'\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010)X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\"X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\"X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020$X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\"X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020$X\u008a\u008e\u0002"}, d2 = {"InlineAudioPlayer", "", "filePath", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "InlineVideoPlayer", "formatDuration", "ms", "", "MinisFullscreenVideoPlayer", "file", "Ljava/io/File;", "onDismiss", "Lkotlin/Function0;", "(Ljava/io/File;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "FullscreenVideoContent", "CircleControlButton", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "contentDescription", "onClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "findDialogWindow", "Landroid/view/Window;", "view", "Landroid/view/View;", "shareMediaFile", "context", "Landroid/content/Context;", "mime", "app_githubDebug", "isPlaying", "", NotificationCompat.CATEGORY_PROGRESS, "", ToolDurationWire.KEY, "position", "error", "videoView", "Landroid/widget/VideoView;", "durationMs", "positionMs", "scrubbing", "scrubTarget", "showControls", "dragOffsetPx"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class InlineMediaPlayerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CircleControlButton$lambda$71(ImageVector imageVector, String str, Function0 function0, int i, Composer composer, int i2) {
        CircleControlButton(imageVector, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullscreenVideoContent$lambda$69(File file, Function0 function0, int i, Composer composer, int i2) {
        FullscreenVideoContent(file, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineAudioPlayer$lambda$21(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InlineAudioPlayer(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InlineVideoPlayer$lambda$22(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        InlineVideoPlayer(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MinisFullscreenVideoPlayer$lambda$23(File file, Function0 function0, int i, Composer composer, int i2) {
        MinisFullscreenVideoPlayer(file, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ float access$InlineAudioPlayer$lambda$4(MutableFloatState $progress$delegate) {
        return InlineAudioPlayer$lambda$4($progress$delegate);
    }

    public static final void InlineAudioPlayer(final String filePath, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Composer $composer3 = $composer.startRestartGroup(-1496025174);
        ComposerKt.sourceInformation($composer3, "C(InlineAudioPlayer)81@3492L7,82@3521L34,83@3576L36,84@3633L35,85@3689L35,86@3742L42,88@3808L26,90@3867L815,90@3840L842,120@4737L348,120@4711L374,136@5260L11,137@5300L3869,132@5091L4078:InlineMediaPlayer.kt#fj57sw");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(filePath) ? 4 : 2;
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
        if (($dirty2 & 19) == 18 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1496025174, $dirty2, -1, "com.openminis.app.ui.media.InlineAudioPlayer (InlineMediaPlayer.kt:80)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) objConsume;
            $composer3.startReplaceGroup(1358129522);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState isPlaying$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1358131284);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableFloatState progress$delegate = (MutableFloatState) it$iv2;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1358133107);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("0:00", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv3 = mutableStateMutableStateOf$default;
            }
            final MutableState duration$delegate = (MutableState) it$iv3;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1358134899);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("0:00", null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default2);
                it$iv4 = mutableStateMutableStateOf$default2;
            }
            final MutableState position$delegate = (MutableState) it$iv4;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1358136602);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
                it$iv5 = value$iv3;
            }
            final MutableState error$delegate = (MutableState) it$iv5;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1358138698);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv6 = $composer3.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new MediaPlayer();
                $composer3.updateRememberedValue(value$iv4);
                it$iv6 = value$iv4;
            }
            final MediaPlayer mediaPlayer = (MediaPlayer) it$iv6;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1358141375);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            boolean invalid$iv = (($dirty2 & 14) == 4) | $composer3.changedInstance(mediaPlayer) | $composer3.changedInstance(context);
            Object value$iv5 = $composer3.rememberedValue();
            if (invalid$iv || value$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new Function1() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InlineMediaPlayerKt.InlineAudioPlayer$lambda$19$lambda$18(filePath, mediaPlayer, context, duration$delegate, isPlaying$delegate, progress$delegate, position$delegate, error$delegate, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(filePath, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) value$iv5, $composer3, $dirty2 & 14);
            Boolean boolValueOf = Boolean.valueOf(InlineAudioPlayer$lambda$1(isPlaying$delegate));
            $composer3.startReplaceGroup(1358168748);
            ComposerKt.sourceInformation($composer3, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(mediaPlayer);
            Object it$iv7 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = (Function2) new InlineMediaPlayerKt$InlineAudioPlayer$2$1(mediaPlayer, isPlaying$delegate, progress$delegate, position$delegate, null);
                $composer3.updateRememberedValue(value$iv6);
                it$iv7 = value$iv6;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv7, $composer3, 0);
            modifier2 = modifier3;
            $composer2 = $composer3;
            SurfaceKt.m3075SurfaceT9BRK9s(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceContainerHigh(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-173810939, true, new AnonymousClass3(error$delegate, filePath, mediaPlayer, isPlaying$delegate, progress$delegate, position$delegate, duration$delegate), $composer3, 54), $composer2, 12582912, 122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineMediaPlayerKt.InlineAudioPlayer$lambda$21(filePath, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean InlineAudioPlayer$lambda$1(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineAudioPlayer$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float InlineAudioPlayer$lambda$4(MutableFloatState $progress$delegate) {
        MutableFloatState $this$getValue$iv = $progress$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineAudioPlayer$lambda$5(MutableFloatState $progress$delegate, float f) {
        $progress$delegate.setFloatValue(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InlineAudioPlayer$lambda$7(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InlineAudioPlayer$lambda$10(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineAudioPlayer$lambda$11(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String InlineAudioPlayer$lambda$13(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult InlineAudioPlayer$lambda$19$lambda$18(String $filePath, final MediaPlayer $mediaPlayer, Context $context, MutableState $duration$delegate, final MutableState $isPlaying$delegate, final MutableFloatState $progress$delegate, final MutableState $position$delegate, MutableState $error$delegate, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        try {
            File file = new File($filePath);
            if (file.exists()) {
                $mediaPlayer.setDataSource(file.getAbsolutePath());
            } else {
                $mediaPlayer.setDataSource($context, Uri.parse($filePath));
            }
            $mediaPlayer.prepare();
            $duration$delegate.setValue(formatDuration($mediaPlayer.getDuration()));
            $mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda4
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    InlineMediaPlayerKt.InlineAudioPlayer$lambda$19$lambda$18$lambda$16($isPlaying$delegate, $progress$delegate, $position$delegate, mediaPlayer);
                }
            });
        } catch (Exception e) {
            $error$delegate.setValue(e.getMessage());
        }
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$InlineAudioPlayer$lambda$19$lambda$18$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                try {
                    if ($mediaPlayer.isPlaying()) {
                        $mediaPlayer.stop();
                    }
                    $mediaPlayer.release();
                } catch (Exception e2) {
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void InlineAudioPlayer$lambda$19$lambda$18$lambda$16(MutableState $isPlaying$delegate, MutableFloatState $progress$delegate, MutableState $position$delegate, MediaPlayer it) {
        InlineAudioPlayer$lambda$2($isPlaying$delegate, false);
        $progress$delegate.setFloatValue(0.0f);
        $position$delegate.setValue("0:00");
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.media.InlineMediaPlayerKt$InlineAudioPlayer$3, reason: invalid class name */
    /* JADX INFO: compiled from: InlineMediaPlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $duration$delegate;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ String $filePath;
        final /* synthetic */ MutableState<Boolean> $isPlaying$delegate;
        final /* synthetic */ MediaPlayer $mediaPlayer;
        final /* synthetic */ MutableState<String> $position$delegate;
        final /* synthetic */ MutableFloatState $progress$delegate;

        AnonymousClass3(MutableState<String> mutableState, String str, MediaPlayer mediaPlayer, MutableState<Boolean> mutableState2, MutableFloatState mutableFloatState, MutableState<String> mutableState3, MutableState<String> mutableState4) {
            this.$error$delegate = mutableState;
            this.$filePath = str;
            this.$mediaPlayer = mediaPlayer;
            this.$isPlaying$delegate = mutableState2;
            this.$progress$delegate = mutableFloatState;
            this.$position$delegate = mutableState3;
            this.$duration$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            ComposerKt.sourceInformation($composer, "C:InlineMediaPlayer.kt#fj57sw");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-173810939, $changed, -1, "com.openminis.app.ui.media.InlineAudioPlayer.<anonymous> (InlineMediaPlayer.kt:138)");
                }
                if (InlineMediaPlayerKt.InlineAudioPlayer$lambda$13(this.$error$delegate) != null) {
                    $composer.startReplaceGroup(-2009366574);
                    ComposerKt.sourceInformation($composer, "142@5478L11,139@5343L201");
                    TextKt.m3225Text4IGK_g("Audio error: " + InlineMediaPlayerKt.InlineAudioPlayer$lambda$13(this.$error$delegate), PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 0, 131056);
                    $composer.endReplaceGroup();
                } else {
                    $composer.startReplaceGroup(-2009032704);
                    ComposerKt.sourceInformation($composer, "146@5574L3579");
                    Modifier modifier$iv$iv = PaddingKt.m835padding3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12));
                    String str = this.$filePath;
                    final MediaPlayer mediaPlayer = this.$mediaPlayer;
                    final MutableState<Boolean> mutableState = this.$isPlaying$delegate;
                    final MutableFloatState mutableFloatState = this.$progress$delegate;
                    final MutableState<String> mutableState2 = this.$position$delegate;
                    MutableState<String> mutableState3 = this.$duration$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                    int $changed$iv$iv = (6 << 3) & 112;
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
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i2 = ((6 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1808899940, "C149@5666L3104,224@8997L11,221@8881L258:InlineMediaPlayer.kt#fj57sw");
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv2 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function1 = constructor2;
                        $composer.createNode(function1);
                    } else {
                        function1 = constructor2;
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
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i4 = ((384 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u249_u24lambda_u248 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, 1202627970, "C154@5866L342,166@6396L11,167@6440L390,153@5820L1010,176@6852L29,178@6903L902:InlineMediaPlayer.kt#fj57sw");
                    $composer.startReplaceGroup(-1623774653);
                    ComposerKt.sourceInformation($composer, "CC(remember):InlineMediaPlayer.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(mediaPlayer);
                    Object value$iv = $composer.rememberedValue();
                    if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function0() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$InlineAudioPlayer$3$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineMediaPlayerKt.AnonymousClass3.invoke$lambda$9$lambda$8$lambda$1$lambda$0(mediaPlayer, mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    }
                    $composer.endReplaceGroup();
                    IconButtonKt.IconButton((Function0) value$iv, BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), null, 2, null), false, null, null, ComposableLambdaKt.rememberComposableLambda(-1558653558, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$InlineAudioPlayer$3$1$1$2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer2, int $changed2) {
                            ComposerKt.sourceInformation($composer2, "C171@6699L11,168@6466L342:InlineMediaPlayer.kt#fj57sw");
                            if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1558653558, $changed2, -1, "com.openminis.app.ui.media.InlineAudioPlayer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InlineMediaPlayer.kt:168)");
                                }
                                IconKt.m2682Iconww6aTOc(InlineMediaPlayerKt.InlineAudioPlayer$lambda$1(mutableState) ? PauseKt.getPause(Icons.INSTANCE.getDefault()) : PlayArrowKt.getPlayArrow(Icons.INSTANCE.getDefault()), InlineMediaPlayerKt.InlineAudioPlayer$lambda$1(mutableState) ? "Pause" : "Play", SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnPrimary(), $composer2, 384, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer2.skipToGroupEnd();
                        }
                    }, $composer, 54), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                    Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u249_u24lambda_u248, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                    MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, $i$f$Column);
                    int $changed$iv$iv3 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function2 = constructor3;
                        $composer.createNode(function2);
                    } else {
                        function2 = constructor3;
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
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i6 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -1444434168, "C180@7032L12,179@6968L310,186@7303L29,187@7357L426:InlineMediaPlayer.kt#fj57sw");
                    $composer.startReplaceGroup(1754521912);
                    ComposerKt.sourceInformation($composer, "CC(remember):InlineMediaPlayer.kt#9igjgp");
                    Object value$iv2 = $composer.rememberedValue();
                    if (value$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function0() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$InlineAudioPlayer$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(InlineMediaPlayerKt.access$InlineAudioPlayer$lambda$4(mutableFloatState));
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                    }
                    $composer.endReplaceGroup();
                    ProgressIndicatorKt.m2903LinearProgressIndicatorGJbTh5U((Function0) value$iv2, ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(4)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(2))), 0L, 0L, 0, 0.0f, null, $composer, 6, ConfigOffloadHandler.EXIT_TIMEOUT);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer, 6);
                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                    int $changed$iv$iv4 = (54 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function3 = constructor4;
                        $composer.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i8 = ((54 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -284624365, "C191@7615L11,191@7560L84,192@7728L11,192@7673L84:InlineMediaPlayer.kt#fj57sw");
                    TextKt.m3225Text4IGK_g(InlineMediaPlayerKt.InlineAudioPlayer$lambda$10(mutableState2), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                    TextKt.m3225Text4IGK_g(InlineMediaPlayerKt.InlineAudioPlayer$lambda$7(mutableState3), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer);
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
                    $composer.startReplaceGroup(-1623710233);
                    ComposerKt.sourceInformation($composer, "198@7903L28,200@8006L283,199@7956L774");
                    if (InlineMediaPlayerKt.InlineAudioPlayer$lambda$1(mutableState)) {
                        SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                        $composer.startReplaceGroup(-1623706232);
                        ComposerKt.sourceInformation($composer, "CC(remember):InlineMediaPlayer.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance(mediaPlayer);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$InlineAudioPlayer$3$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return InlineMediaPlayerKt.AnonymousClass3.invoke$lambda$9$lambda$8$lambda$7$lambda$6(mediaPlayer, mutableState, mutableFloatState, mutableState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv = value$iv3;
                        }
                        $composer.endReplaceGroup();
                        IconButtonKt.IconButton((Function0) it$iv, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(28)), false, null, null, ComposableSingletons$InlineMediaPlayerKt.INSTANCE.m11283getLambda1$app_githubDebug(), $composer, 196656, 28);
                    }
                    $composer.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    String fileName = StringsKt.substringAfterLast$default(str, "/", (String) null, 2, (Object) null);
                    TextKt.m3225Text4IGK_g(fileName, PaddingKt.m839paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7946constructorimpl(4), 0.0f, 0.0f, 13, null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3120, 3072, 122864);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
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
        public static final Unit invoke$lambda$9$lambda$8$lambda$1$lambda$0(MediaPlayer $mediaPlayer, MutableState $isPlaying$delegate) {
            if (InlineMediaPlayerKt.InlineAudioPlayer$lambda$1($isPlaying$delegate)) {
                $mediaPlayer.pause();
                InlineMediaPlayerKt.InlineAudioPlayer$lambda$2($isPlaying$delegate, false);
            } else {
                $mediaPlayer.start();
                InlineMediaPlayerKt.InlineAudioPlayer$lambda$2($isPlaying$delegate, true);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$9$lambda$8$lambda$7$lambda$6(MediaPlayer $mediaPlayer, MutableState $isPlaying$delegate, MutableFloatState $progress$delegate, MutableState $position$delegate) {
            $mediaPlayer.seekTo(0);
            $mediaPlayer.pause();
            InlineMediaPlayerKt.InlineAudioPlayer$lambda$2($isPlaying$delegate, false);
            InlineMediaPlayerKt.InlineAudioPlayer$lambda$5($progress$delegate, 0.0f);
            InlineMediaPlayerKt.InlineAudioPlayer$lambda$11($position$delegate, "0:00");
            return Unit.INSTANCE;
        }
    }

    public static final void InlineVideoPlayer(final String filePath, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Composer $composer2 = $composer.startRestartGroup(296584143);
        ComposerKt.sourceInformation($composer2, "C(InlineVideoPlayer)242@9415L7,248@9597L11,249@9637L1816,244@9428L2025:InlineMediaPlayer.kt#fj57sw");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(filePath) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            Modifier modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(296584143, $dirty2, -1, "com.openminis.app.ui.media.InlineVideoPlayer (InlineMediaPlayer.kt:241)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier4 = modifier3;
            SurfaceKt.m3075SurfaceT9BRK9s(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, null), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerHigh(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1618798378, true, new AnonymousClass1(filePath), $composer2, 54), $composer2, 12582912, 122);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineMediaPlayerKt.InlineVideoPlayer$lambda$22(filePath, modifier2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.media.InlineMediaPlayerKt$InlineVideoPlayer$1, reason: invalid class name */
    /* JADX INFO: compiled from: InlineMediaPlayer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ String $filePath;

        AnonymousClass1(String str) {
            this.$filePath = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C251@9714L1625,250@9679L1768:InlineMediaPlayer.kt#fj57sw");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1618798378, $changed, -1, "com.openminis.app.ui.media.InlineVideoPlayer.<anonymous> (InlineMediaPlayer.kt:250)");
                }
                $composer.startReplaceGroup(322708461);
                ComposerKt.sourceInformation($composer, "CC(remember):InlineMediaPlayer.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$filePath);
                final String str = this.$filePath;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$InlineVideoPlayer$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InlineMediaPlayerKt.AnonymousClass1.invoke$lambda$5$lambda$4(str, (Context) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                AndroidView_androidKt.AndroidView((Function1) it$iv, SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(240)), null, $composer, 48, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final VideoView invoke$lambda$5$lambda$4(final String $filePath, Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            final VideoView $this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243 = new VideoView(ctx);
            File file = new File($filePath);
            Uri uri = file.exists() ? Uri.fromFile(file) : Uri.parse($filePath);
            $this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243.setVideoURI(uri);
            final MediaController controller = new MediaController(ctx);
            controller.setAnchorView($this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243);
            $this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243.setMediaController(controller);
            $this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$InlineVideoPlayer$1$$ExternalSyntheticLambda1
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    InlineMediaPlayerKt.AnonymousClass1.invoke$lambda$5$lambda$4$lambda$3$lambda$1($this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243, controller, mediaPlayer);
                }
            });
            $this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$InlineVideoPlayer$1$$ExternalSyntheticLambda2
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                    return InlineMediaPlayerKt.AnonymousClass1.invoke$lambda$5$lambda$4$lambda$3$lambda$2($filePath, mediaPlayer, i, i2);
                }
            });
            return $this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$5$lambda$4$lambda$3$lambda$1(VideoView $this_apply, MediaController $controller, MediaPlayer mp) {
            int videoWidth = mp.getVideoWidth();
            int videoHeight = mp.getVideoHeight();
            if (videoWidth > 0 && videoHeight > 0) {
                float ratio = videoHeight / videoWidth;
                ViewGroup.LayoutParams $this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243_u24lambda_u241_u24lambda_u240 = $this_apply.getLayoutParams();
                $this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243_u24lambda_u241_u24lambda_u240.height = RangesKt.coerceIn((int) ($this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243_u24lambda_u241_u24lambda_u240.width * ratio), 100, 800);
                $this_apply.setLayoutParams($this$invoke_u24lambda_u245_u24lambda_u244_u24lambda_u243_u24lambda_u241_u24lambda_u240);
            }
            $this_apply.start();
            $controller.show(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$5$lambda$4$lambda$3$lambda$2(String $filePath, MediaPlayer mediaPlayer, int what, int extra) {
            Log.w("InlineVideoPlayer", "VideoView error what=" + what + " extra=" + extra + " path=" + $filePath);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatDuration(int ms) {
        int totalSec = ms / 1000;
        int min = totalSec / 60;
        int sec = totalSec % 60;
        String str = String.format("%d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(min), Integer.valueOf(sec)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final void MinisFullscreenVideoPlayer(final File file, final Function0<Unit> onDismiss, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer2 = $composer.startRestartGroup(-1178093747);
        ComposerKt.sourceInformation($composer2, "C(MinisFullscreenVideoPlayer)320@12330L74,314@12139L265:InlineMediaPlayer.kt#fj57sw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(file) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onDismiss) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1178093747, $dirty2, -1, "com.openminis.app.ui.media.MinisFullscreenVideoPlayer (InlineMediaPlayer.kt:313)");
            }
            AndroidDialog_androidKt.Dialog(onDismiss, new DialogProperties(false, false, null, false, false, null, 39, null), ComposableLambdaKt.rememberComposableLambda(1498387876, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt.MinisFullscreenVideoPlayer.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C321@12340L58:InlineMediaPlayer.kt#fj57sw");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1498387876, $changed2, -1, "com.openminis.app.ui.media.MinisFullscreenVideoPlayer.<anonymous> (InlineMediaPlayer.kt:321)");
                        }
                        InlineMediaPlayerKt.FullscreenVideoContent(file, onDismiss, $composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, (($dirty2 >> 3) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineMediaPlayerKt.MinisFullscreenVideoPlayer$lambda$23(file, onDismiss, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0541  */
    /* JADX WARN: Code duplicated, block: B:104:0x054c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0567  */
    /* JADX WARN: Code duplicated, block: B:109:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:110:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:113:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:117:0x062d  */
    /* JADX WARN: Code duplicated, block: B:121:0x06fe  */
    public static final void FullscreenVideoContent(final File file, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object it$iv;
        MutableState scrubbing$delegate;
        final MutableFloatState dragOffsetPx$delegate;
        Function0<ComposeUiNode> function1;
        CompositionLocalMap localMap$iv$iv;
        boolean invalid$iv;
        Object value$iv;
        String str;
        String str2;
        Object it$iv2;
        Object it$iv3;
        Object it$iv4;
        Composer $composer2 = $composer.startRestartGroup(-266686247);
        ComposerKt.sourceInformation($composer2, "C(FullscreenVideoContent)327@12523L7,328@12562L7,329@12595L7,334@12846L2946,334@12823L2969,383@15815L60,384@15897L33,385@15953L30,386@16006L30,387@16058L34,388@16116L36,389@16177L33,390@16235L36,395@16443L382,395@16395L430,409@16932L129,409@16881L180,423@17345L700,419@17188L7385:InlineMediaPlayer.kt#fj57sw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(file) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-266686247, $dirty2, -1, "com.openminis.app.ui.media.FullscreenVideoContent (InlineMediaPlayer.kt:326)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localDensity);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Density density = (Density) objConsume2;
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer2.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final View view = (View) objConsume3;
            $composer2.startReplaceGroup(-1162509719);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(view);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InlineMediaPlayerKt.FullscreenVideoContent$lambda$28$lambda$27(view, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
                it$iv5 = value$iv2;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(view, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv5, $composer2, 0);
            $composer2.startReplaceGroup(-1162417597);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv6 = mutableStateMutableStateOf$default;
            }
            final MutableState videoView$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1162415000);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv7 = value$iv3;
            }
            final MutableState isPlaying$delegate = (MutableState) it$iv7;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1162413211);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv8 = value$iv4;
            }
            final MutableState durationMs$delegate = (MutableState) it$iv8;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1162411515);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv9 = $composer2.rememberedValue();
            if (it$iv9 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv9 = value$iv5;
            }
            final MutableState positionMs$delegate = (MutableState) it$iv9;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1162409847);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv10 = $composer2.rememberedValue();
            if (it$iv10 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv10 = value$iv6;
            }
            MutableState scrubbing$delegate2 = (MutableState) it$iv10;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1162407989);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv11 = $composer2.rememberedValue();
            if (it$iv11 == Composer.INSTANCE.getEmpty()) {
                Object value$iv7 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer2.updateRememberedValue(value$iv7);
                it$iv11 = value$iv7;
            }
            MutableFloatState scrubTarget$delegate = (MutableFloatState) it$iv11;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1162406040);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv12 = $composer2.rememberedValue();
            if (it$iv12 == Composer.INSTANCE.getEmpty()) {
                Object value$iv8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                $composer2.updateRememberedValue(value$iv8);
                it$iv12 = value$iv8;
            }
            final MutableState showControls$delegate = (MutableState) it$iv12;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1162404181);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv13 = $composer2.rememberedValue();
            if (it$iv13 == Composer.INSTANCE.getEmpty()) {
                Object value$iv9 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
                $composer2.updateRememberedValue(value$iv9);
                it$iv13 = value$iv9;
            }
            MutableFloatState dragOffsetPx$delegate2 = (MutableFloatState) it$iv13;
            $composer2.endReplaceGroup();
            float dismissThresholdPx = density.mo422toPx0680j_4(Dp.m7946constructorimpl(120));
            VideoView videoViewFullscreenVideoContent$lambda$30 = FullscreenVideoContent$lambda$30(videoView$delegate);
            Boolean boolValueOf = Boolean.valueOf(FullscreenVideoContent$lambda$33(isPlaying$delegate));
            Boolean boolValueOf2 = Boolean.valueOf(FullscreenVideoContent$lambda$42(scrubbing$delegate2));
            $composer2.startReplaceGroup(-1162397179);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            Object it$iv14 = $composer2.rememberedValue();
            if (it$iv14 == Composer.INSTANCE.getEmpty()) {
                Object value$iv10 = (Function2) new InlineMediaPlayerKt$FullscreenVideoContent$2$1(videoView$delegate, isPlaying$delegate, scrubbing$delegate2, positionMs$delegate, durationMs$delegate, null);
                $composer2.updateRememberedValue(value$iv10);
                it$iv = value$iv10;
            } else {
                it$iv = it$iv14;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(videoViewFullscreenVideoContent$lambda$30, boolValueOf, boolValueOf2, (Function2) it$iv, $composer2, 0);
            Boolean boolValueOf3 = Boolean.valueOf(FullscreenVideoContent$lambda$48(showControls$delegate));
            Boolean boolValueOf4 = Boolean.valueOf(FullscreenVideoContent$lambda$33(isPlaying$delegate));
            Boolean boolValueOf5 = Boolean.valueOf(FullscreenVideoContent$lambda$42(scrubbing$delegate2));
            $composer2.startReplaceGroup(-1162381784);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            InlineMediaPlayerKt$FullscreenVideoContent$3$1 value$iv11 = $composer2.rememberedValue();
            if (value$iv11 == Composer.INSTANCE.getEmpty()) {
                scrubbing$delegate = scrubbing$delegate2;
                value$iv11 = new InlineMediaPlayerKt$FullscreenVideoContent$3$1(showControls$delegate, isPlaying$delegate, scrubbing$delegate, null);
                $composer2.updateRememberedValue(value$iv11);
            } else {
                scrubbing$delegate = scrubbing$delegate2;
            }
            $composer2.endReplaceGroup();
            MutableState scrubbing$delegate3 = scrubbing$delegate;
            EffectsKt.LaunchedEffect(boolValueOf3, boolValueOf4, boolValueOf5, (Function2) value$iv11, $composer2, 0);
            float backdropAlpha = RangesKt.coerceIn(1.0f - ((RangesKt.coerceAtLeast(FullscreenVideoContent$lambda$51(dragOffsetPx$delegate2), 0.0f) / dismissThresholdPx) * 0.4f), 0.4f, 1.0f);
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
            Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierFillMaxSize$default, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : backdropAlpha, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), null, 2, null);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(-1162367997);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(dismissThresholdPx) | (($dirty2 & 112) == 32);
            Object it$iv15 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                dragOffsetPx$delegate = dragOffsetPx$delegate2;
                Object value$iv12 = (PointerInputEventHandler) new InlineMediaPlayerKt$FullscreenVideoContent$4$1(dismissThresholdPx, function0, dragOffsetPx$delegate, videoView$delegate);
                $composer2.updateRememberedValue(value$iv12);
                it$iv15 = value$iv12;
            } else {
                dragOffsetPx$delegate = dragOffsetPx$delegate2;
            }
            $composer2.endReplaceGroup();
            Modifier modifier$iv = SuspendingPointerInputFilterKt.pointerInput(modifierM260backgroundbw27NRU$default, unit, (PointerInputEventHandler) it$iv15);
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (0 << 3) & 112;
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
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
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
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                int i2 = ((0 >> 6) & 112) | 6;
                BoxScope $this$FullscreenVideoContent_u24lambda_u2468 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1905875750, "C443@18199L850,466@19138L43,468@19250L39,470@19348L32,442@18164L1227,479@19650L1602,474@19465L1787,524@21522L3045,519@21334L3233:InlineMediaPlayer.kt#fj57sw");
                $composer2.startReplaceGroup(-61483304);
                ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
                invalid$iv = $composer2.changedInstance(file);
                value$iv = $composer2.rememberedValue();
                if (!invalid$iv) {
                    str = "CC(remember):InlineMediaPlayer.kt#9igjgp";
                    if (value$iv == Composer.INSTANCE.getEmpty()) {
                        str2 = str;
                    }
                    Function1 function2 = (Function1) value$iv;
                    r3.endReplaceGroup();
                    Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    $composer2.startReplaceGroup(-61454063);
                    ComposerKt.sourceInformation($composer2, str2);
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv13 = new Function1() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$64$lambda$63(dragOffsetPx$delegate, (Density) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv13);
                        it$iv2 = value$iv13;
                    }
                    $composer2.endReplaceGroup();
                    Modifier modifierOffset = OffsetKt.offset(modifierFillMaxSize$default2, (Function1) it$iv2);
                    $composer2.startReplaceGroup(-61450483);
                    ComposerKt.sourceInformation($composer2, str2);
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv14 = InteractionSourceKt.MutableInteractionSource();
                        $composer2.updateRememberedValue(value$iv14);
                        it$iv3 = value$iv14;
                    }
                    MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) it$iv3;
                    $composer2.endReplaceGroup();
                    $composer2.startReplaceGroup(-61447354);
                    ComposerKt.sourceInformation($composer2, str2);
                    it$iv4 = $composer2.rememberedValue();
                    if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv15 = new Function0() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$67$lambda$66(showControls$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv15);
                        it$iv4 = value$iv15;
                    }
                    $composer2.endReplaceGroup();
                    AndroidView_androidKt.AndroidView(function2, ClickableKt.m296clickableO2vRcR0(modifierOffset, mutableInteractionSource, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv4), null, $composer2, 0, 4);
                    AnimatedVisibilityKt.AnimatedVisibility(FullscreenVideoContent$lambda$48(showControls$delegate), r4.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(1402025015, true, new InlineMediaPlayerKt$FullscreenVideoContent$5$5(function0, file, context, videoView$delegate), $composer2, 54), $composer2, 200064, 16);
                    AnimatedVisibilityKt.AnimatedVisibility(FullscreenVideoContent$lambda$48(showControls$delegate), $this$FullscreenVideoContent_u24lambda_u2468.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-662394258, true, new InlineMediaPlayerKt$FullscreenVideoContent$5$6(videoView$delegate, isPlaying$delegate, positionMs$delegate, durationMs$delegate, scrubbing$delegate3, scrubTarget$delegate), $composer2, 54), $composer2, 200064, 16);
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
                    str = "CC(remember):InlineMediaPlayer.kt#9igjgp";
                }
                str2 = str;
                value$iv = new Function1() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$62$lambda$61(file, durationMs$delegate, isPlaying$delegate, positionMs$delegate, showControls$delegate, videoView$delegate, (Context) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
                Function1 function3 = (Function1) value$iv;
                r3.endReplaceGroup();
                Modifier modifierFillMaxSize$default3 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer2.startReplaceGroup(-61454063);
                ComposerKt.sourceInformation($composer2, str2);
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv16 = new Function1() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$64$lambda$63(dragOffsetPx$delegate, (Density) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv16);
                    it$iv2 = value$iv16;
                }
                $composer2.endReplaceGroup();
                Modifier modifierOffset2 = OffsetKt.offset(modifierFillMaxSize$default3, (Function1) it$iv2);
                $composer2.startReplaceGroup(-61450483);
                ComposerKt.sourceInformation($composer2, str2);
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv17 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv17);
                    it$iv3 = value$iv17;
                }
                MutableInteractionSource mutableInteractionSource2 = (MutableInteractionSource) it$iv3;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-61447354);
                ComposerKt.sourceInformation($composer2, str2);
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv18 = new Function0() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$67$lambda$66(showControls$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv18);
                    it$iv4 = value$iv18;
                }
                $composer2.endReplaceGroup();
                AndroidView_androidKt.AndroidView(function3, ClickableKt.m296clickableO2vRcR0(modifierOffset2, mutableInteractionSource2, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv4), null, $composer2, 0, 4);
                AnimatedVisibilityKt.AnimatedVisibility(FullscreenVideoContent$lambda$48(showControls$delegate), r4.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(1402025015, true, new InlineMediaPlayerKt$FullscreenVideoContent$5$5(function0, file, context, videoView$delegate), $composer2, 54), $composer2, 200064, 16);
                AnimatedVisibilityKt.AnimatedVisibility(FullscreenVideoContent$lambda$48(showControls$delegate), $this$FullscreenVideoContent_u24lambda_u2468.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-662394258, true, new InlineMediaPlayerKt$FullscreenVideoContent$5$6(videoView$delegate, isPlaying$delegate, positionMs$delegate, durationMs$delegate, scrubbing$delegate3, scrubTarget$delegate), $composer2, 54), $composer2, 200064, 16);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            int i4 = ((0 >> 6) & 112) | 6;
            BoxScope $this$FullscreenVideoContent_u24lambda_u2469 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1905875750, "C443@18199L850,466@19138L43,468@19250L39,470@19348L32,442@18164L1227,479@19650L1602,474@19465L1787,524@21522L3045,519@21334L3233:InlineMediaPlayer.kt#fj57sw");
            $composer2.startReplaceGroup(-61483304);
            ComposerKt.sourceInformation($composer2, "CC(remember):InlineMediaPlayer.kt#9igjgp");
            invalid$iv = $composer2.changedInstance(file);
            value$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
                str = "CC(remember):InlineMediaPlayer.kt#9igjgp";
                if (value$iv == Composer.INSTANCE.getEmpty()) {
                    str2 = str;
                }
                Function1 function4 = (Function1) value$iv;
                r3.endReplaceGroup();
                Modifier modifierFillMaxSize$default4 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer2.startReplaceGroup(-61454063);
                ComposerKt.sourceInformation($composer2, str2);
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv19 = new Function1() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$64$lambda$63(dragOffsetPx$delegate, (Density) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv19);
                    it$iv2 = value$iv19;
                }
                $composer2.endReplaceGroup();
                Modifier modifierOffset3 = OffsetKt.offset(modifierFillMaxSize$default4, (Function1) it$iv2);
                $composer2.startReplaceGroup(-61450483);
                ComposerKt.sourceInformation($composer2, str2);
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv110 = InteractionSourceKt.MutableInteractionSource();
                    $composer2.updateRememberedValue(value$iv110);
                    it$iv3 = value$iv110;
                }
                MutableInteractionSource mutableInteractionSource3 = (MutableInteractionSource) it$iv3;
                $composer2.endReplaceGroup();
                $composer2.startReplaceGroup(-61447354);
                ComposerKt.sourceInformation($composer2, str2);
                it$iv4 = $composer2.rememberedValue();
                if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv111 = new Function0() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$67$lambda$66(showControls$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv111);
                    it$iv4 = value$iv111;
                }
                $composer2.endReplaceGroup();
                AndroidView_androidKt.AndroidView(function4, ClickableKt.m296clickableO2vRcR0(modifierOffset3, mutableInteractionSource3, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv4), null, $composer2, 0, 4);
                AnimatedVisibilityKt.AnimatedVisibility(FullscreenVideoContent$lambda$48(showControls$delegate), r4.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(1402025015, true, new InlineMediaPlayerKt$FullscreenVideoContent$5$5(function0, file, context, videoView$delegate), $composer2, 54), $composer2, 200064, 16);
                AnimatedVisibilityKt.AnimatedVisibility(FullscreenVideoContent$lambda$48(showControls$delegate), $this$FullscreenVideoContent_u24lambda_u2469.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-662394258, true, new InlineMediaPlayerKt$FullscreenVideoContent$5$6(videoView$delegate, isPlaying$delegate, positionMs$delegate, durationMs$delegate, scrubbing$delegate3, scrubTarget$delegate), $composer2, 54), $composer2, 200064, 16);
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
                str = "CC(remember):InlineMediaPlayer.kt#9igjgp";
            }
            str2 = str;
            value$iv = new Function1() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$62$lambda$61(file, durationMs$delegate, isPlaying$delegate, positionMs$delegate, showControls$delegate, videoView$delegate, (Context) obj);
                }
            };
            $composer2.updateRememberedValue(value$iv);
            Function1 function5 = (Function1) value$iv;
            r3.endReplaceGroup();
            Modifier modifierFillMaxSize$default5 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceGroup(-61454063);
            ComposerKt.sourceInformation($composer2, str2);
            it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv112 = new Function1() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$64$lambda$63(dragOffsetPx$delegate, (Density) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv112);
                it$iv2 = value$iv112;
            }
            $composer2.endReplaceGroup();
            Modifier modifierOffset4 = OffsetKt.offset(modifierFillMaxSize$default5, (Function1) it$iv2);
            $composer2.startReplaceGroup(-61450483);
            ComposerKt.sourceInformation($composer2, str2);
            it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv113 = InteractionSourceKt.MutableInteractionSource();
                $composer2.updateRememberedValue(value$iv113);
                it$iv3 = value$iv113;
            }
            MutableInteractionSource mutableInteractionSource4 = (MutableInteractionSource) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-61447354);
            ComposerKt.sourceInformation($composer2, str2);
            it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv114 = new Function0() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$67$lambda$66(showControls$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv114);
                it$iv4 = value$iv114;
            }
            $composer2.endReplaceGroup();
            AndroidView_androidKt.AndroidView(function5, ClickableKt.m296clickableO2vRcR0(modifierOffset4, mutableInteractionSource4, null, (24 & 4) != 0, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (Function0) it$iv4), null, $composer2, 0, 4);
            AnimatedVisibilityKt.AnimatedVisibility(FullscreenVideoContent$lambda$48(showControls$delegate), r4.align(Modifier.INSTANCE, Alignment.INSTANCE.getTopStart()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(1402025015, true, new InlineMediaPlayerKt$FullscreenVideoContent$5$5(function0, file, context, videoView$delegate), $composer2, 54), $composer2, 200064, 16);
            AnimatedVisibilityKt.AnimatedVisibility(FullscreenVideoContent$lambda$48(showControls$delegate), $this$FullscreenVideoContent_u24lambda_u2469.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null), EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null), (String) null, ComposableLambdaKt.rememberComposableLambda(-662394258, true, new InlineMediaPlayerKt$FullscreenVideoContent$5$6(videoView$delegate, isPlaying$delegate, positionMs$delegate, durationMs$delegate, scrubbing$delegate3, scrubTarget$delegate), $composer2, 54), $composer2, 200064, 16);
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
            $composer2 = $composer2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineMediaPlayerKt.FullscreenVideoContent$lambda$69(file, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, java.lang.Boolean] */
    public static final DisposableEffectResult FullscreenVideoContent$lambda$28$lambda$27(View $view, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final Window window = findDialogWindow($view);
        final Ref.ObjectRef originalLightStatusBars = new Ref.ObjectRef();
        final Ref.ObjectRef originalLightNavigationBars = new Ref.ObjectRef();
        if (window != null) {
            WindowCompat.setDecorFitsSystemWindows(window, false);
            try {
                WindowManager.LayoutParams attrs = window.getAttributes();
                attrs.width = -1;
                attrs.height = -1;
                if (Build.VERSION.SDK_INT >= 28) {
                    attrs.layoutInDisplayCutoutMode = 1;
                }
                window.setAttributes(attrs);
                window.setLayout(-1, -1);
                window.setBackgroundDrawable(new ColorDrawable(-16777216));
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
            } catch (Throwable th) {
            }
            WindowInsetsControllerCompat controller = new WindowInsetsControllerCompat(window, window.getDecorView());
            originalLightStatusBars.element = Boolean.valueOf(controller.isAppearanceLightStatusBars());
            originalLightNavigationBars.element = Boolean.valueOf(controller.isAppearanceLightNavigationBars());
            controller.setAppearanceLightStatusBars(false);
            controller.setAppearanceLightNavigationBars(false);
            controller.setSystemBarsBehavior(2);
            controller.hide(WindowInsetsCompat.Type.systemBars());
        }
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$FullscreenVideoContent$lambda$28$lambda$27$$inlined$onDispose$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                if (window == null) {
                    return;
                }
                WindowInsetsControllerCompat controller2 = new WindowInsetsControllerCompat(window, window.getDecorView());
                controller2.show(WindowInsetsCompat.Type.systemBars());
                Boolean bool = (Boolean) originalLightStatusBars.element;
                if (bool != null) {
                    boolean it = bool.booleanValue();
                    controller2.setAppearanceLightStatusBars(it);
                }
                Boolean bool2 = (Boolean) originalLightNavigationBars.element;
                if (bool2 == null) {
                    return;
                }
                boolean it2 = bool2.booleanValue();
                controller2.setAppearanceLightNavigationBars(it2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VideoView FullscreenVideoContent$lambda$30(MutableState<VideoView> mutableState) {
        MutableState<VideoView> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FullscreenVideoContent$lambda$33(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FullscreenVideoContent$lambda$34(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FullscreenVideoContent$lambda$36(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FullscreenVideoContent$lambda$37(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int FullscreenVideoContent$lambda$39(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FullscreenVideoContent$lambda$40(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FullscreenVideoContent$lambda$42(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FullscreenVideoContent$lambda$43(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FullscreenVideoContent$lambda$45(MutableFloatState $scrubTarget$delegate) {
        MutableFloatState $this$getValue$iv = $scrubTarget$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FullscreenVideoContent$lambda$48(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FullscreenVideoContent$lambda$49(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float FullscreenVideoContent$lambda$51(MutableFloatState $dragOffsetPx$delegate) {
        MutableFloatState $this$getValue$iv = $dragOffsetPx$delegate;
        return $this$getValue$iv.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VideoView FullscreenVideoContent$lambda$68$lambda$62$lambda$61(final File $file, final MutableState $durationMs$delegate, final MutableState $isPlaying$delegate, final MutableState $positionMs$delegate, final MutableState $showControls$delegate, MutableState $videoView$delegate, Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        final VideoView $this$FullscreenVideoContent_u24lambda_u2468_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460 = new VideoView(ctx);
        $this$FullscreenVideoContent_u24lambda_u2468_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460.setVideoURI(Uri.fromFile($file));
        $this$FullscreenVideoContent_u24lambda_u2468_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda5
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$62$lambda$61$lambda$60$lambda$57($this$FullscreenVideoContent_u24lambda_u2468_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460, $durationMs$delegate, $isPlaying$delegate, mediaPlayer);
            }
        });
        $this$FullscreenVideoContent_u24lambda_u2468_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda6
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$62$lambda$61$lambda$60$lambda$58($isPlaying$delegate, $durationMs$delegate, $positionMs$delegate, $showControls$delegate, mediaPlayer);
            }
        });
        $this$FullscreenVideoContent_u24lambda_u2468_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda7
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                return InlineMediaPlayerKt.FullscreenVideoContent$lambda$68$lambda$62$lambda$61$lambda$60$lambda$59($file, mediaPlayer, i, i2);
            }
        });
        $videoView$delegate.setValue($this$FullscreenVideoContent_u24lambda_u2468_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460);
        return $this$FullscreenVideoContent_u24lambda_u2468_u24lambda_u2462_u24lambda_u2461_u24lambda_u2460;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FullscreenVideoContent$lambda$68$lambda$62$lambda$61$lambda$60$lambda$57(VideoView $this_apply, MutableState $durationMs$delegate, MutableState $isPlaying$delegate, MediaPlayer mp) {
        FullscreenVideoContent$lambda$37($durationMs$delegate, RangesKt.coerceAtLeast(mp.getDuration(), 0));
        mp.setLooping(false);
        $this_apply.start();
        FullscreenVideoContent$lambda$34($isPlaying$delegate, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FullscreenVideoContent$lambda$68$lambda$62$lambda$61$lambda$60$lambda$58(MutableState $isPlaying$delegate, MutableState $durationMs$delegate, MutableState $positionMs$delegate, MutableState $showControls$delegate, MediaPlayer it) {
        FullscreenVideoContent$lambda$34($isPlaying$delegate, false);
        FullscreenVideoContent$lambda$40($positionMs$delegate, FullscreenVideoContent$lambda$36($durationMs$delegate));
        FullscreenVideoContent$lambda$49($showControls$delegate, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean FullscreenVideoContent$lambda$68$lambda$62$lambda$61$lambda$60$lambda$59(File $file, MediaPlayer mediaPlayer, int i, int i2) {
        Log.w("FullscreenVideo", "VideoView error for " + $file.getAbsolutePath());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntOffset FullscreenVideoContent$lambda$68$lambda$64$lambda$63(MutableFloatState $dragOffsetPx$delegate, Density offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        int y$iv = MathKt.roundToInt(FullscreenVideoContent$lambda$51($dragOffsetPx$delegate));
        return IntOffset.m8065boximpl(IntOffset.m8068constructorimpl((((long) 0) << 32) | (((long) y$iv) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullscreenVideoContent$lambda$68$lambda$67$lambda$66(MutableState $showControls$delegate) {
        FullscreenVideoContent$lambda$49($showControls$delegate, !FullscreenVideoContent$lambda$48($showControls$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x0204  */
    public static final void CircleControlButton(final ImageVector icon, final String contentDescription, final Function0<Unit> function0, Composer $composer, final int $changed) {
        CompositionLocalMap localMap$iv$iv;
        Composer $composer2 = $composer.startRestartGroup(651029490);
        ComposerKt.sourceInformation($composer2, "C(CircleControlButton)P(1)602@24746L432:InlineMediaPlayer.kt#fj57sw");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(contentDescription) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(651029490, $dirty2, -1, "com.openminis.app.ui.media.CircleControlButton (InlineMediaPlayer.kt:601)");
            }
            Modifier modifierClip = ClipKt.clip(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(40)), RoundedCornerShapeKt.getCircleShape());
            long jM5229getBlack0d7_KjU = Color.INSTANCE.m5229getBlack0d7_KjU();
            Modifier modifier$iv = ClickableKt.m300clickableoSLSa3U(BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM5229getBlack0d7_KjU, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM5229getBlack0d7_KjU) : 0.5f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM5229getBlack0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM5229getBlack0d7_KjU) : 0.0f), null, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (48 << 3) & 112;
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
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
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
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i2 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1837161506, "C610@24995L177:InlineMediaPlayer.kt#fj57sw");
                IconKt.m2682Iconww6aTOc(icon, contentDescription, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, ($dirty2 & 14) | 3456 | ($dirty2 & 112), 0);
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
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i4 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1837161506, "C610@24995L177:InlineMediaPlayer.kt#fj57sw");
            IconKt.m2682Iconww6aTOc(icon, contentDescription, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, ($dirty2 & 14) | 3456 | ($dirty2 & 112), 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.media.InlineMediaPlayerKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InlineMediaPlayerKt.CircleControlButton$lambda$71(icon, contentDescription, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Window findDialogWindow(View view) {
        Object parent = view.getParent();
        while (true) {
            Object parent2 = null;
            if (parent == null) {
                return null;
            }
            if (parent instanceof DialogWindowProvider) {
                return ((DialogWindowProvider) parent).getWindow();
            }
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                parent2 = view2.getParent();
            }
            parent = parent2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shareMediaFile(Context context, File file, String mime) {
        Uri uri;
        String authority = context.getPackageName() + ".fileprovider";
        try {
            uri = FileProvider.getUriForFile(context, authority, file);
        } catch (Throwable th) {
            uri = Uri.fromFile(file);
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(mime);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.addFlags(1);
        Intent chooser = Intent.createChooser(intent, file.getName());
        chooser.addFlags(268435456);
        try {
            context.startActivity(chooser);
        } catch (Throwable th2) {
        }
    }
}
